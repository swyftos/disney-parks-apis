package com.disney.wdpro.support.acp.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DashboardNotice implements Serializable {
    private String analyticsAction;
    private DeepLink deepLink;
    private String dismissCategory;
    private String icon;
    private String image;
    private int index;
    private String module;
    private String name;
    private boolean needInProperty;
    private boolean needLogin;
    private int position;
    private String targetURL;
    private String triggerBy;
    private String validEndDate;
    private String validStartDate;
    private boolean visible;

    public class DeepLink implements Serializable {
        private String Android;

        public DeepLink() {
        }

        public String getAndroid() {
            return this.Android;
        }
    }

    public String getAnalyticsAction() {
        return this.analyticsAction;
    }

    public DeepLink getDeepLink() {
        return this.deepLink;
    }

    public String getDismissCategory() {
        return this.dismissCategory;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImage() {
        return this.image;
    }

    public int getIndex() {
        return this.index;
    }

    public String getModule() {
        return this.module;
    }

    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }

    public String getTargetURL() {
        return this.targetURL;
    }

    public String getTriggerBy() {
        return this.triggerBy;
    }

    public String getValidEndDate() {
        return this.validEndDate;
    }

    public String getValidStartDate() {
        return this.validStartDate;
    }

    public boolean isNeedInProperty() {
        return this.needInProperty;
    }

    public boolean isNeedLogin() {
        return this.needLogin;
    }

    public boolean isVisible() {
        return this.visible;
    }
}
