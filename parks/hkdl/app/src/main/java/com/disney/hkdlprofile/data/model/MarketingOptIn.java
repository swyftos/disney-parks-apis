package com.disney.hkdlprofile.data.model;

import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlprofile/data/model/MarketingOptIn;", "", UXProxyConstants.SemanticAction.STATUS_KEY, "", "progress", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getProgress", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MarketingOptIn {
    private final String progress;
    private final String status;

    public MarketingOptIn(String str, String str2) {
        this.status = str;
        this.progress = str2;
    }

    public static /* synthetic */ MarketingOptIn copy$default(MarketingOptIn marketingOptIn, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = marketingOptIn.status;
        }
        if ((i & 2) != 0) {
            str2 = marketingOptIn.progress;
        }
        return marketingOptIn.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgress() {
        return this.progress;
    }

    public final MarketingOptIn copy(String status, String progress) {
        return new MarketingOptIn(status, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketingOptIn)) {
            return false;
        }
        MarketingOptIn marketingOptIn = (MarketingOptIn) other;
        return Intrinsics.areEqual(this.status, marketingOptIn.status) && Intrinsics.areEqual(this.progress, marketingOptIn.progress);
    }

    public final String getProgress() {
        return this.progress;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.progress;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MarketingOptIn(status=" + this.status + ", progress=" + this.progress + ")";
    }
}
