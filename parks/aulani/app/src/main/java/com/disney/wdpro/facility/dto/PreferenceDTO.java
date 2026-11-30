package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PreferenceDTO {
    private String brandCodes;
    private String description;
    private String displayName;
    private String id;
    private boolean isDefaultOptionSelected;
    private boolean isOptionSearchEnabled;
    private boolean isPreferenceActive;
    private boolean isReadOnly;
    private boolean isRequired;
    private boolean isSampleDataPreference;
    private boolean isTestPreference;
    private String name;
    private List<String> preferenceOptionItemIds;
    private String preferenceOptionSortTypeId;
    private String preferenceOptionTypeId;
    private String preferenceSubTypeId;
    private String preferenceTypeId;
    private String sampleId;

    public String getId() {
        return this.id;
    }

    public String getBrandCodes() {
        return this.brandCodes;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getPreferenceTypeId() {
        return this.preferenceTypeId;
    }

    public String getPreferenceSubTypeId() {
        return this.preferenceSubTypeId;
    }

    public String getSampleId() {
        return this.sampleId;
    }

    public String getPreferenceOptionTypeId() {
        return this.preferenceOptionTypeId;
    }

    public String getPreferenceOptionSortTypeId() {
        return this.preferenceOptionSortTypeId;
    }

    public List<String> getPreferenceOptionItemIds() {
        return this.preferenceOptionItemIds;
    }

    public boolean isPreferenceActive() {
        return this.isPreferenceActive;
    }

    public boolean isTestPreference() {
        return this.isTestPreference;
    }

    public boolean isSampleDataPreference() {
        return this.isSampleDataPreference;
    }

    public boolean isReadOnly() {
        return this.isReadOnly;
    }

    public boolean isRequired() {
        return this.isRequired;
    }

    public boolean isOptionSearchEnabled() {
        return this.isOptionSearchEnabled;
    }

    public boolean isDefaultOptionSelected() {
        return this.isDefaultOptionSelected;
    }
}
