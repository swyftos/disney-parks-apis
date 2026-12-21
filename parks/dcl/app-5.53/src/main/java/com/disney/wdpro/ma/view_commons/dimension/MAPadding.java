package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPadding.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "top", "bottom", "start", "end", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Landroid/view/View;", "view", "", "applyPadding", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Landroid/view/View;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getTop", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getBottom", "getStart", "getEnd", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAPadding {
    private final MADimensionSpec bottom;
    private final MADimensionSpec end;
    private final MADimensionSpec start;
    private final MADimensionSpec top;

    public MAPadding() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPadding)) {
            return false;
        }
        MAPadding mAPadding = (MAPadding) other;
        return Intrinsics.areEqual(this.top, mAPadding.top) && Intrinsics.areEqual(this.bottom, mAPadding.bottom) && Intrinsics.areEqual(this.start, mAPadding.start) && Intrinsics.areEqual(this.end, mAPadding.end);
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

    public String toString() {
        return "MAPadding(top=" + this.top + ", bottom=" + this.bottom + ", start=" + this.start + ", end=" + this.end + ")";
    }

    public MAPadding(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4) {
        this.top = mADimensionSpec;
        this.bottom = mADimensionSpec2;
        this.start = mADimensionSpec3;
        this.end = mADimensionSpec4;
    }

    public /* synthetic */ MAPadding(MADimensionSpec mADimensionSpec, MADimensionSpec mADimensionSpec2, MADimensionSpec mADimensionSpec3, MADimensionSpec mADimensionSpec4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mADimensionSpec, (i & 2) != 0 ? null : mADimensionSpec2, (i & 4) != 0 ? null : mADimensionSpec3, (i & 8) != 0 ? null : mADimensionSpec4);
    }

    public final MADimensionSpec getTop() {
        return this.top;
    }

    public final MADimensionSpec getBottom() {
        return this.bottom;
    }

    public final MADimensionSpec getStart() {
        return this.start;
    }

    public final MADimensionSpec getEnd() {
        return this.end;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final void applyPadding(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, View view) {
        int paddingTop;
        int paddingBottom;
        int paddingStart;
        int paddingEnd;
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(view, "view");
        MADimensionSpec mADimensionSpec = this.top;
        if (mADimensionSpec != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "view.context");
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
            Intrinsics.checkNotNullExpressionValue(context2, "view.context");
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
            Intrinsics.checkNotNullExpressionValue(context3, "view.context");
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
            Intrinsics.checkNotNullExpressionValue(context4, "view.context");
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
}
