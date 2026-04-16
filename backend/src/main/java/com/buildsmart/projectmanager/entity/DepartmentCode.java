package com.buildsmart.projectmanager.entity;

public enum DepartmentCode {
    FIN("Finance Officer"),
    VEN("Vendor"),
    SE("Site Engineer"),
    SO("Safety Officer");

    private final String displayName;

    DepartmentCode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
