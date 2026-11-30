package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.CompletedRecommendationAlertData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContent;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.RecommenderAnalyticsConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.GeniePlusAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.di.genie_day.PamPartyOrderInfo;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.core.interfaces.CreatePartyActions;
import com.disney.wdpro.recommender.core.model.RecommenderPeekViewSubMenuInputArguments;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.RecommenderSubMenuSharedViewModel;
import com.disney.wdpro.recommender.databinding.ItinerarySubmenuPopupDialogBinding;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.ui.interfaces.PeekViewSubMenuActions;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.ktx.ItineraryItemExtensionKt;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewExpeditedAccessAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewGeniePlusFeaturesAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewPartyAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewSubMenuAdapter;
import com.disney.wdpro.recommender.ui.peek_views.genie_plus_features.PeekViewGeniePlusFeaturesItemAdapter;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.NewRelic;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Ó\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004Ô\u0001Ó\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J'\u0010\u001f\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\"\u0010#J-\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0017¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020\u000e2\u0010\u0010<\u001a\f\u0012\u0006\b\u0001\u0012\u00020;\u0018\u00010:¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020?H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u00020\u000eH\u0016¢\u0006\u0004\bJ\u0010\u0006R\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010 \u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R!\u0010²\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001a\u0010´\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010·\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R*\u0010º\u0001\u001a\u00030¹\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Á\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\b\u0010Ã\u0001R,\u0010Å\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R\u0019\u0010Ë\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Ì\u0001R\u0019\u0010Î\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001¨\u0006Õ\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment;", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewModalFragment;", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter$GeniePlusFeaturesActions;", "<init>", "()V", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY, "", "makeBundleBannerSubtitleText", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Ljava/lang/String;", "makeSubtitleText", "subtitle", "", "setSubtitle", "(Ljava/lang/String;)V", "item", "showMarkRecommendationCompleteDialog", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "subMenuType", "showRemoveExperienceDialog", "(Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;)V", "onModifyPlanClicked", "goToPamModifyMultiPassExperience", "goToPamModifySinglePassExperience", "", "Lcom/disney/wdpro/recommender/core/di/genie_day/PamPartyOrderInfo;", "partyOrders", "facilityId", "goToBWGS", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;", "getAnalyticsPassType", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "deeplink", "onSubMenuItemClick", "(Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "newState", "setState", "(Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "onGeniePlusFeatureClicked", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "navigationEntry", "navigateTo", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "", "size", "updatedPartySize", "(I)V", "getPartySizeLimit", "()I", "", "selected", "toggledSelectAll", "(Z)V", "toggledGuestSelection", "showLinkTicket", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "subMenuAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "getSubMenuAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "setSubMenuAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "geniePlusAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "getGeniePlusAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "setGeniePlusAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "gpPurchaseReminderCardContentRepository", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "getGpPurchaseReminderCardContentRepository$recommender_lib_release", "()Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "setGpPurchaseReminderCardContentRepository$recommender_lib_release", "(Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$recommender_lib_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$recommender_lib_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "orderInfoRepository", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "getOrderInfoRepository$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "setOrderInfoRepository$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "recommenderSubMenuSharedViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "getRecommenderSubMenuSharedViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "setRecommenderSubMenuSharedViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", "binding", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter;", "subMenuAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter;", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewPartyAdapter;", "viewPartyAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewPartyAdapter;", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter;", "expeditedAccessAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter;", "getExpeditedAccessAdapter", "()Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter;", "setExpeditedAccessAdapter", "(Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter;)V", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewGeniePlusFeaturesAdapter;", "geniePlusFeaturesAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewGeniePlusFeaturesAdapter;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "Ljava/lang/String;", "parkId", "_state", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "recommenderPeekViewSubMenuInputArguments", "Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "Companion", "StateEnum", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewSubMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewSubMenuFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,920:1\n1#2:921\n327#3,4:922\n774#4:926\n865#4,2:927\n774#4:929\n865#4,2:930\n1563#4:932\n1634#4,3:933\n1563#4:936\n1634#4,3:937\n1563#4:940\n1634#4,2:941\n1563#4:943\n1634#4,3:944\n1563#4:947\n1634#4,3:948\n1636#4:951\n*S KotlinDebug\n*F\n+ 1 PeekViewSubMenuFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment\n*L\n612#1:922,4\n631#1:926\n631#1:927,2\n632#1:929\n632#1:930,2\n742#1:932\n742#1:933,3\n745#1:936\n745#1:937,3\n827#1:940\n827#1:941,2\n828#1:943\n828#1:944,3\n829#1:947\n829#1:948,3\n827#1:951\n*E\n"})
public final class PeekViewSubMenuFragment extends PeekViewModalFragment implements PeekViewSubMenuActions, CreatePartyActions, PeekViewGeniePlusFeaturesItemAdapter.GeniePlusFeaturesActions {

    @NotNull
    public static final String LAYOUT_ID = "layout_id";

    @NotNull
    public static final String SUBMENU_TITLE = "submenu_title";

    @NotNull
    public static final String TAG = "PeekViewSubMenu";

    @Inject
    public AnalyticsUtils analyticsUtils;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private RecommenderItemActions clickActions;

    @Inject
    public o crashHelper;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public DestinationCode destinationCode;
    public PeekViewExpeditedAccessAdapter expeditedAccessAdapter;

    @Inject
    public GeniePlusAnalytics geniePlusAnalytics;
    private PeekViewGeniePlusFeaturesAdapter geniePlusFeaturesAdapter;

    @Inject
    public RecommenderReminderCardContentRepository gpPurchaseReminderCardContentRepository;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public GenieDayOrderInfoRepository orderInfoRepository;
    private String parkId;

    @Nullable
    private RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments;
    public RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Nullable
    private UIRecommenderItem selectedItem;
    private PeekViewSubMenuAdapter subMenuAdapter;

    @Inject
    public SubMenuAnalytics subMenuAnalytics;
    public OldOnboardingViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;
    private PeekViewPartyAdapter viewPartyAdapter;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PeekViewSubMenuFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PeekViewSubMenuFragment$binding$2.INSTANCE);

    @NotNull
    private String itineraryId = "";

    @NotNull
    private StateEnum _state = StateEnum.Normal;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$Companion;", "", "<init>", "()V", "TAG", "", "LAYOUT_ID", "SUBMENU_TITLE", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PeekViewSubMenuFragment newInstance() {
            return new PeekViewSubMenuFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "ReadOnlyParty", "ModifyParty", "ConfirmModifyParty", "ExpeditedAccess", "TermsAndConditions", "GeniePlusFeatures", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum StateEnum {
        Normal,
        ReadOnlyParty,
        ModifyParty,
        ConfirmModifyParty,
        ExpeditedAccess,
        TermsAndConditions,
        GeniePlusFeatures;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<StateEnum> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SubMenuType.values().length];
            try {
                iArr[SubMenuType.CHANGE_RECOMMENDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubMenuType.EXPERIENCE_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubMenuType.RESERVATION_DETAILS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubMenuType.MODIFY_PARTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubMenuType.REMOVE_FROM_MY_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubMenuType.REMOVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubMenuType.VIEW_PARTY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SubMenuType.VIEW_VIRTUAL_QUEUES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SubMenuType.GET_DIRECTIONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SubMenuType.REMOVE_GENIE_REMINDER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SubMenuType.REMOVE_REMINDER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SubMenuType.CANCEL_WALKUP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SubMenuType.REDEEM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[SubMenuType.VIEW_MENU.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[SubMenuType.UPDATE_CHECK_IN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[SubMenuType.DIGITAL_KEY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[SubMenuType.START_CHECK_IN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[SubMenuType.EDIT_MUST_DOS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[SubMenuType.CHANGE_GUESTS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[SubMenuType.MARK_RECOMMENDATION_COMPLETE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[SubMenuType.MODIFY_PLAN.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[SubMenuType.PARTY_SECTION.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[SubMenuType.AUDIO_TALES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[SubMenuType.PHOTO_PASS_PHOTOS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[SubMenuType.PHOTO_ACCESS.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[SubMenuType.AUGMENTED_REALITY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[SubMenuType.PHOTO_PASS_LENSES.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[SubMenuType.SHOW_PARTY.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[SubMenuType.MODIFY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StateEnum.values().length];
            try {
                iArr2[StateEnum.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[StateEnum.ReadOnlyParty.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[StateEnum.ModifyParty.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[StateEnum.ConfirmModifyParty.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[StateEnum.ExpeditedAccess.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[StateEnum.TermsAndConditions.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[StateEnum.GeniePlusFeatures.ordinal()] = 7;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr3[ItineraryItem.ItemType.FLEX_EA.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[ItineraryItem.ItemType.EA.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private final RecommenderAnalyticsConstants.AnalyticsPassType getAnalyticsPassType(UIRecommenderItem item) {
        String itemType = item != null ? item.getItemType() : null;
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.PP.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.PREMIER_PASS_BANNER.getValue())) {
            return RecommenderAnalyticsConstants.AnalyticsPassType.PREMIER_PASS;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.FLEX_EA.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
            return RecommenderAnalyticsConstants.AnalyticsPassType.MULTI_PASS;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.EA.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.EA_R.getValue())) {
            return RecommenderAnalyticsConstants.AnalyticsPassType.SINGLE_PASS;
        }
        return null;
    }

    private final ItinerarySubmenuPopupDialogBinding getBinding() {
        return (ItinerarySubmenuPopupDialogBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void goToBWGS(List<PamPartyOrderInfo> partyOrders, String facilityId) {
        List<PamPartyOrderInfo> list = partyOrders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PamPartyOrderInfo pamPartyOrderInfo : list) {
            List<Guest> partyGuests = pamPartyOrderInfo.getPartyGuests();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(partyGuests, 10));
            Iterator<T> it = partyGuests.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Guest) it.next()).getXid());
            }
            List<Guest> partyGuests2 = pamPartyOrderInfo.getPartyGuests();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(partyGuests2, 10));
            for (Guest guest : partyGuests2) {
                String firstName = guest.getFirstName();
                String lastName = guest.getLastName();
                String str = guest.getFirstName() + RecommenderConstants.SPACE + guest.getLastName();
                String avatarId = guest.getAvatarId();
                if (avatarId == null) {
                    avatarId = "";
                }
                arrayList3.add(new JamModifiableGuests(firstName, lastName, str, new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(avatarId, Integer.valueOf(R.drawable.mdx_default_avatar), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), MAImageCropStrategy.CENTER_CIRCULAR)));
            }
            arrayList.add(new OrderDetails(pamPartyOrderInfo.getOrderId(), pamPartyOrderInfo.getOrderItemId(), arrayList2, ModifyState.SINGLE_PASS, arrayList3, facilityId));
        }
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = new OrionPamJamPurchaseNavData(ModifyState.SINGLE_PASS, arrayList);
        OrionPamJamPurchaseActivity.Companion companion = OrionPamJamPurchaseActivity.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        navigateTo(new IntentNavigationEntry.b(companion.createNavigationEntry(contextRequireContext, orionPamJamPurchaseNavData)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).m());
    }

    private final void goToPamModifyMultiPassExperience(UIRecommenderItem item) {
        getSubMenuAnalytics().trackModifyPlanAction(RecommenderAnalyticsConstants.AnalyticsPassType.MULTI_PASS);
        String siteScheme = RecommenderItineraryUtils.INSTANCE.getSiteScheme(getDestinationCode());
        ItineraryItem itineraryItem = item.getItineraryItem();
        String sourceId = itineraryItem != null ? itineraryItem.getSourceId() : null;
        if (sourceId == null) {
            sourceId = "";
        }
        navigateTo(new DeepLinkNavigationEntry.b(StringUtils.getThemedString(RecommenderConstants.PAM_MULTIPASS_MODIFY_DEEPLINK, MapsKt.mapOf(new Pair[]{TuplesKt.to("site", siteScheme), TuplesKt.to("planId", sourceId)}), getCrashHelper$recommender_lib_release(), StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE)).k());
    }

    private final void goToPamModifySinglePassExperience(UIRecommenderItem item) {
        String orderId;
        String orderItemId;
        getSubMenuAnalytics().trackModifyPlanAction(RecommenderAnalyticsConstants.AnalyticsPassType.SINGLE_PASS);
        String siteScheme = RecommenderItineraryUtils.INSTANCE.getSiteScheme(getDestinationCode());
        GenieDayOrderInfoRepository orderInfoRepository$recommender_lib_release = getOrderInfoRepository$recommender_lib_release();
        ItineraryItem itineraryItem = item.getItineraryItem();
        List<PamPartyOrderInfo> genieDayOrderInfo = orderInfoRepository$recommender_lib_release.getGenieDayOrderInfo((itineraryItem != null ? itineraryItem.getId() : null) + ";entityType=FASTPASS");
        if (genieDayOrderInfo.size() > 1) {
            goToBWGS(genieDayOrderInfo, item.getFacilityId());
            return;
        }
        PamPartyOrderInfo pamPartyOrderInfo = (PamPartyOrderInfo) CollectionsKt.firstOrNull(genieDayOrderInfo);
        if (pamPartyOrderInfo == null || (orderId = pamPartyOrderInfo.getOrderId()) == null) {
            orderId = "";
        }
        PamPartyOrderInfo pamPartyOrderInfo2 = (PamPartyOrderInfo) CollectionsKt.firstOrNull(genieDayOrderInfo);
        if (pamPartyOrderInfo2 == null || (orderItemId = pamPartyOrderInfo2.getOrderItemId()) == null) {
            orderItemId = "";
        }
        Pair pair = TuplesKt.to("site", siteScheme);
        Pair pair2 = TuplesKt.to(RecommenderConstants.ORDER_ID, orderId);
        Pair pair3 = TuplesKt.to(RecommenderConstants.ORDER_ITEM_ID, orderItemId);
        Facility facility = item.getFacility();
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        Pair pair4 = TuplesKt.to("facilityId", id);
        ItineraryItem itineraryItem2 = item.getItineraryItem();
        String startDateString = itineraryItem2 != null ? ItineraryItemExtensionKt.getStartDateString(itineraryItem2) : null;
        navigateTo(new DeepLinkNavigationEntry.b(StringUtils.getThemedString(RecommenderConstants.PAM_SINGLEPASS_MODIFY_DEEPLINK, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(RecommenderConstants.SELECTED_DATE, startDateString != null ? startDateString : "")}), getCrashHelper$recommender_lib_release(), StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE)).k());
    }

    private final String makeBundleBannerSubtitleText(UIRecommenderItem selectedItem) {
        String serverDate;
        Date startDate = selectedItem.getStartDate();
        if (startDate == null) {
            return null;
        }
        if (DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), startDate) == 0) {
            DateTimeUtils dateTimeUtils = getDateTimeUtils();
            long time = startDate.getTime();
            TimeZone timeZoneF = getTime().F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            serverDate = dateTimeUtils.formatServerDate(time, RecommenderConstants.ITINERARY_TODAY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT, timeZoneF);
        } else {
            DateTimeUtils dateTimeUtils2 = getDateTimeUtils();
            long time2 = startDate.getTime();
            TimeZone timeZoneF2 = getTime().F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
            serverDate = dateTimeUtils2.formatServerDate(time2, RecommenderConstants.ITINERARY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT, timeZoneF2);
        }
        String str = String.format(serverDate, Arrays.copyOf(new Object[]{startDate}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String makeSubtitleText(UIRecommenderItem selectedItem) {
        Date startDate = selectedItem.getStartDate();
        if (startDate == null) {
            return null;
        }
        DateTimeUtils dateTimeUtils = getDateTimeUtils();
        long time = startDate.getTime();
        TimeZone timeZoneF = getTime().F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        String serverDate = dateTimeUtils.formatServerDate(time, RecommenderConstants.ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT, timeZoneF);
        if (DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), startDate) == 0) {
            serverDate = "Today, " + serverDate;
        }
        return serverDate + RecommenderConstants.NEW_LINE + selectedItem.getStartTime();
    }

    private final void onModifyPlanClicked(UIRecommenderItem item) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        getSubMenuAnalytics().trackItineraryModifyPlan(item);
        if (getViewModel().get_bookingFlow() != RecommenderGenieDay.BookingFlow.LEGACY_FLEX) {
            if (Intrinsics.areEqual(item.getItemType(), ItineraryItem.ItemType.FLEX_EA.getValue())) {
                goToPamModifyMultiPassExperience(item);
                return;
            } else {
                goToPamModifySinglePassExperience(item);
                return;
            }
        }
        List list = (List) getViewModel().guestsInParty$recommender_lib_release().getValue();
        if (list != null) {
            List list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ILinkedGuest) it.next()).getGuestId());
            }
        } else {
            arrayList = null;
        }
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(ListExtensionsKt.joinWithCommas(arrayList), StringUtils.RIGHT_BRACE, "", false, 4, (Object) null), StringUtils.LEFT_BRACE, "", false, 4, (Object) null);
        List<Guest> guestList = item.getGuestList();
        if (guestList != null) {
            List<Guest> list3 = guestList;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Guest) it2.next()).getGuestId());
            }
        } else {
            arrayList2 = null;
        }
        String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(ListExtensionsKt.joinWithCommas(arrayList2), StringUtils.RIGHT_BRACE, "", false, 4, (Object) null), StringUtils.LEFT_BRACE, "", false, 4, (Object) null);
        ItineraryItem itineraryItem = item.getItineraryItem();
        ItineraryItem.ItemType itemType = itineraryItem != null ? itineraryItem.getItemType() : null;
        int i = itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[itemType.ordinal()];
        if (i != 1) {
            str = i != 2 ? "" : RecommenderConstants.ILL_TYPE;
        } else {
            str = RecommenderConstants.GLL_TYPE;
        }
        ItineraryItem itineraryItem2 = item.getItineraryItem();
        String sourceId = itineraryItem2 != null ? itineraryItem2.getSourceId() : null;
        if (sourceId == null) {
            sourceId = "";
        }
        Pair pair = TuplesKt.to(RecommenderThemerConstants.TYPE, str);
        Pair pair2 = TuplesKt.to(RecommenderThemerConstants.ENTITLEMENT_ID, sourceId);
        Pair pair3 = TuplesKt.to("planId", sourceId);
        Facility facility = item.getFacility();
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = "";
        }
        Pair pair4 = TuplesKt.to("facilityId", id);
        Pair pair5 = TuplesKt.to("onboardedGuestIds", strReplace$default);
        Pair pair6 = TuplesKt.to("guestIds", strReplace$default2);
        ItineraryItem itineraryItem3 = item.getItineraryItem();
        String startDateString = itineraryItem3 != null ? ItineraryItemExtensionKt.getStartDateString(itineraryItem3) : null;
        navigateTo(new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuModifyPlanDeeplink, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to(QueryParametersConstants.QP_DISPLAY_DATE, startDateString != null ? startDateString : "")}))).k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1(View view, MotionEvent motionEvent) {
        ViewParent parent;
        if (view != null && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        if (view != null) {
            view.onTouchEvent(motionEvent);
        }
        return true;
    }

    private final void setSubtitle(String subtitle) {
        getBinding().popupDialogActivitySubtitle.setVisibility(0);
        getBinding().popupDialogActivitySubtitle.setText(subtitle);
    }

    private final void showMarkRecommendationCompleteDialog(final UIRecommenderItem item) {
        CompletedRecommendationAlertData completedRecommendationAlertData = getRecommenderThemer().getCompletedRecommendationAlertData();
        if (completedRecommendationAlertData == null) {
            return;
        }
        com.disney.wdpro.support.dialog.h.a aVar = new com.disney.wdpro.support.dialog.h.a(requireContext());
        aVar.k(completedRecommendationAlertData.getTitle());
        aVar.f(completedRecommendationAlertData.getDescription());
        aVar.j(completedRecommendationAlertData.getConfirmation(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeekViewSubMenuFragment.showMarkRecommendationCompleteDialog$lambda$0(this.a, item, dialogInterface, i);
            }
        });
        aVar.g(completedRecommendationAlertData.getDenial(), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeekViewSubMenuFragment.showMarkRecommendationCompleteDialog$lambda$1(this.a, item, dialogInterface, i);
            }
        });
        aVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMarkRecommendationCompleteDialog$lambda$0(PeekViewSubMenuFragment peekViewSubMenuFragment, UIRecommenderItem uIRecommenderItem, DialogInterface dialogInterface, int i) {
        peekViewSubMenuFragment.getViewModel().markRecommendationComplete$recommender_lib_release(uIRecommenderItem.getId());
        peekViewSubMenuFragment.getSubMenuAnalytics().trackItineraryMarkRecommendationCompleteDialog("CompletedActivityYesRemove", uIRecommenderItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMarkRecommendationCompleteDialog$lambda$1(PeekViewSubMenuFragment peekViewSubMenuFragment, UIRecommenderItem uIRecommenderItem, DialogInterface dialogInterface, int i) {
        RecommenderItemActions recommenderItemActions = peekViewSubMenuFragment.clickActions;
        if (recommenderItemActions != null) {
            recommenderItemActions.dismissPeekView();
        }
        peekViewSubMenuFragment.getSubMenuAnalytics().trackItineraryMarkRecommendationCompleteDialog("CompletedActivityNoKeep", uIRecommenderItem);
    }

    private final void showRemoveExperienceDialog(final SubMenuType subMenuType) {
        com.disney.wdpro.support.dialog.h.a aVar = new com.disney.wdpro.support.dialog.h.a(requireContext());
        aVar.k(getRecommenderThemer().getString(MerlinStringType.ItinerarySubMenuRemovePlanRemoveTitle));
        aVar.f(getRecommenderThemer().getString(MerlinStringType.ItinerarySubMenuRemovePlanRemoveDescription));
        aVar.j(getRecommenderThemer().getString(MerlinStringType.ItinerarySubMenuRemovePlanConfirmCta), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeekViewSubMenuFragment.showRemoveExperienceDialog$lambda$0(this.a, subMenuType, dialogInterface, i);
            }
        });
        aVar.g(getRecommenderThemer().getString(MerlinStringType.ItinerarySubMenuRemovePlanCancelCta), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PeekViewSubMenuFragment.showRemoveExperienceDialog$lambda$1(this.a, dialogInterface, i);
            }
        });
        dismiss();
        aVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveExperienceDialog$lambda$0(PeekViewSubMenuFragment peekViewSubMenuFragment, SubMenuType subMenuType, DialogInterface dialogInterface, int i) {
        UIRecommenderItem uIRecommenderItem;
        RecommenderItemActions recommenderItemActions = peekViewSubMenuFragment.clickActions;
        if (recommenderItemActions == null || (uIRecommenderItem = peekViewSubMenuFragment.selectedItem) == null) {
            return;
        }
        peekViewSubMenuFragment.getSubMenuAnalytics().trackItineraryItemCardRemoval("RemoveItem", uIRecommenderItem);
        if (subMenuType == SubMenuType.REMOVE_GENIE_REMINDER) {
            RecommenderItemActions recommenderItemActions2 = peekViewSubMenuFragment.clickActions;
            if (recommenderItemActions2 != null) {
                recommenderItemActions2.hideGenieReminder(uIRecommenderItem);
                return;
            }
            return;
        }
        if (subMenuType != SubMenuType.REMOVE) {
            if (subMenuType == SubMenuType.REMOVE_REMINDER) {
                recommenderItemActions.removeVQReminder(uIRecommenderItem);
            }
        } else if (peekViewSubMenuFragment.getViewModel().isItineraryDayOf$recommender_lib_release()) {
            recommenderItemActions.removeItemFromItinerary(uIRecommenderItem);
        } else {
            recommenderItemActions.removeItemFromRecommendations(uIRecommenderItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRemoveExperienceDialog$lambda$1(PeekViewSubMenuFragment peekViewSubMenuFragment, DialogInterface dialogInterface, int i) {
        UIRecommenderItem uIRecommenderItem = peekViewSubMenuFragment.selectedItem;
        Intrinsics.checkNotNull(uIRecommenderItem, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        peekViewSubMenuFragment.getSubMenuAnalytics().trackItineraryItemCardRemoval("KeepItinerary", uIRecommenderItem);
        RecommenderItemActions recommenderItemActions = peekViewSubMenuFragment.clickActions;
        if (recommenderItemActions != null) {
            recommenderItemActions.dismissPeekView();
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
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @Nullable
    public final RecommenderItemActions getClickActions() {
        return this.clickActions;
    }

    @NotNull
    public final o getCrashHelper$recommender_lib_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        if (dateTimeUtils != null) {
            return dateTimeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final PeekViewExpeditedAccessAdapter getExpeditedAccessAdapter() {
        PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter = this.expeditedAccessAdapter;
        if (peekViewExpeditedAccessAdapter != null) {
            return peekViewExpeditedAccessAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expeditedAccessAdapter");
        return null;
    }

    @NotNull
    public final GeniePlusAnalytics getGeniePlusAnalytics() {
        GeniePlusAnalytics geniePlusAnalytics = this.geniePlusAnalytics;
        if (geniePlusAnalytics != null) {
            return geniePlusAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geniePlusAnalytics");
        return null;
    }

    @NotNull
    public final RecommenderReminderCardContentRepository getGpPurchaseReminderCardContentRepository$recommender_lib_release() {
        RecommenderReminderCardContentRepository recommenderReminderCardContentRepository = this.gpPurchaseReminderCardContentRepository;
        if (recommenderReminderCardContentRepository != null) {
            return recommenderReminderCardContentRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gpPurchaseReminderCardContentRepository");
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
    public final GenieDayOrderInfoRepository getOrderInfoRepository$recommender_lib_release() {
        GenieDayOrderInfoRepository genieDayOrderInfoRepository = this.orderInfoRepository;
        if (genieDayOrderInfoRepository != null) {
            return genieDayOrderInfoRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderInfoRepository");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public int getPartySizeLimit() {
        return 0;
    }

    @NotNull
    public final RecommenderSubMenuSharedViewModel getRecommenderSubMenuSharedViewModel() {
        RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel = this.recommenderSubMenuSharedViewModel;
        if (recommenderSubMenuSharedViewModel != null) {
            return recommenderSubMenuSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderSubMenuSharedViewModel");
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
    public final SubMenuAnalytics getSubMenuAnalytics() {
        SubMenuAnalytics subMenuAnalytics = this.subMenuAnalytics;
        if (subMenuAnalytics != null) {
            return subMenuAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subMenuAnalytics");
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

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            com.disney.wdpro.commons.d dVarRequireActivity = requireActivity();
            com.disney.wdpro.commons.d dVar = dVarRequireActivity instanceof com.disney.wdpro.commons.d ? dVarRequireActivity : null;
            if (dVar != null) {
                dVar.setTitle("");
                dVar.navigate("", navigationEntry);
            }
        }
    }

    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        setRecommenderSubMenuSharedViewModel((RecommenderSubMenuSharedViewModel) v1.f(requireActivity(), getViewModelFactory()).a(RecommenderSubMenuSharedViewModel.class));
        RecommenderPeekViewSubMenuInputArguments peekViewSubMenuInputArguments = getRecommenderSubMenuSharedViewModel().getRecommenderPeekViewSubMenuInputArguments();
        this.recommenderPeekViewSubMenuInputArguments = peekViewSubMenuInputArguments;
        int layoutId = peekViewSubMenuInputArguments != null ? peekViewSubMenuInputArguments.getLayoutId() : R.layout.itinerary_submenu_popup_dialog;
        setViewModel((OldOnboardingViewModel) v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class));
        return inflater.inflate(layoutId, container, false);
    }

    public void onGeniePlusFeatureClicked(@NotNull GeniePlusFeaturePeekViewData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RecommenderItemActions recommenderItemActions = this.clickActions;
        if (recommenderItemActions != null) {
            recommenderItemActions.trackGeniePlusFeature(item);
        }
        if (StringsKt.isBlank(item.getDeeplink())) {
            NewRelic.recordHandledException(new Exception("on GeniePlusFeature clicked item deeplink is missing"));
        } else {
            navigateTo(new DeepLinkNavigationEntry.b(item.getDeeplink()).k());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"VisibleForTests"})
    public void onSubMenuItemClick(@NotNull SubMenuType subMenuType, @Nullable String deeplink) throws NoWhenBranchMatchedException {
        UIRecommenderItem uIRecommenderItem;
        RecommenderItemActions recommenderItemActions;
        RecommenderItemActions recommenderItemActions2;
        RecommenderItemActions recommenderItemActions3;
        RecommenderItemActions recommenderItemActions4;
        RecommenderItemActions recommenderItemActions5;
        Intrinsics.checkNotNullParameter(subMenuType, "subMenuType");
        String str = null;
        switch (WhenMappings.$EnumSwitchMapping$0[subMenuType.ordinal()]) {
            case 1:
                UIRecommenderItem uIRecommenderItem2 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                Map<String, String> analyticsContext = uIRecommenderItem2.getAnalyticsContext();
                if (analyticsContext != null) {
                    String str2 = analyticsContext.get("&&products");
                    if (str2 != null) {
                        analyticsContext.put("&&products", getAnalyticsUtils().updateEventsSection$recommender_lib_release(uIRecommenderItem2, str2, false, true));
                    }
                    getSubMenuAnalytics().trackItinerarySubmenuItemClick("SwapExperiences", uIRecommenderItem2);
                }
                HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, this.itineraryId), TuplesKt.to(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY, this.selectedItem)});
                RecommenderItemActions recommenderItemActions6 = this.clickActions;
                if (recommenderItemActions6 != null) {
                    recommenderItemActions6.displaySwapExperienceDialog(mapHashMapOf);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
                RecommenderItemActions recommenderItemActions7 = this.clickActions;
                if (recommenderItemActions7 == null || (uIRecommenderItem = this.selectedItem) == null) {
                    return;
                }
                Map<String, String> analyticsContext2 = uIRecommenderItem.getAnalyticsContext();
                if (analyticsContext2 != null) {
                    String str3 = analyticsContext2.get("&&products");
                    if (str3 != null) {
                        analyticsContext2.put("&&products", getAnalyticsUtils().updateEventsSection$recommender_lib_release(uIRecommenderItem, str3, false, true));
                    }
                    ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                    if ((itineraryItem != null ? itineraryItem.getItemType() : null) == ItineraryItem.ItemType.PERSONAL_SCHEDULE) {
                        getSubMenuAnalytics().trackItinerarySubmenuItemClick("Note_GetDetails", uIRecommenderItem);
                    } else {
                        getSubMenuAnalytics().trackItinerarySubmenuItemClick("ViewDetails", uIRecommenderItem);
                    }
                }
                recommenderItemActions7.displayItemDetails(uIRecommenderItem, false);
                return;
            case 5:
            case 6:
                UIRecommenderItem uIRecommenderItem3 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem3, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                Map<String, String> analyticsContext3 = uIRecommenderItem3.getAnalyticsContext();
                if (analyticsContext3 != null) {
                    String str4 = analyticsContext3.get("&&products");
                    if (str4 != null) {
                        analyticsContext3.put("&&products", getAnalyticsUtils().updateEventsSection$recommender_lib_release(uIRecommenderItem3, str4, false, true));
                    }
                    getSubMenuAnalytics().trackItinerarySubmenuItemClick("RemovefromItinerary", uIRecommenderItem3);
                }
                showRemoveExperienceDialog(SubMenuType.REMOVE);
                return;
            case 7:
                UIRecommenderItem uIRecommenderItem4 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem4, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                if (uIRecommenderItem4.getAnalyticsContext() != null) {
                    getSubMenuAnalytics().trackItinerarySubmenuItemClick("ViewParty", uIRecommenderItem4);
                }
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType != null) {
                    getSubMenuAnalytics().trackShowPartyAction(analyticsPassType);
                }
                setState(StateEnum.ReadOnlyParty);
                return;
            case 8:
                RecommenderItemActions recommenderItemActions8 = this.clickActions;
                if (recommenderItemActions8 != null) {
                    recommenderItemActions8.goToTipBoard();
                    return;
                }
                return;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                UIRecommenderItem uIRecommenderItem5 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem5, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                getSubMenuAnalytics().trackItineraryGetDirectionsSubmenuItemClick(uIRecommenderItem5);
                RecommenderItemActions recommenderItemActions9 = this.clickActions;
                if (recommenderItemActions9 != null) {
                    recommenderItemActions9.displayGetDirectionsDialog(uIRecommenderItem5);
                    return;
                }
                return;
            case 10:
                showRemoveExperienceDialog(SubMenuType.REMOVE_GENIE_REMINDER);
                return;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                showRemoveExperienceDialog(SubMenuType.REMOVE_REMINDER);
                return;
            case 12:
                UIRecommenderItem uIRecommenderItem6 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem6, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions10 = this.clickActions;
                if (recommenderItemActions10 != null) {
                    recommenderItemActions10.cancelWalkUp(uIRecommenderItem6);
                    return;
                }
                return;
            case 13:
                UIRecommenderItem uIRecommenderItem7 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem7, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                getSubMenuAnalytics().trackItineraryRedeem(uIRecommenderItem7.getAnalyticsContext());
                RecommenderItemActions recommenderItemActions11 = this.clickActions;
                if (recommenderItemActions11 != null) {
                    recommenderItemActions11.redeem(uIRecommenderItem7, deeplink);
                    return;
                }
                return;
            case 14:
                UIRecommenderItem uIRecommenderItem8 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem8, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions12 = this.clickActions;
                if (recommenderItemActions12 != null) {
                    recommenderItemActions12.viewMenu(uIRecommenderItem8);
                    return;
                }
                return;
            case 15:
                UIRecommenderItem uIRecommenderItem9 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem9, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions13 = this.clickActions;
                if (recommenderItemActions13 != null) {
                    recommenderItemActions13.updateCheckIn(uIRecommenderItem9);
                    return;
                }
                return;
            case 16:
                UIRecommenderItem uIRecommenderItem10 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem10, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions14 = this.clickActions;
                if (recommenderItemActions14 != null) {
                    recommenderItemActions14.digitalKey(uIRecommenderItem10);
                    return;
                }
                return;
            case 17:
                UIRecommenderItem uIRecommenderItem11 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem11, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions15 = this.clickActions;
                if (recommenderItemActions15 != null) {
                    recommenderItemActions15.startCheckIn(uIRecommenderItem11);
                    return;
                }
                return;
            case 18:
                getItineraryAnalytics().trackItineraryEditPreferences();
                RecommenderItemActions recommenderItemActions16 = this.clickActions;
                if (recommenderItemActions16 != null) {
                    String str5 = this.parkId;
                    if (str5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("parkId");
                    } else {
                        str = str5;
                    }
                    recommenderItemActions16.editMustDos(str, getViewModel().getItineraryDateOrSelectedDateString$recommender_lib_release());
                    return;
                }
                return;
            case 19:
                UIRecommenderItem uIRecommenderItem12 = this.selectedItem;
                Intrinsics.checkNotNull(uIRecommenderItem12, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                RecommenderItemActions recommenderItemActions17 = this.clickActions;
                if (recommenderItemActions17 != null) {
                    recommenderItemActions17.changeGuests(uIRecommenderItem12);
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_PREARRIVAL /* 20 */:
                UIRecommenderItem uIRecommenderItem13 = this.selectedItem;
                if (uIRecommenderItem13 != null) {
                    showMarkRecommendationCompleteDialog(uIRecommenderItem13);
                    getSubMenuAnalytics().trackItineraryMarkRecommendationComplete(uIRecommenderItem13);
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS /* 21 */:
                UIRecommenderItem uIRecommenderItem14 = this.selectedItem;
                if (uIRecommenderItem14 != null) {
                    onModifyPlanClicked(uIRecommenderItem14);
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_DAY_OF /* 22 */:
                getSubMenuAnalytics().trackOnPartySectionAction();
                RecommenderItemActions recommenderItemActions18 = this.clickActions;
                if (recommenderItemActions18 != null) {
                    recommenderItemActions18.dismissPeekView();
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_ALL /* 23 */:
                if (deeplink != null && (recommenderItemActions = this.clickActions) != null) {
                    recommenderItemActions.navigateToDeepLink(deeplink);
                }
                RecommenderItemActions recommenderItemActions19 = this.clickActions;
                if (recommenderItemActions19 != null) {
                    recommenderItemActions19.dismissPeekView();
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA /* 24 */:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType2 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType2 != null) {
                    getSubMenuAnalytics().trackPhotoPassPhotoAction(analyticsPassType2);
                }
                if (deeplink != null && (recommenderItemActions2 = this.clickActions) != null) {
                    recommenderItemActions2.navigateToDeepLink(deeplink);
                }
                RecommenderItemActions recommenderItemActions20 = this.clickActions;
                if (recommenderItemActions20 != null) {
                    recommenderItemActions20.dismissPeekView();
                    return;
                }
                return;
            case 25:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType3 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType3 != null) {
                    getSubMenuAnalytics().trackPhotoPassPhotoAction(analyticsPassType3);
                }
                if (deeplink != null && (recommenderItemActions3 = this.clickActions) != null) {
                    recommenderItemActions3.navigateToDeepLink(deeplink);
                }
                RecommenderItemActions recommenderItemActions21 = this.clickActions;
                if (recommenderItemActions21 != null) {
                    recommenderItemActions21.dismissPeekView();
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA_GENIE_PLUS /* 26 */:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType4 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType4 != null) {
                    getSubMenuAnalytics().trackPhotopassLensesAction(analyticsPassType4);
                }
                if (deeplink != null && (recommenderItemActions4 = this.clickActions) != null) {
                    recommenderItemActions4.navigateToDeepLink(deeplink);
                }
                RecommenderItemActions recommenderItemActions22 = this.clickActions;
                if (recommenderItemActions22 != null) {
                    recommenderItemActions22.dismissPeekView();
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_INDIVIDUAL_EA_GENIE_PLUS /* 27 */:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType5 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType5 != null) {
                    getSubMenuAnalytics().trackPhotopassLensesAction(analyticsPassType5);
                }
                if (deeplink != null && (recommenderItemActions5 = this.clickActions) != null) {
                    recommenderItemActions5.navigateToDeepLink(deeplink);
                }
                RecommenderItemActions recommenderItemActions23 = this.clickActions;
                if (recommenderItemActions23 != null) {
                    recommenderItemActions23.dismissPeekView();
                    return;
                }
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_NEXT_GENIE_PLUS /* 28 */:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType6 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType6 != null) {
                    getSubMenuAnalytics().trackShowPartyAction(analyticsPassType6);
                }
                setState(StateEnum.ReadOnlyParty);
                return;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_BOOK_DINE_EEC /* 29 */:
                RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType7 = getAnalyticsPassType(this.selectedItem);
                if (analyticsPassType7 != null) {
                    getSubMenuAnalytics().trackOnModify(analyticsPassType7);
                }
                RecommenderItemActions recommenderItemActions24 = this.clickActions;
                if (recommenderItemActions24 != null) {
                    recommenderItemActions24.onModify(deeplink, this.selectedItem);
                }
                RecommenderItemActions recommenderItemActions25 = this.clickActions;
                if (recommenderItemActions25 != null) {
                    recommenderItemActions25.dismissPeekView();
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String parkId;
        StateEnum state;
        String string;
        String trimmedName;
        TextWithAccessibility peekMenuTitle;
        TextWithAccessibility peekMenuTitle2;
        String strMakeBundleBannerSubtitleText;
        String strMakeSubtitleText;
        TextWithAccessibility title;
        String itineraryId;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments = this.recommenderPeekViewSubMenuInputArguments;
        PeekViewSubMenuAdapter peekViewSubMenuAdapter = null;
        this.selectedItem = recommenderPeekViewSubMenuInputArguments != null ? recommenderPeekViewSubMenuInputArguments.getItem() : null;
        RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments2 = this.recommenderPeekViewSubMenuInputArguments;
        String str = "";
        if (recommenderPeekViewSubMenuInputArguments2 == null || (parkId = recommenderPeekViewSubMenuInputArguments2.getParkId()) == null) {
            parkId = "";
        }
        this.parkId = parkId;
        RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments3 = this.recommenderPeekViewSubMenuInputArguments;
        if (recommenderPeekViewSubMenuInputArguments3 != null && (itineraryId = recommenderPeekViewSubMenuInputArguments3.getItineraryId()) != null) {
            str = itineraryId;
        }
        this.itineraryId = str;
        RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments4 = this.recommenderPeekViewSubMenuInputArguments;
        if (recommenderPeekViewSubMenuInputArguments4 == null || (state = recommenderPeekViewSubMenuInputArguments4.getState()) == null) {
            state = StateEnum.Normal;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        linearLayoutManager.setOrientation(1);
        this.subMenuAdapter = new PeekViewSubMenuAdapter(getRecommenderThemer(), this);
        androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(requireContext(), 1);
        getBinding().submenuContent.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView = getBinding().submenuContent;
        RecyclerView.h hVar = this.subMenuAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subMenuAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        getBinding().submenuContent.addItemDecoration(iVar);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(requireActivity());
        linearLayoutManager2.setOrientation(1);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.viewPartyAdapter = new PeekViewPartyAdapter(rVarRequireActivity, getRecommenderThemer());
        getBinding().partyContainer.setLayoutManager(linearLayoutManager2);
        RecyclerView recyclerView2 = getBinding().partyContainer;
        RecyclerView.h hVar2 = this.viewPartyAdapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPartyAdapter");
            hVar2 = null;
        }
        recyclerView2.setAdapter(hVar2);
        UIRecommenderItem uIRecommenderItem = this.selectedItem;
        if (uIRecommenderItem == null) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString(SUBMENU_TITLE)) == null) {
                string = getRecommenderThemer().getString(MerlinStringType.ItineraryEditPreferencesCta);
            }
            getBinding().popupDialogActivityTitle.setText(string);
            getBinding().popupDialogActivityTitle.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getRecommenderThemer().getString(MerlinStringType.ItineraryEditPreferencesCta)))));
            RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.INSTANCE;
            TextView textView = getBinding().popupDialogActivityTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "popupDialogActivityTitle");
            RecommenderAccessibilityUtils.Companion.catchAccessibilityClicks$default(companion, textView, false, 2, null);
            PeekViewSubMenuAdapter peekViewSubMenuAdapter2 = this.subMenuAdapter;
            if (peekViewSubMenuAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subMenuAdapter");
                peekViewSubMenuAdapter2 = null;
            }
            String str2 = this.itineraryId;
            Intrinsics.checkNotNull(str2);
            peekViewSubMenuAdapter2.populateSubMenu("EDIT_MUST_DOS", (UIRecommenderItem) null, str2);
        } else if (uIRecommenderItem != null) {
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString(SUBMENU_TITLE) : null;
            TextView textView2 = getBinding().popupDialogActivityTitle;
            if (Intrinsics.areEqual(string2, "REMOVE_GENIE_REMINDER")) {
                Object objMo35getReminderCardMenuContentd1pmJ48 = getGpPurchaseReminderCardContentRepository$recommender_lib_release().mo35getReminderCardMenuContentd1pmJ48();
                Throwable th = Result.exceptionOrNull-impl(objMo35getReminderCardMenuContentd1pmJ48);
                if (th != null) {
                    getCrashHelper$recommender_lib_release().recordHandledException(ThrowableExtensionsKt.asException(th));
                    dismiss();
                }
                if (Result.isFailure-impl(objMo35getReminderCardMenuContentd1pmJ48)) {
                    objMo35getReminderCardMenuContentd1pmJ48 = null;
                }
                RecommenderReminderCardContent.PeekMenuContent peekMenuContent = (RecommenderReminderCardContent.PeekMenuContent) objMo35getReminderCardMenuContentd1pmJ48;
                trimmedName = (peekMenuContent == null || (title = peekMenuContent.getTitle()) == null) ? null : title.getText();
            } else {
                String itemType = uIRecommenderItem.getItemType();
                if (itemType == null) {
                    trimmedName = uIRecommenderItem.getTrimmedName();
                } else {
                    if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER_PRE_ARRIVAL.getValue())) {
                        RecommenderLLBundleContent bundleBannerContent = uIRecommenderItem.getBundleBannerContent();
                        if (bundleBannerContent == null || (peekMenuTitle = bundleBannerContent.getPeekMenuTitle()) == null) {
                            trimmedName = null;
                        } else {
                            trimmedName = peekMenuTitle.getText();
                        }
                    } else if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.PREMIER_PASS_BANNER.getValue())) {
                        RecommenderPremierPassBannerContent premierBannerUIContent = uIRecommenderItem.getPremierBannerUIContent();
                        if (premierBannerUIContent == null || (peekMenuTitle2 = premierBannerUIContent.getPeekMenuTitle()) == null) {
                            trimmedName = null;
                        } else {
                            trimmedName = peekMenuTitle2.getText();
                        }
                    } else {
                        trimmedName = uIRecommenderItem.getTrimmedName();
                    }
                    if (trimmedName == null) {
                        trimmedName = uIRecommenderItem.getTrimmedName();
                    }
                }
            }
            textView2.setText(trimmedName);
            if ((Intrinsics.areEqual(uIRecommenderItem.getItemType(), ItineraryItem.ItemType.BUNDLE_BANNER.getValue()) || Intrinsics.areEqual(uIRecommenderItem.getItemType(), ItineraryItem.ItemType.PREMIER_PASS_BANNER.getValue())) && (strMakeBundleBannerSubtitleText = makeBundleBannerSubtitleText(uIRecommenderItem)) != null) {
                setSubtitle(strMakeBundleBannerSubtitleText);
            }
            getBinding().popupDialogActivityTitle.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, uIRecommenderItem.getTrimmedName()))));
            RecommenderAccessibilityUtils.Companion companion2 = RecommenderAccessibilityUtils.INSTANCE;
            TextView textView3 = getBinding().popupDialogActivityTitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "popupDialogActivityTitle");
            RecommenderAccessibilityUtils.Companion.catchAccessibilityClicks$default(companion2, textView3, false, 2, null);
            String itemType2 = uIRecommenderItem.getItemType();
            if (itemType2 != null) {
                PeekViewSubMenuAdapter peekViewSubMenuAdapter3 = this.subMenuAdapter;
                if (peekViewSubMenuAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subMenuAdapter");
                } else {
                    peekViewSubMenuAdapter = peekViewSubMenuAdapter3;
                }
                String str3 = this.itineraryId;
                Intrinsics.checkNotNull(str3);
                peekViewSubMenuAdapter.populateSubMenu(itemType2, uIRecommenderItem, str3);
            }
            ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
            if (itineraryItem != null && ((itineraryItem.getItemType() == ItineraryItem.ItemType.FLEX_EA || itineraryItem.getItemType() == ItineraryItem.ItemType.EA) && Intrinsics.areEqual(itineraryItem.getCanModify(), Boolean.TRUE) && (strMakeSubtitleText = makeSubtitleText(uIRecommenderItem)) != null)) {
                setSubtitle(strMakeSubtitleText);
            }
        }
        getBinding().spinnerAnimationView.setVisibility(8);
        getBinding().partyContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return PeekViewSubMenuFragment.onViewCreated$lambda$1(view2, motionEvent);
            }
        });
        setState(state);
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setClickActions(@Nullable RecommenderItemActions recommenderItemActions) {
        this.clickActions = recommenderItemActions;
    }

    public final void setCrashHelper$recommender_lib_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setExpeditedAccessAdapter(@NotNull PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter) {
        Intrinsics.checkNotNullParameter(peekViewExpeditedAccessAdapter, "<set-?>");
        this.expeditedAccessAdapter = peekViewExpeditedAccessAdapter;
    }

    public final void setGeniePlusAnalytics(@NotNull GeniePlusAnalytics geniePlusAnalytics) {
        Intrinsics.checkNotNullParameter(geniePlusAnalytics, "<set-?>");
        this.geniePlusAnalytics = geniePlusAnalytics;
    }

    public final void setGpPurchaseReminderCardContentRepository$recommender_lib_release(@NotNull RecommenderReminderCardContentRepository recommenderReminderCardContentRepository) {
        Intrinsics.checkNotNullParameter(recommenderReminderCardContentRepository, "<set-?>");
        this.gpPurchaseReminderCardContentRepository = recommenderReminderCardContentRepository;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setOrderInfoRepository$recommender_lib_release(@NotNull GenieDayOrderInfoRepository genieDayOrderInfoRepository) {
        Intrinsics.checkNotNullParameter(genieDayOrderInfoRepository, "<set-?>");
        this.orderInfoRepository = genieDayOrderInfoRepository;
    }

    public final void setRecommenderSubMenuSharedViewModel(@NotNull RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel) {
        Intrinsics.checkNotNullParameter(recommenderSubMenuSharedViewModel, "<set-?>");
        this.recommenderSubMenuSharedViewModel = recommenderSubMenuSharedViewModel;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setState(@NotNull StateEnum newState) throws NoWhenBranchMatchedException {
        List guests;
        Intrinsics.checkNotNullParameter(newState, "newState");
        this._state = newState;
        PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter = null;
        switch (WhenMappings.$EnumSwitchMapping$1[newState.ordinal()]) {
            case 1:
                getBinding().submenuContent.setVisibility(0);
                getBinding().partyContainer.setVisibility(8);
                getBinding().confirmContainer.setVisibility(8);
                return;
            case 2:
                UIRecommenderItem uIRecommenderItem = this.selectedItem;
                if (uIRecommenderItem != null) {
                    RecommenderPremierPassBannerContent premierBannerUIContent = uIRecommenderItem.getPremierBannerUIContent();
                    if (premierBannerUIContent == null || (guests = premierBannerUIContent.getGuests()) == null || !(!guests.isEmpty())) {
                        PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter2 = this.viewPartyAdapter;
                        if (peekViewGeniePlusFeaturesAdapter2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPartyAdapter");
                        } else {
                            peekViewGeniePlusFeaturesAdapter = peekViewGeniePlusFeaturesAdapter2;
                        }
                        peekViewGeniePlusFeaturesAdapter.setGuests(uIRecommenderItem.getGuestList(), (List) getViewModel().linkedGuests$recommender_lib_release().getValue());
                    } else {
                        PeekViewPartyAdapter peekViewPartyAdapter = this.viewPartyAdapter;
                        if (peekViewPartyAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPartyAdapter");
                            peekViewPartyAdapter = null;
                        }
                        RecommenderPremierPassBannerContent premierBannerUIContent2 = uIRecommenderItem.getPremierBannerUIContent();
                        peekViewPartyAdapter.setLinkedGuests(premierBannerUIContent2 != null ? premierBannerUIContent2.getGuests() : null);
                    }
                    SubMenuAnalytics subMenuAnalytics = getSubMenuAnalytics();
                    String simpleName = PeekViewSubMenuFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    subMenuAnalytics.trackItinerarySubmenuViewParty(simpleName, uIRecommenderItem);
                }
                com.google.android.material.bottomsheet.a dialog = getDialog();
                Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorI = dialog.i();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI, "getBehavior(...)");
                bottomSheetBehaviorI.setPeekHeight((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                getBinding().submenuContent.setVisibility(8);
                getBinding().partyContainer.setVisibility(0);
                getBinding().confirmContainer.setVisibility(8);
                return;
            case 3:
                UIRecommenderItem uIRecommenderItem2 = this.selectedItem;
                if (uIRecommenderItem2 != null) {
                    SubMenuAnalytics subMenuAnalytics2 = getSubMenuAnalytics();
                    String simpleName2 = PeekViewSubMenuFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    subMenuAnalytics2.trackItinerarySubmenuViewParty(simpleName2, uIRecommenderItem2);
                }
                com.google.android.material.bottomsheet.a dialog2 = getDialog();
                Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorI2 = dialog2.i();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI2, "getBehavior(...)");
                bottomSheetBehaviorI2.setPeekHeight((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                getBinding().submenuContent.setVisibility(8);
                getBinding().partyContainer.setVisibility(0);
                getBinding().confirmContainer.setVisibility(8);
                return;
            case 4:
                getBinding().submenuContent.setVisibility(8);
                UIRecommenderItem uIRecommenderItem3 = this.selectedItem;
                if (uIRecommenderItem3 != null) {
                    SubMenuAnalytics subMenuAnalytics3 = getSubMenuAnalytics();
                    String simpleName3 = PeekViewSubMenuFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                    subMenuAnalytics3.trackItinerarySubmenuViewParty(simpleName3, uIRecommenderItem3);
                }
                getBinding().partyContainer.setVisibility(0);
                getBinding().confirmContainer.setVisibility(0);
                return;
            case 5:
                r rVarRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                setExpeditedAccessAdapter(new PeekViewExpeditedAccessAdapter(rVarRequireActivity));
                com.google.android.material.bottomsheet.a dialog3 = getDialog();
                Intrinsics.checkNotNull(dialog3, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorI3 = dialog3.i();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI3, "getBehavior(...)");
                bottomSheetBehaviorI3.setPeekHeight((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                getBinding().popupDialogActivityTitle.setText(getRecommenderThemer().getString(MerlinStringType.GeniePlusExpeditedAccessHeaderTitle));
                getBinding().submessageContent.setText(getRecommenderThemer().getString(MerlinStringType.GeniePlusExpeditedAccessHeaderMessage));
                getBinding().expeditedAccessContent.setAdapter(getExpeditedAccessAdapter());
                getBinding().submenuContent.setVisibility(8);
                getBinding().partyContainer.setVisibility(8);
                getBinding().confirmContainer.setVisibility(8);
                getBinding().submessageContent.setVisibility(0);
                getBinding().geniePlusFeaturesContent.setVisibility(8);
                getBinding().expeditedAccessContent.setVisibility(0);
                OldOnboardingViewModel viewModel = getViewModel();
                List list = (List) viewModel.guestsInParty$recommender_lib_release().getValue();
                int size = list != null ? list.size() : 0;
                GeniePlusAnalytics geniePlusAnalytics = getGeniePlusAnalytics();
                String simpleName4 = PeekViewSubMenuFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                geniePlusAnalytics.trackGeniePlusEligibleAttractionsLoaded(simpleName4, DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) viewModel.selectedDate$recommender_lib_release().getValue()), size, (NextAvailEAExperience[]) viewModel.geniePlusNextAvailableEAExperiences$recommender_lib_release().getValue());
                return;
            case 6:
                com.google.android.material.bottomsheet.a dialog4 = getDialog();
                Intrinsics.checkNotNull(dialog4, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorI4 = dialog4.i();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI4, "getBehavior(...)");
                bottomSheetBehaviorI4.setPeekHeight((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                String string = getRecommenderThemer().getString(MerlinStringType.GetGeniePlusTermsAndConditionsHeaderTitle);
                getBinding().popupDialogActivityTitle.setText(string);
                getBinding().popupDialogActivityTitle.setContentDescription(string);
                getBinding().submessageContent.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusTermsAndConditionsHeaderMessage));
                getBinding().submenuContent.setVisibility(8);
                getBinding().partyContainer.setVisibility(8);
                getBinding().confirmContainer.setVisibility(8);
                getBinding().expeditedAccessContent.setVisibility(8);
                getBinding().geniePlusFeaturesContent.setVisibility(8);
                getBinding().submessageContent.setVisibility(0);
                TextView textView = getBinding().submessageContent;
                Intrinsics.checkNotNullExpressionValue(textView, "submessageContent");
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.recommender_margin_xlarge);
                textView.setLayoutParams(marginLayoutParams);
                getBinding().submessageContent.setMovementMethod(new ScrollingMovementMethod());
                long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) getViewModel().selectedDate$recommender_lib_release().getValue());
                GeniePlusAnalytics geniePlusAnalytics2 = getGeniePlusAnalytics();
                String simpleName5 = PeekViewSubMenuFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                geniePlusAnalytics2.trackGeniePlusTermsAndConditionsLoad(simpleName5, jOrTodayTrimedTime);
                return;
            case 7:
                r rVarRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
                this.geniePlusFeaturesAdapter = new PeekViewGeniePlusFeaturesAdapter(rVarRequireActivity2, this);
                RecyclerView recyclerView = getBinding().geniePlusFeaturesContent;
                RecyclerView.h hVar = this.geniePlusFeaturesAdapter;
                if (hVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("geniePlusFeaturesAdapter");
                    hVar = null;
                }
                recyclerView.setAdapter(hVar);
                List<GeniePlusFeaturePeekViewData> geniePlusFeaturesPeekViewData = getRecommenderThemer().getGeniePlusFeaturesPeekViewData();
                ArrayList arrayList = new ArrayList();
                for (Object obj : geniePlusFeaturesPeekViewData) {
                    if (getAppVersionUtils().b(((GeniePlusFeaturePeekViewData) obj).getMinAppVersion(), false)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (!StringsKt.isBlank(((GeniePlusFeaturePeekViewData) obj2).getTitle())) {
                        arrayList2.add(obj2);
                    }
                }
                PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter3 = this.geniePlusFeaturesAdapter;
                if (peekViewGeniePlusFeaturesAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("geniePlusFeaturesAdapter");
                } else {
                    peekViewGeniePlusFeaturesAdapter = peekViewGeniePlusFeaturesAdapter3;
                }
                peekViewGeniePlusFeaturesAdapter.setGeniePlusFeatures(arrayList2);
                com.google.android.material.bottomsheet.a dialog5 = getDialog();
                Intrinsics.checkNotNull(dialog5, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                BottomSheetBehavior bottomSheetBehaviorI5 = dialog5.i();
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI5, "getBehavior(...)");
                bottomSheetBehaviorI5.setPeekHeight((int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.75d));
                TextView textView2 = getBinding().popupDialogActivityTitle;
                String string2 = getRecommenderThemer().getString(MerlinStringType.GeniePlusFeaturesPeekViewHeaderTitle);
                textView2.setText(string2);
                textView2.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, string2))));
                getBinding().submenuContent.setVisibility(8);
                getBinding().partyContainer.setVisibility(8);
                getBinding().confirmContainer.setVisibility(8);
                getBinding().submessageContent.setVisibility(8);
                getBinding().expeditedAccessContent.setVisibility(8);
                getBinding().geniePlusFeaturesContent.setVisibility(0);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setSubMenuAnalytics(@NotNull SubMenuAnalytics subMenuAnalytics) {
        Intrinsics.checkNotNullParameter(subMenuAnalytics, "<set-?>");
        this.subMenuAnalytics = subMenuAnalytics;
    }

    public final void setViewModel(@NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "<set-?>");
        this.viewModel = oldOnboardingViewModel;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void showLinkTicket() {
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void toggledGuestSelection(boolean selected) {
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void toggledSelectAll(boolean selected) {
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void updatedPartySize(int size) {
    }
}
