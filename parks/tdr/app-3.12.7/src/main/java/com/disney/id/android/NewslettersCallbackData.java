package com.disney.id.android;

import androidx.annotation.Keep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: NewslettersCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/id/android/NewslettersCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "Lcom/disney/id/android/NewslettersResult;", "result", "<init>", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/NewslettersResult;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Lcom/disney/id/android/NewslettersResult;", "copy", "(ZLcom/disney/id/android/OneIDError;Lcom/disney/id/android/NewslettersResult;)Lcom/disney/id/android/NewslettersCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Lcom/disney/id/android/NewslettersResult;", "getResult", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class NewslettersCallbackData extends C2557v {
    private final OneIDError error;
    private final NewslettersResult result;
    private final boolean success;

    public /* synthetic */ NewslettersCallbackData(boolean z10, OneIDError oneIDError, NewslettersResult newslettersResult, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? null : oneIDError, (i10 & 4) != 0 ? null : newslettersResult);
    }

    public static /* synthetic */ NewslettersCallbackData copy$default(NewslettersCallbackData newslettersCallbackData, boolean z10, OneIDError oneIDError, NewslettersResult newslettersResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = newslettersCallbackData.getSuccess();
        }
        if ((i10 & 2) != 0) {
            oneIDError = newslettersCallbackData.getError();
        }
        if ((i10 & 4) != 0) {
            newslettersResult = newslettersCallbackData.result;
        }
        return newslettersCallbackData.copy(z10, oneIDError, newslettersResult);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NewslettersResult getResult() {
        return this.result;
    }

    public final NewslettersCallbackData copy(boolean success, OneIDError error, NewslettersResult result) {
        return new NewslettersCallbackData(success, error, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewslettersCallbackData)) {
            return false;
        }
        NewslettersCallbackData newslettersCallbackData = (NewslettersCallbackData) other;
        return getSuccess() == newslettersCallbackData.getSuccess() && C4448t.a(getError(), newslettersCallbackData.getError()) && C4448t.a(this.result, newslettersCallbackData.result);
    }

    @Override // com.disney.id.android.C2557v
    public OneIDError getError() {
        return this.error;
    }

    public final NewslettersResult getResult() {
        return this.result;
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
        int iHashCode = ((i10 * 31) + (getError() == null ? 0 : getError().hashCode())) * 31;
        NewslettersResult newslettersResult = this.result;
        return iHashCode + (newslettersResult != null ? newslettersResult.hashCode() : 0);
    }

    public String toString() {
        return "NewslettersCallbackData(success=" + getSuccess() + ", error=" + getError() + ", result=" + this.result + ")";
    }

    public NewslettersCallbackData(boolean z10, OneIDError oneIDError, NewslettersResult newslettersResult) {
        super(z10, oneIDError);
        this.success = z10;
        this.error = oneIDError;
        this.result = newslettersResult;
    }
}
