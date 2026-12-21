package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ExperienceInfo implements Serializable {
    private static final long serialVersionUID = -6323298805109640850L;
    private Config config;
    private Ctas ctas;

    public static class Ctas implements Serializable {
        private static final long serialVersionUID = 5291170032642619647L;
    }

    public Config getConfigSection() {
        return this.config;
    }

    public Ctas getCtasSection() {
        return this.ctas;
    }

    public static class Config implements Serializable {
        private static final long serialVersionUID = 5291170032642619640L;
        private CacheTTLSection cacheTtlInMinutes;
        private General general;
        private VideoPlayer videoPlayer;

        public General getGeneralSection() {
            return this.general;
        }

        public CacheTTLSection getCacheTtlInMinutes() {
            return this.cacheTtlInMinutes;
        }

        public VideoPlayer getVideoSection() {
            return this.videoPlayer;
        }
    }

    public static class General implements Serializable {
        private static final long serialVersionUID = -8387101918697958142L;
        private String minAppVersionEnableAdobeEdge;

        public String getMinAppVersionEnableAdobeEdge() {
            return this.minAppVersionEnableAdobeEdge;
        }
    }
}
