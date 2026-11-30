package com.disney.wdpro.recommender.core.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityWhyThis;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.hub.OrionHubViewModel;
import com.disney.wdpro.ma.orion.ui.pam.jam.OrionPamJamPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.jam.config.OrionPamJamPurchaseNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConfiguration;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryCardAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.SwapExperienceAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewDatePickerFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSubMenuFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.SwapExperiencesModalFragment;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.interfaces.ItineraryErrorActions;
import com.disney.wdpro.recommender.core.interfaces.RecommenderNavigationConfig;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.event.GetAlternateItineraryItemsEvent;
import com.disney.wdpro.recommender.core.manager.event.RemoveItineraryItemEvent;
import com.disney.wdpro.recommender.core.model.RecommenderPeekViewSubMenuInputArguments;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.RecommenderSubMenuSharedViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.AddMustDoAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.GetAlternateItineraryItemsAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.GetPersonalScheduleItemAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.MarkRecommendationCompleteAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.RemoveItineraryItemAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.RemoveRecommendationAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.SwapItineraryItemAttempt;
import com.disney.wdpro.recommender.databinding.FragmentItineraryBinding;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.EAExperience;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.PerformanceUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.RecommenderUserUtils;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.ResortGuestType;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.ViewUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.common.ChatWithCastFooterAdapter;
import com.disney.wdpro.recommender.ui.common.DisclaimerFooterAdapter;
import com.disney.wdpro.recommender.ui.common.DividerHorizontalLineAdapter;
import com.disney.wdpro.recommender.ui.common.GetGeniePlusItemAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderBannersAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderRACardAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderSectionHeaderWithIconAdapter;
import com.disney.wdpro.recommender.ui.decorator.ClickableRecommenderDelegateDecorator;
import com.disney.wdpro.recommender.ui.event.GetSwapExperienceEvent;
import com.disney.wdpro.recommender.ui.interfaces.DatePickerActions;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itemdecoration.GradientItemDecoration;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryErrorHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryExistingPlanHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryIndicatorHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosContainerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosParkSeparatorAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryParkHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryPlanHoursAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryRecommendationsContainerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderDayOfAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderPreArrivalAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpReminderUiItemFactoryProvider;
import com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.RecommenderLLBundleBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayState;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderMyDayViewModelEvents;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderRAContent;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.recommended_activities.RecommenderRAUIRecommenderItemFactory;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemTransformer;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.recommender.bottomsheet.WhyThisRecommenderBottomSheet;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000Ô\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ô\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0002ô\u0002B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\rJ9\u0010\u001c\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010$\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010'J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010\u001fJ\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010\u001fJ\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010\u001fJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010\u001fJ\u0017\u00100\u001a\u00020 2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0019H\u0002¢\u0006\u0004\b3\u0010'J\u000f\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\b4\u0010\rJ)\u00108\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00192\b\b\u0002\u00107\u001a\u00020 H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b:\u0010\rJ\u000f\u0010;\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010\rJ\u0017\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0019H\u0002¢\u0006\u0004\b=\u0010'J\u0015\u0010@\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020BH\u0014¢\u0006\u0004\bD\u0010EJ-\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010G\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\u00112\u0006\u0010O\u001a\u00020L¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\u00112\u0006\u0010O\u001a\u00020L2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010\rJ\u000f\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bU\u0010\rJ\u000f\u0010V\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010\rJ\u000f\u0010W\u001a\u00020\u0011H\u0016¢\u0006\u0004\bW\u0010\rJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bX\u0010\u001fJ\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bY\u0010\u001fJ1\u0010\\\u001a\u00020\u00112\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00150Z2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\\\u0010]J5\u0010\\\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010^\u001a\u00020 H\u0016¢\u0006\u0004\b\\\u0010_J\u000f\u0010`\u001a\u00020\u0011H\u0016¢\u0006\u0004\b`\u0010\rJ\u001f\u0010b\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010a\u001a\u00020 H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00112\u0006\u0010d\u001a\u00020\u0015H\u0016¢\u0006\u0004\be\u0010\u001fJ\u0017\u0010f\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bh\u0010\u001fJ\u0017\u0010i\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bi\u0010\u001fJ\u0017\u0010k\u001a\u00020\u00112\u0006\u0010j\u001a\u00020\u0019H\u0016¢\u0006\u0004\bk\u0010'J#\u0010l\u001a\u00020\u00112\b\u0010j\u001a\u0004\u0018\u00010\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bn\u0010\u001fJ%\u0010q\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010p\u001a\b\u0012\u0004\u0012\u00020o0ZH\u0016¢\u0006\u0004\bq\u0010rJ/\u0010v\u001a\u00020\u00112\u001e\u0010u\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0002\b\u00030sj\f\u0012\u0004\u0012\u00020\u0019\u0012\u0002\b\u0003`tH\u0016¢\u0006\u0004\bv\u0010wJ\u001f\u0010{\u001a\u00020\u00112\u0006\u0010y\u001a\u00020x2\u0006\u0010z\u001a\u00020\u0015H\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\u0011H\u0016¢\u0006\u0004\b}\u0010\rJ\u0019\u0010~\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b~\u0010'J\u0017\u0010\u007f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u007f\u0010\u001fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\rJ\u0019\u0010\u0081\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u001fJ\u0019\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u001fJ$\u0010\u0083\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010j\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0085\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0005\b\u0085\u0001\u0010\u001fJ\u0019\u0010\u0086\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u001fJ\u0019\u0010\u0087\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u001fJ\u0019\u0010\u0088\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u001fJ\u0019\u0010\u0089\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u001fJ\u0011\u0010\u008a\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\rJ\u0011\u0010\u008b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\rJ\u0011\u0010\u008c\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\rJ%\u0010\u008e\u0001\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0007\u0010\u008d\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J%\u0010\u0090\u0001\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0007\u0010\u008d\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u001c\u0010\u0093\u0001\u001a\u00020\u00112\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001c\u0010\u0096\u0001\u001a\u00020\u00112\b\u0010\u0092\u0001\u001a\u00030\u0095\u0001H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001c\u0010\u0099\u0001\u001a\u00020\u00112\b\u0010\u0092\u0001\u001a\u00030\u0098\u0001H\u0007¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\u00112\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b\u009c\u0001\u0010'J\u001c\u0010\u009d\u0001\u001a\u00020\u00112\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b\u009d\u0001\u0010'J'\u0010¡\u0001\u001a\u00020\u00112\u0013\u0010 \u0001\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u009f\u0001\u0018\u00010\u009e\u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0019\u0010£\u0001\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0005\b£\u0001\u0010'J\u000f\u0010¤\u0001\u001a\u00020\u0011¢\u0006\u0005\b¤\u0001\u0010\rJ\u0011\u0010¥\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b¥\u0001\u0010\rJ0\u0010ª\u0001\u001a\u00020\u00112\u0007\u0010¦\u0001\u001a\u00020>2\u0007\u0010§\u0001\u001a\u00020>2\n\u0010©\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020\u00112\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010'J&\u0010\u001e\u001a\u00020\u00112\u0014\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190®\u0001H\u0016¢\u0006\u0005\b\u001e\u0010°\u0001J\u0012\u0010±\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0011\u0010³\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b³\u0001\u0010\rJ\u001b\u0010µ\u0001\u001a\u00020\u00112\u0007\u0010\u0016\u001a\u00030´\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R*\u0010Æ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Í\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R1\u0010â\u0001\u001a\u00030á\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\bâ\u0001\u0010ã\u0001\u0012\u0005\bè\u0001\u0010\r\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010ê\u0001\u001a\u00030é\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R*\u0010ñ\u0001\u001a\u00030ð\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R*\u0010ø\u0001\u001a\u00030÷\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R*\u0010ÿ\u0001\u001a\u00030þ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R*\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R*\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0002\u0010\u008e\u0002\u001a\u0006\b\u008d\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R*\u0010\u0093\u0002\u001a\u00030\u0092\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0093\u0002\u0010\u0094\u0002\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R*\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R1\u0010¢\u0002\u001a\n\u0012\u0005\u0012\u00030¡\u00020 \u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¢\u0002\u0010£\u0002\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R*\u0010©\u0002\u001a\u00030¨\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b©\u0002\u0010ª\u0002\u001a\u0006\b«\u0002\u0010¬\u0002\"\u0006\b\u00ad\u0002\u0010®\u0002R*\u0010°\u0002\u001a\u00030¯\u00028\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R!\u0010º\u0002\u001a\u00030¡\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0002\u0010·\u0002\u001a\u0006\b¸\u0002\u0010¹\u0002R\u001c\u0010¼\u0002\u001a\u0005\u0018\u00010»\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R\u001a\u0010¿\u0002\u001a\u00030¾\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u0019\u0010Á\u0002\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R\u001b\u0010Ã\u0002\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002R!\u0010Ê\u0002\u001a\u00030Å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0002\u0010Ç\u0002\u001a\u0006\bÈ\u0002\u0010É\u0002R\u001b\u0010Ë\u0002\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002R\u001c\u0010Î\u0002\u001a\u0005\u0018\u00010Í\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R\u001c\u0010Ñ\u0002\u001a\u0005\u0018\u00010Ð\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002R\u001c\u0010Ô\u0002\u001a\u0005\u0018\u00010Ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0002\u0010Õ\u0002R(\u0010Ö\u0002\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÖ\u0002\u0010×\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002\"\u0005\bÚ\u0002\u0010AR\u0019\u0010Û\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u001c\u0010Þ\u0002\u001a\u0005\u0018\u00010Ý\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R)\u0010à\u0002\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bà\u0002\u0010Â\u0002\u001a\u0006\bá\u0002\u0010²\u0001\"\u0006\bâ\u0002\u0010ã\u0002R)\u0010ä\u0002\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0002\u0010Â\u0002\u001a\u0006\bå\u0002\u0010²\u0001\"\u0006\bæ\u0002\u0010ã\u0002R\u001b\u0010ç\u0002\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010è\u0002R\u0019\u0010é\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0002\u0010Ü\u0002R\u001c\u0010ë\u0002\u001a\u0005\u0018\u00010ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0002\u0010ì\u0002R\u001b\u0010í\u0002\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0002\u0010è\u0002R\u001b\u0010î\u0002\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0002\u0010è\u0002R\u001c\u0010ð\u0002\u001a\u0005\u0018\u00010ï\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u0019\u0010ò\u0002\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0002\u0010Â\u0002R\u0019\u0010ó\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0002\u0010Ü\u0002¨\u0006õ\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryErrorActions;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/support/dialog/p$d;", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$CastChatActions;", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter$GetGeniePlusItemActions;", "Lbn/a;", "<init>", "()V", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "setupItineraryAdapter", "()Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "", "startLoading", "setupViewObserving", "retrieveItinerary", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "item", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "state", "", "subMenuTitle", "parkId", "displaySubMenu", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;Ljava/lang/String;Ljava/lang/String;)V", "trackItineraryCardClick", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "", "useCache", "Ljava/util/Date;", "date", "showReloadItinerary", "(ZLjava/util/Date;)V", "goToTipBoardWithParkId", "(Ljava/lang/String;)V", "facilityId", "navigatetoDirections", "removeGeniePlusReminder", "digitalKeyDLR", "updateCheckInDLR", "resortCtaAction", "Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "resortCardViewModel", "navigateToDeepLinkForResort", "(Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;)Z", "url", "navigateDeepLink", "emptyItineraryCheck", "title", "message", "allowExit", "showStartOverPrompt", "(Ljava/lang/String;Ljava/lang/String;Z)V", "exitFlow", "itineraryLoadFailAnalytics", "textToAnnounce", "sendAnnouncementEvent", "", "page", "goToPage", "(I)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "expand", "(Landroid/view/View;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "onResume", "onPause", "displayReadOnlyPartyMenu", "displayAdjustPartyMenu", "", "items", "displayTopSubMenu", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "skipAnalyticsTracking", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;Ljava/lang/String;Z)V", "displayDatePicker", "sendActionAnalytics", "displayItemDetails", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Z)V", "itineraryItem", "onSwapExperienceButtonClick", "onChosenDateChanged", "(Ljava/util/Date;)V", "removeItemFromItinerary", "hideGenieReminder", "deepLink", "navigateToDeepLink", "onModify", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "removeItemFromRecommendations", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "setGuests", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/util/List;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "details", "displaySwapExperienceDialog", "(Ljava/util/HashMap;)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "uiRecommenderItem", "displayWhyThisPeekView", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "goToTipBoard", "getDirectionsTo", "displayGetDirectionsDialog", "navigateToParkHopper", "viewMenu", "cancelWalkUp", "redeem", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;)V", "removeVQReminder", "digitalKey", "startCheckIn", "updateCheckIn", "changeGuests", "dismissPeekView", "onChatWithCastClicked", "viewMyMap", "itineraryDate", RecommenderConstants.DeepLinkParameters.EDIT_PREFERENCES, "(Ljava/lang/String;Ljava/lang/String;)V", "editMustDos", "Lcom/disney/wdpro/recommender/ui/event/GetSwapExperienceEvent;", "event", "onGetSwapExperiencesEvent", "(Lcom/disney/wdpro/recommender/ui/event/GetSwapExperienceEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;", "onGetAlternateItineraryItemsEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/GetAlternateItineraryItemsEvent;)V", "Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;", "onRemoveItineraryItemEvent", "(Lcom/disney/wdpro/recommender/core/manager/event/RemoveItineraryItemEvent;)V", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "", "navigationEntry", "navigateTo", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "navigateToOnboarding", "startOver", "reloadItinerary", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "deeplink", "onGetGeniePlusItemClicked", "", "analyticsMap", "(Ljava/util/Map;)V", "onBackPressed", "()Z", "swapExperiencesDestroyed", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "trackGeniePlusFeature", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "subMenuAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "getSubMenuAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "setSubMenuAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics;", "itineraryCardAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics;", "getItineraryCardAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics;", "setItineraryCardAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "swapExperienceAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "getSwapExperienceAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "setSwapExperienceAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Loo/n;", "facilityStatusRepository", "Loo/n;", "getFacilityStatusRepository", "()Loo/n;", "setFacilityStatusRepository", "(Loo/n;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "recommenderConfiguration", "Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "getRecommenderConfiguration", "()Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "setRecommenderConfiguration", "(Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "isRAVisibleUseCase", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "()Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "setRAVisibleUseCase", "(Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "geniePlusReminderUiItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "getGeniePlusReminderUiItemFactory$recommender_lib_release", "()Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;", "setGeniePlusReminderUiItemFactory$recommender_lib_release", "(Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;", "rAUIRecommenderItemFactory", "Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;", "getRAUIRecommenderItemFactory$recommender_lib_release", "()Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;", "setRAUIRecommenderItemFactory$recommender_lib_release", "(Lcom/disney/wdpro/recommender/ui/itinerary/recommended_activities/RecommenderRAUIRecommenderItemFactory;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel;", "myDayViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getMyDayViewModelFactory$recommender_lib_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setMyDayViewModelFactory$recommender_lib_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$recommender_lib_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$recommender_lib_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "recommenderSubMenuSharedViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "getRecommenderSubMenuSharedViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "setRecommenderSubMenuSharedViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;)V", "myDayViewModel$delegate", "Lkotlin/Lazy;", "getMyDayViewModel", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel;", "myDayViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryPtrHeader;", "headerView", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryPtrHeader;", "isInitialLoad", "Z", "isRefreshUserTriggered", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", "binding", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/google/android/material/bottomsheet/a;", "popUpDialog", "Lcom/google/android/material/bottomsheet/a;", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment;", "swapExperiencesModalFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment;", "scrollPosition", "I", "getScrollPosition", "()I", "setScrollPosition", "fragmentTitle", "Ljava/lang/String;", "Landroidx/recyclerview/widget/RecyclerView$v;", "contextScrollListener", "Landroidx/recyclerview/widget/RecyclerView$v;", "preventScrolling", "getPreventScrolling", "setPreventScrolling", "(Z)V", "animatingSummaryItem", "getAnimatingSummaryItem", "setAnimatingSummaryItem", "currentSelectedUIRecommenderItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "Lcom/google/android/material/bottomsheet/b;", "currentPeekView", "Lcom/google/android/material/bottomsheet/b;", "recommenderItemToSwap", "recommenderItemToRemove", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "loaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "gettingPersonalScheduleItem", "siteScheme", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nItineraryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ItineraryFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2267:1\n106#2,15:2268\n1#3:2283\n1#3:2303\n1563#4:2284\n1634#4,3:2285\n774#4:2288\n865#4,2:2289\n295#4,2:2291\n1617#4,9:2293\n1869#4:2302\n1870#4:2304\n1626#4:2305\n1400#5,2:2306\n*S KotlinDebug\n*F\n+ 1 ItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ItineraryFragment\n*L\n252#1:2268,15\n775#1:2303\n2015#1:2284\n2015#1:2285,3\n2072#1:2288\n2072#1:2289,2\n2114#1:2291,2\n775#1:2293,9\n775#1:2302\n775#1:2304\n775#1:2305\n835#1:2306,2\n*E\n"})
public final class ItineraryFragment extends RecommenderBaseFragment implements ViewPageActions, RecommenderItemActions, DatePickerActions, SwapExperiencesActions, ItineraryErrorActions, ItineraryActions, com.disney.wdpro.support.dialog.p.d, ChatWithCastFooterAdapter.CastChatActions, GetGeniePlusItemAdapter.GetGeniePlusItemActions, bn.a {

    @NotNull
    private static final String TAG_PEEK_VIEW_DATE_PICKER_FRAGMENT = "PEEK_VIEW_DATE_PICKER_FRAGMENT";

    @NotNull
    private static final String TAG_PEEK_VIEW_SUBMENU_FRAGMENT = "PEEK_VIEW_SUBMENU_FRAGMENT";

    @NotNull
    private static final String TAG_SWAP_EXPERIENCES_SUBMENU_FRAGMENT = "SWAP_EXPERIENCES_SUBMENU_FRAGMENT";
    private boolean animatingSummaryItem;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding;

    @Nullable
    private RecyclerView.v contextScrollListener;

    @Nullable
    private com.google.android.material.bottomsheet.b currentPeekView;

    @Nullable
    private UIRecommenderItem currentSelectedUIRecommenderItem;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public oo.n facilityStatusRepository;

    @NotNull
    private String fragmentTitle;

    @Inject
    public RecommenderGpReminderUiItemFactoryProvider geniePlusReminderUiItemFactory;
    private boolean gettingPersonalScheduleItem;
    private ItineraryPtrHeader headerView;
    private boolean isInitialLoad;

    @Inject
    public RecommenderIsRAVisibleUseCase isRAVisibleUseCase;

    @Nullable
    private Boolean isRefreshUserTriggered;

    @Nullable
    private ItineraryAdapter itineraryAdapter;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public ItineraryCardAnalytics itineraryCardAnalytics;

    @NotNull
    private String itineraryId;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Nullable
    private LottieLoaderFragment loaderFragment;

    @Nullable
    private LinearLayoutManager mLayoutManager;

    /* JADX INFO: renamed from: myDayViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy myDayViewModel;

    @Inject
    public MAViewModelFactory<RecommenderMyDayViewModel> myDayViewModelFactory;

    @Nullable
    private com.google.android.material.bottomsheet.a popUpDialog;
    private boolean preventScrolling;

    @Inject
    public RecommenderRAUIRecommenderItemFactory rAUIRecommenderItemFactory;

    @Inject
    public RecommenderConfiguration recommenderConfiguration;

    @Nullable
    private UIRecommenderItem recommenderItemToRemove;

    @Nullable
    private UIRecommenderItem recommenderItemToSwap;
    public RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    private int scrollPosition;

    @Inject
    public SharedPreferences sharedPreferences;

    @NotNull
    private String siteScheme;

    @Inject
    public SubMenuAnalytics subMenuAnalytics;

    @Inject
    public SwapExperienceAnalytics swapExperienceAnalytics;

    @Nullable
    private SwapExperiencesModalFragment swapExperiencesModalFragment;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ItineraryFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment$Companion;", "", "<init>", "()V", "TAG_PEEK_VIEW_SUBMENU_FRAGMENT", "", "TAG_SWAP_EXPERIENCES_SUBMENU_FRAGMENT", "TAG_PEEK_VIEW_DATE_PICKER_FRAGMENT", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ItineraryFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final ItineraryFragment newInstance(@Nullable Bundle args) {
            ItineraryFragment itineraryFragment = new ItineraryFragment();
            itineraryFragment.setArguments(args);
            return itineraryFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr[ItineraryItem.ItemType.PP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItineraryItem.ItemType.RESORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItineraryItem.ItemType.EA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItineraryItem.ItemType.VQ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItineraryItem.ItemType.TSR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$onViewCreated$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/recommender/core/fragments/ItineraryFragment$onViewCreated$2", "Ld90/b;", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "", "onRefreshBegin", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onRefreshFinish", "()V", "Landroid/view/View;", "content", "header", "", "checkCanDoRefresh", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;Landroid/view/View;Landroid/view/View;)Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass2 implements d90.b {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onRefreshBegin$lambda$0(ItineraryFragment itineraryFragment) {
            if (!itineraryFragment.isInitialLoad) {
                itineraryFragment.getItineraryAnalytics().trackItineraryRefresh();
            }
            itineraryFragment.getBinding().pullToRefreshContainer.setEnabled(false);
            itineraryFragment.startLoading();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onRefreshFinish$lambda$1(ItineraryFragment itineraryFragment) {
            itineraryFragment.getBinding().pullToRefreshContainer.setEnabled(true);
            itineraryFragment.isInitialLoad = false;
            itineraryFragment.isRefreshUserTriggered = null;
            itineraryFragment.dismissPeekView();
            return Unit.INSTANCE;
        }

        public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
            OrionHubActions activity = ItineraryFragment.this.getActivity();
            OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
            return super.checkCanDoRefresh(frame, content, header) && Intrinsics.areEqual(orionHubActions != null ? orionHubActions.getToolbarState() : null, OrionHubViewModel.OrionHubToolbarState.Expanded.INSTANCE);
        }

        public void onRefreshBegin(PtrBaseContainer frame) {
            final ItineraryFragment itineraryFragment = ItineraryFragment.this;
            itineraryFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.u1
                public final Object invoke() {
                    return ItineraryFragment.AnonymousClass2.onRefreshBegin$lambda$0(itineraryFragment);
                }
            });
        }

        public void onRefreshFinish() {
            final ItineraryFragment itineraryFragment = ItineraryFragment.this;
            itineraryFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.v1
                public final Object invoke() {
                    return ItineraryFragment.AnonymousClass2.onRefreshFinish$lambda$1(itineraryFragment);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeGeniePlusReminder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeGeniePlusReminder$1", f = "ItineraryFragment.kt", i = {}, l = {1647}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00001 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00001(UIRecommenderItem uIRecommenderItem, Continuation<? super C00001> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00001(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$1", f = "ItineraryFragment.kt", i = {}, l = {1322}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00011 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00011(UIRecommenderItem uIRecommenderItem, Continuation<? super C00011> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00011(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ItineraryFragment.this.dismissPeekView();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$2", f = "ItineraryFragment.kt", i = {}, l = {1337}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00022 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00022(UIRecommenderItem uIRecommenderItem, Continuation<? super C00022> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00022(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$4", f = "ItineraryFragment.kt", i = {}, l = {1345}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(UIRecommenderItem uIRecommenderItem, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new AnonymousClass4(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$1", f = "ItineraryFragment.kt", i = {}, l = {1400}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00031 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00031(UIRecommenderItem uIRecommenderItem, Continuation<? super C00031> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00031(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OldOnboardingViewModel oldOnboardingViewModel = ItineraryFragment.this.viewModel;
                if (oldOnboardingViewModel != null) {
                    oldOnboardingViewModel.addDayNoRecommendedActivity$recommender_lib_release();
                }
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ItineraryFragment.this.dismissPeekView();
            ItineraryFragment.this.emptyItineraryCheck();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$2", f = "ItineraryFragment.kt", i = {}, l = {1407}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00042 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;
        final /* synthetic */ ItineraryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00042(UIRecommenderItem uIRecommenderItem, ItineraryFragment itineraryFragment, Continuation<? super C00042> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
            this.this$0 = itineraryFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00042(this.$item, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Function1 onRACardRemoved;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderRAContent recommenderRAActivityContent = this.$item.getRecommenderRAActivityContent();
                if (recommenderRAActivityContent != null && (onRACardRemoved = recommenderRAActivityContent.getOnRACardRemoved()) != null) {
                    onRACardRemoved.invoke(this.$item.getRecommendedActivityType());
                }
                ItineraryAdapter itineraryAdapter = this.this$0.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.dismissPeekView();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromRecommendations$3", f = "ItineraryFragment.kt", i = {0, 0}, l = {1415}, m = "invokeSuspend", n = {"bundleBanner", "$i$a$-let-ItineraryFragment$removeItemFromRecommendations$3$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ ItineraryFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(UIRecommenderItem uIRecommenderItem, ItineraryFragment itineraryFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
            this.this$0 = itineraryFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$item, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecommenderLLBundleContent bundleBannerContent = this.$item.getBundleBannerContent();
                if (bundleBannerContent != null) {
                    ItineraryFragment itineraryFragment = this.this$0;
                    UIRecommenderItem uIRecommenderItem = this.$item;
                    bundleBannerContent.getOnBundleRemoved().invoke(bundleBannerContent.getDisplayState().name());
                    ItineraryAdapter itineraryAdapter = itineraryFragment.itineraryAdapter;
                    if (itineraryAdapter != null) {
                        String id = uIRecommenderItem.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(bundleBannerContent);
                        this.I$0 = 0;
                        this.label = 1;
                        if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeVQReminder$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeVQReminder$2", f = "ItineraryFragment.kt", i = {}, l = {1632}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00052 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ UIRecommenderItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00052(UIRecommenderItem uIRecommenderItem, Continuation<? super C00052> continuation) {
            super(2, continuation);
            this.$item = uIRecommenderItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00052(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ItineraryAdapter itineraryAdapter = ItineraryFragment.this.itineraryAdapter;
                if (itineraryAdapter != null) {
                    String id = this.$item.getId();
                    this.label = 1;
                    if (itineraryAdapter.removeItineraryItem(id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$2", f = "ItineraryFragment.kt", i = {}, l = {721}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00062 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C00062(Continuation<? super C00062> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItineraryFragment.this.new C00062(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i iVarX = po0.k.X(ItineraryFragment.this.getMyDayViewModel().getEvents());
                final ItineraryFragment itineraryFragment = ItineraryFragment.this;
                po0.j jVar = new po0.j() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment.setupViewObserving.2.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((RecommenderMyDayViewModelEvents) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final Object emit(RecommenderMyDayViewModelEvents recommenderMyDayViewModelEvents, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        if (recommenderMyDayViewModelEvents instanceof RecommenderMyDayViewModelEvents.NavigateToDeeplink) {
                            String deeplink = ((RecommenderMyDayViewModelEvents.NavigateToDeeplink) recommenderMyDayViewModelEvents).getDeeplink();
                            try {
                                Uri uri = Uri.parse(deeplink);
                                if (StringsKt.equals$default(uri.getQueryParameter(QueryParametersConstants.QP_TAB), QueryParametersConstants.TAB_TIP, false, 2, (Object) null)) {
                                    itineraryFragment.goToTipBoardWithParkId(uri.getQueryParameter("parkId"));
                                    return Unit.INSTANCE;
                                }
                                itineraryFragment.navigateTo(StringsKt.startsWith$default(deeplink, RecommenderConstants.HTTP, false, 2, (Object) null) ? new DeepLinkNavigationEntry.b(deeplink).l().k() : new DeepLinkNavigationEntry.b(deeplink).k());
                            } catch (Exception e) {
                                ((com.disney.wdpro.commons.f) itineraryFragment).crashHelper.recordHandledException(e);
                                return Unit.INSTANCE;
                            }
                        } else {
                            if (!(recommenderMyDayViewModelEvents instanceof RecommenderMyDayViewModelEvents.UpdateUIRecommenderWaitTimes)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ItineraryAdapter itineraryAdapter = itineraryFragment.itineraryAdapter;
                            if (itineraryAdapter != null) {
                                itineraryAdapter.updateUIRecommenderWaitTimes();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (iVarX.collect(jVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ItineraryFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.g1
            public final Object invoke() {
                return this.a.getMyDayViewModelFactory$recommender_lib_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m124invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<androidx.lifecycle.x1>() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.x1 m125invoke() {
                return (androidx.lifecycle.x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.myDayViewModel = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(RecommenderMyDayViewModel.class), new Function0<androidx.lifecycle.w1>() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final androidx.lifecycle.w1 m126invoke() {
                return androidx.fragment.app.s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (z5.a) function3.invoke()) != null) {
                    return aVar;
                }
                androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(lazy);
                androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, function0);
        this.isInitialLoad = true;
        this.binding = FragmentViewBindingDelegateKt.viewBinding(this, ItineraryFragment$binding$2.INSTANCE);
        this.fragmentTitle = "";
        this.preventScrolling = true;
        this.itineraryId = "";
        this.siteScheme = "";
    }

    private final void digitalKeyDLR(UIRecommenderItem item) {
        ItineraryItem itineraryItem;
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        if (itineraryAdapter == null || (itineraryItem = itineraryAdapter.getItineraryItem(item.getId())) == null) {
            return;
        }
        Uri.Builder builderAppendEncodedPath = new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.k0.DIGITAL_KEY.getLink());
        Resort resort = itineraryItem.getResort();
        String reservationId = resort != null ? resort.getReservationId() : null;
        Intrinsics.checkNotNull(reservationId);
        Uri uriBuild = builderAppendEncodedPath.appendQueryParameter("TravelPlanSegmentId", reservationId).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String str = RecommenderConstants.DLR_SCHEME + RecommenderConstants.COLON + RecommenderConstants.DOUBLE_SLASH;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        String str2 = str + uriBuild;
        if (str2 != null) {
            navigateDeepLink(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayItemDetails$lambda$1$0(UIRecommenderItem uIRecommenderItem) {
        uIRecommenderItem.setDisableItemClick(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    private final void displaySubMenu(UIRecommenderItem item, PeekViewSubMenuFragment.StateEnum state, String subMenuTitle, String parkId) {
        IItinerary currentItinerary$recommender_lib_release;
        IItinerary currentItinerary$recommender_lib_release2;
        if (item != null) {
            this.currentSelectedUIRecommenderItem = item;
            RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
            if ((entryPoint == RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded || entryPoint == RecommenderEntryPoint.Onboarding_PreArrival) && Intrinsics.areEqual(item.getItemType(), "PP") && item.getActivityType() != null) {
                item.setName(item.getActivityType());
            }
        }
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        String id = null;
        this.itineraryId = String.valueOf((itineraryAdapter == null || (currentItinerary$recommender_lib_release2 = itineraryAdapter.getCurrentItinerary$recommender_lib_release()) == null) ? null : currentItinerary$recommender_lib_release2.getId());
        RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel = getRecommenderSubMenuSharedViewModel();
        int i = R.layout.itinerary_submenu_popup_dialog;
        ItineraryAdapter itineraryAdapter2 = this.itineraryAdapter;
        if (itineraryAdapter2 != null && (currentItinerary$recommender_lib_release = itineraryAdapter2.getCurrentItinerary$recommender_lib_release()) != null) {
            id = currentItinerary$recommender_lib_release.getId();
        }
        recommenderSubMenuSharedViewModel.setPeekViewSubMenuInputArguments(new RecommenderPeekViewSubMenuInputArguments(i, item, id, state, parkId, subMenuTitle));
        PeekViewSubMenuFragment peekViewSubMenuFragmentNewInstance = PeekViewSubMenuFragment.INSTANCE.newInstance();
        dismissPeekView();
        peekViewSubMenuFragmentNewInstance.setClickActions(this);
        this.currentPeekView = peekViewSubMenuFragmentNewInstance;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNull(childFragmentManager);
        peekViewSubMenuFragmentNewInstance.show(childFragmentManager, TAG_PEEK_VIEW_SUBMENU_FRAGMENT);
    }

    static /* synthetic */ void displaySubMenu$default(ItineraryFragment itineraryFragment, UIRecommenderItem uIRecommenderItem, PeekViewSubMenuFragment.StateEnum stateEnum, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        itineraryFragment.displaySubMenu(uIRecommenderItem, stateEnum, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emptyItineraryCheck() {
        IItinerary currentItinerary$recommender_lib_release;
        List items;
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        if (itineraryAdapter == null || (currentItinerary$recommender_lib_release = itineraryAdapter.getCurrentItinerary$recommender_lib_release()) == null || (items = currentItinerary$recommender_lib_release.getItems()) == null || !items.isEmpty()) {
            return;
        }
        showStartOverPrompt(getRecommenderThemer().getString(MerlinStringType.ItineraryEmptyItineraryTitle), getRecommenderThemer().getString(MerlinStringType.ItineraryEmptyItineraryDescription), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exitFlow() {
        dismissPeekView();
        SwapExperiencesModalFragment swapExperiencesModalFragment = this.swapExperiencesModalFragment;
        if (swapExperiencesModalFragment != null) {
            swapExperiencesModalFragment.dismiss();
        }
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentItineraryBinding getBinding() {
        return (FragmentItineraryBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecommenderMyDayViewModel getMyDayViewModel() {
        return (RecommenderMyDayViewModel) this.myDayViewModel.getValue();
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToTipBoardWithParkId(String parkId) {
        OrionHubActions activity = getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
        if (orionHubActions != null) {
            orionHubActions.switchTab(OrionHubTabType.TIP_BOARD, parkId);
        }
    }

    private final void itineraryLoadFailAnalytics() {
        String str;
        String parkName;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str2;
        List listSplit$default;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String str3 = "";
        if (oldOnboardingViewModel == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) == null || (str2 = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null || (listSplit$default = StringsKt.split$default(str2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        if (itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
            str3 = parkName;
        }
        linkedHashMap.put("location", str3);
        getItineraryAnalytics().trackItineraryLoadFail(linkedHashMap);
    }

    private final void navigateDeepLink(String url) {
        navigateTo(new DeepLinkNavigationEntry.b(url).k());
    }

    private final boolean navigateToDeepLinkForResort(ResortCardViewModel resortCardViewModel) {
        String str;
        String mainCtaDeeplink = resortCardViewModel.getMainCtaDeeplink();
        if (mainCtaDeeplink != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(getDestinationCode() == DestinationCode.WDW ? RecommenderConstants.WDW_SCHEME : RecommenderConstants.DLR_SCHEME);
            sb.append(RecommenderConstants.COLON);
            sb.append(RecommenderConstants.DOUBLE_SLASH);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = string + mainCtaDeeplink;
        } else {
            str = null;
        }
        if (str == null) {
            return false;
        }
        navigateDeepLink(str);
        return true;
    }

    private final void navigatetoDirections(String facilityId) {
        navigateDeepLink(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facilityId))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(ItineraryFragment itineraryFragment) {
        LocalDate displayDate;
        OldOnboardingViewModel oldOnboardingViewModel;
        PrePlanningFragment prePlanningFragment = itineraryFragment.getPrePlanningFragment();
        itineraryFragment.fragmentTitle = String.valueOf(prePlanningFragment != null ? prePlanningFragment.getFragmentDisplayName(itineraryFragment) : null);
        RecyclerView.v vVar = itineraryFragment.contextScrollListener;
        if (vVar != null) {
            itineraryFragment.getBinding().itineraryRvContent.removeOnScrollListener(vVar);
            itineraryFragment.getBinding().itineraryRvContent.addOnScrollListener(vVar);
        }
        androidx.fragment.app.r activity = itineraryFragment.getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? (OrionHubActions) activity : null;
        if (orionHubActions != null && (displayDate = orionHubActions.getDisplayDate()) != null && (oldOnboardingViewModel = itineraryFragment.viewModel) != null) {
            String string = displayDate.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            oldOnboardingViewModel.updateDate$recommender_lib_release(string);
        }
        itineraryFragment.retrieveItinerary();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageDeactivate$lambda$0(ItineraryFragment itineraryFragment) {
        RecyclerView recyclerView = itineraryFragment.getBinding().itineraryRvContent;
        recyclerView.invalidate();
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        recyclerView.smoothScrollToPosition(0);
        RecyclerView.v vVar = itineraryFragment.contextScrollListener;
        if (vVar != null) {
            recyclerView.removeOnScrollListener(vVar);
        }
        return Unit.INSTANCE;
    }

    private final void removeGeniePlusReminder(UIRecommenderItem item) {
        dismissPeekView();
        Set<String> stringSet = getSharedPreferences().getStringSet(RecommenderConstants.GENIE_PLUS_REMINDER_REMOVALS, new LinkedHashSet());
        if (stringSet != null) {
            stringSet.add(item.getId());
        }
        getSharedPreferences().edit().putStringSet(RecommenderConstants.GENIE_PLUS_REMINDER_REMOVALS, stringSet).apply();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00001(item, null), 3, (Object) null);
    }

    private final void resortCtaAction(UIRecommenderItem item) {
        Resort resort;
        ResortCardViewModel resortCardViewModel;
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem == null || (resort = itineraryItem.getResort()) == null || (resortCardViewModel = resort.getResortCardViewModel()) == null) {
            return;
        }
        navigateToDeepLinkForResort(resortCardViewModel);
    }

    private final void retrieveItinerary() {
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release2;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarItinerary$recommender_lib_release2 = oldOnboardingViewModel.itinerary$recommender_lib_release()) == null) ? null : (IItinerary) r0VarItinerary$recommender_lib_release2.getValue()) == null) {
            RecommenderMyDayViewModel.getItinerary$default(getMyDayViewModel(), true, (Date) null, 2, (Object) null);
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.getItinerary$recommender_lib_release();
                return;
            }
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel3.itinerary$recommender_lib_release()) == null || (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) == null) {
            return;
        }
        this.itineraryId = iItinerary.getId();
        int size = 0;
        this.preventScrolling = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("numPlans", Integer.valueOf(iItinerary.getItems().size()));
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel4.linkedGuests$recommender_lib_release()) != null && (list = (List) r0VarLinkedGuests$recommender_lib_release.getValue()) != null) {
            size = list.size();
        }
        linkedHashMap.put("numGuests", Integer.valueOf(size));
        PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        RecyclerView recyclerView = getBinding().itineraryRvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryRvContent");
        performanceUtils.logLoadTime(oVar, RecommenderConstants.ITINERARY_SCREEN, recyclerView, linkedHashMap);
    }

    private final void sendAnnouncementEvent(String textToAnnounce) {
        Object systemService = requireContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(ItineraryFragment.class.getName());
            accessibilityEventObtain.setPackageName(requireContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private final ItineraryAdapter setupItineraryAdapter() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Object applicationContext = contextRequireContext.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        RecommenderDelegateAdapter recommenderDelegateAdapterWithItineraryActions = ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().getRecommenderDelegateAdapter().withItineraryActions(this);
        Intrinsics.checkNotNull(recommenderDelegateAdapterWithItineraryActions, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem>");
        ClickableRecommenderDelegateDecorator clickableRecommenderDelegateDecoratorBuild = new ClickableRecommenderDelegateDecorator.Builder(recommenderDelegateAdapterWithItineraryActions).withClickHandlerActons(this).build();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Intrinsics.checkNotNull(oldOnboardingViewModel);
        ClickableRecommenderDelegateDecorator clickableRecommenderDelegateDecoratorBuild2 = new ClickableRecommenderDelegateDecorator.Builder(new ItineraryMustDosDelegateAdapter(contextRequireContext, this, oldOnboardingViewModel)).withClickHandlerActons(this).build();
        GetGeniePlusItemAdapter getGeniePlusItemAdapter = new GetGeniePlusItemAdapter(contextRequireContext, this);
        RecommenderBannersAdapter recommenderBannersAdapter = new RecommenderBannersAdapter(contextRequireContext, this);
        RecyclerView recyclerView = getBinding().itineraryRvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryRvContent");
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        Intrinsics.checkNotNull(oldOnboardingViewModel2);
        RecommenderGpReminderUiItemFactoryProvider geniePlusReminderUiItemFactory$recommender_lib_release = getGeniePlusReminderUiItemFactory$recommender_lib_release();
        androidx.lifecycle.x xVarA = androidx.lifecycle.f0.a(this);
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        return new ItineraryAdapter(contextRequireContext, this, recyclerView, oldOnboardingViewModel2, this, geniePlusReminderUiItemFactory$recommender_lib_release, xVarA, oVar, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(RecommenderConstants.RECOMMENDER_VIEW_TYPE), clickableRecommenderDelegateDecoratorBuild), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE), new ItinerarySummaryParkAdapter(contextRequireContext, this)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_PARK_HEADER_VIEW_TYPE), new ItineraryParkHeaderAdapter(contextRequireContext, this)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_EXISTING_PLAN_HEADER_VIEW_TYPE), new ItineraryExistingPlanHeaderAdapter(contextRequireContext)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_MUST_DOS_PARK_SEPARATOR_VIEW_TYPE), new ItineraryMustDosParkSeparatorAdapter(contextRequireContext, this)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_INDICATOR_HEADER_VIEW_TYPE), new ItineraryIndicatorHeaderAdapter()), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_ERROR_HEADER_VIEW_TYPE), new ItineraryErrorHeaderAdapter(contextRequireContext)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_PLAN_HOURS_VIEW_TYPE), new ItineraryPlanHoursAdapter(contextRequireContext)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_RECOMMENDATIONS_CONTAINER_VIEW_TYPE), new ItineraryRecommendationsContainerAdapter(contextRequireContext, clickableRecommenderDelegateDecoratorBuild)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_MUST_DOS_CONTAINER_VIEW_TYPE), new ItineraryMustDosContainerAdapter(contextRequireContext, clickableRecommenderDelegateDecoratorBuild2, this)), TuplesKt.to(Integer.valueOf(RecommenderConstants.GET_GENIE_PLUS_ITEM_VIEW_TYPE), getGeniePlusItemAdapter), TuplesKt.to(Integer.valueOf(RecommenderConstants.BANNER_VIEW_TYPE), recommenderBannersAdapter), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_DISCLAIMER_FOOTER_VIEW_TYPE), new DisclaimerFooterAdapter(contextRequireContext)), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_DIVIDER_LINE_VIEW_TYPE), new DividerHorizontalLineAdapter()), TuplesKt.to(Integer.valueOf(RecommenderConstants.ITINERARY_GENIE_PLUS_REMINDER_VIEW_TYPE), new RecommenderGeniePlusReminderDayOfAdapter(contextRequireContext, this, getRendererFactory$recommender_lib_release())), TuplesKt.to(1043, new RecommenderGeniePlusReminderPreArrivalAdapter(contextRequireContext, this, getRendererFactory$recommender_lib_release())), TuplesKt.to(1044, new RecommenderSectionHeaderWithIconAdapter()), TuplesKt.to(1045, new RecommenderRACardAdapter()), TuplesKt.to(1046, new RecommenderLLBundleBannerAdapter(this, getRendererFactory$recommender_lib_release())), TuplesKt.to(1049, new RecommenderPremierPassBannerAdapter(this))}));
    }

    private final void setupViewObserving() {
        androidx.lifecycle.m0<Event<MarkRecommendationCompleteAttempt>> markRecommendationCompleteAttempt;
        androidx.lifecycle.m0<Event<GetPersonalScheduleItemAttempt>> getPersonalScheduleItemAttempt;
        androidx.lifecycle.m0<Event<AddMustDoAttempt>> addMustDoAttempt;
        androidx.lifecycle.m0<Event<RemoveRecommendationAttempt>> removeRecommendationAttempt;
        androidx.lifecycle.m0<Event<RemoveItineraryItemAttempt>> removeItineraryItemAttempt;
        androidx.lifecycle.m0<Event<SwapItineraryItemAttempt>> swapItineraryItemAttempt;
        androidx.lifecycle.m0<Event<GetAlternateItineraryItemsAttempt>> getAlternateItineraryItemsAttempt;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        getMyDayViewModel().getMyDayStateLiveData().observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.q1
            public final Object invoke(Object obj) {
                return ItineraryFragment.setupViewObserving$lambda$0(this.a, (RecommenderMyDayState) obj);
            }
        }));
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00062(null), 3, (Object) null);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.resume();
        }
        getMyDayViewModel().listenWaitTimesForDestination();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel2.itinerary$recommender_lib_release()) != null && (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) != null) {
            this.itineraryId = iItinerary.getId();
            this.preventScrolling = false;
            getBinding().pullToRefreshContainer.refreshComplete();
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (getAlternateItineraryItemsAttempt = oldOnboardingViewModel3.getGetAlternateItineraryItemsAttempt()) != null) {
            getAlternateItineraryItemsAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.r1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$2(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (swapItineraryItemAttempt = oldOnboardingViewModel4.getSwapItineraryItemAttempt()) != null) {
            swapItineraryItemAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.s1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$3(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 != null && (removeItineraryItemAttempt = oldOnboardingViewModel5.getRemoveItineraryItemAttempt()) != null) {
            removeItineraryItemAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.t1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$4(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if (oldOnboardingViewModel6 != null && (removeRecommendationAttempt = oldOnboardingViewModel6.getRemoveRecommendationAttempt()) != null) {
            removeRecommendationAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.h1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$5(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
        if (oldOnboardingViewModel7 != null && (addMustDoAttempt = oldOnboardingViewModel7.getAddMustDoAttempt()) != null) {
            addMustDoAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.i1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$6(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel8 = this.viewModel;
        if (oldOnboardingViewModel8 != null && (getPersonalScheduleItemAttempt = oldOnboardingViewModel8.getGetPersonalScheduleItemAttempt()) != null) {
            getPersonalScheduleItemAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.j1
                public final Object invoke(Object obj) {
                    return ItineraryFragment.setupViewObserving$lambda$7(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel9 = this.viewModel;
        if (oldOnboardingViewModel9 == null || (markRecommendationCompleteAttempt = oldOnboardingViewModel9.getMarkRecommendationCompleteAttempt()) == null) {
            return;
        }
        markRecommendationCompleteAttempt.observe(getViewLifecycleOwner(), new ItineraryFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.k1
            public final Object invoke(Object obj) {
                return ItineraryFragment.setupViewObserving$lambda$8(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$0(ItineraryFragment itineraryFragment, RecommenderMyDayState recommenderMyDayState) throws NoWhenBranchMatchedException {
        String id;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        List list;
        List items;
        if (recommenderMyDayState instanceof RecommenderMyDayState.ErrorWhileLoading) {
            itineraryFragment.itineraryLoadFailAnalytics();
            LottieLoaderFragment lottieLoaderFragment = itineraryFragment.loaderFragment;
            if (lottieLoaderFragment != null) {
                lottieLoaderFragment.hideLoading();
            }
            itineraryFragment.getBinding().pullToRefreshContainer.refreshComplete();
            ItineraryAdapter itineraryAdapter = itineraryFragment.itineraryAdapter;
            if (itineraryAdapter != null) {
                itineraryAdapter.makeItin$recommender_lib_release(recommenderMyDayState);
            }
        } else if (recommenderMyDayState instanceof RecommenderMyDayState.Loaded) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            RecommenderMyDayState.Loaded loaded = (RecommenderMyDayState.Loaded) recommenderMyDayState;
            IItinerary itineraryItems = loaded.getItineraryItems();
            linkedHashMap.put("numPlans", Integer.valueOf((itineraryItems == null || (items = itineraryItems.getItems()) == null) ? 0 : items.size()));
            OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
            linkedHashMap.put("numGuests", Integer.valueOf((oldOnboardingViewModel == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel.linkedGuests$recommender_lib_release()) == null || (list = (List) r0VarLinkedGuests$recommender_lib_release.getValue()) == null) ? 0 : list.size()));
            PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) itineraryFragment).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            RecyclerView recyclerView = itineraryFragment.getBinding().itineraryRvContent;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryRvContent");
            performanceUtils.logLoadTime(oVar, RecommenderConstants.ITINERARY_SCREEN, recyclerView, linkedHashMap);
            LottieLoaderFragment lottieLoaderFragment2 = itineraryFragment.loaderFragment;
            if (lottieLoaderFragment2 != null) {
                lottieLoaderFragment2.hideLoading();
            }
            IItinerary itineraryItems2 = loaded.getItineraryItems();
            if (itineraryItems2 == null || (id = itineraryItems2.getId()) == null) {
                id = "";
            }
            itineraryFragment.itineraryId = id;
            itineraryFragment.preventScrolling = false;
            itineraryFragment.getBinding().pullToRefreshContainer.refreshComplete();
            ItineraryAdapter itineraryAdapter2 = itineraryFragment.itineraryAdapter;
            if (itineraryAdapter2 != null) {
                itineraryAdapter2.makeItin$recommender_lib_release(recommenderMyDayState);
            }
        } else {
            if (!Intrinsics.areEqual(recommenderMyDayState, RecommenderMyDayState.UserExpiredError.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            itineraryFragment.navigateTo(LightBoxNavigationEntry.Companion.getBuilderForSignIn(itineraryFragment).build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$2(ItineraryFragment itineraryFragment, Event event) {
        SwapExperiencesModalFragment swapExperiencesModalFragment;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        GetAlternateItineraryItemsAttempt getAlternateItineraryItemsAttempt = (GetAlternateItineraryItemsAttempt) event.getContentIfNotHandled();
        if (getAlternateItineraryItemsAttempt != null) {
            if (Intrinsics.areEqual(getAlternateItineraryItemsAttempt.getSuccess().getValue(), Boolean.TRUE)) {
                ItineraryItem[] itineraryItemArr = (ItineraryItem[]) getAlternateItineraryItemsAttempt.getOptions().getValue();
                if (itineraryItemArr != null && (swapExperiencesModalFragment = itineraryFragment.swapExperiencesModalFragment) != null) {
                    swapExperiencesModalFragment.setClickActions(itineraryFragment);
                    ArrayList<UIRecommenderItem> arrayList = new ArrayList<>();
                    List<ItineraryItem> list = ArraysKt.toList(itineraryItemArr);
                    ArrayList arrayList2 = new ArrayList();
                    for (ItineraryItem itineraryItem : list) {
                        Context contextRequireContext = itineraryFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        RecommenderThemer recommenderThemer = itineraryFragment.getRecommenderThemer();
                        OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
                        List list2 = (oldOnboardingViewModel == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel.linkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarLinkedGuests$recommender_lib_release.getValue();
                        OldOnboardingViewModel oldOnboardingViewModel2 = itineraryFragment.viewModel;
                        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) itineraryFragment).crashHelper;
                        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
                        UIRecommenderItem uIRecommenderItemTransform$default = ItineraryItemTransformer.transform$default(new ItineraryItemAdapterTransformer(contextRequireContext, recommenderThemer, list2, oldOnboardingViewModel2, oVar, itineraryFragment.getEntryPoint(itineraryFragment.viewModel)), itineraryItem, false, false, (List) null, 14, (Object) null);
                        if (uIRecommenderItemTransform$default != null) {
                            arrayList2.add(uIRecommenderItemTransform$default);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    if (arrayList.isEmpty()) {
                        swapExperiencesModalFragment.displayFailureMessage(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceGetSwapsNoneHeader), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceGetSwapsNoneDescription));
                    } else {
                        swapExperiencesModalFragment.displayAlternateItineraryItems(arrayList);
                    }
                }
            } else {
                SwapExperiencesModalFragment swapExperiencesModalFragment2 = itineraryFragment.swapExperiencesModalFragment;
                if (swapExperiencesModalFragment2 != null) {
                    swapExperiencesModalFragment2.setClickActions(itineraryFragment);
                    swapExperiencesModalFragment2.displayFailureMessage(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceGetSwapsErrorHeader), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapRetryDescription));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$3(ItineraryFragment itineraryFragment, Event event) throws NoWhenBranchMatchedException {
        List list;
        ItineraryItem itineraryItem;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        SwapItineraryItemAttempt swapItineraryItemAttempt = (SwapItineraryItemAttempt) event.getContentIfNotHandled();
        if (swapItineraryItemAttempt != null) {
            if (swapItineraryItemAttempt.getErrorMessage() != null) {
                ItineraryAdapter itineraryAdapter = itineraryFragment.itineraryAdapter;
                if (itineraryAdapter != null) {
                    UIRecommenderItem uIRecommenderItem = itineraryFragment.currentSelectedUIRecommenderItem;
                    Intrinsics.checkNotNull(uIRecommenderItem);
                    itineraryAdapter.toggleLoadingMessage(uIRecommenderItem.getId(), true);
                }
                SwapExperiencesModalFragment swapExperiencesModalFragment = itineraryFragment.swapExperiencesModalFragment;
                if (swapExperiencesModalFragment != null) {
                    swapExperiencesModalFragment.setClickActions(itineraryFragment);
                    String string = itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapErrorHeader);
                    String string2 = itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapRetryDescription);
                    swapExperiencesModalFragment.displayFailureMessage(string, string2);
                    itineraryFragment.getSwapExperienceAnalytics().trackItinerarySwapExperienceChangeExperienceError(itineraryFragment.currentSelectedUIRecommenderItem, string, string2);
                }
            } else {
                ItineraryItem[] updatedItineraryItems = swapItineraryItemAttempt.getUpdatedItineraryItems();
                if (updatedItineraryItems != null) {
                    int length = updatedItineraryItems.length;
                    int i = 0;
                    while (true) {
                        list = null;
                        if (i >= length) {
                            itineraryItem = null;
                            break;
                        }
                        itineraryItem = updatedItineraryItems[i];
                        if (!itineraryItem.isExistingPlanItem()) {
                            String experienceId = itineraryItem.getExperienceId();
                            UIRecommenderItem uIRecommenderItem2 = itineraryFragment.recommenderItemToSwap;
                            if (Intrinsics.areEqual(experienceId, uIRecommenderItem2 != null ? uIRecommenderItem2.getFacilityId() : null)) {
                                break;
                            }
                        }
                        i++;
                    }
                    if (itineraryItem != null) {
                        UIRecommenderItem uIRecommenderItem3 = itineraryFragment.currentSelectedUIRecommenderItem;
                        if (uIRecommenderItem3 != null) {
                            ItineraryAdapter itineraryAdapter2 = itineraryFragment.itineraryAdapter;
                            if (itineraryAdapter2 != null) {
                                itineraryAdapter2.replaceItineraryItem(uIRecommenderItem3.getId(), itineraryItem);
                            }
                            OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
                            if (oldOnboardingViewModel != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel.linkedGuests$recommender_lib_release()) != null) {
                                list = (List) r0VarLinkedGuests$recommender_lib_release.getValue();
                            }
                            List list2 = list;
                            if (list2 != null) {
                                Context contextRequireContext = itineraryFragment.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                RecommenderThemer recommenderThemer = itineraryFragment.getRecommenderThemer();
                                OldOnboardingViewModel oldOnboardingViewModel2 = itineraryFragment.viewModel;
                                com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) itineraryFragment).crashHelper;
                                Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
                                UIRecommenderItem uIRecommenderItemTransform$default = ItineraryItemTransformer.transform$default(new ItineraryItemAdapterTransformer(contextRequireContext, recommenderThemer, list2, oldOnboardingViewModel2, oVar, itineraryFragment.getEntryPoint(itineraryFragment.viewModel)), itineraryItem, false, false, (List) null, 14, (Object) null);
                                if (uIRecommenderItemTransform$default != null) {
                                    itineraryFragment.getSwapExperienceAnalytics().trackItinerarySwapExperiencesChangeExperienceSuccess(uIRecommenderItemTransform$default);
                                }
                            }
                            itineraryFragment.dismissPeekView();
                        }
                    } else {
                        ItineraryAdapter itineraryAdapter3 = itineraryFragment.itineraryAdapter;
                        if (itineraryAdapter3 != null) {
                            UIRecommenderItem uIRecommenderItem4 = itineraryFragment.currentSelectedUIRecommenderItem;
                            Intrinsics.checkNotNull(uIRecommenderItem4);
                            itineraryAdapter3.toggleLoadingMessage(uIRecommenderItem4.getId(), true);
                        }
                        SwapExperiencesModalFragment swapExperiencesModalFragment2 = itineraryFragment.swapExperiencesModalFragment;
                        if (swapExperiencesModalFragment2 != null) {
                            swapExperiencesModalFragment2.setClickActions(itineraryFragment);
                            String string3 = itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapErrorHeader);
                            String string4 = itineraryFragment.getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapRetryDescription);
                            swapExperiencesModalFragment2.displayFailureMessage(string3, string4);
                            itineraryFragment.getSwapExperienceAnalytics().trackItinerarySwapExperienceChangeExperienceError(itineraryFragment.currentSelectedUIRecommenderItem, string3, string4);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$4(ItineraryFragment itineraryFragment, Event event) {
        String parkName;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        itineraryFragment.dismissPeekView();
        RemoveItineraryItemAttempt removeItineraryItemAttempt = (RemoveItineraryItemAttempt) event.getContentIfNotHandled();
        if (removeItineraryItemAttempt != null) {
            String strSubstringBefore$default = null;
            if (removeItineraryItemAttempt.getError() != null) {
                OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
                if (oldOnboardingViewModel != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) != null && (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) != null) {
                    strSubstringBefore$default = StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null);
                }
                RecommenderThemer recommenderThemer = itineraryFragment.getRecommenderThemer();
                String str2 = "";
                if (strSubstringBefore$default == null) {
                    strSubstringBefore$default = "";
                }
                ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
                if (itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                    str2 = parkName;
                }
                UIRecommenderItem uIRecommenderItem = itineraryFragment.recommenderItemToRemove;
                if (uIRecommenderItem != null) {
                    SubMenuAnalytics subMenuAnalytics = itineraryFragment.getSubMenuAnalytics();
                    String simpleName = ItineraryFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    subMenuAnalytics.trackItineraryItemRemovalError(simpleName, str2, uIRecommenderItem);
                }
                itineraryFragment.showErrorBanner(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryRemovePlanErrorDescription), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryRemovePlanErrorHeader), itineraryFragment, true, false);
            } else {
                itineraryFragment.recommenderItemToRemove = null;
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(itineraryFragment), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ItineraryFragment$setupViewObserving$6$1$2(itineraryFragment, removeItineraryItemAttempt, null), 3, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$5(ItineraryFragment itineraryFragment, Event event) {
        String parkName;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        itineraryFragment.dismissPeekView();
        RemoveRecommendationAttempt removeRecommendationAttempt = (RemoveRecommendationAttempt) event.getContentIfNotHandled();
        if (removeRecommendationAttempt != null) {
            String strSubstringBefore$default = null;
            if (removeRecommendationAttempt.getError() != null) {
                OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
                if (oldOnboardingViewModel != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) != null && (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) != null) {
                    strSubstringBefore$default = StringsKt.substringBefore$default(str, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                }
                RecommenderThemer recommenderThemer = itineraryFragment.getRecommenderThemer();
                String str2 = "";
                if (strSubstringBefore$default == null) {
                    strSubstringBefore$default = "";
                }
                ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
                if (itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                    str2 = parkName;
                }
                UIRecommenderItem uIRecommenderItem = itineraryFragment.recommenderItemToRemove;
                if (uIRecommenderItem != null) {
                    SubMenuAnalytics subMenuAnalytics = itineraryFragment.getSubMenuAnalytics();
                    String simpleName = ItineraryFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    subMenuAnalytics.trackItineraryItemRemovalError(simpleName, str2, uIRecommenderItem);
                }
                itineraryFragment.showErrorBanner(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryRemovePlanErrorDescription), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryRemovePlanErrorHeader), itineraryFragment, true, false);
            } else {
                itineraryFragment.recommenderItemToRemove = null;
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(itineraryFragment), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ItineraryFragment$setupViewObserving$7$1$2(itineraryFragment, removeRecommendationAttempt, null), 3, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$6(ItineraryFragment itineraryFragment, Event event) {
        ItineraryAdapter itineraryAdapter;
        String parkName;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        AddMustDoAttempt addMustDoAttempt = (AddMustDoAttempt) event.getContentIfNotHandled();
        if (addMustDoAttempt != null) {
            if (addMustDoAttempt.getError() != null) {
                OldOnboardingViewModel oldOnboardingViewModel = itineraryFragment.viewModel;
                String strSubstringBefore$default = null;
                if (oldOnboardingViewModel != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) != null && (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) != null) {
                    strSubstringBefore$default = StringsKt.substringBefore$default(str, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                }
                RecommenderThemer recommenderThemer = itineraryFragment.getRecommenderThemer();
                String str2 = "";
                if (strSubstringBefore$default == null) {
                    strSubstringBefore$default = "";
                }
                ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
                if (itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                    str2 = parkName;
                }
                UIRecommenderItem uIRecommenderItem = itineraryFragment.recommenderItemToRemove;
                if (uIRecommenderItem != null) {
                    SubMenuAnalytics subMenuAnalytics = itineraryFragment.getSubMenuAnalytics();
                    String simpleName = ItineraryFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    subMenuAnalytics.trackItineraryItemRemovalError(simpleName, str2, uIRecommenderItem);
                }
                itineraryFragment.showErrorBanner(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryAddMustDoErrorDescription), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryAddMustDoErrorHeader), itineraryFragment, false, false);
            } else {
                String itineraryItemId = addMustDoAttempt.getItineraryItemId();
                if (itineraryItemId != null && (itineraryAdapter = itineraryFragment.itineraryAdapter) != null) {
                    itineraryAdapter.moveRecommendedToMustDo(itineraryItemId);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$7(ItineraryFragment itineraryFragment, Event event) {
        GetPersonalScheduleItemAttempt getPersonalScheduleItemAttempt = (GetPersonalScheduleItemAttempt) event.getContentIfNotHandled();
        if (getPersonalScheduleItemAttempt != null) {
            if (getPersonalScheduleItemAttempt.getError() != null) {
                itineraryFragment.gettingPersonalScheduleItem = false;
                itineraryFragment.dismissPeekView();
            } else if (itineraryFragment.gettingPersonalScheduleItem && getPersonalScheduleItemAttempt.getPersonalScheduleItem() != null) {
                RecommenderNavigationConfig recommenderNavigationConfig = itineraryFragment.getRecommenderConfiguration().getRecommenderNavigationConfig();
                com.disney.wdpro.service.model.itinerary.ItineraryItem personalScheduleItem = getPersonalScheduleItemAttempt.getPersonalScheduleItem();
                Intrinsics.checkNotNull(personalScheduleItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem");
                IntentNavigationEntry personalScheduleDetailsNavigationEntry = recommenderNavigationConfig.getPersonalScheduleDetailsNavigationEntry((PersonalScheduleItem) personalScheduleItem);
                itineraryFragment.gettingPersonalScheduleItem = false;
                itineraryFragment.dismissPeekView();
                itineraryFragment.navigateTo(personalScheduleDetailsNavigationEntry);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$8(final ItineraryFragment itineraryFragment, Event event) throws NoWhenBranchMatchedException {
        itineraryFragment.dismissPeekView();
        final MarkRecommendationCompleteAttempt markRecommendationCompleteAttempt = (MarkRecommendationCompleteAttempt) event.getContentIfNotHandled();
        if (markRecommendationCompleteAttempt != null) {
            if (markRecommendationCompleteAttempt.getError() != null) {
                itineraryFragment.showErrorBanner(itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryCompletedRecommendationErrorBannerMessage), itineraryFragment.getRecommenderThemer().getString(MerlinStringType.ItineraryCompletedRecommendationErrorBannerHeader), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$10$1$1
                    public void onErrorBannerDismiss(String tag) {
                    }

                    public void onErrorBannerRetry(String tag) {
                        OldOnboardingViewModel oldOnboardingViewModel = this.this$0.viewModel;
                        if (oldOnboardingViewModel != null) {
                            oldOnboardingViewModel.markRecommendationComplete$recommender_lib_release(markRecommendationCompleteAttempt.getItineraryItemId());
                        }
                    }
                }, true, false);
            } else {
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(itineraryFragment), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ItineraryFragment$setupViewObserving$10$1$2(itineraryFragment, markRecommendationCompleteAttempt, null), 3, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void showReloadItinerary(boolean useCache, Date date) {
        getBinding().pullToRefreshContainer.setEnabled(false);
        getBinding().pullToRefreshContainer.showLoadingHeader();
        this.isRefreshUserTriggered = Boolean.TRUE;
        getMyDayViewModel().getItinerary(useCache, date);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getItinerary$recommender_lib_release();
        }
    }

    static /* synthetic */ void showReloadItinerary$default(ItineraryFragment itineraryFragment, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = null;
        }
        itineraryFragment.showReloadItinerary(z, date);
    }

    private final void showStartOverPrompt(String title, String message, boolean allowExit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setCancelable(false);
        builder.setTitle(title);
        builder.setMessage(message);
        if (allowExit) {
            builder.setNegativeButton(getRecommenderThemer().getString(MerlinStringType.ItineraryExitFlowCta), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.n1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.a.exitFlow();
                }
            });
        }
        builder.setPositiveButton(getRecommenderThemer().getString(MerlinStringType.ItineraryStartOverCta), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.o1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.startOver();
            }
        });
        builder.show();
    }

    static /* synthetic */ void showStartOverPrompt$default(ItineraryFragment itineraryFragment, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        itineraryFragment.showStartOverPrompt(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading() {
        getBinding().pullToRefreshContainer.showLoadingHeader();
        this.isRefreshUserTriggered = Boolean.TRUE;
        RecommenderMyDayViewModel.getItinerary$default(getMyDayViewModel(), false, (Date) null, 3, (Object) null);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getItinerary$recommender_lib_release();
        }
    }

    private final void trackItineraryCardClick(UIRecommenderItem item) {
        String name;
        String name2;
        String name3;
        ItineraryItem itineraryItem = item.getItineraryItem();
        ItineraryItem.ItemType itemType = itineraryItem != null ? itineraryItem.getItemType() : null;
        int i = itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType.ordinal()];
        String str = "";
        if (i == 1) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                List<Guest> currentGuestsForAnalytics$recommender_lib_release = oldOnboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release();
                ItineraryCardAnalytics itineraryCardAnalytics = getItineraryCardAnalytics();
                Facility facility = (Facility) oldOnboardingViewModel.selectedPark$recommender_lib_release().getValue();
                if (facility != null && (name = facility.getName()) != null) {
                    str = name;
                }
                itineraryCardAnalytics.trackParkPassAdapter(str, currentGuestsForAnalytics$recommender_lib_release, (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue(), item);
                return;
            }
            return;
        }
        if (i == 2) {
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                List<Guest> currentGuestsForAnalytics$recommender_lib_release2 = oldOnboardingViewModel2.getCurrentGuestsForAnalytics$recommender_lib_release();
                ItineraryCardAnalytics itineraryCardAnalytics2 = getItineraryCardAnalytics();
                Facility facility2 = (Facility) oldOnboardingViewModel2.selectedPark$recommender_lib_release().getValue();
                if (facility2 != null && (name2 = facility2.getName()) != null) {
                    str = name2;
                }
                itineraryCardAnalytics2.trackResortStayAdapter(str, currentGuestsForAnalytics$recommender_lib_release2, (Long) oldOnboardingViewModel2.selectedDate$recommender_lib_release().getValue(), item);
                return;
            }
            return;
        }
        if (i != 3) {
            getItineraryCardAnalytics().trackItineraryCardClick(item);
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null) {
            List<Guest> currentGuestsForAnalytics$recommender_lib_release3 = oldOnboardingViewModel3.getCurrentGuestsForAnalytics$recommender_lib_release();
            item.getItineraryItem().getConflict();
            ItineraryCardAnalytics itineraryCardAnalytics3 = getItineraryCardAnalytics();
            Facility facility3 = (Facility) oldOnboardingViewModel3.selectedPark$recommender_lib_release().getValue();
            String str2 = (facility3 == null || (name3 = facility3.getName()) == null) ? "" : name3;
            FacilityManager facilityManager = oldOnboardingViewModel3.getFacilityManager();
            String facilityId = item.getFacilityId();
            itineraryCardAnalytics3.trackExpeditedAccessAdapter(str2, facilityManager.getFacility(facilityId != null ? facilityId : ""), currentGuestsForAnalytics$recommender_lib_release3, (Long) oldOnboardingViewModel3.selectedDate$recommender_lib_release().getValue(), item);
        }
    }

    private final void updateCheckInDLR(UIRecommenderItem item) {
        ItineraryItem itineraryItem;
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        if (itineraryAdapter == null || (itineraryItem = itineraryAdapter.getItineraryItem(item.getId())) == null) {
            return;
        }
        Uri.Builder builderAppendEncodedPath = new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.l0.OLCI.getLink());
        Resort resort = itineraryItem.getResort();
        Uri.Builder builderAppendQueryParameter = builderAppendEncodedPath.appendQueryParameter("reservationNumber", resort != null ? resort.getConfirmationNumber() : null);
        Resort resort2 = itineraryItem.getResort();
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("hotelCode", resort2 != null ? resort2.getDlrHotelCode() : null).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String str = RecommenderConstants.DLR_SCHEME + RecommenderConstants.COLON + RecommenderConstants.DOUBLE_SLASH;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        String str2 = str + uriBuild;
        if (str2 != null) {
            navigateDeepLink(str2);
        }
    }

    public void cancelWalkUp(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem != null) {
            String facilityId = item.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            Pair pair = TuplesKt.to("facilityId", facilityId);
            String sourceId = itineraryItem.getSourceId();
            navigateDeepLink(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuCancelWalkUpDeeplink, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("confirmationNumber", sourceId != null ? sourceId : "")})));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void changeGuests(@NotNull UIRecommenderItem item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem != null) {
            ItineraryItem.ItemType itemType = itineraryItem.getItemType();
            int i = itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType.ordinal()];
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                displayItemDetails(item, false);
            } else {
                String string = getRecommenderThemer().getString(MerlinStringType.ItineraryDayDeepLink);
                ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
                String positionIdHash = vqPosition != null ? vqPosition.getPositionIdHash() : null;
                if (positionIdHash == null) {
                    positionIdHash = "";
                }
                navigateDeepLink(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuChangeGuestsVQDeeplink, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.HASH, positionIdHash), TuplesKt.to("deeplink", string)})));
            }
        }
    }

    public void digitalKey(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (getDestinationCode() == DestinationCode.WDW) {
            resortCtaAction(item);
        } else {
            digitalKeyDLR(item);
        }
    }

    public void dismissPeekView() {
        com.google.android.material.bottomsheet.b bVar = this.currentPeekView;
        if (bVar == null || !bVar.isVisible()) {
            return;
        }
        bVar.dismiss();
    }

    public void displayAdjustPartyMenu(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        displaySubMenu$default(this, item, PeekViewSubMenuFragment.StateEnum.ModifyParty, null, null, 12, null);
    }

    public void displayDatePicker() {
        PeekViewDatePickerFragment peekViewDatePickerFragmentNewInstance = PeekViewDatePickerFragment.INSTANCE.newInstance(new Date(DateTimeUtilsKt.orTodayTrimedTime(getTime(), getMyDayViewModel().getItinerarySelectedDate$recommender_lib_release())));
        dismissPeekView();
        peekViewDatePickerFragmentNewInstance.setActions(this, this);
        this.currentPeekView = peekViewDatePickerFragmentNewInstance;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNull(parentFragmentManager);
        peekViewDatePickerFragmentNewInstance.show(parentFragmentManager, TAG_PEEK_VIEW_DATE_PICKER_FRAGMENT);
    }

    public void displayGetDirectionsDialog(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        String facilityId = item.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        navigatetoDirections(facilityId);
    }

    public void displayItemDetails(@NotNull final UIRecommenderItem item, boolean sendActionAnalytics) {
        String id;
        Intrinsics.checkNotNullParameter(item, "item");
        Boolean disableItemClick = item.getDisableItemClick();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(disableItemClick, bool)) {
            return;
        }
        if (sendActionAnalytics) {
            trackItineraryCardClick(item);
        }
        String itemType = item.getItemType();
        String str = "";
        if (itemType == null) {
            itemType = "";
        }
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem != null && (id = itineraryItem.getId()) != null) {
            str = id;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.EEC.getValue())) {
            if (str.length() > 0) {
                dismissPeekView();
                if (!StringsKt.contains$default(str, RecommenderConstants.EEC_TYPE_SUFFIX, false, 2, (Object) null)) {
                    str = str + RecommenderConstants.EEC_TYPE_SUFFIX;
                }
                navigateTo(getRecommenderConfiguration().getRecommenderNavigationConfig().getEECDetailsNavigationEntry(str));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.PERSONAL_SCHEDULE.getValue())) {
            if (this.gettingPersonalScheduleItem) {
                return;
            }
            this.gettingPersonalScheduleItem = true;
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                oldOnboardingViewModel.getExistingItineraryItem$recommender_lib_release(str, itemType, false);
                return;
            }
            return;
        }
        String detailsDeepLinkURL = item.getDetailsDeepLinkURL();
        if (detailsDeepLinkURL != null) {
            dismissPeekView();
            if (StringsKt.contains$default(getRecommenderThemer().getString(MerlinStringType.WelcomeTipBoardDeepLink), detailsDeepLinkURL, false, 2, (Object) null)) {
                goToTipBoard();
                return;
            }
            navigateTo(StringsKt.startsWith$default(detailsDeepLinkURL, RecommenderConstants.HTTP, false, 2, (Object) null) ? new DeepLinkNavigationEntry.b(detailsDeepLinkURL).l().k() : new DeepLinkNavigationEntry.b(detailsDeepLinkURL).k());
            item.setDisableItemClick(bool);
            View view = getView();
            if (view != null) {
                ViewUtils.delayOnLifecycle$default(view, 1000L, null, new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.m1
                    public final Object invoke() {
                        return ItineraryFragment.displayItemDetails$lambda$1$0(item);
                    }
                }, 2, null);
            }
        }
    }

    public void displayReadOnlyPartyMenu(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        displaySubMenu$default(this, item, PeekViewSubMenuFragment.StateEnum.ReadOnlyParty, null, null, 12, null);
    }

    public void displaySwapExperienceDialog(@NotNull HashMap<String, ?> details) {
        ItineraryFragment itineraryFragment;
        Intrinsics.checkNotNullParameter(details, "details");
        if (!Intrinsics.areEqual(this.currentPeekView, this.swapExperiencesModalFragment) || (this.currentPeekView == null && this.swapExperiencesModalFragment == null)) {
            dismissPeekView();
            SwapExperiencesModalFragment swapExperiencesModalFragmentNewInstance$default = SwapExperiencesModalFragment.Companion.newInstance$default(SwapExperiencesModalFragment.INSTANCE, R.layout.itinerary_submenu_swap_experiences_popup_dialog, null, 2, null);
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            Intrinsics.checkNotNull(oldOnboardingViewModel);
            swapExperiencesModalFragmentNewInstance$default.setViewModel(oldOnboardingViewModel);
            this.currentPeekView = swapExperiencesModalFragmentNewInstance$default;
            this.swapExperiencesModalFragment = swapExperiencesModalFragmentNewInstance$default;
            FragmentManager childFragmentManager = getChildFragmentManager();
            String strValueOf = String.valueOf(details.get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY));
            Object obj = details.get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
            itineraryFragment = this;
            swapExperiencesModalFragmentNewInstance$default.setupSwapExperiences(strValueOf, (UIRecommenderItem) obj, itineraryFragment, this, this);
            swapExperiencesModalFragmentNewInstance$default.show(childFragmentManager, TAG_SWAP_EXPERIENCES_SUBMENU_FRAGMENT);
        } else {
            SwapExperiencesModalFragment swapExperiencesModalFragment = this.swapExperiencesModalFragment;
            if (swapExperiencesModalFragment != null) {
                swapExperiencesModalFragment.showLoading(getRecommenderThemer().getString(MerlinStringType.SwapExperienceTransitionDescription));
            }
            Object obj2 = details.get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            UIRecommenderItem uIRecommenderItem = obj2 instanceof UIRecommenderItem ? (UIRecommenderItem) obj2 : null;
            if (uIRecommenderItem != null) {
                SwapExperienceAnalytics swapExperienceAnalytics = getSwapExperienceAnalytics();
                String simpleName = ItineraryFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                swapExperienceAnalytics.trackItinerarySwapExperiencesSwappingAttemptScreen(simpleName, uIRecommenderItem);
            }
            itineraryFragment = this;
        }
        Object obj3 = details.get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        itineraryFragment.currentSelectedUIRecommenderItem = (UIRecommenderItem) obj3;
        OldOnboardingViewModel oldOnboardingViewModel2 = itineraryFragment.viewModel;
        if (oldOnboardingViewModel2 != null) {
            Object obj4 = details.get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
            oldOnboardingViewModel2.getAlternateItineraryItems$recommender_lib_release(((UIRecommenderItem) obj4).getId());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public void displayTopSubMenu(@NotNull List<? extends UIRecommenderItem> items, @Nullable String subMenuTitle, @Nullable String parkId) {
        String str;
        String ancestorThemePark;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            str = "GEXP:NotOnboarded|";
        } else {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if ((oldOnboardingViewModel == null || (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel.hasOnboarded$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasOnboarded$recommender_lib_release.getValue(), Boolean.TRUE)) {
                str = "GEXP:Onboarded|";
            } else {
                str = "GEXP:NotOnboarded|";
            }
        }
        String str2 = str;
        ItineraryCardAnalytics itineraryCardAnalytics = getItineraryCardAnalytics();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        Long l = (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel3.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        itineraryCardAnalytics.trackItineraryMustDosCardClick(items, l, ancestorThemePark, subMenuTitle, str2);
        displaySubMenu(null, PeekViewSubMenuFragment.StateEnum.Normal, subMenuTitle, parkId);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void displayWhyThisPeekView(@NotNull Facility facility, @NotNull UIRecommenderItem uiRecommenderItem) {
        String name;
        List arrayList;
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
        FacilityWhyThis whyThis = facility.getWhyThis();
        ImageDefinition imageDefinition = new ImageDefinition(facility.getDetailImageUrl(), ImageType.STATIC, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        if (whyThis == null || (name = whyThis.getTitle()) == null) {
            name = uiRecommenderItem.getName();
        }
        String quotesTitle = whyThis != null ? whyThis.getQuotesTitle() : null;
        List quotes = whyThis != null ? whyThis.getQuotes() : null;
        String whyThisDescription = uiRecommenderItem.getWhyThisDescription();
        if (whyThis == null || (arrayList = whyThis.getBullets()) == null) {
            arrayList = new ArrayList();
        }
        if (whyThisDescription != null && !StringsKt.isBlank(whyThisDescription) && !arrayList.contains(whyThisDescription)) {
            arrayList.add(0, whyThisDescription);
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            FacilityWhyThis.Builder builder = new FacilityWhyThis.Builder();
            builder.title(name);
            if (quotesTitle != null) {
                builder.quotesTitle(quotesTitle);
            }
            if (quotes != null) {
                builder.quotes(quotes);
            }
            if (!arrayList.isEmpty()) {
                builder.bullets(arrayList);
            }
            WhyThisRecommenderBottomSheet.Companion companion = WhyThisRecommenderBottomSheet.Companion;
            FacilityWhyThis facilityWhyThisBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(facilityWhyThisBuild, "build(...)");
            companion.showAsBottomSheet(activity, facilityWhyThisBuild, imageDefinition);
        }
    }

    public void editMustDos(@Nullable String parkId, @NotNull String itineraryDate) {
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.ItineraryEditPreferencesDeepLink;
        if (parkId == null) {
            parkId = "";
        }
        navigateDeepLink(StringExtensionsKt.appendIfNotPresent(recommenderThemer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to("parkId", parkId))), "&date=" + itineraryDate));
        dismissPeekView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void editPreferences(@Nullable String parkId, @NotNull String itineraryDate) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Boolean> r0VarHasGeniePlus$recommender_lib_release;
        Boolean bool;
        String strValueOf;
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        boolean zIsItineraryDayOf$recommender_lib_release = oldOnboardingViewModel != null ? oldOnboardingViewModel.isItineraryDayOf$recommender_lib_release() : false;
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ItineraryOnboardingDeepLink));
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLinkParkIdParam);
        if (parkId == null) {
            parkId = "";
        }
        DeepLinkNavigationEntry.b bVarI = bVar.i(string, parkId).i(getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLinkDateParam), itineraryDate);
        String str = StringUtils.STRING_FALSE;
        DeepLinkNavigationEntry.b bVarI2 = bVarI.i("hasOnboarded", StringUtils.STRING_FALSE).i("isRopeDrop", String.valueOf(zIsItineraryDayOf$recommender_lib_release)).i(RecommenderConstants.DeepLinkParameters.EDIT_PREFERENCES, StringUtils.STRING_TRUE);
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarHasGeniePlus$recommender_lib_release = oldOnboardingViewModel2.hasGeniePlus$recommender_lib_release()) != null && (bool = (Boolean) r0VarHasGeniePlus$recommender_lib_release.getValue()) != null && (strValueOf = String.valueOf(bool.booleanValue())) != null) {
            str = strValueOf;
        }
        navigateTo(bVarI2.i("hasGeniePlus", str).k());
    }

    public final void expand(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        view.measure(View.MeasureSpec.makeMeasureSpec(((View) parent).getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        final int measuredHeight = view.getMeasuredHeight();
        view.getLayoutParams().height = 1;
        view.setVisibility(0);
        Animation animation = new Animation() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment$expand$anim$1
            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                Intrinsics.checkNotNullParameter(t, "t");
                view.getLayoutParams().height = interpolatedTime == 1.0f ? -2 : (int) (measuredHeight * interpolatedTime);
                if (view.getLayoutParams().height == -2) {
                    this.setAnimatingSummaryItem(false);
                    this.setPreventScrolling(false);
                    RecyclerView.h adapter = this.getBinding().itineraryRvContent.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
                view.requestLayout();
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation.setDuration(400L);
        view.startAnimation(animation);
    }

    public final boolean getAnimatingSummaryItem() {
        return this.animatingSummaryItem;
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

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void getDirectionsTo(@Nullable String facilityId) {
        if (facilityId == null) {
            facilityId = "";
        }
        navigatetoDirections(facilityId);
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final oo.n getFacilityStatusRepository() {
        oo.n nVar = this.facilityStatusRepository;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityStatusRepository");
        return null;
    }

    @NotNull
    public final RecommenderGpReminderUiItemFactoryProvider getGeniePlusReminderUiItemFactory$recommender_lib_release() {
        RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider = this.geniePlusReminderUiItemFactory;
        if (recommenderGpReminderUiItemFactoryProvider != null) {
            return recommenderGpReminderUiItemFactoryProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geniePlusReminderUiItemFactory");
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
    public final ItineraryCardAnalytics getItineraryCardAnalytics() {
        ItineraryCardAnalytics itineraryCardAnalytics = this.itineraryCardAnalytics;
        if (itineraryCardAnalytics != null) {
            return itineraryCardAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryCardAnalytics");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<RecommenderMyDayViewModel> getMyDayViewModelFactory$recommender_lib_release() {
        MAViewModelFactory<RecommenderMyDayViewModel> mAViewModelFactory = this.myDayViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myDayViewModelFactory");
        return null;
    }

    public final boolean getPreventScrolling() {
        return this.preventScrolling;
    }

    @NotNull
    public final RecommenderRAUIRecommenderItemFactory getRAUIRecommenderItemFactory$recommender_lib_release() {
        RecommenderRAUIRecommenderItemFactory recommenderRAUIRecommenderItemFactory = this.rAUIRecommenderItemFactory;
        if (recommenderRAUIRecommenderItemFactory != null) {
            return recommenderRAUIRecommenderItemFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rAUIRecommenderItemFactory");
        return null;
    }

    @NotNull
    public final RecommenderConfiguration getRecommenderConfiguration() {
        RecommenderConfiguration recommenderConfiguration = this.recommenderConfiguration;
        if (recommenderConfiguration != null) {
            return recommenderConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderConfiguration");
        return null;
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
    public final MAAssetTypeRendererFactory getRendererFactory$recommender_lib_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    public final int getScrollPosition() {
        return this.scrollPosition;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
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
    public final SwapExperienceAnalytics getSwapExperienceAnalytics() {
        SwapExperienceAnalytics swapExperienceAnalytics = this.swapExperienceAnalytics;
        if (swapExperienceAnalytics != null) {
            return swapExperienceAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swapExperienceAnalytics");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void goToPage(int page) {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.goToPage(page, false);
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void goToTipBoard() {
        dismissPeekView();
        OrionHubActions activity = getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
        if (orionHubActions != null) {
            orionHubActions.setTabSelected(OrionHubTabType.TIP_BOARD, true);
        }
    }

    public void hideGenieReminder(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        getMyDayViewModel().removeGpReminder();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    @NotNull
    public final RecommenderIsRAVisibleUseCase isRAVisibleUseCase() {
        RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase = this.isRAVisibleUseCase;
        if (recommenderIsRAVisibleUseCase != null) {
            return recommenderIsRAVisibleUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isRAVisibleUseCase");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void navigateTo(@Nullable NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            com.disney.wdpro.commons.d dVarRequireActivity = requireActivity();
            com.disney.wdpro.commons.d dVar = dVarRequireActivity instanceof com.disney.wdpro.commons.d ? dVarRequireActivity : null;
            if (dVar != null) {
                dVar.setTitle("");
                dVar.navigate("", navigationEntry);
            }
        }
    }

    public void navigateToDeepLink(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        navigateDeepLink(deepLink);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void navigateToOnboarding(@NotNull String url) {
        String itineraryAnalyticsEntitlements$recommender_lib_release;
        Intrinsics.checkNotNullParameter(url, "url");
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(url);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release()) == null) {
            itineraryAnalyticsEntitlements$recommender_lib_release = "";
        }
        navigateTo(bVar.i(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS, itineraryAnalyticsEntitlements$recommender_lib_release).k());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void navigateToParkHopper() throws NoWhenBranchMatchedException {
        String str;
        String itineraryDateOrSelectedDateString$recommender_lib_release;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        List<ItineraryItem> items;
        String itineraryAnalyticsEntitlements$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLink));
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLinkParkIdParam);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String str2 = "";
        if (oldOnboardingViewModel == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) == null || (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null) {
            str = "";
        }
        DeepLinkNavigationEntry.b bVarI = bVar.i(string, str);
        String string2 = getRecommenderThemer().getString(MerlinStringType.ItineraryParkHopperDeepLinkDateParam);
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (itineraryDateOrSelectedDateString$recommender_lib_release = oldOnboardingViewModel2.getItineraryDateOrSelectedDateString$recommender_lib_release()) == null) {
            itineraryDateOrSelectedDateString$recommender_lib_release = "";
        }
        DeepLinkNavigationEntry.b bVarI2 = bVarI.i(string2, itineraryDateOrSelectedDateString$recommender_lib_release);
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel3.getItineraryAnalyticsEntitlements$recommender_lib_release()) != null) {
            str2 = itineraryAnalyticsEntitlements$recommender_lib_release;
        }
        DeepLinkNavigationEntry.b bVarI3 = bVarI2.i(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS, str2);
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel4.itinerary$recommender_lib_release()) != null && (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) != null && (items = iItinerary.getItems()) != null) {
            RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.INSTANCE;
            DateTimeUtils dateTimeUtils = getDateTimeUtils();
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            bVarI3.i(RecommenderConstants.DeepLinkParameters.PARK_HOPPING_TIMES, GsonInstrumentation.toJson(new Gson(), companion.determineParkHoppingStartAndEndTimes(items, dateTimeUtils, oVar)));
        }
        navigateTo(bVarI3.k());
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3000 && (resultCode == -1 || resultCode == 3001)) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel.itinerary$recommender_lib_release()) == null) ? null : (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) == null) {
                retrieveItinerary();
                return;
            } else {
                showReloadItinerary$default(this, true, null, 2, null);
                return;
            }
        }
        if ((requestCode == 2001 && resultCode == 10) || (requestCode == 1002 && resultCode == 1003)) {
            startLoading();
        }
    }

    public boolean onBackPressed() {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            return prePlanningFragment.onBackPressed();
        }
        return true;
    }

    public void onChatWithCastClicked() {
        navigateTo(new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ChatWithCastFooterCtaDeepLink)).k());
    }

    public void onChosenDateChanged(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.updateDate$recommender_lib_release(date);
        }
        showReloadItinerary(false, date);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
        setRecommenderSubMenuSharedViewModel((RecommenderSubMenuSharedViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(RecommenderSubMenuSharedViewModel.class));
        return inflater.inflate(R.layout.fragment_itinerary, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.p1
            public final Object invoke() {
                return ItineraryFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.l1
            public final Object invoke() {
                return ItineraryFragment.onCurrentPageDeactivate$lambda$0(this.a);
            }
        });
        this.preventScrolling = true;
        this.currentSelectedUIRecommenderItem = null;
        this.itineraryId = "";
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        this.recommenderItemToRemove = null;
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        String id;
        ItineraryAdapter itineraryAdapter;
        UIRecommenderItem uIRecommenderItem = this.currentSelectedUIRecommenderItem;
        if (uIRecommenderItem != null && (id = uIRecommenderItem.getId()) != null && (itineraryAdapter = this.itineraryAdapter) != null) {
            itineraryAdapter.toggleLoadingMessage(id, false);
        }
        UIRecommenderItem uIRecommenderItem2 = this.recommenderItemToRemove;
        if (uIRecommenderItem2 == null) {
            showReloadItinerary$default(this, true, null, 2, null);
        } else if (uIRecommenderItem2 != null) {
            removeItemFromItinerary(uIRecommenderItem2);
        }
    }

    public final void onGetAlternateItineraryItemsEvent(@NotNull GetAlternateItineraryItemsEvent event) {
        SwapExperiencesModalFragment swapExperiencesModalFragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess() || (swapExperiencesModalFragment = this.swapExperiencesModalFragment) == null) {
            return;
        }
        swapExperiencesModalFragment.displayAlternateItineraryItems(new ArrayList<>());
    }

    public void onGetGeniePlusItemClicked(@Nullable String deeplink) {
        List list;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        boolean z;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        Boolean bool;
        String itineraryAnalyticsEntitlements$recommender_lib_release;
        androidx.lifecycle.r0<Float> r0VarGeniePlusPrice$recommender_lib_release;
        Float f;
        androidx.lifecycle.r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        Boolean bool2;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        List items;
        Resort resort;
        String confirmationNumber;
        String itineraryDateOrSelectedDateString$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        List<String> currentGuestIds$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release2;
        IItinerary iItinerary2;
        String value;
        androidx.lifecycle.r0<GuestType> r0VarGuestType$recommender_lib_release;
        androidx.lifecycle.r0<GuestType> r0VarGuestType$recommender_lib_release2;
        GuestType guestType;
        androidx.lifecycle.r0<Boolean> r0VarHasGeniePlus$recommender_lib_release;
        String name;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        int indexForViewType = itineraryAdapter != null ? itineraryAdapter.getIndexForViewType(RecommenderConstants.GET_GENIE_PLUS_ITEM_VIEW_TYPE) : 0;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        Object obj = null;
        if (oldOnboardingViewModel2 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel2.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            list = (oldOnboardingViewModel3 == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel3.linkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarLinkedGuests$recommender_lib_release.getValue();
        }
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
            }
            objectRef.element = arrayList;
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null) {
            AnalyticsUtils analyticsUtils = getAnalyticsUtils();
            Date itineraryDateOrSelectedDate$recommender_lib_release = oldOnboardingViewModel4.getItineraryDateOrSelectedDate$recommender_lib_release();
            Boolean bool3 = (Boolean) oldOnboardingViewModel4.hasGeniePlus$recommender_lib_release().getValue();
            boolean zBooleanValue = bool3 != null ? bool3.booleanValue() : false;
            String str2 = (String) oldOnboardingViewModel4.geniePlusBannerState$recommender_lib_release().getValue();
            Float f2 = (Float) oldOnboardingViewModel4.geniePlusPrice$recommender_lib_release().getValue();
            String str3 = (String) oldOnboardingViewModel4.geniePlusSalesStartTime$recommender_lib_release().getValue();
            Boolean bool4 = (Boolean) oldOnboardingViewModel4.hasOnboarded$recommender_lib_release().getValue();
            boolean zBooleanValue2 = bool4 != null ? bool4.booleanValue() : false;
            List<? extends Guest> list3 = (List) objectRef.element;
            OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
            if (oldOnboardingViewModel5 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel5.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (name = facility.getName()) == null) {
                name = "";
            }
            FacilityManager facilityManager = oldOnboardingViewModel4.getFacilityManager();
            String str4 = (String) oldOnboardingViewModel4.selectedParkId$recommender_lib_release().getValue();
            if (str4 == null) {
                str4 = "";
            }
            getItineraryCardAnalytics().trackItineraryCardClick(analyticsUtils.generateGeniePlusAdapterAnalytics$recommender_lib_release(itineraryDateOrSelectedDate$recommender_lib_release, indexForViewType, zBooleanValue, str2, f2, str3, zBooleanValue2, list3, name, facilityManager.getFacility(str4)));
        }
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if ((oldOnboardingViewModel6 == null || (r0VarHasGeniePlus$recommender_lib_release = oldOnboardingViewModel6.hasGeniePlus$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasGeniePlus$recommender_lib_release.getValue(), Boolean.TRUE)) {
            getRecommenderSubMenuSharedViewModel().setPeekViewSubMenuInputArguments(new RecommenderPeekViewSubMenuInputArguments(R.layout.itinerary_submenu_popup_dialog, null, null, PeekViewSubMenuFragment.StateEnum.GeniePlusFeatures, null, null, 54, null));
            PeekViewSubMenuFragment peekViewSubMenuFragmentNewInstance = PeekViewSubMenuFragment.INSTANCE.newInstance();
            peekViewSubMenuFragmentNewInstance.setClickActions(this);
            this.currentPeekView = peekViewSubMenuFragmentNewInstance;
            FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            peekViewSubMenuFragmentNewInstance.showNow(supportFragmentManager, peekViewSubMenuFragmentNewInstance.getTag());
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
        String itineraryDateOrSelectedDateString$recommender_lib_release2 = oldOnboardingViewModel7 != null ? oldOnboardingViewModel7.getItineraryDateOrSelectedDateString$recommender_lib_release() : null;
        if (itineraryDateOrSelectedDateString$recommender_lib_release2 == null) {
            itineraryDateOrSelectedDateString$recommender_lib_release2 = "";
        }
        String themedString = deeplink != null ? deeplink : "";
        if (StringsKt.contains$default(themedString, "date", false, 2, (Object) null)) {
            themedString = getRecommenderThemer().getThemedString(themedString, MapsKt.mapOf(TuplesKt.to("date", itineraryDateOrSelectedDateString$recommender_lib_release2)));
            z = true;
        } else {
            z = false;
        }
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(themedString);
        OldOnboardingViewModel oldOnboardingViewModel8 = this.viewModel;
        if (oldOnboardingViewModel8 != null && (r0VarGuestType$recommender_lib_release2 = oldOnboardingViewModel8.guestType$recommender_lib_release()) != null && (guestType = (GuestType) r0VarGuestType$recommender_lib_release2.getValue()) != null) {
            bVar.i("guestType", guestType.getValue());
        }
        OldOnboardingViewModel oldOnboardingViewModel9 = this.viewModel;
        if (((oldOnboardingViewModel9 == null || (r0VarGuestType$recommender_lib_release = oldOnboardingViewModel9.guestType$recommender_lib_release()) == null) ? null : (GuestType) r0VarGuestType$recommender_lib_release.getValue()) == GuestType.RESORT_GUEST && (oldOnboardingViewModel = this.viewModel) != null && (r0VarItinerary$recommender_lib_release2 = oldOnboardingViewModel.itinerary$recommender_lib_release()) != null && (iItinerary2 = (IItinerary) r0VarItinerary$recommender_lib_release2.getValue()) != null) {
            List items2 = iItinerary2.getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : items2) {
                if (((ItineraryItem) obj2).getItemType() == ItineraryItem.ItemType.RESORT) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty() || arrayList2.size() <= 1) {
                ItineraryItem itineraryItem = (ItineraryItem) CollectionsKt.firstOrNull(arrayList2);
                if (itineraryItem != null) {
                    Resort resort2 = itineraryItem.getResort();
                    if (resort2 == null || (value = resort2.getResortGuestType()) == null) {
                        value = ResortGuestType.NONE.getValue();
                    }
                    bVar.i(QueryParametersConstants.QP_RESORT_GUEST_TYPE, value);
                }
            } else {
                bVar.i(QueryParametersConstants.QP_RESORT_GUEST_TYPE, ResortGuestType.PACKAGE_OFFSITE_BOOKING.getValue());
            }
        }
        OldOnboardingViewModel oldOnboardingViewModel10 = this.viewModel;
        if (oldOnboardingViewModel10 != null && (currentGuestIds$recommender_lib_release = oldOnboardingViewModel10.getCurrentGuestIds$recommender_lib_release()) != null) {
            bVar.i("guestIds", ListExtensionsKt.joinWithCommas(currentGuestIds$recommender_lib_release));
        }
        OldOnboardingViewModel oldOnboardingViewModel11 = this.viewModel;
        if (oldOnboardingViewModel11 != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel11.selectedParkId$recommender_lib_release()) != null && (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) != null) {
            bVar.i("parkId", str);
        }
        OldOnboardingViewModel oldOnboardingViewModel12 = this.viewModel;
        if (oldOnboardingViewModel12 != null && (itineraryDateOrSelectedDateString$recommender_lib_release = oldOnboardingViewModel12.getItineraryDateOrSelectedDateString$recommender_lib_release()) != null) {
            if (!z) {
                bVar.i("date", itineraryDateOrSelectedDateString$recommender_lib_release);
            }
            OldOnboardingViewModel oldOnboardingViewModel13 = this.viewModel;
            bVar.i(QueryParametersConstants.QP_IS_PRE_ARRIVAL, String.valueOf(oldOnboardingViewModel13 != null ? Boolean.valueOf(oldOnboardingViewModel13.isPreArrival$recommender_lib_release()) : null));
        }
        OldOnboardingViewModel oldOnboardingViewModel14 = this.viewModel;
        if (oldOnboardingViewModel14 != null && (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel14.itinerary$recommender_lib_release()) != null && (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) != null && (items = iItinerary.getItems()) != null) {
            for (Object obj3 : items) {
                if (((ItineraryItem) obj3).getItemType() == ItineraryItem.ItemType.RESORT) {
                    obj = obj3;
                    break;
                }
            }
            ItineraryItem itineraryItem2 = (ItineraryItem) obj;
            if (itineraryItem2 != null && (resort = itineraryItem2.getResort()) != null && (confirmationNumber = resort.getConfirmationNumber()) != null) {
                bVar.i("confirmationNumber", confirmationNumber);
            }
        }
        OldOnboardingViewModel oldOnboardingViewModel15 = this.viewModel;
        if (oldOnboardingViewModel15 != null && (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel15.hasEnteredPark$recommender_lib_release()) != null && (bool2 = (Boolean) r0VarHasEnteredPark$recommender_lib_release.getValue()) != null) {
            bVar.i("hasGateClicked", String.valueOf(bool2.booleanValue()));
        }
        OldOnboardingViewModel oldOnboardingViewModel16 = this.viewModel;
        if (oldOnboardingViewModel16 != null && (r0VarGeniePlusPrice$recommender_lib_release = oldOnboardingViewModel16.geniePlusPrice$recommender_lib_release()) != null && (f = (Float) r0VarGeniePlusPrice$recommender_lib_release.getValue()) != null) {
            bVar.i(QueryParametersConstants.QP_GENIE_PLUS_PRICE, String.valueOf(f.floatValue()));
        }
        OldOnboardingViewModel oldOnboardingViewModel17 = this.viewModel;
        if (oldOnboardingViewModel17 != null && (itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel17.getItineraryAnalyticsEntitlements$recommender_lib_release()) != null) {
            bVar.i(QueryParametersConstants.QP_ITINERARY_ANALYTICS_ENTITLEMENTS, itineraryAnalyticsEntitlements$recommender_lib_release);
        }
        OldOnboardingViewModel oldOnboardingViewModel18 = this.viewModel;
        if (oldOnboardingViewModel18 != null && (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel18.hasOnboarded$recommender_lib_release()) != null && (bool = (Boolean) r0VarHasOnboarded$recommender_lib_release.getValue()) != null) {
            bVar.i("hasOnboarded", String.valueOf(bool.booleanValue()));
        }
        bVar.i("completionDeepLink", getRecommenderThemer().getThemedString(RecommenderConstants.TIP_BOARD_DEEPLINK, MapsKt.mapOf(TuplesKt.to("site", this.siteScheme))));
        navigateTo(bVar.k());
    }

    public final void onGetSwapExperiencesEvent(@NotNull GetSwapExperienceEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            SwapExperiencesModalFragment swapExperiencesModalFragmentNewInstance$default = SwapExperiencesModalFragment.Companion.newInstance$default(SwapExperiencesModalFragment.INSTANCE, R.layout.itinerary_submenu_swap_experiences_popup_dialog, null, 2, null);
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            Intrinsics.checkNotNull(oldOnboardingViewModel);
            swapExperiencesModalFragmentNewInstance$default.setViewModel(oldOnboardingViewModel);
            this.swapExperiencesModalFragment = swapExperiencesModalFragmentNewInstance$default;
            dismissPeekView();
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.showPeekView(swapExperiencesModalFragmentNewInstance$default);
            }
            String strValueOf = String.valueOf(((HashMap) event.getPayload()).get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY));
            Object obj = ((HashMap) event.getPayload()).get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
            swapExperiencesModalFragmentNewInstance$default.setupSwapExperiences(strValueOf, (UIRecommenderItem) obj, this, this, this);
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                Object obj2 = ((HashMap) event.getPayload()).get(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
                oldOnboardingViewModel2.getAlternateItineraryItems$recommender_lib_release(((UIRecommenderItem) obj2).getId());
            }
        }
    }

    public void onModify(@Nullable String deepLink, @Nullable UIRecommenderItem item) {
        RecommenderPremierPassBannerContent premierBannerUIContent;
        List modifiableOrders;
        List modifiableOrders2;
        if (deepLink != null) {
            navigateDeepLink(deepLink);
            return;
        }
        OrionPamJamPurchaseNavData orionPamJamPurchaseNavData = null;
        if (Intrinsics.areEqual(item != null ? item.getItemType() : null, ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
            RecommenderLLBundleContent bundleBannerContent = item.getBundleBannerContent();
            if (bundleBannerContent != null && (modifiableOrders2 = bundleBannerContent.getModifiableOrders()) != null) {
                orionPamJamPurchaseNavData = new OrionPamJamPurchaseNavData(ModifyState.MULTI_PASS, modifiableOrders2);
            }
        } else {
            if (Intrinsics.areEqual(item != null ? item.getItemType() : null, ItineraryItem.ItemType.PREMIER_PASS_BANNER.getValue()) && (premierBannerUIContent = item.getPremierBannerUIContent()) != null && (modifiableOrders = premierBannerUIContent.getModifiableOrders()) != null) {
                orionPamJamPurchaseNavData = new OrionPamJamPurchaseNavData(ModifyState.PREMIER, modifiableOrders);
            }
        }
        if (orionPamJamPurchaseNavData != null) {
            OrionPamJamPurchaseActivity.Companion companion = OrionPamJamPurchaseActivity.Companion;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            navigateTo(new IntentNavigationEntry.b(companion.createNavigationEntry(contextRequireContext, orionPamJamPurchaseNavData)).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).m());
        }
    }

    public void onPause() {
        androidx.lifecycle.r0<Float> r0VarItineraryBatteryStart$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarItineraryStartTime$recommender_lib_release;
        PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Float f = null;
        Long l = (oldOnboardingViewModel == null || (r0VarItineraryStartTime$recommender_lib_release = oldOnboardingViewModel.itineraryStartTime$recommender_lib_release()) == null) ? null : (Long) r0VarItineraryStartTime$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarItineraryBatteryStart$recommender_lib_release = oldOnboardingViewModel2.itineraryBatteryStart$recommender_lib_release()) != null) {
            f = (Float) r0VarItineraryBatteryStart$recommender_lib_release.getValue();
        }
        Intent intent = requireActivity().getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        performanceUtils.logExperienceTime(oVar, RecommenderConstants.RECOMMENDER_PERFORMANCE_ITINERARY_TIME, l, f, intent);
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public final void onRemoveItineraryItemEvent(@NotNull RemoveItineraryItemEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            return;
        }
        dismissPeekView();
        showGenericErrorBanner(null, false, false);
    }

    public void onResume() {
        boolean z;
        androidx.lifecycle.r0<IItinerary> r0VarItinerary$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarItineraryStartTime$recommender_lib_release;
        androidx.lifecycle.r0<Float> r0VarItineraryBatteryStart$recommender_lib_release;
        Intent intent = requireActivity().getIntent();
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarItineraryBatteryStart$recommender_lib_release = oldOnboardingViewModel.itineraryBatteryStart$recommender_lib_release()) != null) {
            r0VarItineraryBatteryStart$recommender_lib_release.setValue(Float.valueOf(intExtra / intExtra2));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarItineraryStartTime$recommender_lib_release = oldOnboardingViewModel2.itineraryStartTime$recommender_lib_release()) != null) {
            r0VarItineraryStartTime$recommender_lib_release.setValue(Long.valueOf(System.nanoTime()));
        }
        boolean z2 = true;
        if (getSharedPreferences().getBoolean(RecommenderConstants.SHARED_PREFS_VQ_HAS_REMOVED_GUESTS, false)) {
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if (((oldOnboardingViewModel3 == null || (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel3.itinerary$recommender_lib_release()) == null) ? null : (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) == null) {
                retrieveItinerary();
                z = false;
            } else {
                showReloadItinerary$default(this, false, null, 2, null);
                z = true;
            }
            getSharedPreferences().edit().remove(RecommenderConstants.SHARED_PREFS_VQ_HAS_REMOVED_GUESTS).apply();
        } else {
            z = false;
        }
        RecommenderUserUtils.Companion companion = RecommenderUserUtils.INSTANCE;
        AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        if (companion.isNewUser(authenticationManager, getSharedPreferences())) {
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 != null) {
                oldOnboardingViewModel4.clearLocalPreferences(true);
            }
            getMyDayViewModel().onNewUser();
            getSharedPreferences().edit().putString(RecommenderConstants.LAST_USER_ID, ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
        }
        OrionHubActions activity = getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
        if (orionHubActions != null) {
            LocalDate displayDate = orionHubActions.getDisplayDate();
            if (displayDate != null) {
                OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
                if (oldOnboardingViewModel5 != null) {
                    String string = displayDate.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    oldOnboardingViewModel5.updateDate$recommender_lib_release(string);
                }
                DateTimeUtils dateTimeUtils = getDateTimeUtils();
                String string2 = displayDate.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                showReloadItinerary(false, IDateTimeUtils.parseServerDate$default(dateTimeUtils, string2, (String) null, 2, (Object) null));
                z = true;
            }
            if (!orionHubActions.shouldRefreshPlans() || getSharedPreferences().getBoolean(RecommenderConstants.REC_EXTERNAL_REFRESH_PLANS, false) || getSharedPreferences().getBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH, false)) {
                z2 = z;
            } else {
                getSharedPreferences().edit().putBoolean(RecommenderConstants.REC_EXTERNAL_REFRESH_PLANS, true).apply();
                showReloadItinerary$default(this, false, null, 2, null);
            }
            z = z2;
        }
        if (!z) {
            showReloadItinerary$default(this, false, null, 2, null);
        }
        getSharedPreferences().edit().putBoolean(RecommenderConstants.SHARED_PREFS_IGNORE_REFRESH, false).apply();
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions
    public void onSwapExperienceButtonClick(@NotNull UIRecommenderItem itineraryItem) {
        UIRecommenderItem uIRecommenderItem;
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        SwapExperiencesModalFragment swapExperiencesModalFragment = this.swapExperiencesModalFragment;
        if (swapExperiencesModalFragment != null) {
            swapExperiencesModalFragment.showLoading(getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwappingTransitionDescription));
        }
        String id = itineraryItem.getId();
        UIRecommenderItem uIRecommenderItem2 = this.currentSelectedUIRecommenderItem;
        if (Intrinsics.areEqual(id, uIRecommenderItem2 != null ? uIRecommenderItem2.getId() : null) || (uIRecommenderItem = this.currentSelectedUIRecommenderItem) == null) {
            return;
        }
        SwapExperienceAnalytics swapExperienceAnalytics = getSwapExperienceAnalytics();
        String simpleName = ItineraryFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        swapExperienceAnalytics.trackItinerarySwapExperiencesSwappingAttemptScreen(simpleName, uIRecommenderItem);
        String facilityId = uIRecommenderItem.getFacilityId();
        String strReplace$default = facilityId != null ? StringsKt.replace$default("Existing_[OSID_old]_[name_old]_[catg_old]:Select_[OSID_new]_[name_new]_[catg_new]", "[OSID_old]", (String) StringsKt.split$default(facilityId, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0), false, 4, (Object) null) : "Existing_[OSID_old]_[name_old]_[catg_old]:Select_[OSID_new]_[name_new]_[catg_new]";
        String facilityName = uIRecommenderItem.getFacilityName();
        if (facilityName != null) {
            strReplace$default = StringsKt.replace$default(strReplace$default, "[name_old]", facilityName, false, 4, (Object) null);
        }
        String strReplace$default2 = strReplace$default;
        String itemType = uIRecommenderItem.getItemType();
        if (itemType != null) {
            strReplace$default2 = StringsKt.replace$default(strReplace$default2, "[catg_old]", itemType, false, 4, (Object) null);
        }
        String strReplace$default3 = strReplace$default2;
        String facilityId2 = itineraryItem.getFacilityId();
        if (facilityId2 != null) {
            strReplace$default3 = StringsKt.replace$default(strReplace$default3, "[OSID_new]", (String) StringsKt.split$default(facilityId2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0), false, 4, (Object) null);
        }
        String strReplace$default4 = strReplace$default3;
        String facilityName2 = itineraryItem.getFacilityName();
        if (facilityName2 != null) {
            strReplace$default4 = StringsKt.replace$default(strReplace$default4, "[name_new]", facilityName2, false, 4, (Object) null);
        }
        String strReplace$default5 = strReplace$default4;
        String itemType2 = itineraryItem.getItemType();
        if (itemType2 != null) {
            strReplace$default5 = StringsKt.replace$default(strReplace$default5, "[catg_new]", itemType2, false, 4, (Object) null);
        }
        getSwapExperienceAnalytics().trackItinerarySwapExperiencesChangeExperience(uIRecommenderItem, strReplace$default5);
        this.recommenderItemToSwap = itineraryItem;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.swapItineraryItem$recommender_lib_release(uIRecommenderItem.getId(), itineraryItem);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        LocalDate displayDate;
        OldOnboardingViewModel oldOnboardingViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        RecommenderUserUtils.Companion companion = RecommenderUserUtils.INSTANCE;
        AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        if (companion.isNewUser(authenticationManager, getSharedPreferences())) {
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.clearLocalPreferences(true);
            }
            getMyDayViewModel().onNewUser();
            getSharedPreferences().edit().putString(RecommenderConstants.LAST_USER_ID, ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
        }
        getBinding().itineraryRvContent.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment.onViewCreated.1
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    ((com.disney.wdpro.commons.f) ItineraryFragment.this).crashHelper.sendBreadcrumb("my day scrolling to idle");
                } else if (newState == 1) {
                    ((com.disney.wdpro.commons.f) ItineraryFragment.this).crashHelper.sendBreadcrumb("my day scrolling dragging");
                } else {
                    if (newState != 2) {
                        return;
                    }
                    ((com.disney.wdpro.commons.f) ItineraryFragment.this).crashHelper.sendBreadcrumb("my day scrolling settling");
                }
            }
        });
        this.isInitialLoad = true;
        getRecommenderThemer().refreshDocuments();
        getSharedPreferences().edit().putBoolean(RecommenderConstants.REC_EXTERNAL_REFRESH_PLANS, false).apply();
        this.popUpDialog = new com.google.android.material.bottomsheet.a(requireContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ItineraryPtrHeader itineraryPtrHeader = new ItineraryPtrHeader(contextRequireContext);
        this.headerView = itineraryPtrHeader;
        itineraryPtrHeader.setRecommenderThemer(getRecommenderThemer());
        PtrDisneyContainer ptrDisneyContainer = getBinding().pullToRefreshContainer;
        d90.c cVar = this.headerView;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            cVar = null;
        }
        ptrDisneyContainer.addPtrUIHandler(cVar);
        PtrDisneyContainer ptrDisneyContainer2 = getBinding().pullToRefreshContainer;
        View view2 = this.headerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view2 = null;
        }
        ptrDisneyContainer2.setHeaderView(view2);
        getBinding().pullToRefreshContainer.setEnablePtr(true);
        getBinding().pullToRefreshContainer.setPtrHandler(new AnonymousClass2());
        Bundle bundle = new Bundle();
        String string = getRecommenderThemer().getString(MerlinStringType.ItineraryLoadingDescription);
        bundle.putString(LottieLoaderFragment.ARG_LOADING_MESSAGE, string);
        bundle.putBoolean(LottieLoaderFragment.ARG_SHOW_WHITE_BACKGROUND, false);
        bundle.putInt(LottieLoaderFragment.ARG_TEXT_COLOR, R.color.recommender_option_grey);
        LottieLoaderFragment lottieLoaderFragmentNewInstance = LottieLoaderFragment.INSTANCE.newInstance(bundle);
        this.loaderFragment = lottieLoaderFragmentNewInstance;
        if (lottieLoaderFragmentNewInstance != null) {
            getChildFragmentManager().r().v(R.id.loading_animation, lottieLoaderFragmentNewInstance).k();
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null) {
            DateTimeUtils dateTimeUtils = getDateTimeUtils();
            long time = getDateTimeUtils().serverTodayStart().getTime();
            TimeZone timeZoneF = getTime().F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            if (!oldOnboardingViewModel3.isGetItineraryCacheValid$recommender_lib_release(dateTimeUtils.formatServerDate(time, "yyyy-MM-dd", timeZoneF))) {
                sendAnnouncementEvent(string);
            }
        }
        this.itineraryAdapter = setupItineraryAdapter();
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        this.mLayoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = getBinding().itineraryRvContent;
        recyclerView.setLayoutManager(this.mLayoutManager);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new GradientItemDecoration(context, 1, 0, 4, (DefaultConstructorMarker) null));
        recyclerView.setAdapter(this.itineraryAdapter);
        getBinding().spinnerAnimationView.setVisibility(8);
        this.contextScrollListener = new RecyclerView.v() { // from class: com.disney.wdpro.recommender.core.fragments.ItineraryFragment.onViewCreated.5
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                ItineraryFragment itineraryFragment = ItineraryFragment.this;
                itineraryFragment.setScrollPosition(itineraryFragment.getScrollPosition() + dy);
            }
        };
        if (getPrePlanningFragment() == null && StringsKt.isBlank(this.itineraryId)) {
            androidx.fragment.app.r activity2 = getActivity();
            OrionHubActions orionHubActions = activity2 instanceof OrionHubActions ? (OrionHubActions) activity2 : null;
            if (orionHubActions != null && (displayDate = orionHubActions.getDisplayDate()) != null && (oldOnboardingViewModel = this.viewModel) != null) {
                String string2 = displayDate.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                oldOnboardingViewModel.updateDate$recommender_lib_release(string2);
            }
        }
        this.siteScheme = getRecommenderThemer().getDestinationCode() == DestinationCode.WDW ? RecommenderConstants.WDW_SCHEME : RecommenderConstants.DLR_SCHEME;
    }

    public void redeem(@NotNull UIRecommenderItem item, @Nullable String deepLink) {
        String value;
        String redeemDeeplink;
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem == null) {
            if (deepLink != null) {
                navigateDeepLink(deepLink);
                return;
            }
            return;
        }
        if (itineraryItem.getItemType() == ItineraryItem.ItemType.VQ || getDestinationCode() == DestinationCode.DLR) {
            ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
            String positionIdHash = vqPosition != null ? vqPosition.getPositionIdHash() : null;
            String str = "";
            if (positionIdHash == null) {
                positionIdHash = "";
            }
            Pair pair = TuplesKt.to(RecommenderThemerConstants.HASH, positionIdHash);
            String sourceId = itineraryItem.getSourceId();
            if (sourceId == null) {
                sourceId = "";
            }
            Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(RecommenderThemerConstants.SOURCE_ID, sourceId)});
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            ItineraryItem.ItemType itemType = itineraryItem.getItemType();
            if (itemType == null || (value = itemType.getValue()) == null) {
                value = "";
            }
            ItineraryPlanTypeData itineraryPlanType = recommenderThemer.getItineraryPlanType(value);
            if (itineraryPlanType != null && (redeemDeeplink = itineraryPlanType.getRedeemDeeplink()) != null) {
                str = redeemDeeplink;
            }
            navigateDeepLink(getRecommenderThemer().getThemedString(str, mapMapOf));
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryErrorActions
    public void reloadItinerary() {
        getBinding().pullToRefreshContainer.setEnabled(false);
        startLoading();
    }

    public void removeItemFromItinerary(@NotNull UIRecommenderItem item) {
        Function1 onRACardRemoved;
        Intrinsics.checkNotNullParameter(item, "item");
        this.recommenderItemToRemove = item;
        String itemType = item.getItemType();
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.RA.getValue())) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                oldOnboardingViewModel.addDayNoRecommendedActivity$recommender_lib_release();
            }
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00011(item, null), 3, (Object) null);
            emptyItineraryCheck();
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.VQ.getValue())) {
            removeVQReminder(item);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.GENIE_REMINDER.getValue())) {
            removeGeniePlusReminder(item);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.RECOMMENDED_ACTIVITIES.getValue())) {
            dismissPeekView();
            RecommenderRAContent recommenderRAActivityContent = item.getRecommenderRAActivityContent();
            if (recommenderRAActivityContent != null && (onRACardRemoved = recommenderRAActivityContent.getOnRACardRemoved()) != null) {
                onRACardRemoved.invoke(item.getRecommendedActivityType());
            }
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00022(item, null), 3, (Object) null);
            return;
        }
        if (!Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER.getValue())) {
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.removeItineraryItem$recommender_lib_release(item.getId());
                return;
            }
            return;
        }
        dismissPeekView();
        RecommenderLLBundleContent bundleBannerContent = item.getBundleBannerContent();
        if (bundleBannerContent != null) {
            bundleBannerContent.getOnBundleRemoved().invoke(bundleBannerContent.getDisplayState().name());
        }
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass4(item, null), 3, (Object) null);
    }

    public void removeItemFromRecommendations(@NotNull UIRecommenderItem item) {
        OldOnboardingViewModel oldOnboardingViewModel;
        Intrinsics.checkNotNullParameter(item, "item");
        this.recommenderItemToRemove = item;
        String itemType = item.getItemType();
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.RA.getValue())) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00031(item, null), 3, (Object) null);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.RECOMMENDED_ACTIVITIES.getValue())) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00042(item, this, null), 3, (Object) null);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.BUNDLE_BANNER_PRE_ARRIVAL.getValue())) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(item, this, null), 3, (Object) null);
            return;
        }
        ItineraryItem itineraryItem = item.getItineraryItem();
        if ((itineraryItem != null ? itineraryItem.getItemType() : null) == ItineraryItem.ItemType.VQ) {
            removeVQReminder(item);
            return;
        }
        String facilityId = item.getFacilityId();
        if (facilityId == null || (oldOnboardingViewModel = this.viewModel) == null) {
            return;
        }
        oldOnboardingViewModel.removeRecommendation$recommender_lib_release(item.getId(), facilityId);
    }

    @SuppressLint({"MutatingSharedPrefs"})
    public void removeVQReminder(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem != null) {
            String formattedQueue = RecommenderItineraryUtils.INSTANCE.getFormattedQueue(itineraryItem, getTime());
            Set<String> stringSet = getSharedPreferences().getStringSet(RecommenderConstants.VQ_REMINDER_REMOVALS, new LinkedHashSet());
            if (stringSet != null) {
                stringSet.add(formattedQueue);
            }
            getSharedPreferences().edit().putStringSet(RecommenderConstants.VQ_REMINDER_REMOVALS, stringSet).apply();
        }
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00052(item, null), 3, (Object) null);
    }

    public final void setAnimatingSummaryItem(boolean z) {
        this.animatingSummaryItem = z;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setFacilityStatusRepository(@NotNull oo.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.facilityStatusRepository = nVar;
    }

    public final void setGeniePlusReminderUiItemFactory$recommender_lib_release(@NotNull RecommenderGpReminderUiItemFactoryProvider recommenderGpReminderUiItemFactoryProvider) {
        Intrinsics.checkNotNullParameter(recommenderGpReminderUiItemFactoryProvider, "<set-?>");
        this.geniePlusReminderUiItemFactory = recommenderGpReminderUiItemFactoryProvider;
    }

    public void setGuests(@NotNull UIRecommenderItem item, @NotNull List<? extends Guest> guests) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(guests, "guests");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Guest> it = guests.iterator();
        while (it.hasNext()) {
            String guestId = it.next().getGuestId();
            Intrinsics.checkNotNullExpressionValue(guestId, "getGuestId(...)");
            arrayList.add(guestId);
        }
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setItineraryCardAnalytics(@NotNull ItineraryCardAnalytics itineraryCardAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryCardAnalytics, "<set-?>");
        this.itineraryCardAnalytics = itineraryCardAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setMyDayViewModelFactory$recommender_lib_release(@NotNull MAViewModelFactory<RecommenderMyDayViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.myDayViewModelFactory = mAViewModelFactory;
    }

    public final void setPreventScrolling(boolean z) {
        this.preventScrolling = z;
    }

    public final void setRAUIRecommenderItemFactory$recommender_lib_release(@NotNull RecommenderRAUIRecommenderItemFactory recommenderRAUIRecommenderItemFactory) {
        Intrinsics.checkNotNullParameter(recommenderRAUIRecommenderItemFactory, "<set-?>");
        this.rAUIRecommenderItemFactory = recommenderRAUIRecommenderItemFactory;
    }

    public final void setRAVisibleUseCase(@NotNull RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase) {
        Intrinsics.checkNotNullParameter(recommenderIsRAVisibleUseCase, "<set-?>");
        this.isRAVisibleUseCase = recommenderIsRAVisibleUseCase;
    }

    public final void setRecommenderConfiguration(@NotNull RecommenderConfiguration recommenderConfiguration) {
        Intrinsics.checkNotNullParameter(recommenderConfiguration, "<set-?>");
        this.recommenderConfiguration = recommenderConfiguration;
    }

    public final void setRecommenderSubMenuSharedViewModel(@NotNull RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel) {
        Intrinsics.checkNotNullParameter(recommenderSubMenuSharedViewModel, "<set-?>");
        this.recommenderSubMenuSharedViewModel = recommenderSubMenuSharedViewModel;
    }

    public final void setRendererFactory$recommender_lib_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setScrollPosition(int i) {
        this.scrollPosition = i;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setSubMenuAnalytics(@NotNull SubMenuAnalytics subMenuAnalytics) {
        Intrinsics.checkNotNullParameter(subMenuAnalytics, "<set-?>");
        this.subMenuAnalytics = subMenuAnalytics;
    }

    public final void setSwapExperienceAnalytics(@NotNull SwapExperienceAnalytics swapExperienceAnalytics) {
        Intrinsics.checkNotNullParameter(swapExperienceAnalytics, "<set-?>");
        this.swapExperienceAnalytics = swapExperienceAnalytics;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public void startCheckIn(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (getDestinationCode() == DestinationCode.WDW) {
            resortCtaAction(item);
        } else {
            updateCheckInDLR(item);
        }
    }

    public final void startOver() {
        dismissPeekView();
        SwapExperiencesModalFragment swapExperiencesModalFragment = this.swapExperiencesModalFragment;
        if (swapExperiencesModalFragment != null) {
            swapExperiencesModalFragment.dismiss();
        }
        onCurrentPageDeactivate();
    }

    public void swapExperiencesDestroyed() {
        this.swapExperiencesModalFragment = null;
    }

    public void trackGeniePlusFeature(@NotNull GeniePlusFeaturePeekViewData item) {
        List<Guest> listEmptyList;
        String name;
        androidx.lifecycle.r0<String> r0VarGeniePlusSalesStartTime$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarGeniePlusBannerState$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        Date itineraryDateOrSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        Intrinsics.checkNotNullParameter(item, "item");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (listEmptyList = oldOnboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<Guest> list = listEmptyList;
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        int indexForViewType = itineraryAdapter != null ? itineraryAdapter.getIndexForViewType(RecommenderConstants.GET_GENIE_PLUS_ITEM_VIEW_TYPE) : 0;
        SubMenuAnalytics subMenuAnalytics = getSubMenuAnalytics();
        GeniePlusFeaturePeekViewData.Analytics analytics = item.getAnalytics();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel2.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (name = facility.getName()) == null) {
            name = "";
        }
        String str = name;
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        String str2 = null;
        Long lValueOf = (oldOnboardingViewModel3 == null || (itineraryDateOrSelectedDate$recommender_lib_release = oldOnboardingViewModel3.getItineraryDateOrSelectedDate$recommender_lib_release()) == null) ? null : Long.valueOf(itineraryDateOrSelectedDate$recommender_lib_release.getTime());
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        Boolean bool = (oldOnboardingViewModel4 == null || (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel4.hasOnboarded$recommender_lib_release()) == null) ? null : (Boolean) r0VarHasOnboarded$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        String str3 = (oldOnboardingViewModel5 == null || (r0VarGeniePlusBannerState$recommender_lib_release = oldOnboardingViewModel5.geniePlusBannerState$recommender_lib_release()) == null) ? null : (String) r0VarGeniePlusBannerState$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if (oldOnboardingViewModel6 != null && (r0VarGeniePlusSalesStartTime$recommender_lib_release = oldOnboardingViewModel6.geniePlusSalesStartTime$recommender_lib_release()) != null) {
            str2 = (String) r0VarGeniePlusSalesStartTime$recommender_lib_release.getValue();
        }
        subMenuAnalytics.trackGeniePlusFeatureClick(analytics, str, list, lValueOf, bool, str3, str2, indexForViewType);
    }

    public void updateCheckIn(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (getDestinationCode() == DestinationCode.WDW) {
            resortCtaAction(item);
        } else {
            updateCheckInDLR(item);
        }
    }

    public void viewMenu(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dismissPeekView();
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        ItineraryItem itineraryItem = itineraryAdapter != null ? itineraryAdapter.getItineraryItem(item.getId()) : null;
        if (itineraryItem != null) {
            String experienceId = itineraryItem.getExperienceId();
            if (experienceId == null) {
                experienceId = "";
            }
            navigateDeepLink(getRecommenderThemer().getString(MerlinStringType.ItinerarySubmenuViewMenuDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", experienceId))));
        }
    }

    public void viewMyMap() {
        navigateDeepLink(getRecommenderThemer().getString(MerlinStringType.ItineraryViewMapDeepLink));
    }

    public void displayTopSubMenu(@Nullable UIRecommenderItem item, @Nullable String subMenuTitle, @Nullable String parkId, boolean skipAnalyticsTracking) {
        if (item != null && !skipAnalyticsTracking) {
            trackItineraryCardClick(item);
        }
        displaySubMenu(item, PeekViewSubMenuFragment.StateEnum.Normal, subMenuTitle, parkId);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    @Override // com.disney.wdpro.recommender.core.interfaces.ItineraryActions
    public void trackItineraryCardClick(@NotNull Map<String, String> analyticsMap) {
        Unit unit;
        UIRecommenderItem uIRecommenderItem;
        Map<String, String> analyticsContext;
        String str;
        Map<String, String> analyticsContext2;
        NextAvailEAExperience nextAvailEA;
        EAExperience upsell;
        Map<String, String> analyticsContext3;
        Map<String, String> analyticsContext4;
        Map<String, String> analyticsContext5;
        Map<String, String> analyticsContext6;
        Intrinsics.checkNotNullParameter(analyticsMap, "analyticsMap");
        String str2 = analyticsMap.get("itinerary.id");
        if (str2 != null) {
            ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
            if (itineraryAdapter == null || (uIRecommenderItem = itineraryAdapter.getUIRecommenderItem(str2)) == null) {
                unit = null;
            } else {
                String str3 = analyticsMap.get("link.type");
                if (str3 != null && (analyticsContext6 = uIRecommenderItem.getAnalyticsContext()) != null) {
                    analyticsContext6.put("link.type", str3);
                }
                String str4 = analyticsMap.get("&&products");
                if (str4 != null && (analyticsContext5 = uIRecommenderItem.getAnalyticsContext()) != null) {
                    analyticsContext5.put("&&products", str4);
                }
                String str5 = analyticsMap.get("s.list1");
                if (str5 != null && (analyticsContext4 = uIRecommenderItem.getAnalyticsContext()) != null) {
                    analyticsContext4.put("s.list1", str5);
                }
                String str6 = analyticsMap.get("contentid");
                if (str6 != null && (analyticsContext3 = uIRecommenderItem.getAnalyticsContext()) != null) {
                    analyticsContext3.put("contentid", str6);
                }
                String str7 = analyticsMap.get("search.time");
                if (str7 != null && (analyticsContext = uIRecommenderItem.getAnalyticsContext()) != null && (str = analyticsContext.get("search.time")) != null && !Intrinsics.areEqual(str, str7)) {
                    ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                    boolean zAreEqual = false;
                    if ((itineraryItem == null || (upsell = itineraryItem.getUpsell()) == null) ? false : Intrinsics.areEqual(upsell.getHideEABookingTime(), Boolean.TRUE)) {
                        analyticsContext2 = uIRecommenderItem.getAnalyticsContext();
                        if (analyticsContext2 != null) {
                            analyticsContext2.put("search.time", str7);
                        }
                    } else {
                        ItineraryItem itineraryItem2 = uIRecommenderItem.getItineraryItem();
                        if (itineraryItem2 != null && (nextAvailEA = itineraryItem2.getNextAvailEA()) != null) {
                            zAreEqual = Intrinsics.areEqual(nextAvailEA.getHideNextAvailEABookingTime(), Boolean.TRUE);
                        }
                        if (zAreEqual) {
                            analyticsContext2 = uIRecommenderItem.getAnalyticsContext();
                            if (analyticsContext2 != null) {
                                analyticsContext2.put("search.time", str7);
                            }
                        }
                    }
                }
                getItineraryCardAnalytics().trackItineraryCardClick(uIRecommenderItem);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        getItineraryCardAnalytics().trackItineraryCardClick(analyticsMap);
    }
}
