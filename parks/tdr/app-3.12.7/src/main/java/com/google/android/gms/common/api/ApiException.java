package com.google.android.gms.common.api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected final Status f26345a;

    public ApiException(Status status) {
        super(status.Y() + ": " + (status.Z() != null ? status.Z() : ""));
        this.f26345a = status;
    }

    public Status a() {
        return this.f26345a;
    }

    public int b() {
        return this.f26345a.Y();
    }
}
