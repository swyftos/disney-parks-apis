package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "OrionTipBoardExperienceComposeDelegateAdapterModel", "ViewHolder", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardExperienceComposeDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, OrionTipBoardExperienceComposeDelegateAdapterModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 817;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0011HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceViewType;", "model", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionTipBoardExperienceCardDataConfig;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "getFacility", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionTipBoardExperienceComposeDelegateAdapterModel implements MADiffUtilAdapterItem, OrionExperienceViewType {
        public static final int $stable = OrionTipBoardExperienceCardDataConfig.$stable;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final OrionTipBoardExperienceCardDataConfig model;

        public OrionTipBoardExperienceComposeDelegateAdapterModel(@NotNull OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, @NotNull OrionFacilityInfo orionFacilityInfo) {
            Intrinsics.checkNotNullParameter(orionTipBoardExperienceCardDataConfig, "model");
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            this.model = orionTipBoardExperienceCardDataConfig;
            this.facilityInfo = orionFacilityInfo;
        }

        public static /* synthetic */ OrionTipBoardExperienceComposeDelegateAdapterModel copy$default(OrionTipBoardExperienceComposeDelegateAdapterModel orionTipBoardExperienceComposeDelegateAdapterModel, OrionTipBoardExperienceCardDataConfig orionTipBoardExperienceCardDataConfig, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                orionTipBoardExperienceCardDataConfig = orionTipBoardExperienceComposeDelegateAdapterModel.model;
            }
            if ((i & 2) != 0) {
                orionFacilityInfo = orionTipBoardExperienceComposeDelegateAdapterModel.facilityInfo;
            }
            return orionTipBoardExperienceComposeDelegateAdapterModel.copy(orionTipBoardExperienceCardDataConfig, orionFacilityInfo);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof OrionTipBoardExperienceComposeDelegateAdapterModel)) {
                return false;
            }
            OrionTipBoardExperienceComposeDelegateAdapterModel orionTipBoardExperienceComposeDelegateAdapterModel = (OrionTipBoardExperienceComposeDelegateAdapterModel) other;
            return Intrinsics.areEqual(orionTipBoardExperienceComposeDelegateAdapterModel.facilityInfo, this.facilityInfo) && Intrinsics.areEqual(orionTipBoardExperienceComposeDelegateAdapterModel.model.getDetails().getHeader(), this.model.getDetails().getHeader()) && Intrinsics.areEqual(orionTipBoardExperienceComposeDelegateAdapterModel.model.getDetails().getSubHeader(), this.model.getDetails().getSubHeader()) && Intrinsics.areEqual(orionTipBoardExperienceComposeDelegateAdapterModel.model.getDetails().getClosedStatus(), this.model.getDetails().getClosedStatus()) && Intrinsics.areEqual(orionTipBoardExperienceComposeDelegateAdapterModel.model.getActionItems(), this.model.getActionItems());
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionTipBoardExperienceCardDataConfig getModel() {
            return this.model;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final OrionTipBoardExperienceComposeDelegateAdapterModel copy(@NotNull OrionTipBoardExperienceCardDataConfig model, @NotNull OrionFacilityInfo facilityInfo) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            return new OrionTipBoardExperienceComposeDelegateAdapterModel(model, facilityInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionTipBoardExperienceComposeDelegateAdapterModel)) {
                return false;
            }
            OrionTipBoardExperienceComposeDelegateAdapterModel orionTipBoardExperienceComposeDelegateAdapterModel = (OrionTipBoardExperienceComposeDelegateAdapterModel) other;
            return Intrinsics.areEqual(this.model, orionTipBoardExperienceComposeDelegateAdapterModel.model) && Intrinsics.areEqual(this.facilityInfo, orionTipBoardExperienceComposeDelegateAdapterModel.facilityInfo);
        }

        @Override // com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceViewType
        @NotNull
        public OrionFacilityInfo getFacility() {
            return this.facilityInfo;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final OrionTipBoardExperienceCardDataConfig getModel() {
            return this.model;
        }

        public int getViewType() {
            return 817;
        }

        public int hashCode() {
            return (this.model.hashCode() * 31) + this.facilityInfo.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof OrionTipBoardExperienceComposeDelegateAdapterModel) && Intrinsics.areEqual(((OrionTipBoardExperienceComposeDelegateAdapterModel) other).facilityInfo, this.facilityInfo);
        }

        @NotNull
        public String toString() {
            return "OrionTipBoardExperienceComposeDelegateAdapterModel(model=" + this.model + ", facilityInfo=" + this.facilityInfo + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "adapterModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardExperienceComposeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardExperienceComposeDelegateAdapter orionTipBoardExperienceComposeDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardExperienceComposeDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(OrionTipBoardExperienceComposeDelegateAdapterModel orionTipBoardExperienceComposeDelegateAdapterModel, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-232144736, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardExperienceComposeDelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardExperienceComposeDelegateAdapter.kt:54)");
                }
                OrionTipBoardExperienceCardComposableKt.OrionTipBoardExperienceCardComposable((androidx.compose.ui.e) null, orionTipBoardExperienceComposeDelegateAdapterModel.getModel(), mVar, OrionTipBoardExperienceCardDataConfig.$stable << 3, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final OrionTipBoardExperienceComposeDelegateAdapterModel adapterModel) {
            Intrinsics.checkNotNullParameter(adapterModel, "adapterModel");
            this.composeView.setContent(v.c(-232144736, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardExperienceComposeDelegateAdapter.ViewHolder.bind$lambda$0(adapterModel, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (OrionTipBoardExperienceComposeDelegateAdapterModel) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m244onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (OrionTipBoardExperienceComposeDelegateAdapterModel) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull OrionTipBoardExperienceComposeDelegateAdapterModel orionTipBoardExperienceComposeDelegateAdapterModel, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, orionTipBoardExperienceComposeDelegateAdapterModel, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OrionTipBoardExperienceComposeDelegateAdapterModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
