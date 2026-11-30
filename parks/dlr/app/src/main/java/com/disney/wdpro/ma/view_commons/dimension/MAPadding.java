package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "", "top", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "bottom", "start", "end", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getTop", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getBottom", "getStart", "getEnd", "applyPadding", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "view", "Landroid/view/View;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPadding {

    @Nullable
    private final MADimensionSpec bottom;

    @Nullable
    private final MADimensionSpec end;

    @Nullable
    private final MADimensionSpec start;

    @Nullable
    private final MADimensionSpec top;

    public MAPadding() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MAPadding copy$default(MAPadding mAPadding, MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, Object obj) {
        if ((i & 1) != 0) {
            mADimensionSpec = mAPadding.top;
        }
        if ((i & 2) != 0) {
            mADimensionSpec2 = mAPadding.bottom;
        }
        if ((i & 4) != 0) {
            mADimensionSpec3 = mAPadding.start;
        }
        if ((i & 8) != 0) {
            mADimensionSpec4 = mAPadding.end;
        }
        return mAPadding.copy(mADimensionSpec, mADimensionSpec2, mADimensionSpec3, mADimensionSpec4);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final void applyPadding(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, @NotNull View view) {
        int paddingTop;
        int paddingBottom;
        int paddingStart;
        int paddingEnd;
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(view, "view");
        MADimensionSpec mADimensionSpec = this.top;
        if (mADimensionSpec != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionTransformer.transform(context, mADimensionSpec);
            if (mADimensionInPxTransform != null) {
                paddingTop = mADimensionInPxTransform.getPx();
            } else {
                paddingTop = view.getPaddingTop();
            }
        } else {
            paddingTop = view.getPaddingTop();
        }
        MADimensionSpec mADimensionSpec2 = this.bottom;
        if (mADimensionSpec2 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform2 = dimensionTransformer.transform(context2, mADimensionSpec2);
            if (mADimensionInPxTransform2 != null) {
                paddingBottom = mADimensionInPxTransform2.getPx();
            } else {
                paddingBottom = view.getPaddingBottom();
            }
        } else {
            paddingBottom = view.getPaddingBottom();
        }
        MADimensionSpec mADimensionSpec3 = this.start;
        if (mADimensionSpec3 != null) {
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform3 = dimensionTransformer.transform(context3, mADimensionSpec3);
            if (mADimensionInPxTransform3 != null) {
                paddingStart = mADimensionInPxTransform3.getPx();
            } else {
                paddingStart = view.getPaddingStart();
            }
        } else {
            paddingStart = view.getPaddingStart();
        }
        MADimensionSpec mADimensionSpec4 = this.end;
        if (mADimensionSpec4 != null) {
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            MADimensionSpec.MADimensionInPx mADimensionInPxTransform4 = dimensionTransformer.transform(context4, mADimensionSpec4);
            if (mADimensionInPxTransform4 != null) {
                paddingEnd = mADimensionInPxTransform4.getPx();
            } else {
                paddingEnd = view.getPaddingEnd();
            }
        } else {
            paddingEnd = view.getPaddingEnd();
        }
        view.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MADimensionSpec getTop() {
        return this.top;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MADimensionSpec getBottom() {
        return this.bottom;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MADimensionSpec getStart() {
        return this.start;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MADimensionSpec getEnd() {
        return this.end;
    }

    @NotNull
    public final MAPadding copy(@Nullable MADimensionSpec top, @Nullable MADimensionSpec bottom, @Nullable MADimensionSpec start, @Nullable MADimensionSpec end) {
        return new MAPadding(top, bottom, start, end);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPadding)) {
            return false;
        }
        MAPadding mAPadding = (MAPadding) other;
        return Intrinsics.areEqual(this.top, mAPadding.top) && Intrinsics.areEqual(this.bottom, mAPadding.bottom) && Intrinsics.areEqual(this.start, mAPadding.start) && Intrinsics.areEqual(this.end, mAPadding.end);
    }

    @Nullable
    public final MADimensionSpec getBottom() {
        return this.bottom;
    }

    @Nullable
    public final MADimensionSpec getEnd() {
        return this.end;
    }

    @Nullable
    public final MADimensionSpec getStart() {
        return this.start;
    }

    @Nullable
    public final MADimensionSpec getTop() {
        return this.top;
    }

    public int hashCode() {
        MADimensionSpec mADimensionSpec = this.top;
        int iHashCode = (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode()) * 31;
        MADimensionSpec mADimensionSpec2 = this.bottom;
        int iHashCode2 = (iHashCode + (mADimensionSpec2 == null ? 0 : mADimensionSpec2.hashCode())) * 31;
        MADimensionSpec mADimensionSpec3 = this.start;
        int iHashCode3 = (iHashCode2 + (mADimensionSpec3 == null ? 0 : mADimensionSpec3.hashCode())) * 31;
        MADimensionSpec mADimensionSpec4 = this.end;
        return iHashCode3 + (mADimensionSpec4 != null ? mADimensionSpec4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MAPadding(top=" + this.top + ", bottom=" + this.bottom + ", start=" + this.start + ", end=" + this.end + ")";
    }

    public MAPadding(@Nullable MADimensionSpec mADimensionSpec, @Nullable MADimensionSpec mADimensionSpec2, @Nullable MADimensionSpec mADimensionSpec3, @Nullable MADimensionSpec mADimensionSpec4) {
        this.top = mADimensionSpec;
        this.bottom = mADimensionSpec2;
        this.start = mADimensionSpec3;
        this.end = mADimensionSpec4;
    }

    public /* synthetic */ MAPadding(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mADimensionSpec, (i & 2) != 0 ? null : mADimensionSpec2, (i & 4) != 0 ? null : mADimensionSpec3, (i & 8) != 0 ? null : mADimensionSpec4);
    }
}
