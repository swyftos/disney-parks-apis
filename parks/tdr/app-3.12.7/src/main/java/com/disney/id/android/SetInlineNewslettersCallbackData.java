package com.disney.id.android;

import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: SetInlineNewslettersCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/SetInlineNewslettersCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(ZLcom/disney/id/android/OneIDError;)V", Guest.DATA, "(Lcom/disney/id/android/v;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "copy", "(ZLcom/disney/id/android/OneIDError;)Lcom/disney/id/android/SetInlineNewslettersCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class SetInlineNewslettersCallbackData extends C2557v {
    private final OneIDError error;
    private final boolean success;

    public /* synthetic */ SetInlineNewslettersCallbackData(boolean z10, OneIDError oneIDError, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError);
    }

    public static /* synthetic */ SetInlineNewslettersCallbackData copy$default(SetInlineNewslettersCallbackData setInlineNewslettersCallbackData, boolean z10, OneIDError oneIDError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = setInlineNewslettersCallbackData.getSuccess();
        }
        if ((i10 & 2) != 0) {
            oneIDError = setInlineNewslettersCallbackData.getError();
        }
        return setInlineNewslettersCallbackData.copy(z10, oneIDError);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    public final SetInlineNewslettersCallbackData copy(boolean success, OneIDError error) {
        return new SetInlineNewslettersCallbackData(success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetInlineNewslettersCallbackData)) {
            return false;
        }
        SetInlineNewslettersCallbackData setInlineNewslettersCallbackData = (SetInlineNewslettersCallbackData) other;
        return getSuccess() == setInlineNewslettersCallbackData.getSuccess() && C4448t.a(getError(), setInlineNewslettersCallbackData.getError());
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    @Override // com.disney.id.android.C2557v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        boolean success = getSuccess();
        int i10 = success;
        if (success) {
            i10 = 1;
        }
        return (i10 * 31) + (getError() == null ? 0 : getError().hashCode());
    }

    public String toString() {
        return "SetInlineNewslettersCallbackData(success=" + getSuccess() + ", error=" + getError() + ")";
    }

    public SetInlineNewslettersCallbackData(boolean z10, OneIDError oneIDError) {
        super(z10, oneIDError);
        this.success = z10;
        this.error = oneIDError;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SetInlineNewslettersCallbackData(C2557v data) {
        this(data.getSuccess(), data.getError());
        C4448t.f(data, "data");
    }
}
