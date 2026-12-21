package com.disney.id.android;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: renamed from: com.disney.id.android.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/v;", "", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(ZLcom/disney/id/android/OneIDError;)V", "Z", "getSuccess", "()Z", "Lcom/disney/id/android/OneIDError;", "getError", "()Lcom/disney/id/android/OneIDError;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class C2557v {
    private final OneIDError error;
    private final boolean success;

    public C2557v(boolean z10, OneIDError oneIDError) {
        this.success = z10;
        this.error = oneIDError;
    }

    public OneIDError getError() {
        return this.error;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public /* synthetic */ C2557v(boolean z10, OneIDError oneIDError, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError);
    }
}
