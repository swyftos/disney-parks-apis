package com.google.ads.interactivemedia.v3.api;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public abstract class ImaSdkFactory {
    private static ImaSdkFactory instance;

    public abstract ImaSdkSettings createImaSdkSettings();

    public static ImaSdkFactory getInstance() {
        if (instance == null) {
            instance = new ConcreteImaSdkFactory();
        }
        return instance;
    }
}
