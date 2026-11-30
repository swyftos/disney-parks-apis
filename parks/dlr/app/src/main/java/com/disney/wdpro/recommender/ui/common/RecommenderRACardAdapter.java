package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.databinding.RaCardActivityBulletBinding;
import com.disney.wdpro.recommender.databinding.RecommendedActivityCardBinding;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005Jl\u0010\u0015\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000e\u001a\u00020\r2\u001e\u0010\u0012\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewType;", "<init>", "()V", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "destination", "", "rAAction", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "rAAnalyticsTracker", "recommenderAnalyticsCardClickTypeInfo", "raCardTrackingContent", "onRACardTapped", "(Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/support/dashboard/Action;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)V", "Landroid/view/ViewGroup;", "layout", "", "data", "addBullet", "(Landroid/view/ViewGroup;Ljava/lang/String;)V", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewType;)V", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderRACardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRACardAdapter.kt\ncom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,134:1\n216#2,2:135\n*S KotlinDebug\n*F\n+ 1 RecommenderRACardAdapter.kt\ncom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter\n*L\n61#1:135,2\n*E\n"})
public final class RecommenderRACardAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/RecommendedActivityCardBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/RecommendedActivityCardBinding;)V", "Lcom/disney/wdpro/recommender/databinding/RecommendedActivityCardBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/RecommendedActivityCardBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final RecommendedActivityCardBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull RecommendedActivityCardBinding recommendedActivityCardBinding) {
            super(recommendedActivityCardBinding.getRoot());
            Intrinsics.checkNotNullParameter(recommendedActivityCardBinding, "binding");
            this.binding = recommendedActivityCardBinding;
        }

        @NotNull
        public final RecommendedActivityCardBinding getBinding() {
            return this.binding;
        }
    }

    private final void addBullet(ViewGroup layout, String data) {
        RaCardActivityBulletBinding.inflate(LayoutInflater.from(layout.getContext()), layout, true).tvBulletText.setText(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$2$0$0(RecommenderRACardAdapter recommenderRACardAdapter, ViewType viewType, CTA cta) {
        recommenderRACardAdapter.onRACardTapped(viewType.getRaCardItem().getRAAction(), cta.getAction(), viewType.getRaCardItem().getAnalyticsTracker(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.CONTENT, ""), viewType.getRaCardItem().getCardTrackingContent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$2$0$1$0(RecommenderRACardAdapter recommenderRACardAdapter, ViewType viewType, CTA cta, String str) {
        recommenderRACardAdapter.onRACardTapped(viewType.getRaCardItem().getRAAction(), cta.getAction(), viewType.getRaCardItem().getAnalyticsTracker(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.PRIMARY_CTA, str), viewType.getRaCardItem().getCardTrackingContent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$3$0(ViewType viewType, View view) {
        Function2 analyticsTracker = viewType.getRaCardItem().getAnalyticsTracker();
        if (analyticsTracker != null) {
            analyticsTracker.invoke(viewType.getRaCardItem().getCardTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.ADDITIONAL_CTA, "Ellipsis"));
        }
        RecommenderItemActions clickActionHandler = viewType.getClickActionHandler();
        if (clickActionHandler != null) {
            RecommenderItemActions.displayTopSubMenu$default(clickActionHandler, viewType.getRaCardItem(), null, null, true, 6, null);
        }
    }

    private final void onRACardTapped(Function1<? super Action.DeepLink, Unit> rAAction, Action action, Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> rAAnalyticsTracker, RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo, RecommenderTrackingContent raCardTrackingContent) {
        if (rAAnalyticsTracker != null) {
        }
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.Action.DeepLink");
        rAAction.invoke((Action.DeepLink) action);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecommendedActivityCardBinding recommendedActivityCardBindingInflate = RecommendedActivityCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(recommendedActivityCardBindingInflate, "inflate(...)");
        return new ViewHolder(recommendedActivityCardBindingInflate);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderRACardAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "raCardItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "clickActionHandler", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "getRaCardItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getClickActionHandler", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final RecommenderItemActions clickActionHandler;

        @NotNull
        private final UIRecommenderItem raCardItem;

        public ViewType(@NotNull UIRecommenderItem uIRecommenderItem, @Nullable RecommenderItemActions recommenderItemActions) {
            Intrinsics.checkNotNullParameter(uIRecommenderItem, "raCardItem");
            this.raCardItem = uIRecommenderItem;
            this.clickActionHandler = recommenderItemActions;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, UIRecommenderItem uIRecommenderItem, RecommenderItemActions recommenderItemActions, int i, Object obj) {
            if ((i & 1) != 0) {
                uIRecommenderItem = viewType.raCardItem;
            }
            if ((i & 2) != 0) {
                recommenderItemActions = viewType.clickActionHandler;
            }
            return viewType.copy(uIRecommenderItem, recommenderItemActions);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.raCardItem, ((ViewType) other).raCardItem);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIRecommenderItem getRaCardItem() {
            return this.raCardItem;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RecommenderItemActions getClickActionHandler() {
            return this.clickActionHandler;
        }

        @NotNull
        public final ViewType copy(@NotNull UIRecommenderItem raCardItem, @Nullable RecommenderItemActions clickActionHandler) {
            Intrinsics.checkNotNullParameter(raCardItem, "raCardItem");
            return new ViewType(raCardItem, clickActionHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.areEqual(this.raCardItem, viewType.raCardItem) && Intrinsics.areEqual(this.clickActionHandler, viewType.clickActionHandler);
        }

        @Nullable
        public final RecommenderItemActions getClickActionHandler() {
            return this.clickActionHandler;
        }

        @NotNull
        public final UIRecommenderItem getRaCardItem() {
            return this.raCardItem;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.RECOMMENDED_ACTIVITY_CARD_VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = this.raCardItem.hashCode() * 31;
            RecommenderItemActions recommenderItemActions = this.clickActionHandler;
            return iHashCode + (recommenderItemActions == null ? 0 : recommenderItemActions.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(((ViewType) other).raCardItem.getId(), this.raCardItem.getId());
        }

        @NotNull
        public String toString() {
            return "ViewType(raCardItem=" + this.raCardItem + ", clickActionHandler=" + this.clickActionHandler + ")";
        }

        public /* synthetic */ ViewType(UIRecommenderItem uIRecommenderItem, RecommenderItemActions recommenderItemActions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(uIRecommenderItem, (i & 2) != 0 ? null : recommenderItemActions);
        }
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull final ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        RecommendedActivityCardBinding binding = holder.getBinding();
        RecommenderRAContent recommenderRAActivityContent = item.getRaCardItem().getRecommenderRAActivityContent();
        if (recommenderRAActivityContent == null) {
            return;
        }
        RecommenderRAContent.HeaderContent headerContent = recommenderRAActivityContent.getHeaderContent();
        binding.tvHeaderIcon.setText(headerContent.getHeaderIcon());
        binding.tvHeaderText.setText(headerContent.getHeaderText());
        binding.tvTitle.setText(recommenderRAActivityContent.getTitle());
        binding.tvDescription.setText(recommenderRAActivityContent.getDescription());
        binding.imageView.setImage(String.valueOf(RecommenderImageUtils.Companion.getImageUrl(recommenderRAActivityContent.getImage(), ((RecyclerView.g0) holder).itemView.getContext())));
        String str = headerContent.getHeaderText() + ", " + recommenderRAActivityContent.getTitle() + ", " + recommenderRAActivityContent.getDescription();
        binding.containerBullets.removeAllViews();
        for (Map.Entry<String, String> entry : recommenderRAActivityContent.getRaBullets().entrySet()) {
            str = ((Object) str) + ", " + ((Object) entry.getValue());
            LinearLayout linearLayout = binding.containerBullets;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "containerBullets");
            addBullet(linearLayout, entry.getValue());
        }
        binding.accessibilityMainLayout.setContentDescription(str);
        final String ctaTitle = recommenderRAActivityContent.getCtaTitle();
        Action primaryCTAAction = item.getRaCardItem().getPrimaryCTAAction();
        if (primaryCTAAction != null) {
            final CTA cta = new CTA(new Text(ctaTitle, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), primaryCTAAction, (Map) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131068, (DefaultConstructorMarker) null);
            CardView root = holder.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionsKt.setOnDebouncedClickListener$default(root, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.common.j
                public final Object invoke() {
                    return RecommenderRACardAdapter.onBindViewHolder$lambda$0$2$0$0(this.a, item, cta);
                }
            }, 1, (Object) null);
            HyperionButton hyperionButton = binding.ctaActionButton;
            hyperionButton.setText(ctaTitle);
            String accessibilityText = cta.getText().getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = cta.getText().getText();
            }
            hyperionButton.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{accessibilityText, cta.getAccessibleHint()}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            Intrinsics.checkNotNull(hyperionButton);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.common.k
                public final Object invoke() {
                    return RecommenderRACardAdapter.onBindViewHolder$lambda$0$2$0$1$0(this.a, item, cta, ctaTitle);
                }
            }, 1, (Object) null);
        }
        TextView textView = binding.tvSubmenu;
        textView.setContentDescription(item.getRaCardItem().getEllipsesMenuButtonAccessibilityLabel());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommenderRACardAdapter.onBindViewHolder$lambda$0$3$0(item, view);
            }
        });
    }
}
