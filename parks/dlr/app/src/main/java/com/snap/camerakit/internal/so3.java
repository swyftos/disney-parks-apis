package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract /* synthetic */ class so3 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[LensesComponent.RemoteApiService.Response.Status.values().length];
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.REDIRECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.BAD_REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.ACCESS_DENIED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.NOT_FOUND.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.TIMEOUT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.REQUEST_TOO_LARGE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.INTERNAL_SERVICE_ERROR.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[LensesComponent.RemoteApiService.Response.Status.CANCELLED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        a = iArr;
    }
}
