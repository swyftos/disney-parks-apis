package com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.select_time.views.hour.OrionHourFilterAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.views.hour.OrionSearchByHourView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$SearchByHourViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$OrionSearchByHourViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$SearchByHourViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$SearchByHourViewHolder;Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$OrionSearchByHourViewType;)V", "Companion", "SearchByHourViewHolder", "OrionSearchByHourViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSearchByHourDelegateAdapter implements c<SearchByHourViewHolder, OrionSearchByHourViewType> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_search_by_hour_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionSearchByHourDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$SearchByHourViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$OrionSearchByHourViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$OrionSearchByHourViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionSearchByHourView;", "searchByHourView", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionSearchByHourView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SearchByHourViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionSearchByHourView searchByHourView;
        final /* synthetic */ OrionSearchByHourDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchByHourViewHolder(@NotNull OrionSearchByHourDelegateAdapter orionSearchByHourDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = orionSearchByHourDelegateAdapter;
            Object objFindViewById = view.findViewById(R.id.searchByHourView);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            this.searchByHourView = (OrionSearchByHourView) objFindViewById;
        }

        public final void bind(@NotNull OrionSearchByHourViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.searchByHourView.setUpView(item.getTitle(), item.getHourFilters(), item.getHourSelectedListener(), item.getWarningConfig());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SearchByHourViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchByHourViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.orion_search_by_hour_item_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull SearchByHourViewHolder holder, @NotNull OrionSearchByHourViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001bHÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/delegates/OrionSearchByHourDelegateAdapter$OrionSearchByHourViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hourFilters", "", "Lcom/disney/wdpro/ma/orion/ui/select_time/views/hour/OrionHourFilterAdapter$HourFilterModel;", "hourSelectedListener", "Lkotlin/Function1;", "", "", "warningConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHourFilters", "()Ljava/util/List;", "getHourSelectedListener", "()Lkotlin/jvm/functions/Function1;", "getWarningConfig", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSearchByHourViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final List<OrionHourFilterAdapter.HourFilterModel> hourFilters;

        @NotNull
        private final Function1<String, Unit> hourSelectedListener;

        @NotNull
        private final TextWithAccessibility title;

        @Nullable
        private final MAWarningView.Config warningConfig;

        /* JADX WARN: Multi-variable type inference failed */
        public OrionSearchByHourViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<OrionHourFilterAdapter.HourFilterModel> list, @NotNull Function1<? super String, Unit> function1, @Nullable MAWarningView.Config config) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(list, "hourFilters");
            Intrinsics.checkNotNullParameter(function1, "hourSelectedListener");
            this.title = textWithAccessibility;
            this.hourFilters = list;
            this.hourSelectedListener = function1;
            this.warningConfig = config;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionSearchByHourViewType copy$default(OrionSearchByHourViewType orionSearchByHourViewType, TextWithAccessibility textWithAccessibility, List list, Function1 function1, MAWarningView.Config config, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionSearchByHourViewType.title;
            }
            if ((i & 2) != 0) {
                list = orionSearchByHourViewType.hourFilters;
            }
            if ((i & 4) != 0) {
                function1 = orionSearchByHourViewType.hourSelectedListener;
            }
            if ((i & 8) != 0) {
                config = orionSearchByHourViewType.warningConfig;
            }
            return orionSearchByHourViewType.copy(textWithAccessibility, list, function1, config);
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
        public final List<OrionHourFilterAdapter.HourFilterModel> component2() {
            return this.hourFilters;
        }

        @NotNull
        public final Function1<String, Unit> component3() {
            return this.hourSelectedListener;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAWarningView.Config getWarningConfig() {
            return this.warningConfig;
        }

        @NotNull
        public final OrionSearchByHourViewType copy(@NotNull TextWithAccessibility title, @NotNull List<OrionHourFilterAdapter.HourFilterModel> hourFilters, @NotNull Function1<? super String, Unit> hourSelectedListener, @Nullable MAWarningView.Config warningConfig) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(hourFilters, "hourFilters");
            Intrinsics.checkNotNullParameter(hourSelectedListener, "hourSelectedListener");
            return new OrionSearchByHourViewType(title, hourFilters, hourSelectedListener, warningConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSearchByHourViewType)) {
                return false;
            }
            OrionSearchByHourViewType orionSearchByHourViewType = (OrionSearchByHourViewType) other;
            return Intrinsics.areEqual(this.title, orionSearchByHourViewType.title) && Intrinsics.areEqual(this.hourFilters, orionSearchByHourViewType.hourFilters) && Intrinsics.areEqual(this.hourSelectedListener, orionSearchByHourViewType.hourSelectedListener) && Intrinsics.areEqual(this.warningConfig, orionSearchByHourViewType.warningConfig);
        }

        @NotNull
        public final List<OrionHourFilterAdapter.HourFilterModel> getHourFilters() {
            return this.hourFilters;
        }

        @NotNull
        public final Function1<String, Unit> getHourSelectedListener() {
            return this.hourSelectedListener;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int getViewType() {
            return OrionSearchByHourDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        @Nullable
        public final MAWarningView.Config getWarningConfig() {
            return this.warningConfig;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.hourFilters.hashCode()) * 31) + this.hourSelectedListener.hashCode()) * 31;
            MAWarningView.Config config = this.warningConfig;
            return iHashCode + (config == null ? 0 : config.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof OrionSearchByHourViewType)) {
                return false;
            }
            OrionSearchByHourViewType orionSearchByHourViewType = (OrionSearchByHourViewType) other;
            return Intrinsics.areEqual(this.hourFilters, orionSearchByHourViewType.hourFilters) && Intrinsics.areEqual(this.warningConfig, orionSearchByHourViewType.warningConfig);
        }

        @NotNull
        public String toString() {
            return "OrionSearchByHourViewType(title=" + this.title + ", hourFilters=" + this.hourFilters + ", hourSelectedListener=" + this.hourSelectedListener + ", warningConfig=" + this.warningConfig + ")";
        }

        public /* synthetic */ OrionSearchByHourViewType(TextWithAccessibility textWithAccessibility, List list, Function1 function1, MAWarningView.Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, list, function1, (i & 8) != 0 ? null : config);
        }
    }
}
