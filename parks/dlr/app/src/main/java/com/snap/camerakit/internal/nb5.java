package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class nb5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LensesComponent.HttpHandler.Request.Method.values().length];
        try {
            iArr[LensesComponent.HttpHandler.Request.Method.GET.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LensesComponent.HttpHandler.Request.Method.POST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LensesComponent.HttpHandler.Request.Method.PUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LensesComponent.HttpHandler.Request.Method.DELETE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[LensesComponent.HttpHandler.Request.Method.PATCH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
