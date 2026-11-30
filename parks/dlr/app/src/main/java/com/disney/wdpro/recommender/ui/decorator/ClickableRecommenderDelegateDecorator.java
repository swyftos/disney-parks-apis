package com.disney.wdpro.recommender.ui.decorator;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.common.RecommenderRACardAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.recyclerview.f;
import com.disney.wdpro.support.recyclerview.h;
import com.disney.wdpro.support.views.n;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0016B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;", "Lcom/disney/wdpro/support/recyclerview/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)V", "Lcom/disney/wdpro/support/recyclerview/f;", "clickNavigationEntryProvider", "Lcom/disney/wdpro/support/recyclerview/f;", "Lcom/disney/wdpro/support/recyclerview/d;", "recyclerViewAnalyticsModelProvider", "Lcom/disney/wdpro/support/recyclerview/d;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickHandlerActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Companion", "Builder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ClickableRecommenderDelegateDecorator extends com.disney.wdpro.support.recyclerview.c<RecyclerView.g0, MADiffUtilAdapterItem> {
    private static final int DOUBLE_TAP_PROTECTION = 200;
    private static final float LETTER_SPACING = 0.05f;

    @Nullable
    private final RecommenderItemActions clickHandlerActions;

    @Nullable
    private final f<MADiffUtilAdapterItem> clickNavigationEntryProvider;

    @Nullable
    private final com.disney.wdpro.support.recyclerview.d<MADiffUtilAdapterItem> recyclerViewAnalyticsModelProvider;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;", "", "Lcom/disney/wdpro/commons/adapter/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "delegateAdapter", "<init>", "(Lcom/disney/wdpro/commons/adapter/c;)V", "Lcom/disney/wdpro/support/recyclerview/f;", "recyclerViewNavigationEntryProvider", "withClickNavigationEntryProvider", "(Lcom/disney/wdpro/support/recyclerview/f;)Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/support/recyclerview/d;", "recyclerViewAnalyticsModelProvider", "withAnalyticsModelProvider", "(Lcom/disney/wdpro/support/recyclerview/d;)Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickHandlerActions", "withClickHandlerActons", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;", "build", "()Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;", "Lcom/disney/wdpro/commons/adapter/c;", "getDelegateAdapter", "()Lcom/disney/wdpro/commons/adapter/c;", "clickNavigationEntryProvider", "Lcom/disney/wdpro/support/recyclerview/f;", "getClickNavigationEntryProvider", "()Lcom/disney/wdpro/support/recyclerview/f;", "setClickNavigationEntryProvider", "(Lcom/disney/wdpro/support/recyclerview/f;)V", "Lcom/disney/wdpro/support/recyclerview/d;", "getRecyclerViewAnalyticsModelProvider", "()Lcom/disney/wdpro/support/recyclerview/d;", "setRecyclerViewAnalyticsModelProvider", "(Lcom/disney/wdpro/support/recyclerview/d;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickHandlerActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickHandlerActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private RecommenderItemActions clickHandlerActions;

        @Nullable
        private f<MADiffUtilAdapterItem> clickNavigationEntryProvider;

        @NotNull
        private final com.disney.wdpro.commons.adapter.c<RecyclerView.g0, MADiffUtilAdapterItem> delegateAdapter;

        @Nullable
        private com.disney.wdpro.support.recyclerview.d<MADiffUtilAdapterItem> recyclerViewAnalyticsModelProvider;

        public Builder(@NotNull com.disney.wdpro.commons.adapter.c<RecyclerView.g0, MADiffUtilAdapterItem> cVar) {
            Intrinsics.checkNotNullParameter(cVar, "delegateAdapter");
            this.delegateAdapter = cVar;
        }

        @NotNull
        public final ClickableRecommenderDelegateDecorator build() {
            return new ClickableRecommenderDelegateDecorator(this);
        }

        @Nullable
        public final RecommenderItemActions getClickHandlerActions() {
            return this.clickHandlerActions;
        }

        @Nullable
        public final f<MADiffUtilAdapterItem> getClickNavigationEntryProvider() {
            return this.clickNavigationEntryProvider;
        }

        @NotNull
        public final com.disney.wdpro.commons.adapter.c<RecyclerView.g0, MADiffUtilAdapterItem> getDelegateAdapter() {
            return this.delegateAdapter;
        }

        @Nullable
        public final com.disney.wdpro.support.recyclerview.d<MADiffUtilAdapterItem> getRecyclerViewAnalyticsModelProvider() {
            return this.recyclerViewAnalyticsModelProvider;
        }

        public final void setClickHandlerActions(@Nullable RecommenderItemActions recommenderItemActions) {
            this.clickHandlerActions = recommenderItemActions;
        }

        public final void setClickNavigationEntryProvider(@Nullable f<MADiffUtilAdapterItem> fVar) {
            this.clickNavigationEntryProvider = fVar;
        }

        public final void setRecyclerViewAnalyticsModelProvider(@Nullable com.disney.wdpro.support.recyclerview.d<MADiffUtilAdapterItem> dVar) {
            this.recyclerViewAnalyticsModelProvider = dVar;
        }

        @NotNull
        public final Builder withAnalyticsModelProvider(@Nullable com.disney.wdpro.support.recyclerview.d<MADiffUtilAdapterItem> recyclerViewAnalyticsModelProvider) {
            this.recyclerViewAnalyticsModelProvider = recyclerViewAnalyticsModelProvider;
            return this;
        }

        @NotNull
        public final Builder withClickHandlerActons(@Nullable RecommenderItemActions clickHandlerActions) {
            this.clickHandlerActions = clickHandlerActions;
            return this;
        }

        @NotNull
        public final Builder withClickNavigationEntryProvider(@Nullable f<MADiffUtilAdapterItem> recyclerViewNavigationEntryProvider) {
            this.clickNavigationEntryProvider = recyclerViewNavigationEntryProvider;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableRecommenderDelegateDecorator(@NotNull Builder builder) {
        super(builder.getDelegateAdapter());
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.clickNavigationEntryProvider = builder.getClickNavigationEntryProvider();
        this.recyclerViewAnalyticsModelProvider = builder.getRecyclerViewAnalyticsModelProvider();
        this.clickHandlerActions = builder.getClickHandlerActions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(MADiffUtilAdapterItem mADiffUtilAdapterItem, RecommenderItemActions recommenderItemActions, View view) {
        Intrinsics.checkNotNull(mADiffUtilAdapterItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) mADiffUtilAdapterItem;
        Map analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null) {
        }
        RecommenderItemActions.displayItemDetails$default(recommenderItemActions, uIRecommenderItem, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$1(MADiffUtilAdapterItem mADiffUtilAdapterItem, RecommenderItemActions recommenderItemActions, View view) {
        Intrinsics.checkNotNull(mADiffUtilAdapterItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) mADiffUtilAdapterItem;
        Map analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null) {
        }
        RecommenderItemActions.displayItemDetails$default(recommenderItemActions, uIRecommenderItem, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$2(MADiffUtilAdapterItem mADiffUtilAdapterItem, RecommenderItemActions recommenderItemActions, View view) {
        Intrinsics.checkNotNull(mADiffUtilAdapterItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) mADiffUtilAdapterItem;
        Map analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null) {
        }
        RecommenderItemActions.displayTopSubMenu$default(recommenderItemActions, uIRecommenderItem, null, null, false, 14, null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, @NotNull final MADiffUtilAdapterItem item) {
        TextView submenuLink;
        RelativeLayout accessibilityMainGroup;
        TextView itineraryName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        super.onBindViewHolder(holder, (g) item);
        holder.itemView.setOnClickListener(null);
        if (this.clickNavigationEntryProvider != null) {
            final com.disney.wdpro.support.recyclerview.e eVarD = h.d(holder);
            holder.itemView.setOnClickListener(new n() { // from class: com.disney.wdpro.recommender.ui.decorator.ClickableRecommenderDelegateDecorator.onBindViewHolder.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(200L);
                }

                public void onDebouncedClick(View v) {
                    m cardAnalyticsModel;
                    Intrinsics.checkNotNullParameter(v, "v");
                    NavigationEntry navigationEntry = ClickableRecommenderDelegateDecorator.this.clickNavigationEntryProvider.getNavigationEntry(item);
                    if (navigationEntry != null) {
                        eVarD.onItemClicked(navigationEntry, item);
                        if (ClickableRecommenderDelegateDecorator.this.recyclerViewAnalyticsModelProvider == null || (cardAnalyticsModel = ClickableRecommenderDelegateDecorator.this.recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(item)) == null) {
                            return;
                        }
                        eVarD.onAnalyticsModelFired(cardAnalyticsModel);
                    }
                }
            });
        }
        boolean z = holder instanceof RecommenderDelegateAdapter.RecommenderItemViewHolder;
        if (z || (holder instanceof ItineraryMustDosDelegateAdapter.ItineraryMustDoItemViewHolder) || (holder instanceof RecommenderRACardAdapter.ViewHolder)) {
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            RecommenderDelegateAdapter.RecommenderItemViewHolder recommenderItemViewHolder = z ? (RecommenderDelegateAdapter.RecommenderItemViewHolder) holder : null;
            if (recommenderItemViewHolder != null && (itineraryName = recommenderItemViewHolder.getItineraryName()) != null) {
                itineraryName.setLetterSpacing(LETTER_SPACING);
            }
            final RecommenderItemActions recommenderItemActions = this.clickHandlerActions;
            if (recommenderItemActions != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.decorator.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ClickableRecommenderDelegateDecorator.onBindViewHolder$lambda$0$0(item, recommenderItemActions, view2);
                    }
                });
                RecommenderDelegateAdapter.RecommenderItemViewHolder recommenderItemViewHolder2 = z ? (RecommenderDelegateAdapter.RecommenderItemViewHolder) holder : null;
                if (recommenderItemViewHolder2 != null && (accessibilityMainGroup = recommenderItemViewHolder2.getAccessibilityMainGroup()) != null) {
                    accessibilityMainGroup.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.decorator.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ClickableRecommenderDelegateDecorator.onBindViewHolder$lambda$0$1(item, recommenderItemActions, view2);
                        }
                    });
                }
                RecommenderDelegateAdapter.RecommenderItemViewHolder recommenderItemViewHolder3 = z ? (RecommenderDelegateAdapter.RecommenderItemViewHolder) holder : null;
                if (recommenderItemViewHolder3 == null || (submenuLink = recommenderItemViewHolder3.getSubmenuLink()) == null) {
                    return;
                }
                submenuLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.decorator.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ClickableRecommenderDelegateDecorator.onBindViewHolder$lambda$0$2(item, recommenderItemActions, view2);
                    }
                });
            }
        }
    }
}
