package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerModel;
import com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$OrionTipBoardParkPickerComposeDelegateAdapterModel;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "OrionTipBoardParkPickerComposeDelegateAdapterModel", "ViewHolder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardParkPickerComposeDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, OrionTipBoardParkPickerComposeDelegateAdapterModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 818;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$OrionTipBoardParkPickerComposeDelegateAdapterModel;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/experiences/views/MADividerDecorationViewType;", "model", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;", "dividerHeight", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;I)V", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardParkPickerModel;", "getDividerHeight", "()I", "compareContentTo", "", "other", "getViewType", "isTheSameAs", "getDividerDecorationHeight", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionTipBoardParkPickerComposeDelegateAdapterModel implements MADiffUtilAdapterItem, MADividerDecorationViewType {
        public static final int $stable = OrionTipBoardParkPickerModel.$stable;
        private final int dividerHeight;

        @NotNull
        private final OrionTipBoardParkPickerModel model;

        public OrionTipBoardParkPickerComposeDelegateAdapterModel(@NotNull OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, int i) {
            Intrinsics.checkNotNullParameter(orionTipBoardParkPickerModel, "model");
            this.model = orionTipBoardParkPickerModel;
            this.dividerHeight = i;
        }

        public static /* synthetic */ OrionTipBoardParkPickerComposeDelegateAdapterModel copy$default(OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel, OrionTipBoardParkPickerModel orionTipBoardParkPickerModel, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                orionTipBoardParkPickerModel = orionTipBoardParkPickerComposeDelegateAdapterModel.model;
            }
            if ((i2 & 2) != 0) {
                i = orionTipBoardParkPickerComposeDelegateAdapterModel.dividerHeight;
            }
            return orionTipBoardParkPickerComposeDelegateAdapterModel.copy(orionTipBoardParkPickerModel, i);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof OrionTipBoardParkPickerComposeDelegateAdapterModel) && Intrinsics.areEqual(((OrionTipBoardParkPickerComposeDelegateAdapterModel) other).model, this.model);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionTipBoardParkPickerModel getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDividerHeight() {
            return this.dividerHeight;
        }

        @NotNull
        public final OrionTipBoardParkPickerComposeDelegateAdapterModel copy(@NotNull OrionTipBoardParkPickerModel model, int dividerHeight) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new OrionTipBoardParkPickerComposeDelegateAdapterModel(model, dividerHeight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionTipBoardParkPickerComposeDelegateAdapterModel)) {
                return false;
            }
            OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel = (OrionTipBoardParkPickerComposeDelegateAdapterModel) other;
            return Intrinsics.areEqual(this.model, orionTipBoardParkPickerComposeDelegateAdapterModel.model) && this.dividerHeight == orionTipBoardParkPickerComposeDelegateAdapterModel.dividerHeight;
        }

        @Override // com.disney.wdpro.ma.orion.ui.experiences.views.MADividerDecorationViewType
        public int getDividerDecorationHeight() {
            return this.dividerHeight;
        }

        public final int getDividerHeight() {
            return this.dividerHeight;
        }

        @NotNull
        public final OrionTipBoardParkPickerModel getModel() {
            return this.model;
        }

        public int getViewType() {
            return 818;
        }

        public int hashCode() {
            return (this.model.hashCode() * 31) + Integer.hashCode(this.dividerHeight);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof OrionTipBoardParkPickerComposeDelegateAdapterModel)) {
                return false;
            }
            OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel = (OrionTipBoardParkPickerComposeDelegateAdapterModel) other;
            return Intrinsics.areEqual(orionTipBoardParkPickerComposeDelegateAdapterModel.model.getHeader(), this.model.getHeader()) && Intrinsics.areEqual(orionTipBoardParkPickerComposeDelegateAdapterModel.model.getSubHeader(), this.model.getSubHeader());
        }

        @NotNull
        public String toString() {
            return "OrionTipBoardParkPickerComposeDelegateAdapterModel(model=" + this.model + ", dividerHeight=" + this.dividerHeight + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "adapterModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$OrionTipBoardParkPickerComposeDelegateAdapterModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardParkPickerComposeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardParkPickerComposeDelegateAdapter orionTipBoardParkPickerComposeDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardParkPickerComposeDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1280837362, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardParkPickerComposeDelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardParkPickerComposeDelegateAdapter.kt:51)");
                }
                OrionTipBoardParkPickerComposableKt.OrionTipBoardParkPickerComposable((androidx.compose.ui.e) null, orionTipBoardParkPickerComposeDelegateAdapterModel.getModel(), mVar, OrionTipBoardParkPickerModel.$stable << 3, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final OrionTipBoardParkPickerComposeDelegateAdapterModel adapterModel) {
            Intrinsics.checkNotNullParameter(adapterModel, "adapterModel");
            this.composeView.setContent(v.c(1280837362, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.f
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardParkPickerComposeDelegateAdapter.ViewHolder.bind$lambda$0(adapterModel, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (OrionTipBoardParkPickerComposeDelegateAdapterModel) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m246onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (OrionTipBoardParkPickerComposeDelegateAdapterModel) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull OrionTipBoardParkPickerComposeDelegateAdapterModel orionTipBoardParkPickerComposeDelegateAdapterModel, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, orionTipBoardParkPickerComposeDelegateAdapterModel, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OrionTipBoardParkPickerComposeDelegateAdapterModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
