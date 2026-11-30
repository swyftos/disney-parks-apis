package com.microblink.blinkcard.entities.recognizers.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class BlinkCardAnonymizationSettings {
    private BlinkCardAnonymizationMode IlIllIlIIl;
    private BlinkCardAnonymizationMode IllIIIIllI;
    private BlinkCardAnonymizationMode IllIIIllII;
    private boolean lIlIIIIlIl;
    private BlinkCardAnonymizationMode llIIIlllll;
    private CardNumberAnonymizationSettings llIIlIlIIl = new CardNumberAnonymizationSettings();

    public BlinkCardAnonymizationSettings() {
        BlinkCardAnonymizationMode blinkCardAnonymizationMode = BlinkCardAnonymizationMode.None;
        this.IlIllIlIIl = blinkCardAnonymizationMode;
        this.IllIIIllII = blinkCardAnonymizationMode;
        this.llIIIlllll = blinkCardAnonymizationMode;
        this.IllIIIIllI = blinkCardAnonymizationMode;
        this.lIlIIIIlIl = false;
    }

    public CardNumberAnonymizationSettings getCardNumberAnonymizationSettings() {
        return this.llIIlIlIIl;
    }

    public BlinkCardAnonymizationMode getCardNumberPrefixAnonymizationMode() {
        return this.IlIllIlIIl;
    }

    public BlinkCardAnonymizationMode getCvvAnonymizationMode() {
        return this.IllIIIllII;
    }

    public boolean getFallbackAnonymization() {
        return this.lIlIIIIlIl;
    }

    public BlinkCardAnonymizationMode getIbanAnonymizationMode() {
        return this.llIIIlllll;
    }

    public BlinkCardAnonymizationMode getOwnerAnonymizationMode() {
        return this.IllIIIIllI;
    }

    public void setCardNumberAnonymizationSettings(CardNumberAnonymizationSettings cardNumberAnonymizationSettings) {
        this.llIIlIlIIl = cardNumberAnonymizationSettings;
    }

    public void setCardNumberPrefixAnonymizationMode(BlinkCardAnonymizationMode blinkCardAnonymizationMode) {
        this.IlIllIlIIl = blinkCardAnonymizationMode;
    }

    public void setCvvAnonymizationMode(BlinkCardAnonymizationMode blinkCardAnonymizationMode) {
        this.IllIIIllII = blinkCardAnonymizationMode;
    }

    public void setFallbackAnonymization(boolean z) {
        this.lIlIIIIlIl = z;
    }

    public void setIbanAnonymizationMode(BlinkCardAnonymizationMode blinkCardAnonymizationMode) {
        this.llIIIlllll = blinkCardAnonymizationMode;
    }

    public void setOwnerAnonymizationMode(BlinkCardAnonymizationMode blinkCardAnonymizationMode) {
        this.IllIIIIllI = blinkCardAnonymizationMode;
    }
}
