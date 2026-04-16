package com.buildsmart.projectmanager.entity;

public enum UserRole {
    PROJECT_MANAGER("Project Manager"),
    FINANCE_OFFICER("Finance Officer"),
    VENDOR("Vendor"),
    SITE_ENGINEER("Site Engineer"),
    SAFETY_OFFICER("Safety Officer");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public DepartmentCode getDepartmentCode() {
        return switch (this) {
            case FINANCE_OFFICER -> DepartmentCode.FIN;
            case VENDOR -> DepartmentCode.VEN;
            case SITE_ENGINEER -> DepartmentCode.SE;
            case SAFETY_OFFICER -> DepartmentCode.SO;
            case PROJECT_MANAGER -> null;
        };
    }
}
