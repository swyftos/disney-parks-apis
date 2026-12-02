package com.disney.id.android;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.disney.id.android.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/v;", "", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(ZLcom/disney/id/android/OneIDError;)V", "Z", "getSuccess", "()Z", "Lcom/disney/id/android/OneIDError;", "getError", "()Lcom/disney/id/android/OneIDError;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public class C1141v {
    private final OneIDError error;
    private final boolean success;

    public C1141v(boolean z4, OneIDError oneIDError) {
        this.success = z4;
        this.error = oneIDError;
    }

    public OneIDError getError() {
        return this.error;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public /* synthetic */ C1141v(boolean z4, OneIDError oneIDError, int i5, kotlin.jvm.internal.k kVar) {
        this(z4, (i5 & 2) != 0 ? null : oneIDError);
    }
}
