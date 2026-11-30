package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes31.dex */
public enum ai5 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(cy3.b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    ai5(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
