package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00000\u0004:\u0002\"#B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountViewHolder;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "", "getViewType", "()I", "other", "compareTo", "(Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter;)I", "Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;", "getConfig", "()Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "setNavigator", "(Lcom/disney/wdpro/aligator/c;)V", "LinkToAccountViewHolder", "LinkToAccountConfiguration", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansLinkAccountDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LinkToAccountViewHolder, com.disney.wdpro.commons.adapter.g>, com.disney.wdpro.commons.adapter.g, Comparable<MyPlansLinkAccountDelegateAdapter> {

    @NotNull
    private final LinkToAccountConfiguration config;

    @Nullable
    private com.disney.wdpro.aligator.c navigator;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B9\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;", "", "Lcom/disney/wdpro/aligator/NavigationEntry;", "linkToAccountNavigationEntry", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "", "requiresNoPlansContent", "()Z", "", "navigateToLinkToAccount", "()V", "Landroid/content/Context;", "context", "", "getDefaultEmptyScreenCopy", "(Landroid/content/Context;)Ljava/lang/String;", "other", "", "compareTo", "(Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountConfiguration;)I", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "filterApplied", "Z", "getFilterApplied", "setFilterApplied", "(Z)V", "planCount", "I", "getPlanCount", "()I", "setPlanCount", "(I)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LinkToAccountConfiguration implements Comparable<LinkToAccountConfiguration> {

        @Nullable
        private final com.disney.wdpro.analytics.k analyticsHelper;
        private boolean filterApplied;

        @Nullable
        private final NavigationEntry<?> linkToAccountNavigationEntry;

        @NotNull
        private final MyPlansConfiguration myPlansConfiguration;

        @NotNull
        private final MyPlansRepository myPlansRepository;

        @Nullable
        private final com.disney.wdpro.aligator.c navigator;
        private int planCount;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DestinationCode.values().length];
                try {
                    iArr[DestinationCode.WDW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DestinationCode.DLR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public LinkToAccountConfiguration(@Nullable NavigationEntry<?> navigationEntry, @Nullable com.disney.wdpro.aligator.c cVar, @Nullable com.disney.wdpro.analytics.k kVar, @NotNull MyPlansConfiguration myPlansConfiguration, @NotNull MyPlansRepository myPlansRepository) {
            Intrinsics.checkNotNullParameter(myPlansConfiguration, "myPlansConfiguration");
            Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
            this.linkToAccountNavigationEntry = navigationEntry;
            this.navigator = cVar;
            this.analyticsHelper = kVar;
            this.myPlansConfiguration = myPlansConfiguration;
            this.myPlansRepository = myPlansRepository;
        }

        @NotNull
        public final String getDefaultEmptyScreenCopy(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String noPlansDescriptionText = this.myPlansRepository.getNoPlansDescriptionText();
            if (noPlansDescriptionText != null) {
                return noPlansDescriptionText;
            }
            DestinationCode destinationCode = this.myPlansConfiguration.getDestinationCode();
            int i = destinationCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()];
            if (i == 1) {
                String string = this.myPlansRepository.getString(context.getString(R.string.wdw_no_plans_description_text));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (i != 2) {
                String string2 = this.myPlansRepository.getString(context.getString(R.string.default_no_plans_description_text));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String string3 = this.myPlansRepository.getString(context.getString(R.string.dlr_no_plans_description_text));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }

        public final boolean getFilterApplied() {
            return this.filterApplied;
        }

        @NotNull
        public final MyPlansRepository getMyPlansRepository() {
            return this.myPlansRepository;
        }

        public final int getPlanCount() {
            return this.planCount;
        }

        public final void navigateToLinkToAccount() {
            com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
            if (kVar != null) {
                kVar.e(MyPlansAnalytics.ACTION_LINK_TO_ACCOUNT, new Map.Entry[]{MyPlansAnalytics.LINK_CATEGORY_MY_PLANS});
            }
            com.disney.wdpro.aligator.c cVar = this.navigator;
            if (cVar != null) {
                cVar.o(this.linkToAccountNavigationEntry);
            }
        }

        public final boolean requiresNoPlansContent() {
            return this.planCount == 0;
        }

        public final void setFilterApplied(boolean z) {
            this.filterApplied = z;
        }

        public final void setPlanCount(int i) {
            this.planCount = i;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull LinkToAccountConfiguration other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (Intrinsics.areEqual(this, other)) {
                return 0;
            }
            boolean z = this.filterApplied;
            boolean z2 = other.filterApplied;
            return z != z2 ? Boolean.compare(z, z2) : this.planCount - other.planCount;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter$LinkToAccountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/MyPlansLinkAccountDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "noPlansHeader", "Landroid/widget/TextView;", "getNoPlansHeader", "()Landroid/widget/TextView;", "noPlansContent", "getNoPlansContent", "missingReservationContent", "getMissingReservationContent", "Landroid/widget/Button;", "linkToAccountButton", "Landroid/widget/Button;", "getLinkToAccountButton", "()Landroid/widget/Button;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LinkToAccountViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Button linkToAccountButton;

        @NotNull
        private final TextView missingReservationContent;

        @NotNull
        private final TextView noPlansContent;

        @NotNull
        private final TextView noPlansHeader;
        final /* synthetic */ MyPlansLinkAccountDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkToAccountViewHolder(@NotNull MyPlansLinkAccountDelegateAdapter myPlansLinkAccountDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.my_plans_landing_link_plans, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = myPlansLinkAccountDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.no_plans_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.noPlansHeader = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.no_plans_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.noPlansContent = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.missing_reservation_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.missingReservationContent = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.link_to_account_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.linkToAccountButton = (Button) viewFindViewById4;
        }

        @NotNull
        public final Button getLinkToAccountButton() {
            return this.linkToAccountButton;
        }

        @NotNull
        public final TextView getMissingReservationContent() {
            return this.missingReservationContent;
        }

        @NotNull
        public final TextView getNoPlansContent() {
            return this.noPlansContent;
        }

        @NotNull
        public final TextView getNoPlansHeader() {
            return this.noPlansHeader;
        }
    }

    public MyPlansLinkAccountDelegateAdapter(@NotNull LinkToAccountConfiguration linkToAccountConfiguration) {
        Intrinsics.checkNotNullParameter(linkToAccountConfiguration, "config");
        this.config = linkToAccountConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(MyPlansLinkAccountDelegateAdapter myPlansLinkAccountDelegateAdapter, View view) {
        myPlansLinkAccountDelegateAdapter.config.navigateToLinkToAccount();
    }

    @NotNull
    public final LinkToAccountConfiguration getConfig() {
        return this.config;
    }

    @Nullable
    public final com.disney.wdpro.aligator.c getNavigator() {
        return this.navigator;
    }

    public int getViewType() {
        return RecyclerViewConstants.MY_PLANS_LINK_PLAN_TYPE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setNavigator(@Nullable com.disney.wdpro.aligator.c cVar) {
        this.navigator = cVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull MyPlansLinkAccountDelegateAdapter other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.config.compareTo(other.config);
    }

    @NotNull
    public LinkToAccountViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LinkToAccountViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull LinkToAccountViewHolder holder, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (this.config.requiresNoPlansContent()) {
            if (this.config.getFilterApplied()) {
                holder.getNoPlansHeader().setText(this.config.getMyPlansRepository().getString(context.getString(R.string.you_filtered_out_the_fun)));
                holder.getNoPlansContent().setText(this.config.getMyPlansRepository().getString(context.getString(R.string.select_different_filter_options)));
                holder.getMissingReservationContent().setVisibility(8);
                holder.getLinkToAccountButton().setVisibility(8);
            } else {
                holder.getNoPlansHeader().setText(context.getString(R.string.feeling_empty_in_here));
                holder.getNoPlansContent().setText(this.config.getDefaultEmptyScreenCopy(context));
                holder.getMissingReservationContent().setVisibility(0);
                holder.getLinkToAccountButton().setVisibility(0);
            }
            holder.getNoPlansHeader().setVisibility(0);
            holder.getNoPlansContent().setVisibility(0);
        } else {
            holder.getNoPlansHeader().setVisibility(8);
            holder.getNoPlansContent().setVisibility(8);
            holder.getMissingReservationContent().setVisibility(0);
            holder.getLinkToAccountButton().setVisibility(0);
        }
        holder.getLinkToAccountButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlansLinkAccountDelegateAdapter.onBindViewHolder$lambda$0(this.a, view);
            }
        });
    }
}
