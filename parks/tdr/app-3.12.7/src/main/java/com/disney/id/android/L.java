package com.disney.id.android;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: SCALPConfigHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/id/android/L;", "Lcom/disney/id/android/X;", "<init>", "()V", "", "a", "()Ljava/lang/String;", "country", "Lza/G;", "b", "(Ljava/lang/String;)V", "Ljava/lang/String;", "detectedCountry", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class L implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String detectedCountry;

    @Override // com.disney.id.android.X
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getDetectedCountry() {
        return this.detectedCountry;
    }

    @Override // com.disney.id.android.X
    public void b(String country) {
        this.detectedCountry = country;
    }
}
