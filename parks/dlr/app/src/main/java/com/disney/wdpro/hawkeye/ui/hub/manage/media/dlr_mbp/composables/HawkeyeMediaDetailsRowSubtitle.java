package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.m0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/m0;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaDetailsRowSubtitle {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType assetType;

    @NotNull
    private final TextWithAccessibility text;

    public HawkeyeMediaDetailsRowSubtitle(@NotNull TextWithAccessibility textWithAccessibility, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
        this.text = textWithAccessibility;
        this.assetType = mAAssetType;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaDetailsRowSubtitle)) {
            return false;
        }
        HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle = (HawkeyeMediaDetailsRowSubtitle) other;
        return Intrinsics.areEqual(this.text, hawkeyeMediaDetailsRowSubtitle.text) && Intrinsics.areEqual(this.assetType, hawkeyeMediaDetailsRowSubtitle.assetType);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        MAAssetType mAAssetType = this.assetType;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaDetailsRowSubtitle(text=" + this.text + ", assetType=" + this.assetType + ")";
    }

    public /* synthetic */ HawkeyeMediaDetailsRowSubtitle(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? null : mAAssetType);
    }
}
