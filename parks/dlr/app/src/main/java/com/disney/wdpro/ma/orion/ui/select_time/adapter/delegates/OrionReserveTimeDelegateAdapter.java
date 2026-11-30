package com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTime;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.OrionReserveTimeView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$ReserveTimeViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$OrionReserveTimeViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$ReserveTimeViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$ReserveTimeViewHolder;Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$OrionReserveTimeViewType;)V", "Companion", "ReserveTimeViewHolder", "OrionReserveTimeViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReserveTimeDelegateAdapter implements c<ReserveTimeViewHolder, OrionReserveTimeViewType> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_reserve_time_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionReserveTimeDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J9\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0017HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$OrionReserveTimeViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "timesInfo", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "timeSelectionListener", "Lkotlin/Function1;", "Ljava/time/LocalTime;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTimesInfo", "()Ljava/util/List;", "getTimeSelectionListener", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReserveTimeViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final Function1<LocalTime, Unit> timeSelectionListener;

        @NotNull
        private final List<OrionAvailableTime> timesInfo;

        @NotNull
        private final TextWithAccessibility title;

        /* JADX WARN: Multi-variable type inference failed */
        public OrionReserveTimeViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<OrionAvailableTime> list, @NotNull Function1<? super LocalTime, Unit> function1) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(list, "timesInfo");
            Intrinsics.checkNotNullParameter(function1, "timeSelectionListener");
            this.title = textWithAccessibility;
            this.timesInfo = list;
            this.timeSelectionListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionReserveTimeViewType copy$default(OrionReserveTimeViewType orionReserveTimeViewType, TextWithAccessibility textWithAccessibility, List list, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionReserveTimeViewType.title;
            }
            if ((i & 2) != 0) {
                list = orionReserveTimeViewType.timesInfo;
            }
            if ((i & 4) != 0) {
                function1 = orionReserveTimeViewType.timeSelectionListener;
            }
            return orionReserveTimeViewType.copy(textWithAccessibility, list, function1);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final List<OrionAvailableTime> component2() {
            return this.timesInfo;
        }

        @NotNull
        public final Function1<LocalTime, Unit> component3() {
            return this.timeSelectionListener;
        }

        @NotNull
        public final OrionReserveTimeViewType copy(@NotNull TextWithAccessibility title, @NotNull List<OrionAvailableTime> timesInfo, @NotNull Function1<? super LocalTime, Unit> timeSelectionListener) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(timesInfo, "timesInfo");
            Intrinsics.checkNotNullParameter(timeSelectionListener, "timeSelectionListener");
            return new OrionReserveTimeViewType(title, timesInfo, timeSelectionListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReserveTimeViewType)) {
                return false;
            }
            OrionReserveTimeViewType orionReserveTimeViewType = (OrionReserveTimeViewType) other;
            return Intrinsics.areEqual(this.title, orionReserveTimeViewType.title) && Intrinsics.areEqual(this.timesInfo, orionReserveTimeViewType.timesInfo) && Intrinsics.areEqual(this.timeSelectionListener, orionReserveTimeViewType.timeSelectionListener);
        }

        @NotNull
        public final Function1<LocalTime, Unit> getTimeSelectionListener() {
            return this.timeSelectionListener;
        }

        @NotNull
        public final List<OrionAvailableTime> getTimesInfo() {
            return this.timesInfo;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int getViewType() {
            return OrionReserveTimeDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.timesInfo.hashCode()) * 31) + this.timeSelectionListener.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof OrionReserveTimeViewType) && Intrinsics.areEqual(this.timesInfo, ((OrionReserveTimeViewType) other).timesInfo);
        }

        @NotNull
        public String toString() {
            return "OrionReserveTimeViewType(title=" + this.title + ", timesInfo=" + this.timesInfo + ", timeSelectionListener=" + this.timeSelectionListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$ReserveTimeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$OrionReserveTimeViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionReserveTimeDelegateAdapter$OrionReserveTimeViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionReserveTimeView;", "reserveTimeView", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/OrionReserveTimeView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ReserveTimeViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionReserveTimeView reserveTimeView;
        final /* synthetic */ OrionReserveTimeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReserveTimeViewHolder(@NotNull OrionReserveTimeDelegateAdapter orionReserveTimeDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = orionReserveTimeDelegateAdapter;
            Object objFindViewById = view.findViewById(R.id.reserveTimeView);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.reserveTimeView = (OrionReserveTimeView) objFindViewById;
        }

        public final void bind(@NotNull OrionReserveTimeViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.reserveTimeView.setUpView(item.getTitle(), item.getTimesInfo(), item.getTimeSelectionListener());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ReserveTimeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ReserveTimeViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.orion_reserve_time_item_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ReserveTimeViewHolder holder, @NotNull OrionReserveTimeViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
