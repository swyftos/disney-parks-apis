package com.disney.wdpro.glimmer.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerUtils {
    public static final GlimmerUtils INSTANCE = new GlimmerUtils();

    private GlimmerUtils() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[RETURN] */
    public final String getBaseEnvName(String currentEnvironment) {
        Intrinsics.checkNotNullParameter(currentEnvironment, "currentEnvironment");
        switch (currentEnvironment) {
            case "ali-sl":
                return "sl";
            case "alistage":
                return "stage";
            case "production":
                return "prod";
            case "alilatest":
                return "latest";
            default:
                return currentEnvironment;
        }
    }
}
