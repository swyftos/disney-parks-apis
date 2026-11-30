package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
public class HowDoesItWorkCtaSectionItem {
    private final String ctaText;
    private boolean shouldShowCta;
    private final boolean showDivider;

    public HowDoesItWorkCtaSectionItem(String str, boolean z, boolean z2) {
        this.ctaText = str;
        this.showDivider = z;
        this.shouldShowCta = z2;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public boolean shouldShowDivider() {
        return this.showDivider;
    }

    public boolean isShouldShowCta() {
        return this.shouldShowCta;
    }

    public void setShouldShowCta(boolean z) {
        this.shouldShowCta = z;
    }
}
