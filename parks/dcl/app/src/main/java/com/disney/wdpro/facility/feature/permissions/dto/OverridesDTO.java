package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.permissions.model.IconTextModel;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class OverridesDTO {
    private DynamicAnalytics analytics;
    private IconTextModel description;
    private MediaDTO media;
    private DynamicAnalytics stateAnalytics;
    private TextModel title;

    public MediaDTO getMedia() {
        return this.media;
    }

    public TextModel getTitle() {
        return this.title;
    }

    public IconTextModel getDescription() {
        return this.description;
    }

    public DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    public DynamicAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }
}
