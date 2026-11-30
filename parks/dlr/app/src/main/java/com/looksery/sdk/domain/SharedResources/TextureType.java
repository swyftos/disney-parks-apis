package com.looksery.sdk.domain.SharedResources;

import com.snap.camerakit.internal.ue5;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public enum TextureType {
    TEXTURE_2D(3553),
    TEXTURE_EXTERNAL_OES(36197);

    private final int mOpenGlValue;

    TextureType(int i) {
        this.mOpenGlValue = i;
    }

    public static TextureType fromOpenGLValue(int i) {
        for (TextureType textureType : values()) {
            if (textureType.getOpenGLValue() == i) {
                return textureType;
            }
        }
        throw new IllegalArgumentException(ue5.a(i, "Unsupported OpenGL value: "));
    }

    public int getOpenGLValue() {
        return this.mOpenGlValue;
    }
}
