package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum f23 {
    TEXTURE_2D("TEXTURE_2D", "TEXTURE_2D_VIDEO_TEXTURE"),
    EXTERNAL_OES("EXTERNAL_OES", "EXTERNAL_OES_VIDEO_TEXTURE");

    private final int bindValue;
    private final String fragmentShaderDefinition;

    f23(String str, String str2) {
        this.fragmentShaderDefinition = str2;
        this.bindValue = i;
    }

    public final int a() {
        return this.bindValue;
    }

    public final String b() {
        return this.fragmentShaderDefinition;
    }
}
