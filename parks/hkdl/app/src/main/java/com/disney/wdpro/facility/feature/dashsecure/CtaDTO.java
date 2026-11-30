package com.disney.wdpro.facility.feature.dashsecure;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class CtaDTO implements Serializable {
    private String accessibility;
    private DynamicAnalytics analytics;
    private String deepLink;
    private ColorsDTO defaultColors;
    private ColorsDTO disabledColors;
    private ColorsDTO filledColors;
    private String title;

    public String getAccessibility() {
        return this.accessibility;
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public String getDeepLink() {
        return this.deepLink;
    }

    public ColorsDTO getDefaultColors() {
        return this.defaultColors;
    }

    public ColorsDTO getDisabledColors() {
        return this.disabledColors;
    }

    public ColorsDTO getFilledColors() {
        return this.filledColors;
    }

    public String getTitle() {
        return this.title;
    }
}
