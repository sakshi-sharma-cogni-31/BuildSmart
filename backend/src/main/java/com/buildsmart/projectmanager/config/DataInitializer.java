package com.buildsmart.projectmanager.config;

import com.buildsmart.projectmanager.entity.*;
import com.buildsmart.projectmanager.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProjectTemplateRepository templateRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        initializeUsers();
        initializeTemplates();
        log.info("✅ Sample data initialized successfully");
    }

    private void initializeUsers() {
        if (userRepository.count() > 0) return;

        userRepository.save(User.builder()
            .userId("PM001")
            .name("John Anderson")
            .email("j.anderson@buildsmart.com")
            .password(passwordEncoder.encode("password123"))
            .role(UserRole.PROJECT_MANAGER)
            .departmentCode(DepartmentCode.FIN)
            .isActive(true)
            .build());

        userRepository.save(User.builder()
            .userId("FIN001")
            .name("Sarah Mitchell")
            .email("s.mitchell@buildsmart.com")
            .password(passwordEncoder.encode("password123"))
            .role(UserRole.FINANCE_OFFICER)
            .departmentCode(DepartmentCode.FIN)
            .isActive(true)
            .build());

        userRepository.save(User.builder()
            .userId("VEN001")
            .name("Michael Chen")
            .email("m.chen@buildsmart.com")
            .password(passwordEncoder.encode("password123"))
            .role(UserRole.VENDOR)
            .departmentCode(DepartmentCode.VEN)
            .isActive(true)
            .build());

        userRepository.save(User.builder()
            .userId("SE001")
            .name("David Kumar")
            .email("d.kumar@buildsmart.com")
            .password(passwordEncoder.encode("password123"))
            .role(UserRole.SITE_ENGINEER)
            .departmentCode(DepartmentCode.SE)
            .isActive(true)
            .build());

        userRepository.save(User.builder()
            .userId("SO001")
            .name("Emily Roberts")
            .email("e.roberts@buildsmart.com")
            .password(passwordEncoder.encode("password123"))
            .role(UserRole.SAFETY_OFFICER)
            .departmentCode(DepartmentCode.SO)
            .isActive(true)
            .build());

        log.info("✅ Sample users created");
    }

    private void initializeTemplates() {
        if (templateRepository.count() > 0) return;

        createCommercialTemplate();
        
        createIndustrialTemplate();
        
        createResidentialTemplate();
        
        createRuralTemplate();

        log.info("✅ Project templates created");
    }

    private void createCommercialTemplate() {
        ProjectTemplate template = ProjectTemplate.builder()
            .templateId("TEMPBS01")
            .templateName("Commercial Project Template")
            .description("Standard template for commercial building projects including offices, retail spaces, and mixed-use developments.")
            .isActive(true)
            .build();

        template.addMilestone(createMilestone("MS01", "Project Initiation", "Project kickoff, stakeholder identification, and initial planning", 1, 14));
        template.addMilestone(createMilestone("MS02", "Design & Approvals", "Architectural design completion and regulatory approvals", 2, 45));
        template.addMilestone(createMilestone("MS03", "Procurement", "Vendor selection, material procurement, and contract finalization", 3, 30));
        template.addMilestone(createMilestone("MS04", "Foundation & Structure", "Foundation laying and structural framework completion", 4, 60));
        template.addMilestone(createMilestone("MS05", "MEP Installation", "Mechanical, Electrical, and Plumbing systems installation", 5, 45));
        template.addMilestone(createMilestone("MS06", "Interior & Finishing", "Interior works, finishing, and quality checks", 6, 40));
        template.addMilestone(createMilestone("MS07", "Testing & Commissioning", "System testing, safety inspections, and commissioning", 7, 21));
        template.addMilestone(createMilestone("MS08", "Handover", "Final inspection, documentation, and project handover", 8, 14));

        template.addTask(createTask("TT_FIN_01", "Budget Allocation", "Initial budget allocation and fund reservation", DepartmentCode.FIN, 7, "MS01", ""));
        template.addTask(createTask("TT_SO_01", "Safety Plan Development", "Develop comprehensive safety plan for construction", DepartmentCode.SO, 7, "MS01", ""));
        template.addTask(createTask("TT_SE_01", "Site Survey", "Conduct site survey and soil testing", DepartmentCode.SE, 10, "MS02", ""));
        template.addTask(createTask("TT_VEN_01", "Vendor Pre-qualification", "Identify and pre-qualify potential vendors", DepartmentCode.VEN, 14, "MS03", "TT_FIN_01"));
        template.addTask(createTask("TT_FIN_02", "Vendor Payment Processing", "Process vendor advance payments", DepartmentCode.FIN, 5, "MS03", "TT_VEN_01"));
        template.addTask(createTask("TT_SE_02", "Foundation Work", "Execute foundation laying activities", DepartmentCode.SE, 30, "MS04", "TT_SE_01"));
        template.addTask(createTask("TT_SO_02", "Safety Inspection - Foundation", "Conduct safety inspection for foundation work", DepartmentCode.SO, 2, "MS04", "TT_SE_02"));
        template.addTask(createTask("TT_VEN_02", "Material Delivery Coordination", "Coordinate material delivery with vendors", DepartmentCode.VEN, 21, "MS04", "TT_VEN_01"));

        templateRepository.save(template);
    }

    private void createIndustrialTemplate() {
        ProjectTemplate template = ProjectTemplate.builder()
            .templateId("TEMPBS02")
            .templateName("Industrial Project Template")
            .description("Template for industrial facilities including factories, warehouses, and manufacturing plants.")
            .isActive(true)
            .build();

        template.addMilestone(createMilestone("MS01", "Project Planning", "Industrial requirements analysis and project planning", 1, 21));
        template.addMilestone(createMilestone("MS02", "Environmental Clearance", "Environmental impact assessment and clearance", 2, 60));
        template.addMilestone(createMilestone("MS03", "Heavy Equipment Procurement", "Procurement of industrial machinery and equipment", 3, 45));
        template.addMilestone(createMilestone("MS04", "Civil Construction", "Foundation and civil structure construction", 4, 90));
        template.addMilestone(createMilestone("MS05", "Equipment Installation", "Industrial equipment installation and setup", 5, 45));
        template.addMilestone(createMilestone("MS06", "Safety Compliance", "Safety systems installation and compliance verification", 6, 30));
        template.addMilestone(createMilestone("MS07", "Trial Run", "Equipment trial run and process validation", 7, 21));

        template.addTask(createTask("TT_FIN_01", "Capital Budget Planning", "Capital expenditure planning and approval", DepartmentCode.FIN, 14, "MS01", ""));
        template.addTask(createTask("TT_SO_01", "Industrial Safety Plan", "Develop industrial-grade safety protocols", DepartmentCode.SO, 14, "MS01", ""));
        template.addTask(createTask("TT_VEN_01", "Equipment Vendor Selection", "Select vendors for industrial equipment", DepartmentCode.VEN, 21, "MS03", "TT_FIN_01"));
        template.addTask(createTask("TT_SE_01", "Site Preparation", "Industrial site preparation and grading", DepartmentCode.SE, 21, "MS04", ""));
        template.addTask(createTask("TT_SE_02", "Heavy Foundation Work", "Industrial foundation for heavy machinery", DepartmentCode.SE, 45, "MS04", "TT_SE_01"));
        template.addTask(createTask("TT_SO_02", "Fire Safety Installation", "Install industrial fire safety systems", DepartmentCode.SO, 14, "MS06", "TT_SE_02"));

        templateRepository.save(template);
    }

    private void createResidentialTemplate() {
        ProjectTemplate template = ProjectTemplate.builder()
            .templateId("TEMPBS03")
            .templateName("Residential Project Template")
            .description("Template for residential developments including apartments, villas, and housing complexes.")
            .isActive(true)
            .build();

        template.addMilestone(createMilestone("MS01", "Land Acquisition & Planning", "Land verification, acquisition, and project planning", 1, 30));
        template.addMilestone(createMilestone("MS02", "Regulatory Approvals", "Building permits and regulatory clearances", 2, 45));
        template.addMilestone(createMilestone("MS03", "Foundation Phase", "Foundation and basement construction", 3, 45));
        template.addMilestone(createMilestone("MS04", "Superstructure", "Multi-floor structure construction", 4, 120));
        template.addMilestone(createMilestone("MS05", "Finishing & Amenities", "Interior finishing and amenities development", 5, 60));
        template.addMilestone(createMilestone("MS06", "Occupancy Certificate", "Final inspections and occupancy certificate", 6, 30));

        template.addTask(createTask("TT_FIN_01", "Project Financing", "Arrange project financing and banking", DepartmentCode.FIN, 21, "MS01", ""));
        template.addTask(createTask("TT_VEN_01", "Construction Material Vendors", "Select vendors for construction materials", DepartmentCode.VEN, 14, "MS02", ""));
        template.addTask(createTask("TT_SE_01", "Foundation Engineering", "Foundation design and construction", DepartmentCode.SE, 30, "MS03", ""));
        template.addTask(createTask("TT_SO_01", "Residential Safety Standards", "Implement residential safety standards", DepartmentCode.SO, 10, "MS02", ""));
        template.addTask(createTask("TT_FIN_02", "Contractor Payments", "Process milestone-based contractor payments", DepartmentCode.FIN, 5, "MS03", "TT_SE_01"));

        templateRepository.save(template);
    }

    private void createRuralTemplate() {
        ProjectTemplate template = ProjectTemplate.builder()
            .templateId("TEMPBS04")
            .templateName("Rural Project Template")
            .description("Template for rural infrastructure including community centers, schools, and healthcare facilities.")
            .isActive(true)
            .build();

        template.addMilestone(createMilestone("MS01", "Community Assessment", "Assess community needs and project requirements", 1, 14));
        template.addMilestone(createMilestone("MS02", "Government Approvals", "Obtain necessary government approvals and permits", 2, 30));
        template.addMilestone(createMilestone("MS03", "Local Procurement", "Procure materials with focus on local sourcing", 3, 21));
        template.addMilestone(createMilestone("MS04", "Construction Phase", "Main construction activities", 4, 60));
        template.addMilestone(createMilestone("MS05", "Community Handover", "Project completion and community handover", 5, 14));

        template.addTask(createTask("TT_FIN_01", "Grant Management", "Manage government grants and funding", DepartmentCode.FIN, 14, "MS01", ""));
        template.addTask(createTask("TT_VEN_01", "Local Vendor Engagement", "Engage local vendors and suppliers", DepartmentCode.VEN, 10, "MS03", ""));
        template.addTask(createTask("TT_SE_01", "Rural Construction", "Execute construction suitable for rural terrain", DepartmentCode.SE, 45, "MS04", "TT_VEN_01"));
        template.addTask(createTask("TT_SO_01", "Community Safety Training", "Train community on safety protocols", DepartmentCode.SO, 7, "MS05", "TT_SE_01"));

        templateRepository.save(template);
    }

    private TemplateMilestone createMilestone(String id, String name, String description, int order, int days) {
        return TemplateMilestone.builder()
            .milestoneId(id)
            .name(name)
            .description(description)
            .orderNumber(order)
            .estimatedDurationDays(days)
            .build();
    }

    private TemplateTask createTask(String id, String name, String description, DepartmentCode dept, int days, String milestoneId, String dependencies) {
        return TemplateTask.builder()
            .taskTemplateId(id)
            .name(name)
            .description(description)
            .assignedDepartment(dept)
            .estimatedDurationDays(days)
            .milestoneId(milestoneId)
            .dependencies(dependencies)
            .build();
    }
}
