package com.disney.id.android;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetInlineNewslettersCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/id/android/GetInlineNewslettersCallbackData;", "Lcom/disney/id/android/v;", "Lcom/disney/id/android/NewsletterDetails;", "newsletterDetails", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "<init>", "(Lcom/disney/id/android/NewsletterDetails;ZLcom/disney/id/android/OneIDError;)V", "component1", "()Lcom/disney/id/android/NewsletterDetails;", "component2", "()Z", "component3", "()Lcom/disney/id/android/OneIDError;", "copy", "(Lcom/disney/id/android/NewsletterDetails;ZLcom/disney/id/android/OneIDError;)Lcom/disney/id/android/GetInlineNewslettersCallbackData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/id/android/NewsletterDetails;", "getNewsletterDetails", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class GetInlineNewslettersCallbackData extends C1141v {
    private final OneIDError error;
    private final NewsletterDetails newsletterDetails;
    private final boolean success;

    public /* synthetic */ GetInlineNewslettersCallbackData(NewsletterDetails newsletterDetails, boolean z4, OneIDError oneIDError, int i5, kotlin.jvm.internal.k kVar) {
        this(newsletterDetails, z4, (i5 & 4) != 0 ? null : oneIDError);
    }

    public static /* synthetic */ GetInlineNewslettersCallbackData copy$default(GetInlineNewslettersCallbackData getInlineNewslettersCallbackData, NewsletterDetails newsletterDetails, boolean z4, OneIDError oneIDError, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            newsletterDetails = getInlineNewslettersCallbackData.newsletterDetails;
        }
        if ((i5 & 2) != 0) {
            z4 = getInlineNewslettersCallbackData.getSuccess();
        }
        if ((i5 & 4) != 0) {
            oneIDError = getInlineNewslettersCallbackData.getError();
        }
        return getInlineNewslettersCallbackData.copy(newsletterDetails, z4, oneIDError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NewsletterDetails getNewsletterDetails() {
        return this.newsletterDetails;
    }

    public final boolean component2() {
        return getSuccess();
    }

    public final OneIDError component3() {
        return getError();
    }

    public final GetInlineNewslettersCallbackData copy(NewsletterDetails newsletterDetails, boolean success, OneIDError error) {
        return new GetInlineNewslettersCallbackData(newsletterDetails, success, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetInlineNewslettersCallbackData)) {
            return false;
        }
        GetInlineNewslettersCallbackData getInlineNewslettersCallbackData = (GetInlineNewslettersCallbackData) other;
        return kotlin.jvm.internal.t.a(this.newsletterDetails, getInlineNewslettersCallbackData.newsletterDetails) && getSuccess() == getInlineNewslettersCallbackData.getSuccess() && kotlin.jvm.internal.t.a(getError(), getInlineNewslettersCallbackData.getError());
    }

    @Override // com.disney.id.android.C1141v
    public OneIDError getError() {
        return this.error;
    }

    public final NewsletterDetails getNewsletterDetails() {
        return this.newsletterDetails;
    }

    @Override // com.disney.id.android.C1141v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        NewsletterDetails newsletterDetails = this.newsletterDetails;
        int iHashCode = (newsletterDetails == null ? 0 : newsletterDetails.hashCode()) * 31;
        boolean success = getSuccess();
        int i5 = success;
        if (success) {
            i5 = 1;
        }
        return ((iHashCode + i5) * 31) + (getError() != null ? getError().hashCode() : 0);
    }

    public String toString() {
        return "GetInlineNewslettersCallbackData(newsletterDetails=" + this.newsletterDetails + ", success=" + getSuccess() + ", error=" + getError() + ")";
    }

    public GetInlineNewslettersCallbackData(NewsletterDetails newsletterDetails, boolean z4, OneIDError oneIDError) {
        super(z4, oneIDError);
        this.newsletterDetails = newsletterDetails;
        this.success = z4;
        this.error = oneIDError;
    }
}
