package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/network/NetworkError;", "", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "", "<init>", "(Ljava/lang/String;)V", "getErrorCategory", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class NetworkError {
    public static final int $stable = 0;
    private final String errorCategory;

    public static /* synthetic */ NetworkError copy$default(NetworkError networkError, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = networkError.errorCategory;
        }
        return networkError.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    public final NetworkError copy(String errorCategory) {
        return new NetworkError(errorCategory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NetworkError) && Intrinsics.areEqual(this.errorCategory, ((NetworkError) other).errorCategory);
    }

    public int hashCode() {
        String str = this.errorCategory;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "NetworkError(errorCategory=" + this.errorCategory + ")";
    }

    public NetworkError(String str) {
        this.errorCategory = str;
    }

    public final String getErrorCategory() {
        return this.errorCategory;
    }
}
