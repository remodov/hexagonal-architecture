package ru.vikulinva.hexagonal.test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class HexagonalArchitectureRulesTest {

    private static final String BASE = "ru.vikulinva.hexagonal.test.testfixtures";
    private static final String DOMAIN = BASE + ".domain";
    private static final String APP = BASE + ".app";
    private static final String ADAPTER = BASE + ".adapter";

    private static JavaClasses allClasses;
    private static JavaClasses validClasses;

    @BeforeAll
    static void importClasses() {
        allClasses = new ClassFileImporter().importPackages(BASE);
        validClasses = new ClassFileImporter().importPackages(DOMAIN, APP, ADAPTER);
    }

    @Test
    void correctStructurePassesAllRules() {
        for (ArchRule rule : HexagonalArchitectureRules.allRules(DOMAIN, APP, ADAPTER)) {
            assertThatCode(() -> rule.check(validClasses))
                    .doesNotThrowAnyException();
        }
    }

    @Test
    void domainMustNotDependOnFrameworks() {
        ArchRule rule = HexagonalArchitectureRules.domainMustNotDependOnFrameworks(DOMAIN);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void domainMustNotDependOnAdapters() {
        ArchRule rule = HexagonalArchitectureRules.domainMustNotDependOnAdapters(DOMAIN, ADAPTER);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void domainMustNotDependOnApplication() {
        ArchRule rule = HexagonalArchitectureRules.domainMustNotDependOnApplication(DOMAIN, APP);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void applicationMustNotDependOnAdapters() {
        ArchRule rule = HexagonalArchitectureRules.applicationMustNotDependOnAdapters(APP, ADAPTER);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void inboundAdaptersMustNotDependOnOutboundAdapters() {
        ArchRule rule = HexagonalArchitectureRules
                .inboundAdaptersMustNotDependOnOutboundAdapters(ADAPTER);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void outboundAdaptersMustNotDependOnInboundAdapters() {
        ArchRule rule = HexagonalArchitectureRules
                .outboundAdaptersMustNotDependOnInboundAdapters(ADAPTER);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void outboundPortOnInterfaceShouldPass() {
        ArchRule rule = HexagonalArchitectureRules.outboundPortMustBeInterface();
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }

    @Test
    void outboundPortOnClassShouldFail() {
        ArchRule rule = HexagonalArchitectureRules.outboundPortMustBeInterface();
        assertThatThrownBy(() -> rule.check(allClasses))
                .isInstanceOf(AssertionError.class);
    }

    @Test
    void adapterAnnotationsMustNotBeInDomain() {
        ArchRule rule = HexagonalArchitectureRules.adapterAnnotationsMustNotBeInDomain(DOMAIN);
        assertThatCode(() -> rule.check(validClasses))
                .doesNotThrowAnyException();
    }
}
