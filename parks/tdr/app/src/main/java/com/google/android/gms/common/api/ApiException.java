package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class ApiException extends Exception {

    @Deprecated
    protected final Status a;

    public ApiException(Status status) {
        super(status.Y() + ": " + (status.Z() != null ? status.Z() : ""));
        this.a = status;
    }

    public Status a() {
        return this.a;
    }

    public int b() {
        return this.a.Y();
    }
}
