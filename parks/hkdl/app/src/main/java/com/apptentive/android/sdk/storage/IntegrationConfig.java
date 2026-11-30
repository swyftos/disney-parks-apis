package com.apptentive.android.sdk.storage;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class IntegrationConfig implements Serializable {
    private static final long serialVersionUID = 1;
    private IntegrationConfigItem amazonAwsSns;

    /* JADX INFO: renamed from: apptentive, reason: collision with root package name */
    private IntegrationConfigItem f26apptentive;
    private IntegrationConfigItem parse;
    private IntegrationConfigItem urbanAirship;

    public IntegrationConfig() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IntegrationConfig integrationConfig = (IntegrationConfig) obj;
            IntegrationConfigItem integrationConfigItem = this.f26apptentive;
            if (integrationConfigItem == null ? integrationConfig.f26apptentive != null : !integrationConfigItem.equals(integrationConfig.f26apptentive)) {
                return false;
            }
            IntegrationConfigItem integrationConfigItem2 = this.amazonAwsSns;
            if (integrationConfigItem2 == null ? integrationConfig.amazonAwsSns != null : !integrationConfigItem2.equals(integrationConfig.amazonAwsSns)) {
                return false;
            }
            IntegrationConfigItem integrationConfigItem3 = this.urbanAirship;
            if (integrationConfigItem3 == null ? integrationConfig.urbanAirship != null : !integrationConfigItem3.equals(integrationConfig.urbanAirship)) {
                return false;
            }
            IntegrationConfigItem integrationConfigItem4 = this.parse;
            if (integrationConfigItem4 != null) {
                return integrationConfigItem4.equals(integrationConfig.parse);
            }
            if (integrationConfig.parse == null) {
                return true;
            }
        }
        return false;
    }

    public IntegrationConfigItem getAmazonAwsSns() {
        return this.amazonAwsSns;
    }

    public IntegrationConfigItem getApptentive() {
        return this.f26apptentive;
    }

    public IntegrationConfigItem getParse() {
        return this.parse;
    }

    public IntegrationConfigItem getUrbanAirship() {
        return this.urbanAirship;
    }

    public int hashCode() {
        IntegrationConfigItem integrationConfigItem = this.f26apptentive;
        int iHashCode = (integrationConfigItem != null ? integrationConfigItem.hashCode() : 0) * 31;
        IntegrationConfigItem integrationConfigItem2 = this.amazonAwsSns;
        int iHashCode2 = (iHashCode + (integrationConfigItem2 != null ? integrationConfigItem2.hashCode() : 0)) * 31;
        IntegrationConfigItem integrationConfigItem3 = this.urbanAirship;
        int iHashCode3 = (iHashCode2 + (integrationConfigItem3 != null ? integrationConfigItem3.hashCode() : 0)) * 31;
        IntegrationConfigItem integrationConfigItem4 = this.parse;
        return iHashCode3 + (integrationConfigItem4 != null ? integrationConfigItem4.hashCode() : 0);
    }

    public void setApptentive(IntegrationConfigItem integrationConfigItem) {
        this.f26apptentive = integrationConfigItem;
    }

    public void setParse(IntegrationConfigItem integrationConfigItem) {
        this.parse = integrationConfigItem;
    }

    public IntegrationConfig(IntegrationConfigItem integrationConfigItem, IntegrationConfigItem integrationConfigItem2, IntegrationConfigItem integrationConfigItem3, IntegrationConfigItem integrationConfigItem4) {
        this.f26apptentive = integrationConfigItem;
        this.amazonAwsSns = integrationConfigItem2;
        this.urbanAirship = integrationConfigItem3;
        this.parse = integrationConfigItem4;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IntegrationConfig m209clone() {
        IntegrationConfig integrationConfig = new IntegrationConfig();
        IntegrationConfigItem integrationConfigItem = this.f26apptentive;
        integrationConfig.f26apptentive = integrationConfigItem != null ? integrationConfigItem.m210clone() : null;
        IntegrationConfigItem integrationConfigItem2 = this.amazonAwsSns;
        integrationConfig.amazonAwsSns = integrationConfigItem2 != null ? integrationConfigItem2.m210clone() : null;
        IntegrationConfigItem integrationConfigItem3 = this.urbanAirship;
        integrationConfig.urbanAirship = integrationConfigItem3 != null ? integrationConfigItem3.m210clone() : null;
        IntegrationConfigItem integrationConfigItem4 = this.parse;
        integrationConfig.parse = integrationConfigItem4 != null ? integrationConfigItem4.m210clone() : null;
        return integrationConfig;
    }
}
