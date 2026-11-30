package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public enum vu1 {
    NONE("none"),
    CPU("cpu"),
    GPU("gpu"),
    CPU_GPU("cpu_gpu"),
    DEVELOPMENT("development");

    public static final bl1 Companion = new Object() { // from class: com.snap.camerakit.internal.bl1
    };
    private final String mode;

    vu1(String str) {
        this.mode = str;
    }
}
