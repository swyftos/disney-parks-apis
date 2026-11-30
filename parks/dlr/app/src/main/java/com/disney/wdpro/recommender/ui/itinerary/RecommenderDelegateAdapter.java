package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryConflictTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderIndicatorType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardBinding;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardFooterBinding;
import com.disney.wdpro.recommender.databinding.ItinerarySwapExperienceCardBinding;
import com.disney.wdpro.recommender.domain.usecases.RecommenderVQStatusUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.EAExperience;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.ParkPassTicketCount;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflict;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflictType;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.lottie.LottieFlow;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u001a\b\u0007\u0018\u0000 w2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003xywBC\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010!\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0003H\u0002¢\u0006\u0004\b(\u0010)J?\u00102\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.2\u0006\u00101\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J+\u00106\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#052\u0006\u0010*\u001a\u00020\u00032\u0006\u00104\u001a\u00020#H\u0002¢\u0006\u0004\b6\u00107Js\u0010@\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\b\u00108\u001a\u0004\u0018\u00010#2\b\u00109\u001a\u0004\u0018\u00010#2\b\u0010:\u001a\u0004\u0018\u00010#2\b\u0010;\u001a\u0004\u0018\u00010#2\b\u0010<\u001a\u0004\u0018\u00010#2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u00101\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010?\u001a\u00020/H\u0002¢\u0006\u0004\b@\u0010AJ'\u0010F\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ!\u0010J\u001a\u00020#2\b\u0010H\u001a\u0004\u0018\u00010#2\u0006\u0010I\u001a\u00020#H\u0002¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0000¢\u0006\u0004\bL\u0010MJ\u0015\u0010P\u001a\u00020\u00002\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00022\u0006\u0010R\u001a\u00020,H\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0003H\u0016¢\u0006\u0004\bU\u0010VJ!\u0010\\\u001a\u00020\u0017*\u00020W2\u0006\u0010Y\u001a\u00020X2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J-\u0010b\u001a\u00020\u00172\u0006\u0010_\u001a\u00020^2\u0014\u0010a\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010gR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010hR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010iR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010jR\u0016\u0010k\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010mR\u0018\u0010n\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0015\u0010t\u001a\u00020Z*\u00020Z8F¢\u0006\u0006\u001a\u0004\br\u0010sR\u0015\u0010v\u001a\u00020Z*\u00020Z8F¢\u0006\u0006\u001a\u0004\bu\u0010s¨\u0006z"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "subMenuAnalytics", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "recommenderVQStatusUseCase", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;Landroid/content/SharedPreferences;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;)V", "Landroidx/cardview/widget/CardView;", "cardView", "", "addRecommendationItemCorners", "(Landroidx/cardview/widget/CardView;)V", "", "isBooked", "()Z", "Landroid/widget/TextView;", "labelTextView", "Landroid/view/View;", "tagBackgroundContainer", "setupExistingPlanTag", "(Landroid/widget/TextView;Landroid/view/View;)V", "", "id", "getParkNameFromId", "(Ljava/lang/String;)Ljava/lang/String;", "uiRecommenderItem", "verifyTicketsForAllDLRParks", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Z", ScanAndGoApiPathConstants.PATH_ITEM, "holder", "Landroid/view/ViewGroup;", "container", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "statuses", "showDivider", "addStatuses", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;Landroid/view/ViewGroup;Ljava/util/List;Z)V", ServicesConstants.VALUE, "", "analyticsLog", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;)Ljava/util/Map;", "icon", "iconColor", "bgColor", "text", "promptText", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "ctaDeeplink", "statusInfo", "addStatus", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;ZLcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;)V", "isAccessibilityEnabled", "footerLayout", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "checkAccessibilityAddActionToFooter", "(ZLandroid/view/View;Lcom/disney/wdpro/support/dashboard/CTA;)V", "currentIcon", "footerText", "determineFooterAccessibility", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "setForSwapCard", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "withItineraryActions", "(Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "context", "", "color", "tint", "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;I)V", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "useSwapCardBinding", "Z", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "menuAccessibilityTraversalAfterId", "Ljava/lang/Integer;", "statusAccessibilityString", "Ljava/lang/String;", "getDp", "(I)I", "dp", "getPx", "px", "Companion", "RecommenderItemViewHolder", "CardViewUtil", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderDelegateAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,848:1\n28#2,12:849\n1617#3,9:861\n1869#3:870\n1870#3:872\n1626#3:873\n1761#3,3:875\n1869#3,2:878\n1869#3,2:880\n1#4:871\n1#4:874\n13805#5,2:882\n*S KotlinDebug\n*F\n+ 1 RecommenderDelegateAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter\n*L\n293#1:849,12\n336#1:861,9\n336#1:870\n336#1:872\n336#1:873\n391#1:875,3\n435#1:878,2\n474#1:880,2\n336#1:871\n730#1:882,2\n*E\n"})
public final class RecommenderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<RecommenderItemViewHolder, UIRecommenderItem>, ActionHandler {

    @NotNull
    private static final String STAND_BY_SUFFIX = "standby";

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private ItineraryActions itineraryActions;

    @Nullable
    private Integer menuAccessibilityTraversalAfterId;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final RecommenderVQStatusUseCase recommenderVQStatusUseCase;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private String statusAccessibilityString;

    @NotNull
    private final SubMenuAnalytics subMenuAnalytics;

    @NotNull
    private final RecommenderThemer themer;
    private boolean useSwapCardBinding;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$CardViewUtil;", "", "<init>", "()V", "gradientDrawable", "Landroid/graphics/drawable/GradientDrawable;", "getLeftSideGradients", "", "", "context", "Landroid/content/Context;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CardViewUtil {
        private static GradientDrawable gradientDrawable;

        @NotNull
        public static final CardViewUtil INSTANCE = new CardViewUtil();
        public static final int $stable = 8;

        private CardViewUtil() {
        }

        @NotNull
        public final List<String> getLeftSideGradients(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = "#" + Integer.toHexString(androidx.core.content.a.getColor(context, R.color.recommender_bg_gradient_top));
            String str2 = "#" + Integer.toHexString(androidx.core.content.a.getColor(context, R.color.recommender_bg_gradient_bottom));
            return CollectionsKt.mutableListOf(new String[]{str, str2, str2, str2});
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\rR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter$RecommenderItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/viewholder/ItineraryRecommenderItemViewHolder;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "", "Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow$LottieFlowListener;", "Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "swapExperienceCardBinding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;)V", "", "viewAttached", "()V", "viewDetached", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "lottieLoadingFinished", "lottieLoadingFailed", "Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;", "setBinding", "(Lcom/disney/wdpro/recommender/databinding/ItineraryItemCardBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "getSwapExperienceCardBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;", "setSwapExperienceCardBinding", "(Lcom/disney/wdpro/recommender/databinding/ItinerarySwapExperienceCardBinding;)V", "Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow;", "animationFlow", "Lcom/disney/wdpro/recommender/ui/lottie/LottieFlow;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class RecommenderItemViewHolder extends ItineraryRecommenderItemViewHolder<UIRecommenderItem> implements LottieFlow.LottieFlowListener {
        public static final int $stable = 8;

        @Nullable
        private LottieFlow animationFlow;

        @Nullable
        private ItineraryItemCardBinding binding;

        @Nullable
        private ItinerarySwapExperienceCardBinding swapExperienceCardBinding;

        public RecommenderItemViewHolder(@Nullable ItineraryItemCardBinding itineraryItemCardBinding, @Nullable ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBinding) {
            super(itineraryItemCardBinding, itinerarySwapExperienceCardBinding);
            this.binding = itineraryItemCardBinding;
            this.swapExperienceCardBinding = itinerarySwapExperienceCardBinding;
        }

        @NotNull
        public AnimatedImageView getAnimatedImageView() {
            return get_animatedImageView();
        }

        @NotNull
        public String getAnimationSectionKey() {
            return "";
        }

        @Nullable
        public String getAnimationUrl() {
            UIRecommenderItem uIRecommenderItem = get_itineraryItem();
            Intrinsics.checkNotNull(uIRecommenderItem);
            return uIRecommenderItem.getSquareAnimationUrl();
        }

        @Override // com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder
        @Nullable
        public ItineraryItemCardBinding getBinding() {
            return this.binding;
        }

        @Override // com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder
        @Nullable
        public ItinerarySwapExperienceCardBinding getSwapExperienceCardBinding() {
            return this.swapExperienceCardBinding;
        }

        @Override // com.disney.wdpro.recommender.ui.lottie.LottieFlow.LottieFlowListener
        public void lottieLoadingFailed() {
        }

        @Override // com.disney.wdpro.recommender.ui.lottie.LottieFlow.LottieFlowListener
        public void lottieLoadingFinished() {
        }

        @Override // com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder
        public void setBinding(@Nullable ItineraryItemCardBinding itineraryItemCardBinding) {
            this.binding = itineraryItemCardBinding;
        }

        @Override // com.disney.wdpro.recommender.ui.viewholder.ItineraryRecommenderItemViewHolder
        public void setSwapExperienceCardBinding(@Nullable ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBinding) {
            this.swapExperienceCardBinding = itinerarySwapExperienceCardBinding;
        }

        public final void viewAttached() {
            LottieFlow lottieFlow = this.animationFlow;
            if (lottieFlow != null) {
                lottieFlow.setListener(this);
            }
            LottieFlow lottieFlow2 = this.animationFlow;
            if (lottieFlow2 != null) {
                LottieFlow.start$default(lottieFlow2, false, 1, null);
            }
        }

        public final void viewDetached() {
            LottieFlow lottieFlow = this.animationFlow;
            if (lottieFlow != null) {
                lottieFlow.pause();
            }
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderIndicatorType.values().length];
            try {
                iArr[RecommenderIndicatorType.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderIndicatorType.TIPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderIndicatorType.FNF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderIndicatorType.FNF_PARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderIndicatorType.DFM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderDelegateAdapter(@NotNull RecommenderThemer recommenderThemer, @NotNull PicassoUtils picassoUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull SubMenuAnalytics subMenuAnalytics, @Named("disney_shared_prefs") @NotNull SharedPreferences sharedPreferences, @NotNull AnalyticsUtils analyticsUtils, @NotNull RecommenderVQStatusUseCase recommenderVQStatusUseCase) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(subMenuAnalytics, "subMenuAnalytics");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(recommenderVQStatusUseCase, "recommenderVQStatusUseCase");
        this.themer = recommenderThemer;
        this.picassoUtils = picassoUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.subMenuAnalytics = subMenuAnalytics;
        this.sharedPreferences = sharedPreferences;
        this.analyticsUtils = analyticsUtils;
        this.recommenderVQStatusUseCase = recommenderVQStatusUseCase;
        this.statusAccessibilityString = "";
    }

    private final void addRecommendationItemCorners(final CardView cardView) {
        final float dimension = cardView.getContext().getResources().getDimension(R.dimen.recommender_itinerary_item_card_corner);
        cardView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter$addRecommendationItemCorners$1$outlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, cardView.getWidth() + ((int) dimension), cardView.getHeight(), dimension);
                }
            }
        });
        cardView.setClipToOutline(true);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x015e  */
    private final void addStatus(RecommenderItemViewHolder holder, ViewGroup container, String icon, String iconColor, String bgColor, String text, String promptText, DeepLinkNavigationEntry ctaDeeplink, boolean showDivider, final UIRecommenderItem item, UIRecommenderItem.StatusInfo statusInfo) {
        final ItineraryItemCardFooterBinding itineraryItemCardFooterBinding;
        int i;
        int i2;
        boolean z;
        String str;
        V3ItineraryItemConflict conflict;
        String conflictType;
        ItineraryItemCardFooterBinding itineraryItemCardFooterBinding2;
        String id;
        String str2;
        DateTimeRange nextAvailableReturnTime;
        EAExperience upsell;
        DateTimeRange nextAvailableReturnTime2;
        NextAvailEAExperience nextAvailEA;
        NextAvailEAExperience nextAvailEA2;
        EAExperience upsell2;
        String str3 = text;
        container.setVisibility(0);
        ItineraryItemCardFooterBinding itineraryItemCardFooterBindingInflate = ItineraryItemCardFooterBinding.inflate(LayoutInflater.from(holder.getItineraryFooterContainer().getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(itineraryItemCardFooterBindingInflate, "inflate(...)");
        itineraryItemCardFooterBindingInflate.footerLayout.setId(View.generateViewId());
        if (icon == null || icon.length() == 0) {
            itineraryItemCardFooterBindingInflate.itineraryFooterIcon.setVisibility(8);
        } else {
            itineraryItemCardFooterBindingInflate.itineraryFooterIcon.setText(icon);
            itineraryItemCardFooterBindingInflate.itineraryFooterIcon.setVisibility(0);
        }
        if (iconColor != null) {
            itineraryItemCardFooterBindingInflate.itineraryFooterIcon.setTextColor(Color.parseColor(iconColor));
        }
        if (bgColor != null) {
            itineraryItemCardFooterBindingInflate.itineraryFooterIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(bgColor)));
        }
        itineraryItemCardFooterBindingInflate.itineraryFooterText.setText(str3);
        ViewGroup.LayoutParams layoutParams = itineraryItemCardFooterBindingInflate.footerLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (!showDivider || container.getChildCount() <= 1) {
            marginLayoutParams.topMargin = ((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelSize(R.dimen.recommender_footer_top_margin);
            itineraryItemCardFooterBindingInflate.footerDivider.setVisibility(8);
        } else {
            marginLayoutParams.topMargin = ((RecyclerView.g0) holder).itemView.getResources().getDimensionPixelSize(R.dimen.recommender_footer_divider_top_margin);
            itineraryItemCardFooterBindingInflate.footerDivider.setVisibility(0);
        }
        itineraryItemCardFooterBindingInflate.footerLayout.setLayoutParams(marginLayoutParams);
        if (promptText == null || StringsKt.isBlank(promptText)) {
            itineraryItemCardFooterBinding = itineraryItemCardFooterBindingInflate;
            LinearLayout linearLayout = itineraryItemCardFooterBinding.footerLayout;
            if (str3 == null) {
                str3 = "";
            }
            linearLayout.setContentDescription(determineFooterAccessibility(icon, str3));
            i = 0;
            itineraryItemCardFooterBinding.getRoot().setEnabled(false);
            itineraryItemCardFooterBinding.footerLayout.setClickable(false);
            i2 = 8;
            itineraryItemCardFooterBinding.itineraryFooterAction.setVisibility(8);
        } else {
            itineraryItemCardFooterBindingInflate.itineraryFooterAction.setVisibility(0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("link.type", "AlertCTA:" + promptText);
            Map analyticsContext = item.getAnalyticsContext();
            if (analyticsContext != null) {
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, "MyDay");
                linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, analyticsContext.getOrDefault(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, ""));
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, analyticsContext.getOrDefault(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, ""));
                linkedHashMap.put("search.window", analyticsContext.getOrDefault("search.window", ""));
                linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
                linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
                ItineraryItem itineraryItem = item.getItineraryItem();
                if ((itineraryItem == null || (upsell2 = itineraryItem.getUpsell()) == null) ? false : Intrinsics.areEqual(upsell2.getHideEABookingTime(), Boolean.TRUE)) {
                    linkedHashMap.put("search.time", "ND");
                } else {
                    ItineraryItem itineraryItem2 = item.getItineraryItem();
                    if ((itineraryItem2 == null || (nextAvailEA2 = itineraryItem2.getNextAvailEA()) == null) ? false : Intrinsics.areEqual(nextAvailEA2.getHideNextAvailEABookingTime(), Boolean.TRUE)) {
                        linkedHashMap.put("search.time", "ND");
                    } else {
                        linkedHashMap.put("search.time", analyticsContext.getOrDefault("search.time", ""));
                    }
                }
                linkedHashMap.put("discovery.source", analyticsContext.getOrDefault("discovery.source", ""));
                linkedHashMap.put("user.alert", analyticsContext.getOrDefault("user.alert", ""));
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, analyticsContext.getOrDefault(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, ""));
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, analyticsContext.getOrDefault(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, ""));
                linkedHashMap.put("flow.name", "Genie_Itinerary");
                String onlyLLsList1$recommender_lib_release = (String) analyticsContext.get("s.list1");
                if (onlyLLsList1$recommender_lib_release != null) {
                    RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
                    if (companion.isGeniePlusFooter(statusInfo, this.themer)) {
                        onlyLLsList1$recommender_lib_release = this.analyticsUtils.getOnlyGeniePlusSList1$recommender_lib_release(onlyLLsList1$recommender_lib_release);
                    } else if (companion.isLLFooter(statusInfo)) {
                        onlyLLsList1$recommender_lib_release = this.analyticsUtils.getOnlyLLsList1$recommender_lib_release(onlyLLsList1$recommender_lib_release);
                    }
                    linkedHashMap.put("s.list1", onlyLLsList1$recommender_lib_release);
                }
                String onlyLLProductString$recommender_lib_release = (String) analyticsContext.get(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS);
                if (onlyLLProductString$recommender_lib_release != null) {
                    RecommenderItineraryUtils.Companion companion2 = RecommenderItineraryUtils.Companion;
                    if (companion2.isGeniePlusFooter(statusInfo, this.themer)) {
                        String onlyGeniePlusProductString$recommender_lib_release = this.analyticsUtils.getOnlyGeniePlusProductString$recommender_lib_release(onlyLLProductString$recommender_lib_release);
                        ItineraryItem itineraryItem3 = item.getItineraryItem();
                        if ((itineraryItem3 == null || (nextAvailEA = itineraryItem3.getNextAvailEA()) == null) ? false : Intrinsics.areEqual(nextAvailEA.getHideNextAvailEABookingTime(), Boolean.TRUE)) {
                            onlyGeniePlusProductString$recommender_lib_release = StringsKt.substringBeforeLast$default(onlyGeniePlusProductString$recommender_lib_release, "eVar101=", (String) null, 2, (Object) null) + "eVar101=ND";
                        }
                        onlyLLProductString$recommender_lib_release = onlyGeniePlusProductString$recommender_lib_release;
                    } else {
                        if (companion2.isLLFooter(statusInfo)) {
                            onlyLLProductString$recommender_lib_release = this.analyticsUtils.getOnlyLLProductString$recommender_lib_release(onlyLLProductString$recommender_lib_release);
                            ItineraryItem itineraryItem4 = item.getItineraryItem();
                            if (((itineraryItem4 == null || (upsell = itineraryItem4.getUpsell()) == null || (nextAvailableReturnTime2 = upsell.getNextAvailableReturnTime()) == null) ? null : nextAvailableReturnTime2.getStartTime()) != null) {
                                z = false;
                                if (!StringsKt.contains$default(onlyLLProductString$recommender_lib_release, "|eVar101=", false, 2, (Object) null)) {
                                    String str4 = onlyLLProductString$recommender_lib_release + "|eVar101=";
                                    EAExperience upsell3 = item.getItineraryItem().getUpsell();
                                    if (upsell3 != null ? Intrinsics.areEqual(upsell3.getHideEABookingTime(), Boolean.TRUE) : false) {
                                        str2 = str4 + "ND";
                                    } else {
                                        String startTime = (upsell3 == null || (nextAvailableReturnTime = upsell3.getNextAvailableReturnTime()) == null) ? null : nextAvailableReturnTime.getStartTime();
                                        str2 = str4 + "Return time: " + (startTime != null ? startTime : "");
                                    }
                                    onlyLLProductString$recommender_lib_release = str2;
                                }
                            }
                        }
                        linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, onlyLLProductString$recommender_lib_release);
                    }
                    z = false;
                    linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, onlyLLProductString$recommender_lib_release);
                } else {
                    z = false;
                }
                String strReplace$default = (String) analyticsContext.get("contentid");
                if (strReplace$default != null) {
                    RecommenderItineraryUtils.Companion companion3 = RecommenderItineraryUtils.Companion;
                    if (companion3.isGeniePlusFooter(statusInfo, this.themer) || companion3.isLLFooter(statusInfo)) {
                        String userAlertAnalyticsType = statusInfo.getUserAlertAnalyticsType();
                        if (userAlertAnalyticsType == null) {
                            userAlertAnalyticsType = STAND_BY_SUFFIX;
                        }
                        strReplace$default = StringsKt.replace$default(strReplace$default, STAND_BY_SUFFIX, userAlertAnalyticsType, false, 4, (Object) null);
                    }
                    linkedHashMap.put("contentid", strReplace$default);
                }
            } else {
                z = false;
            }
            ItineraryItem itineraryItem5 = item.getItineraryItem();
            if (itineraryItem5 != null && (id = itineraryItem5.getId()) != null) {
            }
            boolean zW = com.disney.wdpro.support.util.b.r(itineraryItemCardFooterBindingInflate.footerLayout.getContext()).w();
            ItineraryItem itineraryItem6 = item.getItineraryItem();
            if (itineraryItem6 == null || (conflict = itineraryItem6.getConflict()) == null || (conflictType = conflict.getConflictType()) == null) {
                str = promptText;
                CTA cta = new CTA(new Text(promptText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(String.valueOf(ctaDeeplink != null ? (Uri) ctaDeeplink.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), linkedHashMap, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
                LinearLayout linearLayout2 = itineraryItemCardFooterBindingInflate.footerLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "footerLayout");
                checkAccessibilityAddActionToFooter(zW, linearLayout2, cta);
                ActionsView actionsView = itineraryItemCardFooterBindingInflate.itineraryFooterAction;
                Intrinsics.checkNotNullExpressionValue(actionsView, "itineraryFooterAction");
                itineraryItemCardFooterBinding = itineraryItemCardFooterBindingInflate;
                ActionsView.setActions$default(actionsView, (CTA) null, cta, this, false, false, 24, (Object) null);
            } else {
                ItineraryConflictTypeData itineraryConflictType = this.themer.getItineraryConflictType(conflictType);
                if (Intrinsics.areEqual(itineraryConflictType != null ? itineraryConflictType.getConflictType() : null, V3ItineraryItemConflictType.PROMPT_GUEST.getValue()) && Intrinsics.areEqual(itineraryConflictType.getConflictCTAMessage(), promptText)) {
                    CTA cta2 = new CTA(new Text(promptText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.q
                        public final Object invoke() {
                            return RecommenderDelegateAdapter.addStatus$lambda$4$0(item, this);
                        }
                    }), linkedHashMap, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
                    LinearLayout linearLayout3 = itineraryItemCardFooterBindingInflate.footerLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout3, "footerLayout");
                    checkAccessibilityAddActionToFooter(zW, linearLayout3, cta2);
                    ActionsView actionsView2 = itineraryItemCardFooterBindingInflate.itineraryFooterAction;
                    Intrinsics.checkNotNullExpressionValue(actionsView2, "itineraryFooterAction");
                    itineraryItemCardFooterBinding2 = itineraryItemCardFooterBindingInflate;
                    ActionsView.setActions$default(actionsView2, (CTA) null, cta2, this, false, false, 24, (Object) null);
                } else {
                    CTA cta3 = new CTA(new Text(promptText, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(String.valueOf(ctaDeeplink != null ? (Uri) ctaDeeplink.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), linkedHashMap, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
                    LinearLayout linearLayout4 = itineraryItemCardFooterBindingInflate.footerLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout4, "footerLayout");
                    checkAccessibilityAddActionToFooter(zW, linearLayout4, cta3);
                    ActionsView actionsView3 = itineraryItemCardFooterBindingInflate.itineraryFooterAction;
                    Intrinsics.checkNotNullExpressionValue(actionsView3, "itineraryFooterAction");
                    itineraryItemCardFooterBinding2 = itineraryItemCardFooterBindingInflate;
                    ActionsView.setActions$default(actionsView3, (CTA) null, cta3, this, false, false, 24, (Object) null);
                }
                itineraryItemCardFooterBinding = itineraryItemCardFooterBinding2;
                str = promptText;
            }
            itineraryItemCardFooterBinding.footerLayout.setContentDescription(this.themer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", str3 + " " + str))));
            i2 = 8;
            i = 0;
        }
        UIRecommenderItem.StatusInfo.VQStatusUi vqStatusUi = statusInfo.getVqStatusUi();
        if (vqStatusUi != null) {
            itineraryItemCardFooterBinding.itineraryFooterText.setText(vqStatusUi.getDescription());
            String icon2 = vqStatusUi.getIcon();
            if (((icon2 == null || icon2.length() == 0) ? 1 : i) == 0) {
                itineraryItemCardFooterBinding.itineraryFooterIcon.setText(vqStatusUi.getIcon());
                itineraryItemCardFooterBinding.itineraryFooterIcon.setVisibility(i);
            } else {
                itineraryItemCardFooterBinding.itineraryFooterIcon.setVisibility(i2);
            }
            final DeepLinkNavigationEntry deepLink = vqStatusUi.getDeepLink();
            if (deepLink != null) {
                itineraryItemCardFooterBinding.getRoot().setClickable(true);
                itineraryItemCardFooterBinding.itineraryFooterText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecommenderDelegateAdapter.addStatus$lambda$6$0$0(deepLink, this, view);
                    }
                });
            } else {
                new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.s
                    public final Object invoke() {
                        return RecommenderDelegateAdapter.addStatus$lambda$6$1(itineraryItemCardFooterBinding);
                    }
                };
            }
        }
        this.menuAccessibilityTraversalAfterId = Integer.valueOf(itineraryItemCardFooterBinding.footerLayout.getId());
        container.addView(itineraryItemCardFooterBinding.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addStatus$lambda$4$0(UIRecommenderItem uIRecommenderItem, RecommenderDelegateAdapter recommenderDelegateAdapter) {
        HashMap<String, ?> mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("itineraryId", uIRecommenderItem.getItineraryItem().getId()), TuplesKt.to("selectedItem", uIRecommenderItem)});
        RecommenderItemActions recommenderItemActions = recommenderDelegateAdapter.itineraryActions;
        Intrinsics.checkNotNull(recommenderItemActions, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions");
        recommenderItemActions.displaySwapExperienceDialog(mapHashMapOf);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addStatus$lambda$6$0$0(DeepLinkNavigationEntry deepLinkNavigationEntry, RecommenderDelegateAdapter recommenderDelegateAdapter, View view) {
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b((Uri) deepLinkNavigationEntry.getTarget()).k();
        ItineraryActions itineraryActions = recommenderDelegateAdapter.itineraryActions;
        if (itineraryActions != null) {
            itineraryActions.navigateTo(deepLinkNavigationEntryK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addStatus$lambda$6$1(ItineraryItemCardFooterBinding itineraryItemCardFooterBinding) {
        itineraryItemCardFooterBinding.getRoot().setClickable(false);
        return Unit.INSTANCE;
    }

    private final void addStatuses(UIRecommenderItem item, RecommenderItemViewHolder holder, ViewGroup container, List<UIRecommenderItem.StatusInfo> statuses, boolean showDivider) {
        String str;
        if (statuses != null) {
            for (UIRecommenderItem.StatusInfo statusInfo : statuses) {
                Map analyticsContext = item.getAnalyticsContext();
                if (analyticsContext != null && (str = (String) analyticsContext.get(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS)) != null) {
                }
                this.statusAccessibilityString = this.statusAccessibilityString + statusInfo.getDescription() + "\n";
                addStatus(holder, container, statusInfo.getIcon(), statusInfo.getIconColor(), statusInfo.getIconBackgroundColor(), statusInfo.getDescription(), statusInfo.getPrompt(), statusInfo.getDeepLink(), showDivider, item, statusInfo);
            }
        }
    }

    private final Map<String, String> analyticsLog(UIRecommenderItem item, String value) {
        String id;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            linkedHashMap.putAll(analyticsContext);
        }
        linkedHashMap.put("link.type", value);
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem != null && (id = itineraryItem.getId()) != null) {
        }
        ItineraryItem itineraryItem2 = item.getItineraryItem();
        if (itineraryItem2 != null) {
            itineraryItem2.getItemType();
        }
        List sListItems = item.getSListItems();
        String str = "";
        if (sListItems != null) {
            Iterator it = sListItems.iterator();
            while (it.hasNext()) {
                str = ((Object) str) + ((SList1.Builder) it.next()).build() + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE;
            }
        }
        String strReplace$default = str;
        RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
        if (companion.itemContainsGeniePlusFooter(item, this.themer)) {
            String onlyGeniePlusSList1$recommender_lib_release = this.analyticsUtils.getOnlyGeniePlusSList1$recommender_lib_release(strReplace$default);
            if (!Intrinsics.areEqual(onlyGeniePlusSList1$recommender_lib_release, strReplace$default)) {
                strReplace$default = StringsKt.replace$default(strReplace$default, onlyGeniePlusSList1$recommender_lib_release, "", false, 4, (Object) null);
            }
        } else if (companion.itemContainsLLFooter(item)) {
            String onlyLLsList1$recommender_lib_release = this.analyticsUtils.getOnlyLLsList1$recommender_lib_release(strReplace$default);
            if (!Intrinsics.areEqual(onlyLLsList1$recommender_lib_release, strReplace$default)) {
                strReplace$default = StringsKt.replace$default(strReplace$default, onlyLLsList1$recommender_lib_release, "", false, 4, (Object) null);
            }
        }
        String str2 = (String) linkedHashMap.get(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS);
        if (str2 != null) {
            String strUpdateEventsSection$recommender_lib_release = this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str2, false, true);
            if (companion.itemContainsGeniePlusFooter(item, this.themer)) {
                String onlyGeniePlusProductString$recommender_lib_release = this.analyticsUtils.getOnlyGeniePlusProductString$recommender_lib_release(str2);
                if (!Intrinsics.areEqual(onlyGeniePlusProductString$recommender_lib_release, strUpdateEventsSection$recommender_lib_release)) {
                    strUpdateEventsSection$recommender_lib_release = StringsKt.replace$default(strUpdateEventsSection$recommender_lib_release, onlyGeniePlusProductString$recommender_lib_release, "", false, 4, (Object) null);
                }
            } else if (companion.itemContainsLLFooter(item)) {
                String onlyLLProductString$recommender_lib_release = this.analyticsUtils.getOnlyLLProductString$recommender_lib_release(str2);
                if (!Intrinsics.areEqual(onlyLLProductString$recommender_lib_release, strUpdateEventsSection$recommender_lib_release)) {
                    strUpdateEventsSection$recommender_lib_release = StringsKt.replace$default(strUpdateEventsSection$recommender_lib_release, onlyLLProductString$recommender_lib_release, "", false, 4, (Object) null);
                }
            }
        }
        return linkedHashMap;
    }

    private final void checkAccessibilityAddActionToFooter(boolean isAccessibilityEnabled, View footerLayout, CTA cta) {
        if (isAccessibilityEnabled) {
            footerLayout.setClickable(true);
            com.disney.wdpro.support.extensions.a.i(footerLayout, cta, this, false, 0, 12, (Object) null);
        }
    }

    private final String determineFooterAccessibility(String currentIcon, String footerText) {
        String string = footerText;
        for (RecommenderIndicatorType recommenderIndicatorType : RecommenderIndicatorType.values()) {
            ItineraryIndicatorData itineraryIndicator = this.themer.getItineraryIndicator(recommenderIndicatorType);
            if (Intrinsics.areEqual(currentIcon, itineraryIndicator != null ? this.themer.getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString() : null)) {
                int i = WhenMappings.$EnumSwitchMapping$0[recommenderIndicatorType.ordinal()];
                if (i == 1) {
                    string = this.themer.getString(MerlinStringType.CommonAccessibilityAccessibility, MapsKt.mapOf(TuplesKt.to("text", footerText)));
                } else if (i == 2) {
                    string = this.themer.getString(MerlinStringType.CommonAccessibilityTip, MapsKt.mapOf(TuplesKt.to("text", footerText)));
                } else if (i == 3 || i == 4 || i == 5) {
                    string = this.themer.getString(MerlinStringType.CommonAccessibilityAlert, MapsKt.mapOf(TuplesKt.to("text", footerText)));
                }
            }
        }
        return string;
    }

    private final String getParkNameFromId(String id) {
        ItineraryParkHeaderData itineraryParkHeader = this.themer.getItineraryParkHeader(StringsKt.substringBefore$default(id, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null));
        if (itineraryParkHeader != null) {
            return itineraryParkHeader.getParkName();
        }
        return null;
    }

    private final boolean isBooked() {
        return (this.themer.getString(MerlinStringType.ItineraryExistingPlanBackgroundColor).length() == 0 || this.themer.getString(MerlinStringType.ItineraryExistingPlanTextColor).length() == 0 || this.themer.getString(MerlinStringType.ItineraryExistingPlanTagLabel).length() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2(UIRecommenderItem uIRecommenderItem, RecommenderDelegateAdapter recommenderDelegateAdapter) {
        ItineraryActions itineraryActions;
        Facility facility = uIRecommenderItem.getFacility();
        if (facility != null && (itineraryActions = recommenderDelegateAdapter.itineraryActions) != null) {
            itineraryActions.displayWhyThisPeekView(facility, uIRecommenderItem);
        }
        return Unit.INSTANCE;
    }

    private final void setupExistingPlanTag(TextView labelTextView, View tagBackgroundContainer) {
        Drawable background;
        int color = Color.parseColor(this.themer.getString(MerlinStringType.ItineraryExistingPlanBackgroundColor));
        int color2 = Color.parseColor(this.themer.getString(MerlinStringType.ItineraryExistingPlanTextColor));
        if (labelTextView != null) {
            labelTextView.setText(this.themer.getString(MerlinStringType.ItineraryExistingPlanTagLabel));
        }
        if (labelTextView != null) {
            labelTextView.setTextColor(color2);
        }
        if (tagBackgroundContainer == null || (background = tagBackgroundContainer.getBackground()) == null) {
            return;
        }
        Context context = tagBackgroundContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tint(background, context, color);
    }

    private final boolean verifyTicketsForAllDLRParks(UIRecommenderItem uiRecommenderItem) {
        ParkPassTicketCount parkPassTicketCount;
        ParkPassTicketCount parkPassTicketCount2;
        if (this.themer.getDestinationCode() == DestinationCode.DLR) {
            ItineraryItem itineraryItem = uiRecommenderItem.getItineraryItem();
            Integer dcaCount = null;
            Integer dlCount = (itineraryItem == null || (parkPassTicketCount2 = itineraryItem.getParkPassTicketCount()) == null) ? null : parkPassTicketCount2.getDlCount();
            ItineraryItem itineraryItem2 = uiRecommenderItem.getItineraryItem();
            if (itineraryItem2 != null && (parkPassTicketCount = itineraryItem2.getParkPassTicketCount()) != null) {
                dcaCount = parkPassTicketCount.getDcaCount();
            }
            if (dlCount != null && dlCount.intValue() > 0 && dcaCount != null && dcaCount.intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    public final int getDp(int i) {
        return (int) (i / Resources.getSystem().getDisplayMetrics().density);
    }

    public final int getPx(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public final RecommenderDelegateAdapter setForSwapCard() {
        this.useSwapCardBinding = true;
        return this;
    }

    public final void tint(@NotNull Drawable drawable, @NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        n4.a.n(drawable, i);
    }

    @NotNull
    public final RecommenderDelegateAdapter withItineraryActions(@NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.itineraryActions = itineraryActions;
        return this;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Function0 method;
        String url;
        ItineraryActions itineraryActions;
        Intrinsics.checkNotNullParameter(action, "action");
        if (analytics != null && (itineraryActions = this.itineraryActions) != null) {
            itineraryActions.trackItineraryCardClick(analytics);
        }
        Action.DeepLink deepLink = action instanceof Action.DeepLink ? (Action.DeepLink) action : null;
        if (deepLink != null && (url = deepLink.getUrl()) != null) {
            if (StringsKt.contains$default(this.themer.getString(MerlinStringType.WelcomeTipBoardDeepLink), url, false, 2, (Object) null)) {
                ItineraryActions itineraryActions2 = this.itineraryActions;
                if (itineraryActions2 != null) {
                    itineraryActions2.goToTipBoard();
                }
            } else {
                if (StringsKt.contains$default(url, "redeem", false, 2, (Object) null)) {
                    this.subMenuAnalytics.trackItineraryRedeem(analytics);
                }
                this.sharedPreferences.edit().putBoolean("recommenderExternalRefreshPlans", false).apply();
                if (StringsKt.contains$default(url, "merlin/onboarding", false, 2, (Object) null)) {
                    ItineraryActions itineraryActions3 = this.itineraryActions;
                    if (itineraryActions3 != null) {
                        itineraryActions3.navigateToOnboarding(url);
                    }
                } else {
                    DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(url).k();
                    ItineraryActions itineraryActions4 = this.itineraryActions;
                    if (itineraryActions4 != null) {
                        itineraryActions4.navigateTo(deepLinkNavigationEntryK);
                    }
                }
            }
        }
        Action.MethodCall methodCall = action instanceof Action.MethodCall ? (Action.MethodCall) action : null;
        if (methodCall == null || (method = methodCall.getMethod()) == null) {
            return;
        }
        method.invoke();
    }

    @NotNull
    public RecommenderItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        ItinerarySwapExperienceCardBinding itinerarySwapExperienceCardBindingInflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryItemCardBinding itineraryItemCardBindingInflate = null;
        if (this.useSwapCardBinding) {
            itinerarySwapExperienceCardBindingInflate = ItinerarySwapExperienceCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Group group = itinerarySwapExperienceCardBindingInflate.includes.existingPlanTagGroup;
            Intrinsics.checkNotNullExpressionValue(group, "existingPlanTagGroup");
            ViewUtils.setAsGone(group);
        } else {
            itineraryItemCardBindingInflate = ItineraryItemCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            itinerarySwapExperienceCardBindingInflate = null;
        }
        return new RecommenderItemViewHolder(itineraryItemCardBindingInflate, itinerarySwapExperienceCardBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: com.disney.wdpro.recommender.ui.viewholder.ViewHolderUtils
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: com.disney.wdpro.recommender.ui.viewholder.ViewHolderUtils
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v7 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter.RecommenderItemViewHolder r44, @org.jetbrains.annotations.NotNull com.disney.wdpro.recommender.core.model.UIRecommenderItem r45) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 2065
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter.onBindViewHolder(com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter$RecommenderItemViewHolder, com.disney.wdpro.recommender.core.model.UIRecommenderItem):void");
    }
}
