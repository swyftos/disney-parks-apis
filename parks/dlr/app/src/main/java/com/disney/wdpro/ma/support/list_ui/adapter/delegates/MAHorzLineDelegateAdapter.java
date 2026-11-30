package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0010\u0011\u0012\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;)V", "Companion", "DividerType", "MAHorzLineViewHolder", "MAHorzLineViewType", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAHorzLineDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MAHorzLineViewHolder, MAHorzLineViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_horz_line_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAHorzLineDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "", "lineThicknessInDP", "", "<init>", "(Ljava/lang/String;II)V", "getLineThicknessInDP", "()I", "THICK_DIVIDER", "THIN_DIVIDER", "NO_DIVIDER", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DividerType {
        THICK_DIVIDER(4),
        THIN_DIVIDER(1),
        NO_DIVIDER(0);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int lineThicknessInDP;

        DividerType(int i) {
            this.lineThicknessInDP = i;
        }

        @NotNull
        public static EnumEntries<DividerType> getEntries() {
            return $ENTRIES;
        }

        public final int getLineThicknessInDP() {
            return this.lineThicknessInDP;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "horzLineView", "Landroid/view/View;", "getHorzLineView", "()Landroid/view/View;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MAHorzLineViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View horzLineView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAHorzLineViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.vw_horz_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.horzLineView = viewFindViewById;
        }

        @NotNull
        public final View getHorzLineView() {
            return this.horzLineView;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J<\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "dividerType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "color", "", "customDividerDimensionSpec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getDividerType", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCustomDividerDimensionSpec", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$DividerType;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAHorzLineViewType implements MADiffUtilAdapterItem {

        @Nullable
        private final Integer color;

        @Nullable
        private final MADimensionSpec customDividerDimensionSpec;

        @NotNull
        private final DividerType dividerType;

        @Nullable
        private final ViewMargins viewMargins;

        public MAHorzLineViewType() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ MAHorzLineViewType copy$default(MAHorzLineViewType mAHorzLineViewType, DividerType dividerType, ViewMargins viewMargins, Integer num, MADimensionSpec mADimensionSpec, int i, Object obj) {
            if ((i & 1) != 0) {
                dividerType = mAHorzLineViewType.dividerType;
            }
            if ((i & 2) != 0) {
                viewMargins = mAHorzLineViewType.viewMargins;
            }
            if ((i & 4) != 0) {
                num = mAHorzLineViewType.color;
            }
            if ((i & 8) != 0) {
                mADimensionSpec = mAHorzLineViewType.customDividerDimensionSpec;
            }
            return mAHorzLineViewType.copy(dividerType, viewMargins, num, mADimensionSpec);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof MAHorzLineViewType)) {
                return false;
            }
            MAHorzLineViewType mAHorzLineViewType = (MAHorzLineViewType) other;
            return Intrinsics.areEqual(mAHorzLineViewType.color, this.color) && Intrinsics.areEqual(mAHorzLineViewType.viewMargins, this.viewMargins) && mAHorzLineViewType.dividerType == this.dividerType;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DividerType getDividerType() {
            return this.dividerType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MADimensionSpec getCustomDividerDimensionSpec() {
            return this.customDividerDimensionSpec;
        }

        @NotNull
        public final MAHorzLineViewType copy(@NotNull DividerType dividerType, @Nullable ViewMargins viewMargins, @Nullable Integer color, @Nullable MADimensionSpec customDividerDimensionSpec) {
            Intrinsics.checkNotNullParameter(dividerType, "dividerType");
            return new MAHorzLineViewType(dividerType, viewMargins, color, customDividerDimensionSpec);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAHorzLineViewType)) {
                return false;
            }
            MAHorzLineViewType mAHorzLineViewType = (MAHorzLineViewType) other;
            return this.dividerType == mAHorzLineViewType.dividerType && Intrinsics.areEqual(this.viewMargins, mAHorzLineViewType.viewMargins) && Intrinsics.areEqual(this.color, mAHorzLineViewType.color) && Intrinsics.areEqual(this.customDividerDimensionSpec, mAHorzLineViewType.customDividerDimensionSpec);
        }

        @Nullable
        public final Integer getColor() {
            return this.color;
        }

        @Nullable
        public final MADimensionSpec getCustomDividerDimensionSpec() {
            return this.customDividerDimensionSpec;
        }

        @NotNull
        public final DividerType getDividerType() {
            return this.dividerType;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAHorzLineDelegateAdapter.INSTANCE.getVIEW_TYPE();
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

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof MAHorzLineViewType;
        }

        @NotNull
        public String toString() {
            return "MAHorzLineViewType(dividerType=" + this.dividerType + ", viewMargins=" + this.viewMargins + ", color=" + this.color + ", customDividerDimensionSpec=" + this.customDividerDimensionSpec + ")";
        }

        public MAHorzLineViewType(@NotNull DividerType dividerType, @Nullable ViewMargins viewMargins, @Nullable Integer num, @Nullable MADimensionSpec mADimensionSpec) {
            Intrinsics.checkNotNullParameter(dividerType, "dividerType");
            this.dividerType = dividerType;
            this.viewMargins = viewMargins;
            this.color = num;
            this.customDividerDimensionSpec = mADimensionSpec;
        }

        public /* synthetic */ MAHorzLineViewType(DividerType dividerType, ViewMargins viewMargins, Integer num, MADimensionSpec mADimensionSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? DividerType.THIN_DIVIDER : dividerType, (i & 2) != 0 ? null : viewMargins, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : mADimensionSpec);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MAHorzLineViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAHorzLineViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_item_horz_line, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MAHorzLineViewHolder holder, @NotNull MAHorzLineViewType item) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        Resources resources = holder.getHorzLineView().getResources();
        if (item.getCustomDividerDimensionSpec() != null) {
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = holder.getHorzLineView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iRoundToInt = mADimensionToPixelTransformer.transform(context, item.getCustomDividerDimensionSpec()).getPx();
        } else {
            iRoundToInt = MathKt.roundToInt(item.getDividerType().getLineThicknessInDP() * resources.getDisplayMetrics().density);
        }
        marginLayoutParams.height = iRoundToInt;
        ViewMargins viewMargins = item.getViewMargins();
        if (viewMargins != null) {
            Intrinsics.checkNotNull(resources);
            marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
        }
        holder.getHorzLineView().setLayoutParams(marginLayoutParams);
        Integer color = item.getColor();
        if (color != null) {
            holder.getHorzLineView().setBackground(new ColorDrawable(androidx.core.content.a.getColor(((RecyclerView.g0) holder).itemView.getContext(), color.intValue())));
        }
    }
}
