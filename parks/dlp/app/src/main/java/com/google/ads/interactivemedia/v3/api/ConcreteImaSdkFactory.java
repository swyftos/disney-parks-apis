package com.google.ads.interactivemedia.v3.api;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
class ConcreteImaSdkFactory extends ImaSdkFactory {
    ConcreteImaSdkFactory() {
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkFactory
    public ImaSdkSettings createImaSdkSettings() {
        return new ConcreteImaSdkSettings();
    }
}
