package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.cms.database.dto.model.AnalyticBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItineraryBannerBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.h0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 C2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003DECB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ-\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewType;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "setBannerContent", "(Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewType;)V", "", "", "getAnalytics", "(Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewType;)Ljava/util/Map;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewHolder;", "onBindViewHolder", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "Companion", "ViewHolder", "ViewType", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderBannersAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderBannersAdapter.kt\ncom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n1#2:262\n*E\n"})
public final class RecommenderBannersAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType>, ActionHandler {
    public static final int VIEW_TYPE = 10085;

    @Inject
    public AnalyticsUtils analyticsUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final ItineraryActions itineraryActions;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Inject
    public OldOnboardingViewModel viewModel;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryBannerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryBannerBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryBannerBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryBannerBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryBannerBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItineraryBannerBinding itineraryBannerBinding) {
            super(itineraryBannerBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryBannerBinding, "binding");
            this.binding = itineraryBannerBinding;
        }

        @NotNull
        public final ItineraryBannerBinding getBinding() {
            return this.binding;
        }
    }

    public RecommenderBannersAdapter(@NotNull Context context, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.context = context;
        this.itineraryActions = itineraryActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final Map<String, String> getAnalytics(ViewType item) {
        Map<String, String> linkedHashMap;
        ItineraryBannerData itineraryBanner;
        AnalyticBannerData analytics;
        String events;
        ItineraryBannerData itineraryBanner2;
        AnalyticBannerData analytics2;
        String productListTemplate;
        ItineraryBannerData itineraryBanner3;
        AnalyticBannerData analytics3;
        String slist1Template;
        ItineraryBannerData itineraryBanner4;
        String analyticsPartyMakeup;
        String group = null;
        String strSubstringBefore = (item == null || (analyticsPartyMakeup = item.getAnalyticsPartyMakeup()) == null) ? null : StringsKt.substringBefore(analyticsPartyMakeup, ScanAndGoConstantsKt.BAR_CHARACTER, "");
        if (strSubstringBefore == null) {
            strSubstringBefore = "";
        }
        if (item != null && (itineraryBanner4 = item.getItineraryBanner()) != null) {
            group = itineraryBanner4.getGroup();
        }
        if (Intrinsics.areEqual(group, "PhotoPassStories")) {
            String selectedParkName = item.getSelectedParkName();
            if (selectedParkName == null) {
                selectedParkName = "";
            }
            Pair pair = TuplesKt.to("location", selectedParkName);
            String title = item.getItineraryBanner().getAnalytics().getTitle();
            if (title == null) {
                title = "";
            }
            Pair pair2 = TuplesKt.to(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, title);
            Pair pair3 = TuplesKt.to("link.type", "PrimaryCTA:" + item.getItineraryBanner().getCtaTitle());
            String analyticsStatus = item.getAnalyticsStatus();
            if (analyticsStatus == null) {
                analyticsStatus = "";
            }
            Pair pair4 = TuplesKt.to("status", analyticsStatus);
            Pair pair5 = TuplesKt.to("party.size", strSubstringBefore);
            String analyticsPartyMakeup2 = item.getAnalyticsPartyMakeup();
            if (analyticsPartyMakeup2 == null) {
                analyticsPartyMakeup2 = "";
            }
            Pair pair6 = TuplesKt.to("party.makeup", analyticsPartyMakeup2);
            String contentId = item.getItineraryBanner().getAnalytics().getContentId();
            if (contentId == null) {
                contentId = "";
            }
            linkedHashMap = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("contentid", contentId), TuplesKt.to("discovery.source", "Itinerary")});
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (item != null && (itineraryBanner3 = item.getItineraryBanner()) != null && (analytics3 = itineraryBanner3.getAnalytics()) != null && (slist1Template = analytics3.getSlist1Template()) != null) {
            String str = (String) getViewModel().geniePlusSalesStartTime$recommender_lib_release().getValue();
            String strReplace$default = StringsKt.replace$default(str == null ? "" : str, ScanAndGoConstantsKt.COLON_CHARACTER, "", false, 4, (Object) null);
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            Object analyticsOrder = item.getAnalyticsOrder();
            if (analyticsOrder == null) {
                analyticsOrder = "";
            }
            linkedHashMap.put("s.list1", recommenderThemer.getThemedString(slist1Template, MapsKt.mapOf(new Pair[]{TuplesKt.to(ScanAndGoApiPathConstants.PATH_ORDER, analyticsOrder), TuplesKt.to("time", strReplace$default)})));
        }
        if (item != null && (itineraryBanner2 = item.getItineraryBanner()) != null && (analytics2 = itineraryBanner2.getAnalytics()) != null && (productListTemplate = analytics2.getProductListTemplate()) != null) {
            RecommenderThemer recommenderThemer2 = getRecommenderThemer();
            Pair pair7 = TuplesKt.to("partySize", strSubstringBefore);
            String analyticsPartyMakeup3 = item.getAnalyticsPartyMakeup();
            linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, recommenderThemer2.getThemedString(productListTemplate, MapsKt.mapOf(new Pair[]{pair7, TuplesKt.to("partyMakeup", analyticsPartyMakeup3 != null ? analyticsPartyMakeup3 : "")})));
        }
        if (item != null && (itineraryBanner = item.getItineraryBanner()) != null && (analytics = itineraryBanner.getAnalytics()) != null && (events = analytics.getEvents()) != null) {
            linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_EVENTS, events);
        }
        linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, "MyDay");
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        if (item != null) {
            long analyticsDate = item.getAnalyticsDate();
            linkedHashMap.put("search.windowdays", String.valueOf(getAnalyticsUtils().determineSearchWindowDays$recommender_lib_release(analyticsDate)));
            linkedHashMap.put("search.date", getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(analyticsDate)));
        }
        return linkedHashMap;
    }

    private final void setBannerContent(ViewHolder holder, final ViewType item) {
        String titleColor;
        String backgroundGradientStartColor;
        String ctaColor;
        ItineraryBannerData itineraryBanner;
        ItineraryBannerData itineraryBanner2;
        ItineraryBannerData itineraryBanner3;
        ItineraryBannerData itineraryBanner4;
        String backgroundGradientEndColor;
        ItineraryBannerData itineraryBanner5;
        ItineraryBannerData itineraryBanner6;
        ItineraryBannerData itineraryBanner7;
        ItineraryBannerData itineraryBanner8;
        ItineraryBannerData itineraryBanner9;
        ItineraryBannerData itineraryBanner10;
        String group = null;
        String title = (item == null || (itineraryBanner10 = item.getItineraryBanner()) == null) ? null : itineraryBanner10.getTitle();
        String ctaTitle = (item == null || (itineraryBanner9 = item.getItineraryBanner()) == null) ? null : itineraryBanner9.getCtaTitle();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (item == null || (itineraryBanner8 = item.getItineraryBanner()) == null) ? null : itineraryBanner8.getDeeplink();
        ConstraintLayout constraintLayout = holder.getBinding().bannerContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "bannerContainer");
        final Map<String, String> analytics = getAnalytics(item);
        if (item == null || (itineraryBanner7 = item.getItineraryBanner()) == null || (titleColor = itineraryBanner7.getTitleColor()) == null) {
            titleColor = null;
        } else if (titleColor.length() == 0) {
            titleColor = "#00233C";
        }
        TextView textView = holder.getBinding().bannerTitle;
        textView.setText(title);
        textView.setTextColor(Color.parseColor(titleColor));
        String imageUrl = RecommenderImageUtils.Companion.getImageUrl((item == null || (itineraryBanner6 = item.getItineraryBanner()) == null) ? null : itineraryBanner6.getImage(), this.context);
        if (imageUrl != null) {
            PicassoUtils picassoUtils = getPicassoUtils();
            ImageView imageView = holder.getBinding().bannerLogo;
            Intrinsics.checkNotNullExpressionValue(imageView, "bannerLogo");
            picassoUtils.loadImage(imageUrl, imageView, null);
            holder.getBinding().bannerLogo.setVisibility(0);
        } else {
            holder.getBinding().bannerLogo.setVisibility(8);
        }
        String str = "#FFFFFF";
        if (item == null || (itineraryBanner5 = item.getItineraryBanner()) == null || (backgroundGradientStartColor = itineraryBanner5.getBackgroundGradientStartColor()) == null) {
            backgroundGradientStartColor = null;
        } else if (backgroundGradientStartColor.length() == 0) {
            backgroundGradientStartColor = "#FFFFFF";
        }
        if (item == null || (itineraryBanner4 = item.getItineraryBanner()) == null || (backgroundGradientEndColor = itineraryBanner4.getBackgroundGradientEndColor()) == null) {
            str = null;
        } else if (backgroundGradientEndColor.length() != 0) {
            str = backgroundGradientEndColor;
        }
        try {
            constraintLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.parseColor(backgroundGradientStartColor), Color.parseColor(str)}));
        } catch (Exception unused) {
        }
        ((RecyclerView.g0) holder).itemView.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", title + ". " + ctaTitle))));
        if (item == null || (itineraryBanner3 = item.getItineraryBanner()) == null || (ctaColor = itineraryBanner3.getCtaColor()) == null) {
            ctaColor = null;
        } else if (ctaColor.length() == 0) {
            ctaColor = "#0079BC";
        }
        if (ctaColor == null) {
            ctaColor = "";
        }
        String str2 = (String) objectRef.element;
        if (str2 != null) {
            if (item != null && (itineraryBanner2 = item.getItineraryBanner()) != null) {
                group = itineraryBanner2.getGroup();
            }
            if (Intrinsics.areEqual(group, "ParkHopper")) {
                RecommenderThemer recommenderThemer = getRecommenderThemer();
                String selectedDate = item.getSelectedDate();
                if (selectedDate == null) {
                    selectedDate = "";
                }
                String themedString = recommenderThemer.getThemedString(str2, MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.DATE, selectedDate)));
                String string = getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLinkParkIdParam);
                String selectedParkId = item.getSelectedParkId();
                group = ((Object) themedString) + "&" + string + ScanAndGoConstantsKt.EQUALS_CHARACTER + (selectedParkId != null ? selectedParkId : "");
                String analyticsEntitlements = item.getAnalyticsEntitlements();
                if (analyticsEntitlements != null) {
                    group = ((Object) group) + "&itineraryAnalyticsEntitlements=" + analyticsEntitlements;
                }
            } else {
                group = str2;
            }
        }
        objectRef.element = group;
        Action.MethodCall methodCall = new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.common.g
            public final Object invoke() {
                return RecommenderBannersAdapter.setBannerContent$lambda$8(this.a, item, analytics, objectRef);
            }
        });
        ActionsView actionsView = holder.getBinding().bannerActionsView;
        Intrinsics.checkNotNullExpressionValue(actionsView, "bannerActionsView");
        ActionsView.setActions$default(actionsView, (CTA) null, new CTA(new Text(String.valueOf(ctaTitle), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), methodCall, analytics, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null), this, false, false, 24, (Object) null);
        holder.getBinding().bannerActionsView.setSecondaryButtonColor(ctaColor);
        if (item != null && (itineraryBanner = item.getItineraryBanner()) != null && itineraryBanner.getCtaIsUnderlined()) {
            holder.getBinding().bannerActionsView.applySecondaryButtonStyle(h0.underlined);
        }
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommenderBannersAdapter.setBannerContent$lambda$9(this.a, item, analytics, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBannerContent$lambda$8(RecommenderBannersAdapter recommenderBannersAdapter, ViewType viewType, Map map, Ref.ObjectRef objectRef) {
        ItineraryBannerData itineraryBanner;
        ItineraryAnalytics.trackBannerSelect$default(recommenderBannersAdapter.getItineraryAnalytics(), viewType != null ? viewType.getUiRecommenderItems() : null, map, (viewType == null || (itineraryBanner = viewType.getItineraryBanner()) == null) ? null : itineraryBanner.getGroup(), (Long) null, 8, (Object) null);
        ItineraryActions itineraryActions = recommenderBannersAdapter.itineraryActions;
        String str = (String) objectRef.element;
        itineraryActions.navigateTo(str != null ? new DeepLinkNavigationEntry.b(str).k() : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBannerContent$lambda$9(RecommenderBannersAdapter recommenderBannersAdapter, ViewType viewType, Map map, Ref.ObjectRef objectRef, View view) {
        ItineraryBannerData itineraryBanner;
        recommenderBannersAdapter.getItineraryAnalytics().trackBannerSelect(viewType != null ? viewType.getUiRecommenderItems() : null, map, (viewType == null || (itineraryBanner = viewType.getItineraryBanner()) == null) ? null : itineraryBanner.getGroup(), viewType != null ? Long.valueOf(viewType.getAnalyticsDate()) : null);
        Object obj = objectRef.element;
        String str = (String) obj;
        if (str != null) {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b((String) obj);
            if (StringsKt.startsWith(str, "http", true)) {
                bVar.l();
            }
            recommenderBannersAdapter.itineraryActions.navigateTo(bVar.k());
        }
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @NotNull
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final OldOnboardingViewModel getViewModel() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            return oldOnboardingViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setViewModel(@NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "<set-?>");
        this.viewModel = oldOnboardingViewModel;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Function0 method;
        Intrinsics.checkNotNullParameter(action, "action");
        Action.MethodCall methodCall = action instanceof Action.MethodCall ? (Action.MethodCall) action : null;
        if (methodCall == null || (method = methodCall.getMethod()) == null) {
            return;
        }
        method.invoke();
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryBannerBinding itineraryBannerBindingInflate = ItineraryBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryBannerBindingInflate, "inflate(...)");
        return new ViewHolder(itineraryBannerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @Nullable ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        setBannerContent(holder, item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010$\u001a\u00020\u000eH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0001H\u0016J\u0010\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0001H\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0086\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u000eHÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "itineraryBanner", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "selectedParkName", "", "selectedParkId", "selectedDate", "uiRecommenderItems", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "analyticsDate", "", "analyticsOrder", "", "analyticsPartyMakeup", "analyticsStatus", "analyticsEntitlements", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItineraryBanner", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "getSelectedParkName", "()Ljava/lang/String;", "getSelectedParkId", "getSelectedDate", "getUiRecommenderItems", "()Ljava/util/List;", "getAnalyticsDate", "()J", "getAnalyticsOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAnalyticsPartyMakeup", "getAnalyticsStatus", "getAnalyticsEntitlements", "getViewType", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter$ViewType;", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;
        private final long analyticsDate;

        @Nullable
        private final String analyticsEntitlements;

        @Nullable
        private final Integer analyticsOrder;

        @Nullable
        private final String analyticsPartyMakeup;

        @Nullable
        private final String analyticsStatus;

        @NotNull
        private final ItineraryBannerData itineraryBanner;

        @Nullable
        private final String selectedDate;

        @Nullable
        private final String selectedParkId;

        @Nullable
        private final String selectedParkName;

        @NotNull
        private final List<UIRecommenderItem> uiRecommenderItems;

        public ViewType(@NotNull ItineraryBannerData itineraryBannerData, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<? extends UIRecommenderItem> list, long j, @Nullable Integer num, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            Intrinsics.checkNotNullParameter(itineraryBannerData, "itineraryBanner");
            Intrinsics.checkNotNullParameter(list, "uiRecommenderItems");
            this.itineraryBanner = itineraryBannerData;
            this.selectedParkName = str;
            this.selectedParkId = str2;
            this.selectedDate = str3;
            this.uiRecommenderItems = list;
            this.analyticsDate = j;
            this.analyticsOrder = num;
            this.analyticsPartyMakeup = str4;
            this.analyticsStatus = str5;
            this.analyticsEntitlements = str6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewType copy$default(ViewType viewType, ItineraryBannerData itineraryBannerData, String str, String str2, String str3, List list, long j, Integer num, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                itineraryBannerData = viewType.itineraryBanner;
            }
            if ((i & 2) != 0) {
                str = viewType.selectedParkName;
            }
            if ((i & 4) != 0) {
                str2 = viewType.selectedParkId;
            }
            if ((i & 8) != 0) {
                str3 = viewType.selectedDate;
            }
            if ((i & 16) != 0) {
                list = viewType.uiRecommenderItems;
            }
            if ((i & 32) != 0) {
                j = viewType.analyticsDate;
            }
            if ((i & 64) != 0) {
                num = viewType.analyticsOrder;
            }
            if ((i & 128) != 0) {
                str4 = viewType.analyticsPartyMakeup;
            }
            if ((i & 256) != 0) {
                str5 = viewType.analyticsStatus;
            }
            if ((i & 512) != 0) {
                str6 = viewType.analyticsEntitlements;
            }
            long j2 = j;
            String str7 = str3;
            List list2 = list;
            String str8 = str2;
            return viewType.copy(itineraryBannerData, str, str8, str7, list2, j2, num, str4, str5, str6);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryBannerData getItineraryBanner() {
            return this.itineraryBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getAnalyticsEntitlements() {
            return this.analyticsEntitlements;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSelectedParkName() {
            return this.selectedParkName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSelectedDate() {
            return this.selectedDate;
        }

        @NotNull
        public final List<UIRecommenderItem> component5() {
            return this.uiRecommenderItems;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getAnalyticsDate() {
            return this.analyticsDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getAnalyticsOrder() {
            return this.analyticsOrder;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getAnalyticsPartyMakeup() {
            return this.analyticsPartyMakeup;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getAnalyticsStatus() {
            return this.analyticsStatus;
        }

        @NotNull
        public final ViewType copy(@NotNull ItineraryBannerData itineraryBanner, @Nullable String selectedParkName, @Nullable String selectedParkId, @Nullable String selectedDate, @NotNull List<? extends UIRecommenderItem> uiRecommenderItems, long analyticsDate, @Nullable Integer analyticsOrder, @Nullable String analyticsPartyMakeup, @Nullable String analyticsStatus, @Nullable String analyticsEntitlements) {
            Intrinsics.checkNotNullParameter(itineraryBanner, "itineraryBanner");
            Intrinsics.checkNotNullParameter(uiRecommenderItems, "uiRecommenderItems");
            return new ViewType(itineraryBanner, selectedParkName, selectedParkId, selectedDate, uiRecommenderItems, analyticsDate, analyticsOrder, analyticsPartyMakeup, analyticsStatus, analyticsEntitlements);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.areEqual(this.itineraryBanner, viewType.itineraryBanner) && Intrinsics.areEqual(this.selectedParkName, viewType.selectedParkName) && Intrinsics.areEqual(this.selectedParkId, viewType.selectedParkId) && Intrinsics.areEqual(this.selectedDate, viewType.selectedDate) && Intrinsics.areEqual(this.uiRecommenderItems, viewType.uiRecommenderItems) && this.analyticsDate == viewType.analyticsDate && Intrinsics.areEqual(this.analyticsOrder, viewType.analyticsOrder) && Intrinsics.areEqual(this.analyticsPartyMakeup, viewType.analyticsPartyMakeup) && Intrinsics.areEqual(this.analyticsStatus, viewType.analyticsStatus) && Intrinsics.areEqual(this.analyticsEntitlements, viewType.analyticsEntitlements);
        }

        public final long getAnalyticsDate() {
            return this.analyticsDate;
        }

        @Nullable
        public final String getAnalyticsEntitlements() {
            return this.analyticsEntitlements;
        }

        @Nullable
        public final Integer getAnalyticsOrder() {
            return this.analyticsOrder;
        }

        @Nullable
        public final String getAnalyticsPartyMakeup() {
            return this.analyticsPartyMakeup;
        }

        @Nullable
        public final String getAnalyticsStatus() {
            return this.analyticsStatus;
        }

        @NotNull
        public final ItineraryBannerData getItineraryBanner() {
            return this.itineraryBanner;
        }

        @Nullable
        public final String getSelectedDate() {
            return this.selectedDate;
        }

        @Nullable
        public final String getSelectedParkId() {
            return this.selectedParkId;
        }

        @Nullable
        public final String getSelectedParkName() {
            return this.selectedParkName;
        }

        @NotNull
        public final List<UIRecommenderItem> getUiRecommenderItems() {
            return this.uiRecommenderItems;
        }

        public int getViewType() {
            return RecommenderBannersAdapter.VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = this.itineraryBanner.hashCode() * 31;
            String str = this.selectedParkName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.selectedParkId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.selectedDate;
            int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uiRecommenderItems.hashCode()) * 31) + Long.hashCode(this.analyticsDate)) * 31;
            Integer num = this.analyticsOrder;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            String str4 = this.analyticsPartyMakeup;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.analyticsStatus;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.analyticsEntitlements;
            return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ViewType;
        }

        @NotNull
        public String toString() {
            return "ViewType(itineraryBanner=" + this.itineraryBanner + ", selectedParkName=" + this.selectedParkName + ", selectedParkId=" + this.selectedParkId + ", selectedDate=" + this.selectedDate + ", uiRecommenderItems=" + this.uiRecommenderItems + ", analyticsDate=" + this.analyticsDate + ", analyticsOrder=" + this.analyticsOrder + ", analyticsPartyMakeup=" + this.analyticsPartyMakeup + ", analyticsStatus=" + this.analyticsStatus + ", analyticsEntitlements=" + this.analyticsEntitlements + ")";
        }

        public /* synthetic */ ViewType(ItineraryBannerData itineraryBannerData, String str, String str2, String str3, List list, long j, Integer num, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(itineraryBannerData, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, list, j, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6);
        }
    }
}
