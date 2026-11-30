package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R$id;
import com.disney.wdpro.ma.support.list_ui.R$layout;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: MAHorzLineDelegateAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\f\r\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "Companion", "DividerType", "MAHorzLineViewHolder", "MAHorzLineViewType", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAHorzLineDelegateAdapter implements DelegateAdapter<MAHorzLineViewHolder, MAHorzLineViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R$id.ma_horz_line_view_type;

    /* JADX INFO: compiled from: MAHorzLineDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "", "lineThicknessInDP", "", "(Ljava/lang/String;II)V", "getLineThicknessInDP", "()I", "THICK_DIVIDER", "THIN_DIVIDER", "NO_DIVIDER", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum DividerType {
        THICK_DIVIDER(4),
        THIN_DIVIDER(1),
        NO_DIVIDER(0);

        private final int lineThicknessInDP;

        DividerType(int i) {
            this.lineThicknessInDP = i;
        }

        public final int getLineThicknessInDP() {
            return this.lineThicknessInDP;
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public MAHorzLineViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAHorzLineViewHolder(ViewExtensionsKt.inflate$default(parent, R$layout.ma_item_horz_line, false, 2, null));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(MAHorzLineViewHolder holder, MAHorzLineViewType item) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        Resources resources = holder.getHorzLineView().getResources();
        if (item.getCustomDividerDimensionSpec() != null) {
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = holder.getHorzLineView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "holder.horzLineView.context");
            iRoundToInt = mADimensionToPixelTransformer.transform(context, item.getCustomDividerDimensionSpec()).getPx();
        } else {
            iRoundToInt = MathKt.roundToInt(item.getDividerType().getLineThicknessInDP() * resources.getDisplayMetrics().density);
        }
        marginLayoutParams.height = iRoundToInt;
        ViewMargins viewMargins = item.getViewMargins();
        if (viewMargins != null) {
            Intrinsics.checkNotNullExpressionValue(resources, "resources");
            marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
        }
        holder.getHorzLineView().setLayoutParams(marginLayoutParams);
        Integer color = item.getColor();
        if (color != null) {
            holder.getHorzLineView().setBackground(new ColorDrawable(ContextCompat.getColor(holder.itemView.getContext(), color.intValue())));
        }
    }

    /* JADX INFO: compiled from: MAHorzLineDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "horzLineView", "getHorzLineView", "()Landroid/view/View;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MAHorzLineViewHolder extends RecyclerView.ViewHolder {
        private final View horzLineView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAHorzLineViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.vw_horz_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.vw_horz_line)");
            this.horzLineView = viewFindViewById;
        }

        public final View getHorzLineView() {
            return this.horzLineView;
        }
    }

    /* JADX INFO: compiled from: MAHorzLineDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "dividerType", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewMargins", "", "color", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "customDividerDimensionSpec", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getViewType", "()I", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "getDividerType", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getCustomDividerDimensionSpec", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAHorzLineViewType implements MADiffUtilAdapterItem {
        private final Integer color;
        private final MADimensionSpec customDividerDimensionSpec;
        private final DividerType dividerType;
        private final ViewMargins viewMargins;

        public MAHorzLineViewType() {
            this(null, null, null, null, 15, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAHorzLineViewType)) {
                return false;
            }
            MAHorzLineViewType mAHorzLineViewType = (MAHorzLineViewType) other;
            return this.dividerType == mAHorzLineViewType.dividerType && Intrinsics.areEqual(this.viewMargins, mAHorzLineViewType.viewMargins) && Intrinsics.areEqual(this.color, mAHorzLineViewType.color) && Intrinsics.areEqual(this.customDividerDimensionSpec, mAHorzLineViewType.customDividerDimensionSpec);
        }

        public int hashCode() {
            int iHashCode = this.dividerType.hashCode() * 31;
            ViewMargins viewMargins = this.viewMargins;
            int iHashCode2 = (iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode())) * 31;
            Integer num = this.color;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            MADimensionSpec mADimensionSpec = this.customDividerDimensionSpec;
            return iHashCode3 + (mADimensionSpec != null ? mADimensionSpec.hashCode() : 0);
        }

        public String toString() {
            return "MAHorzLineViewType(dividerType=" + this.dividerType + ", viewMargins=" + this.viewMargins + ", color=" + this.color + ", customDividerDimensionSpec=" + this.customDividerDimensionSpec + ")";
        }

        public MAHorzLineViewType(DividerType dividerType, ViewMargins viewMargins, Integer num, MADimensionSpec mADimensionSpec) {
            Intrinsics.checkNotNullParameter(dividerType, "dividerType");
            this.dividerType = dividerType;
            this.viewMargins = viewMargins;
            this.color = num;
            this.customDividerDimensionSpec = mADimensionSpec;
        }

        public /* synthetic */ MAHorzLineViewType(DividerType dividerType, ViewMargins viewMargins, Integer num, MADimensionSpec mADimensionSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? DividerType.THIN_DIVIDER : dividerType, (i & 2) != 0 ? null : viewMargins, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : mADimensionSpec);
        }

        public final DividerType getDividerType() {
            return this.dividerType;
        }

        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public final Integer getColor() {
            return this.color;
        }

        public final MADimensionSpec getCustomDividerDimensionSpec() {
            return this.customDividerDimensionSpec;
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return MAHorzLineDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof MAHorzLineViewType)) {
                return false;
            }
            MAHorzLineViewType mAHorzLineViewType = (MAHorzLineViewType) other;
            return Intrinsics.areEqual(mAHorzLineViewType.color, this.color) && Intrinsics.areEqual(mAHorzLineViewType.viewMargins, this.viewMargins) && mAHorzLineViewType.dividerType == this.dividerType;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAHorzLineViewType;
        }
    }

    /* JADX INFO: compiled from: MAHorzLineDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$Companion;", "", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getVIEW_TYPE() {
            return MAHorzLineDelegateAdapter.VIEW_TYPE;
        }
    }
}
