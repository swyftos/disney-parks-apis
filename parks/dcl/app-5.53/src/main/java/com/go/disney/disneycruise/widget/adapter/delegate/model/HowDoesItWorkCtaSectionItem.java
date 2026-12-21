package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
