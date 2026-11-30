package com.disney.commerce.hkdlcommercelib.view.collectable.state;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardDetailState;", C4Constants.LogDomain.DEFAULT, "imageUrl", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "createdDatetime", "isAchieved", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "getImageUrl", "()Ljava/lang/String;", "getTitle", "()Ljava/lang/CharSequence;", "getCreatedDatetime", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectableRewardDetailState {
    public static final int $stable = 8;
    private final CharSequence createdDatetime;
    private final String imageUrl;
    private final boolean isAchieved;
    private final CharSequence title;

    public CollectableRewardDetailState(String str, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        this.imageUrl = str;
        this.title = charSequence;
        this.createdDatetime = charSequence2;
        this.isAchieved = z;
    }

    public static /* synthetic */ CollectableRewardDetailState copy$default(CollectableRewardDetailState collectableRewardDetailState, String str, CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = collectableRewardDetailState.imageUrl;
        }
        if ((i & 2) != 0) {
            charSequence = collectableRewardDetailState.title;
        }
        if ((i & 4) != 0) {
            charSequence2 = collectableRewardDetailState.createdDatetime;
        }
        if ((i & 8) != 0) {
            z = collectableRewardDetailState.isAchieved;
        }
        return collectableRewardDetailState.copy(str, charSequence, charSequence2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAchieved() {
        return this.isAchieved;
    }

    public final CollectableRewardDetailState copy(String imageUrl, CharSequence title, CharSequence createdDatetime, boolean isAchieved) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new CollectableRewardDetailState(imageUrl, title, createdDatetime, isAchieved);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectableRewardDetailState)) {
            return false;
        }
        CollectableRewardDetailState collectableRewardDetailState = (CollectableRewardDetailState) other;
        return Intrinsics.areEqual(this.imageUrl, collectableRewardDetailState.imageUrl) && Intrinsics.areEqual(this.title, collectableRewardDetailState.title) && Intrinsics.areEqual(this.createdDatetime, collectableRewardDetailState.createdDatetime) && this.isAchieved == collectableRewardDetailState.isAchieved;
    }

    public final CharSequence getCreatedDatetime() {
        return this.createdDatetime;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.imageUrl.hashCode() * 31;
        CharSequence charSequence = this.title;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.createdDatetime;
        return ((iHashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAchieved);
    }

    public final boolean isAchieved() {
        return this.isAchieved;
    }

    public String toString() {
        String str = this.imageUrl;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.createdDatetime;
        return "CollectableRewardDetailState(imageUrl=" + str + ", title=" + ((Object) charSequence) + ", createdDatetime=" + ((Object) charSequence2) + ", isAchieved=" + this.isAchieved + ")";
    }
}
