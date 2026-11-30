package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.couchbase.OnBoardingCTA;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.model.UITodayPlansItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UITodayPlansItem;", "Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansAdapterConfiguration;", "todayPlansAdapterConfiguration", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansAdapterConfiguration;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/content/Context;", "context", "", "isPartyOnBoarded", "", "getDefaultCtaHeaderText", "(Landroid/content/Context;Z)Ljava/lang/String;", "getDefaultCtaActionLinkText", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UITodayPlansItem;)V", "Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansAdapterConfiguration;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "TodayPlansViewHolder", "TodayPlansAdapterConfiguration", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TodayPlansDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TodayPlansViewHolder, UITodayPlansItem> {

    @NotNull
    private MyPlansRepository myPlansRepository;

    @NotNull
    private final TodayPlansAdapterConfiguration todayPlansAdapterConfiguration;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansAdapterConfiguration;", "", "Lcom/disney/wdpro/aligator/NavigationEntry;", "onBoardedPartyNavigationEntry", "notOnBoardedPartyNavigationEntry", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/analytics/k;)V", "", "isPartyOnBoarded", "", "navigate", "(Z)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/analytics/k;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TodayPlansAdapterConfiguration {

        @Nullable
        private final com.disney.wdpro.analytics.k analyticsHelper;

        @Nullable
        private final com.disney.wdpro.aligator.c navigator;

        @Nullable
        private final NavigationEntry<?> notOnBoardedPartyNavigationEntry;

        @Nullable
        private final NavigationEntry<?> onBoardedPartyNavigationEntry;

        public TodayPlansAdapterConfiguration(@Nullable NavigationEntry<?> navigationEntry, @Nullable NavigationEntry<?> navigationEntry2, @Nullable com.disney.wdpro.aligator.c cVar, @Nullable com.disney.wdpro.analytics.k kVar) {
            this.onBoardedPartyNavigationEntry = navigationEntry;
            this.notOnBoardedPartyNavigationEntry = navigationEntry2;
            this.navigator = cVar;
            this.analyticsHelper = kVar;
        }

        public final void navigate(boolean isPartyOnBoarded) {
            com.disney.wdpro.aligator.c cVar = this.navigator;
            if (cVar != null) {
                cVar.o(isPartyOnBoarded ? this.onBoardedPartyNavigationEntry : this.notOnBoardedPartyNavigationEntry);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter$TodayPlansViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/TodayPlansDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "mainTitle", "Landroid/widget/TextView;", "getMainTitle", "()Landroid/widget/TextView;", "actionTextLink", "getActionTextLink", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TodayPlansViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView actionTextLink;

        @NotNull
        private final TextView mainTitle;
        final /* synthetic */ TodayPlansDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TodayPlansViewHolder(@NotNull TodayPlansDelegateAdapter todayPlansDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_card_today_plans, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = todayPlansDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_today_card_main_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mainTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_today_card_action_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.actionTextLink = (TextView) viewFindViewById2;
        }

        @NotNull
        public final TextView getActionTextLink() {
            return this.actionTextLink;
        }

        @NotNull
        public final TextView getMainTitle() {
            return this.mainTitle;
        }
    }

    public TodayPlansDelegateAdapter(@NotNull TodayPlansAdapterConfiguration todayPlansAdapterConfiguration, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(todayPlansAdapterConfiguration, "todayPlansAdapterConfiguration");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.todayPlansAdapterConfiguration = todayPlansAdapterConfiguration;
        this.myPlansRepository = myPlansRepository;
    }

    private final String getDefaultCtaActionLinkText(Context context, boolean isPartyOnBoarded) {
        if (isPartyOnBoarded) {
            String string = this.myPlansRepository.getString(context.getString(R.string.my_plans_onboarded_cta_link));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = this.myPlansRepository.getString(context.getString(R.string.my_plans_not_onboarded_cta_link));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final String getDefaultCtaHeaderText(Context context, boolean isPartyOnBoarded) {
        if (isPartyOnBoarded) {
            String string = this.myPlansRepository.getString(context.getString(R.string.my_plans_onboarded_cta_title));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = this.myPlansRepository.getString(context.getString(R.string.my_plans_not_onboarded_cta_title));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(TodayPlansDelegateAdapter todayPlansDelegateAdapter, UITodayPlansItem uITodayPlansItem, View view) {
        todayPlansDelegateAdapter.todayPlansAdapterConfiguration.navigate(uITodayPlansItem.isPartyOnBoarded());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TodayPlansViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TodayPlansViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TodayPlansViewHolder holder, @NotNull final UITodayPlansItem item) {
        String defaultCtaHeaderText;
        String defaultCtaActionLinkText;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        OnBoardingCTA partyOnBoardedCTA = item.isPartyOnBoarded() ? this.myPlansRepository.getPartyOnBoardedCTA() : this.myPlansRepository.getPartyNotOnBoardedCTA();
        TextView mainTitle = holder.getMainTitle();
        if (partyOnBoardedCTA == null || (defaultCtaHeaderText = partyOnBoardedCTA.getHeaderText()) == null) {
            Intrinsics.checkNotNull(context);
            defaultCtaHeaderText = getDefaultCtaHeaderText(context, item.isPartyOnBoarded());
        }
        mainTitle.setText(defaultCtaHeaderText);
        TextView actionTextLink = holder.getActionTextLink();
        if (partyOnBoardedCTA == null || (defaultCtaActionLinkText = partyOnBoardedCTA.getActionLinkText()) == null) {
            Intrinsics.checkNotNull(context);
            defaultCtaActionLinkText = getDefaultCtaActionLinkText(context, item.isPartyOnBoarded());
        }
        actionTextLink.setText(defaultCtaActionLinkText);
        holder.getActionTextLink().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TodayPlansDelegateAdapter.onBindViewHolder$lambda$0(this.a, item, view);
            }
        });
    }
}
