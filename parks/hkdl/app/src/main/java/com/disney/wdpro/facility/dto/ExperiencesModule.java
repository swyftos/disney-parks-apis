package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ExperiencesModule {
    private String analyticsListValue;
    private List<DscribeDeeplinkDTOV2> ctas;
    private ExperienceMedia media;
    private String title;

    public static class ExperienceMedia {
        private DscribeMediaDTO background;
        private DscribeMediaDTO icon;

        public DscribeMediaDTO getBackground() {
            return this.background;
        }

        public DscribeMediaDTO getIcon() {
            return this.icon;
        }
    }

    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public List<DscribeDeeplinkDTOV2> getCtas() {
        return this.ctas;
    }

    public ExperienceMedia getMedia() {
        return this.media;
    }

    public String getTitle() {
        return this.title;
    }
}
