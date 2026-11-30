package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.d1, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/d1;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "", "assetAccessibility", "Lwq/e;", "linkMore", "Lkotlin/Function0;", "", "linkMoreListener", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "emptyMessage", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lwq/e;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "a", "Lwq/e;", "getLinkMore", "()Lwq/e;", "Lkotlin/jvm/functions/Function0;", "getLinkMoreListener", "()Lkotlin/jvm/functions/Function0;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MBPlusEmptyStateModel {
    public static final int $stable = 8;

    @NotNull
    private final String assetAccessibility;

    @NotNull
    private final MAAssetType assetType;

    @NotNull
    private final TextWithAccessibility emptyMessage;

    @Nullable
    private final wq.e linkMore;

    @Nullable
    private final Function0<Unit> linkMoreListener;

    public MBPlusEmptyStateModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @Nullable wq.e eVar, @Nullable Function0<Unit> function0, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(str, "assetAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "emptyMessage");
        this.assetType = mAAssetType;
        this.assetAccessibility = str;
        this.linkMore = eVar;
        this.linkMoreListener = function0;
        this.emptyMessage = textWithAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetAccessibility() {
        return this.assetAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getEmptyMessage() {
        return this.emptyMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MBPlusEmptyStateModel)) {
            return false;
        }
        MBPlusEmptyStateModel mBPlusEmptyStateModel = (MBPlusEmptyStateModel) other;
        return Intrinsics.areEqual(this.assetType, mBPlusEmptyStateModel.assetType) && Intrinsics.areEqual(this.assetAccessibility, mBPlusEmptyStateModel.assetAccessibility) && Intrinsics.areEqual(this.linkMore, mBPlusEmptyStateModel.linkMore) && Intrinsics.areEqual(this.linkMoreListener, mBPlusEmptyStateModel.linkMoreListener) && Intrinsics.areEqual(this.emptyMessage, mBPlusEmptyStateModel.emptyMessage);
    }

    public int hashCode() {
        int iHashCode = ((this.assetType.hashCode() * 31) + this.assetAccessibility.hashCode()) * 31;
        wq.e eVar = this.linkMore;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Function0<Unit> function0 = this.linkMoreListener;
        return ((iHashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31) + this.emptyMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "MBPlusEmptyStateModel(assetType=" + this.assetType + ", assetAccessibility=" + this.assetAccessibility + ", linkMore=" + this.linkMore + ", linkMoreListener=" + this.linkMoreListener + ", emptyMessage=" + this.emptyMessage + ")";
    }

    public /* synthetic */ MBPlusEmptyStateModel(MAAssetType mAAssetType, String str, wq.e eVar, Function0 function0, TextWithAccessibility textWithAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, str, (i & 4) != 0 ? null : eVar, (i & 8) != 0 ? null : function0, textWithAccessibility);
    }
}
