package com.example.products;
import com.tngtech.archunit.junit.*;
import com.tngtech.archunit.lang.ArchRule;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
@AnalyzeClasses(packages="com.example.products") public class ArchitectureTest {
 @ArchTest static final ArchRule domain = noClasses().that().resideInAPackage("..domain..").should().dependOnClassesThat().resideInAnyPackage("org.springframework..","reactor..","..application..","..infrastructure..");
 @ArchTest static final ArchRule application = noClasses().that().resideInAPackage("..application..").should().dependOnClassesThat().resideInAnyPackage("..infrastructure..","org.springframework..");
}
