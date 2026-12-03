package com.disney.id.android;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmailVerificationCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/EmailVerificationCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(ZLcom/disney/id/android/OneIDError;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "copy", "(ZLcom/disney/id/android/OneIDError;)Lcom/disney/id/android/EmailVerificationCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class EmailVerificationCallbackData extends C1141v {
    private final OneIDError error;
    private final boolean success;

    public /* synthetic */ EmailVerificationCallbackData(boolean z4, OneIDError oneIDError, int i5, kotlin.jvm.internal.k kVar) {
        this(z4, (i5 & 2) != 0 ? null : oneIDError);
    }

    public static /* synthetic */ EmailVerificationCallbackData copy$default(EmailVerificationCallbackData emailVerificationCallbackData, boolean z4, OneIDError oneIDError, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = emailVerificationCallbackData.getSuccess();
        }
        if ((i5 & 2) != 0) {
            oneIDError = emailVerificationCallbackData.getError();
        }
        return emailVerificationCallbackData.copy(z4, oneIDError);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    public final EmailVerificationCallbackData copy(boolean success, OneIDError error) {
        return new EmailVerificationCallbackData(success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailVerificationCallbackData)) {
            return false;
        }
        EmailVerificationCallbackData emailVerificationCallbackData = (EmailVerificationCallbackData) other;
        return getSuccess() == emailVerificationCallbackData.getSuccess() && kotlin.jvm.internal.t.a(getError(), emailVerificationCallbackData.getError());
    }

    @Override // com.disney.id.android.C1141v
    public OneIDError getError() {
        return this.error;
    }

    @Override // com.disney.id.android.C1141v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        boolean success = getSuccess();
        int i5 = success;
        if (success) {
            i5 = 1;
        }
        return (i5 * 31) + (getError() == null ? 0 : getError().hashCode());
    }

    public String toString() {
        return "EmailVerificationCallbackData(success=" + getSuccess() + ", error=" + getError() + ")";
    }

    public EmailVerificationCallbackData(boolean z4, OneIDError oneIDError) {
        super(z4, oneIDError);
        this.success = z4;
        this.error = oneIDError;
    }
}
