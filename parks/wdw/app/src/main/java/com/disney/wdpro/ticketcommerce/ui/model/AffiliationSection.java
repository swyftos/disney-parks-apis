package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class AffiliationSection implements g {
    private com.disney.wdpro.support.section.e<ProductType> section;
    private String subtitleText;

    public static class AffiliationSectionBuilder {
        private com.disney.wdpro.support.section.e<ProductType> section;
        private String subtitleText;

        public AffiliationSection build() {
            return new AffiliationSection(this);
        }

        public AffiliationSectionBuilder section(com.disney.wdpro.support.section.e eVar) {
            this.section = eVar;
            return this;
        }

        public AffiliationSectionBuilder subtitleText(String str) {
            this.subtitleText = str;
            return this;
        }
    }

    public AffiliationSection(AffiliationSectionBuilder affiliationSectionBuilder) {
        this.subtitleText = affiliationSectionBuilder.subtitleText;
        this.section = affiliationSectionBuilder.section;
    }

    public com.disney.wdpro.support.section.e<ProductType> getSection() {
        return this.section;
    }

    public String getSubtitleText() {
        return this.subtitleText;
    }

    public int getViewType() {
        return this.section.getViewType();
    }
}
