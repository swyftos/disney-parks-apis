package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DoubleCardModule implements Serializable {
    public static final long serialVersionUID = 2178434243L;
    private Boolean _visibleToAll;
    private String analyticsListValue;
    private List<Card> cards;
    private String id;
    private String minAppVersion;
    private String moduleOrderingId;
    private String visibleToAll;

    public static class Card implements Serializable {
        public static final long serialVersionUID = 6345356546L;
        private String backgroundColor;
        private String image;
        private CTA moduleCta;
        private String textColor;
        private String title;

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public String getImage() {
            return this.image;
        }

        public CTA getModuleCta() {
            return this.moduleCta;
        }

        public String getTextColor() {
            return this.textColor;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public List<Card> getCards() {
        if (this.cards == null) {
            this.cards = Collections.EMPTY_LIST;
        }
        return this.cards;
    }

    public String getId() {
        return this.id;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public String getModuleOrderingId() {
        return this.moduleOrderingId;
    }

    public boolean isVisibleToAll() {
        if (this._visibleToAll == null) {
            this._visibleToAll = Boolean.valueOf(Boolean.parseBoolean(this.visibleToAll));
        }
        return this._visibleToAll.booleanValue();
    }
}
