package ru.vikulinva.hexagonal.test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import ru.vikulinva.hexagonal.InboundAdapter;
import ru.vikulinva.hexagonal.OutboundAdapter;
import ru.vikulinva.hexagonal.OutboundPort;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

public final class HexagonalArchitectureRules {

    private static final String[] FRAMEWORK_PACKAGES = {
            "org.springframework..",
            "javax.persistence..",
            "jakarta.persistence..",
            "org.jooq..",
            "org.apache.kafka..",
            "org.hibernate..",
            "io.grpc..",
            "org.apache.ibatis..",
            "io.lettuce..",
            "redis.clients..",
            "com.mongodb..",
            "org.elasticsearch..",
            "software.amazon.awssdk.."
    };

    private HexagonalArchitectureRules() {
    }

    public static void verify(String basePackage,
                               String domainPackage,
                               String appPackage,
                               String adapterPackage) {
        JavaClasses classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages(basePackage);

        for (ArchRule rule : allRules(domainPackage, appPackage, adapterPackage)) {
            rule.check(classes);
        }
    }

    public static ArchRule[] allRules(String domainPackage,
                                       String appPackage,
                                       String adapterPackage) {
        return new ArchRule[]{
                domainMustNotDependOnFrameworks(domainPackage),
                domainMustNotDependOnAdapters(domainPackage, adapterPackage),
                domainMustNotDependOnApplication(domainPackage, appPackage),
                applicationMustNotDependOnAdapters(appPackage, adapterPackage),
                inboundAdaptersMustNotDependOnOutboundAdapters(adapterPackage),
                outboundAdaptersMustNotDependOnInboundAdapters(adapterPackage),
                outboundPortMustBeInterface(),
                adapterAnnotationsMustNotBeInDomain(domainPackage)
        };
    }

    public static ArchRule domainMustNotDependOnFrameworks(String domainPackage) {
        return noClasses()
                .that().resideInAPackage(domainPackage + "..")
                .should().dependOnClassesThat().resideInAnyPackage(FRAMEWORK_PACKAGES)
                .as("Domain must not depend on frameworks (Spring, JPA, jOOQ, Kafka, etc.)");
    }

    public static ArchRule domainMustNotDependOnAdapters(String domainPackage,
                                                          String adapterPackage) {
        return noClasses()
                .that().resideInAPackage(domainPackage + "..")
                .should().dependOnClassesThat().resideInAPackage(adapterPackage + "..")
                .as("Domain must not depend on adapters");
    }

    public static ArchRule domainMustNotDependOnApplication(String domainPackage,
                                                              String appPackage) {
        return noClasses()
                .that().resideInAPackage(domainPackage + "..")
                .should().dependOnClassesThat().resideInAPackage(appPackage + "..")
                .as("Domain must not depend on application layer");
    }

    public static ArchRule applicationMustNotDependOnAdapters(String appPackage,
                                                               String adapterPackage) {
        return noClasses()
                .that().resideInAPackage(appPackage + "..")
                .should().dependOnClassesThat().resideInAPackage(adapterPackage + "..")
                .as("Application layer must not depend on adapters");
    }

    public static ArchRule inboundAdaptersMustNotDependOnOutboundAdapters(String adapterPackage) {
        return noClasses()
                .that().resideInAPackage(adapterPackage + ".in..")
                .should().dependOnClassesThat().resideInAPackage(adapterPackage + ".out..")
                .as("Inbound adapters must not depend on outbound adapters");
    }

    public static ArchRule outboundAdaptersMustNotDependOnInboundAdapters(String adapterPackage) {
        return noClasses()
                .that().resideInAPackage(adapterPackage + ".out..")
                .should().dependOnClassesThat().resideInAPackage(adapterPackage + ".in..")
                .as("Outbound adapters must not depend on inbound adapters");
    }

    public static ArchRule outboundPortMustBeInterface() {
        return classes()
                .that().areAnnotatedWith(OutboundPort.class)
                .should().beInterfaces()
                .as("@OutboundPort must only be applied to interfaces");
    }

    public static ArchRule adapterAnnotationsMustNotBeInDomain(String domainPackage) {
        return noClasses()
                .that().resideInAPackage(domainPackage + "..")
                .should().beAnnotatedWith(InboundAdapter.class)
                .orShould().beAnnotatedWith(OutboundAdapter.class)
                .as("@InboundAdapter/@OutboundAdapter classes must not be in domain package");
    }
}
