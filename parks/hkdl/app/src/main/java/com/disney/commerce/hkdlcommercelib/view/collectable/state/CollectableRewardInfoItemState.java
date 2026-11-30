package com.disney.commerce.hkdlcommercelib.view.collectable.state;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoItemState;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "desc", "iconDrawable", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/CharSequence;", "getDesc", "getIconDrawable", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/Integer;)Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardInfoItemState;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectableRewardInfoItemState {
    public static final int $stable = 8;
    private final CharSequence desc;
    private final Integer iconDrawable;
    private final CharSequence title;

    public CollectableRewardInfoItemState(CharSequence charSequence, CharSequence charSequence2, Integer num) {
        this.title = charSequence;
        this.desc = charSequence2;
        this.iconDrawable = num;
    }

    public static /* synthetic */ CollectableRewardInfoItemState copy$default(CollectableRewardInfoItemState collectableRewardInfoItemState, CharSequence charSequence, CharSequence charSequence2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = collectableRewardInfoItemState.title;
        }
        if ((i & 2) != 0) {
            charSequence2 = collectableRewardInfoItemState.desc;
        }
        if ((i & 4) != 0) {
            num = collectableRewardInfoItemState.iconDrawable;
        }
        return collectableRewardInfoItemState.copy(charSequence, charSequence2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getIconDrawable() {
        return this.iconDrawable;
    }

    public final CollectableRewardInfoItemState copy(CharSequence title, CharSequence desc, Integer iconDrawable) {
        return new CollectableRewardInfoItemState(title, desc, iconDrawable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectableRewardInfoItemState)) {
            return false;
        }
        CollectableRewardInfoItemState collectableRewardInfoItemState = (CollectableRewardInfoItemState) other;
        return Intrinsics.areEqual(this.title, collectableRewardInfoItemState.title) && Intrinsics.areEqual(this.desc, collectableRewardInfoItemState.desc) && Intrinsics.areEqual(this.iconDrawable, collectableRewardInfoItemState.iconDrawable);
    }

    public final CharSequence getDesc() {
        return this.desc;
    }

    public final Integer getIconDrawable() {
        return this.iconDrawable;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        CharSequence charSequence = this.title;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.desc;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        Integer num = this.iconDrawable;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.desc;
        return "CollectableRewardInfoItemState(title=" + ((Object) charSequence) + ", desc=" + ((Object) charSequence2) + ", iconDrawable=" + this.iconDrawable + ")";
    }
}
