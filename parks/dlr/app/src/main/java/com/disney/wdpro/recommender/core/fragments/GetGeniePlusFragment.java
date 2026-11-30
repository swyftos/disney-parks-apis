package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusUpsellBulletData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.GeniePlusAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSubMenuFragment;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.GetGeniePlusActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.RecommenderPeekViewSubMenuInputArguments;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinImageType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.RecommenderSubMenuSharedViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.CheckGeniePlusEligibilityAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.ModTicketsV3Attempt;
import com.disney.wdpro.recommender.databinding.FragmentGetGeniePlusBinding;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.databinding.GeniePlusUpsellBulletItemBinding;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.services.model.RecommenderImageUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.services.model.ResortGuestType;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.V3TicketModsItem;
import com.disney.wdpro.recommender.services.model.V3TicketModsResponse;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.recommender.ui.viewholder.ViewHolderUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 \u0098\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0099\u0001\u0098\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J1\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J-\u00104\u001a\u0004\u0018\u0001032\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u0002032\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0005J\r\u0010:\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b!\u0010\u0090\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\"\u0010\u0096\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/GetGeniePlusActions;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "<init>", "()V", "", "checkGeniePlusEligibility", "setUpObserving", "makeModTicketsCall", "logGeniePlusScreenLoaded", "setUpLayouts", "setInvisibleGeniePlus", "setVisibleGeniePlus", "setUpHowToPurchase", "", "buttonText", "Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment$PurchaseButtonState;", "purchaseState", "", "Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "ticketModItems", "setUpPurchaseButton", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment$PurchaseButtonState;[Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;)V", "guestIds", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "generateGeniePlusPurchaseDeepLinkEntry", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "", "skipNextPage", "handleContinue", "(Z)V", "", "price", "updatePriceLabel", "(Ljava/lang/Float;)V", "addPricing", "isAPHolder", "()Z", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "retryGetGeniePlus", "navigateToPurchaseGeniePlus", "onCurrentPageActivate", "onCurrentPageDeactivate", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "geniePlusAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "getGeniePlusAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "setGeniePlusAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "Lcom/disney/wdpro/commons/config/Vendomatic;", "getVendomatic", "()Lcom/disney/wdpro/commons/config/Vendomatic;", "setVendomatic", "(Lcom/disney/wdpro/commons/config/Vendomatic;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "recommenderSubMenuSharedViewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "getRecommenderSubMenuSharedViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;", "setRecommenderSubMenuSharedViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/RecommenderSubMenuSharedViewModel;)V", "Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", "binding", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", RecommenderConstants.ENTRY_POINT, "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Ljava/lang/Float;", "awaitingLinkedGuestsInfo", "Z", "siteScheme", "Ljava/lang/String;", "", "primaryGuestAffiliations", "Ljava/util/List;", "Companion", "PurchaseButtonState", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetGeniePlusFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetGeniePlusFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,878:1\n1563#2:879\n1634#2,3:880\n774#2:883\n865#2,2:884\n774#2:886\n865#2,2:887\n1869#2,2:889\n295#2,2:891\n1761#2,3:893\n*S KotlinDebug\n*F\n+ 1 GetGeniePlusFragment.kt\ncom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment\n*L\n335#1:879\n335#1:880,3\n377#1:883\n377#1:884,2\n379#1:886\n379#1:887,2\n379#1:889,2\n744#1:891,2\n848#1:893,3\n*E\n"})
public final class GetGeniePlusFragment extends RecommenderBaseFragment implements GetGeniePlusActions, ViewPageActions {

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;
    private boolean awaitingLinkedGuestsInfo;

    @Inject
    public com.disney.wdpro.commons.j commonsEnvironment;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Nullable
    private RecommenderEntryPoint entryPoint;

    @Inject
    public GeniePlusAnalytics geniePlusAnalytics;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public PicassoUtils picassoUtils;

    @Nullable
    private Float price;

    @Nullable
    private List<String> primaryGuestAffiliations;
    public RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Inject
    public Vendomatic vendomatic;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(GetGeniePlusFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, GetGeniePlusFragment$binding$2.INSTANCE);

    @NotNull
    private String siteScheme = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GetGeniePlusFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final GetGeniePlusFragment newInstance(@Nullable Bundle args) {
            GetGeniePlusFragment getGeniePlusFragment = new GetGeniePlusFragment();
            getGeniePlusFragment.setArguments(args);
            return getGeniePlusFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment$PurchaseButtonState;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CONFLICT_STACKED_ENTITLEMENT", "CONFLICT_NON_MODIFIABLE_ENTITLEMENT", "PURCHASE_ENABLED", "PURCHASE_DISABLED", "MIXED_ENTITLEMENTS", "MODIFY_TICKETS", "MODIFY_PACKAGE", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum PurchaseButtonState {
        CONFLICT_STACKED_ENTITLEMENT("CONFLICT_STACKED_ENTITLEMENT"),
        CONFLICT_NON_MODIFIABLE_ENTITLEMENT("CONFLICT_NON_MODIFIABLE_ENTITLEMENT"),
        PURCHASE_ENABLED("PURCHASE_ENABLED"),
        PURCHASE_DISABLED("PURCHASE_DISABLED"),
        MIXED_ENTITLEMENTS("MIXED_ENTITLEMENTS"),
        MODIFY_TICKETS("MODIFY_TICKETS"),
        MODIFY_PACKAGE("MODIFY_PACKAGE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PurchaseButtonState(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PurchaseButtonState> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ConflictType.values().length];
            try {
                iArr[ConflictType.STACKED_ENTITLEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictType.NON_MODIFIABLE_ENTITLEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PurchaseButtonState.values().length];
            try {
                iArr2[PurchaseButtonState.CONFLICT_STACKED_ENTITLEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PurchaseButtonState.PURCHASE_ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PurchaseButtonState.CONFLICT_NON_MODIFIABLE_ENTITLEMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PurchaseButtonState.PURCHASE_DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PurchaseButtonState.MIXED_ENTITLEMENTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PurchaseButtonState.MODIFY_TICKETS.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PurchaseButtonState.MODIFY_PACKAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RecommenderEntryPoint.values().length];
            try {
                iArr3[RecommenderEntryPoint.GeniePlusStandalone.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment$onResume$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment$onResume$1", f = "GetGeniePlusFragment.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetGeniePlusFragment.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            GetGeniePlusFragment getGeniePlusFragment;
            List list;
            GetGeniePlusFragment getGeniePlusFragment2;
            GetGeniePlusFragment getGeniePlusFragment3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                getGeniePlusFragment = GetGeniePlusFragment.this;
                OldOnboardingViewModel oldOnboardingViewModel = getGeniePlusFragment.viewModel;
                if (oldOnboardingViewModel != null) {
                    this.L$0 = getGeniePlusFragment;
                    this.label = 1;
                    Object primaryGuestAffiliations = oldOnboardingViewModel.getPrimaryGuestAffiliations(this);
                    if (primaryGuestAffiliations == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    getGeniePlusFragment2 = getGeniePlusFragment;
                    obj = primaryGuestAffiliations;
                } else {
                    list = null;
                }
                getGeniePlusFragment.primaryGuestAffiliations = list;
                if (GetGeniePlusFragment.this.primaryGuestAffiliations != null) {
                    getGeniePlusFragment3 = GetGeniePlusFragment.this;
                    if (getGeniePlusFragment3.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
                        getGeniePlusFragment3.setUpLayouts();
                        getGeniePlusFragment3.setUpHowToPurchase();
                        getGeniePlusFragment3.logGeniePlusScreenLoaded();
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            getGeniePlusFragment2 = (GetGeniePlusFragment) this.L$0;
            ResultKt.throwOnFailure(obj);
            GetGeniePlusFragment getGeniePlusFragment4 = getGeniePlusFragment2;
            list = (List) obj;
            getGeniePlusFragment = getGeniePlusFragment4;
            getGeniePlusFragment.primaryGuestAffiliations = list;
            if (GetGeniePlusFragment.this.primaryGuestAffiliations != null) {
                getGeniePlusFragment3 = GetGeniePlusFragment.this;
                if (getGeniePlusFragment3.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
                    getGeniePlusFragment3.setUpLayouts();
                    getGeniePlusFragment3.setUpHowToPurchase();
                    getGeniePlusFragment3.logGeniePlusScreenLoaded();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void addPricing(Float price) {
        if (price == null) {
            getBinding().price.setVisibility(8);
            return;
        }
        getBinding().price.setVisibility(0);
        getBinding().price.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPrice, MapsKt.mapOf(TuplesKt.to("price", RecommenderItineraryUtilsKt.toStringRoundOrDecimal(price.floatValue())))));
    }

    private final void checkGeniePlusEligibility() {
        setInvisibleGeniePlus();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.checkGeniePlusEligibility$recommender_lib_release();
        }
    }

    private final DeepLinkNavigationEntry generateGeniePlusPurchaseDeepLinkEntry(String guestIds) {
        DeepLinkNavigationEntry.b bVar;
        String selectedDateOrCurrentDateString$recommender_lib_release;
        if (this.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
            bVar = new DeepLinkNavigationEntry.b(getDestinationCode() == DestinationCode.DLR ? getRecommenderThemer().getString(MerlinStringType.ItineraryTipBoardDeeplink) : getRecommenderThemer().getString(MerlinStringType.ItineraryDayDeepLink));
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null && (selectedDateOrCurrentDateString$recommender_lib_release = oldOnboardingViewModel.getSelectedDateOrCurrentDateString$recommender_lib_release()) != null) {
                bVar.i(QueryParametersConstants.QP_DISPLAY_DATE, selectedDateOrCurrentDateString$recommender_lib_release);
            }
        } else {
            bVar = new DeepLinkNavigationEntry.b(getRecommenderThemer().getThemedString(RecommenderConstants.GENIE_PLUS_PURCHASE_ONBOARDING_COMPLETION_DEEPLINK_BASE, MapsKt.mapOf(TuplesKt.to("site", this.siteScheme))));
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            String strValueOf = String.valueOf(prePlanningFragment != null ? prePlanningFragment.getMerlinStep(this) : null);
            bVar.i(QueryParametersConstants.QP_VERSION, QueryParametersConstants.VERSION_THREE);
            bVar.i("merlinStep", strValueOf);
            bVar.i(QueryParametersConstants.QP_POP, StringUtils.STRING_TRUE);
        }
        DeepLinkNavigationEntry.b bVar2 = new DeepLinkNavigationEntry.b(getRecommenderThemer().getThemedString(RecommenderConstants.GENIE_PLUS_PURCHASE_DEEPLINK_BASE, MapsKt.mapOf(TuplesKt.to("site", this.siteScheme))));
        if (guestIds.length() > 0) {
            bVar2.i("onboardedGuestIds", guestIds);
        }
        bVar2.i("completionDeepLink", ((Uri) bVar.k().getTarget()).toString());
        bVar2.i("hasSeenIntro", StringUtils.STRING_TRUE);
        bVar2.i("showCloseIcon", StringUtils.STRING_TRUE);
        bVar2.withAnimations(new com.disney.wdpro.support.anim.c());
        DeepLinkNavigationEntry deepLinkNavigationEntryK = bVar2.k();
        Intrinsics.checkNotNullExpressionValue(deepLinkNavigationEntryK, "build(...)");
        return deepLinkNavigationEntryK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentGetGeniePlusBinding getBinding() {
        return (FragmentGetGeniePlusBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleContinue(boolean skipNextPage) throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.onContinuePressed(skipNextPage);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void handleContinue$default(GetGeniePlusFragment getGeniePlusFragment, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = false;
        }
        getGeniePlusFragment.handleContinue(z);
    }

    private final boolean isAPHolder() {
        List listListOf = CollectionsKt.listOf(new String[]{Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue(), Affiliations.Affiliation.AffiliationType.ANNUALPASS.getValue()});
        List<String> list = this.primaryGuestAffiliations;
        if (list != null) {
            List<String> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (listListOf.contains((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logGeniePlusScreenLoaded() {
        int iIntValue;
        Object second;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue());
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
            } else {
                iIntValue = 0;
                second = "";
            }
            int i = iIntValue;
            GeniePlusAnalytics geniePlusAnalytics = getGeniePlusAnalytics();
            String simpleName = GetGeniePlusFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            geniePlusAnalytics.trackGeniePlusScreenLoaded(simpleName, i, jOrTodayTrimedTime, (String) second, oldOnboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release(), (Float) oldOnboardingViewModel.geniePlusPrice$recommender_lib_release().getValue());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void makeModTicketsCall() throws NoWhenBranchMatchedException {
        getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement));
        setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.modTickets$recommender_lib_release();
        }
        getBinding().purchaseButton.setEnabled(false);
    }

    private final void setInvisibleGeniePlus() {
        getBinding().screenHeaderImage.setVisibility(4);
        getBinding().geniePlusGroup.setVisibility(4);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusLoadingMessage));
        }
        GeniePlusAnalytics geniePlusAnalytics = getGeniePlusAnalytics();
        String simpleName = GetGeniePlusFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        geniePlusAnalytics.trackGeniePlusLoadingScreen(simpleName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x030d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0343  */
    /* JADX WARN: Code duplicated, block: B:103:0x0347  */
    /* JADX WARN: Code duplicated, block: B:105:0x034d  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x02da  */
    /* JADX WARN: Code duplicated, block: B:86:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x02fe  */
    public final void setUpHowToPurchase() throws NoWhenBranchMatchedException {
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        OldOnboardingViewModel oldOnboardingViewModel2;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel3;
        OldOnboardingViewModel oldOnboardingViewModel4;
        androidx.lifecycle.r0<String> r0VarPassedInGuestIds$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel5;
        List list2;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release2;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release2;
        String string;
        getBinding().howToPurchaseTitle.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseTitle));
        Bundle arguments = getArguments();
        String string2 = null;
        String string3 = arguments != null ? arguments.getString("guestType") : null;
        Bundle arguments2 = getArguments();
        Date serverDate$default = (arguments2 == null || (string = arguments2.getString("date")) == null) ? null : IDateTimeUtils.parseServerDate$default(getDateTimeUtils(), string, (String) null, 2, (Object) null);
        boolean z = serverDate$default != null && getTime().L(serverDate$default.getTime());
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            if (arguments3.getBoolean(QueryParametersConstants.QP_SKIP_HOW_TO_PURCHASE_SETUP)) {
                setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessage), PurchaseButtonState.PURCHASE_ENABLED, null, 4, null);
            } else if (!z && isAPHolder()) {
                getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement));
                setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.CONFLICT_NON_MODIFIABLE_ENTITLEMENT, null, 4, null);
                getBinding().howToPurchaseContainer.setVisibility(0);
            } else if (StringsKt.equals$default(string3, GuestType.RESORT_GUEST.getValue(), false, 2, (Object) null) && !z) {
                Bundle arguments4 = getArguments();
                string2 = arguments4 != null ? arguments4.getString(QueryParametersConstants.QP_RESORT_GUEST_TYPE) : null;
                if (Intrinsics.areEqual(string2, ResortGuestType.PACKAGE.getValue())) {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseModifyPackage));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusModifyPackagesCta), PurchaseButtonState.MODIFY_PACKAGE, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                } else if (Intrinsics.areEqual(string2, ResortGuestType.PACKAGE_THIRD_PARTY.getValue())) {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionThirdParty, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.NUMBER, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchasePhoneNumberThirdParty)))));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                } else if (Intrinsics.areEqual(string2, ResortGuestType.PACKAGE_NON_MODIFIABLE.getValue())) {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiablePackage, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.NUMBER, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchasePhoneNumberThirdParty)))));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                } else if (Intrinsics.areEqual(string2, ResortGuestType.PACKAGE_OFFSITE_BOOKING.getValue())) {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseOffsitePackage, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.NUMBER, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchasePhoneNumberThirdParty)))));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                } else if (Intrinsics.areEqual(string2, ResortGuestType.PACKAGE_LOCKED.getValue())) {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionPackageLocked));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonPackageLocked), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                } else if (Intrinsics.areEqual(string2, ResortGuestType.NONE.getValue())) {
                    makeModTicketsCall();
                } else {
                    getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement));
                    setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
                    getBinding().howToPurchaseContainer.setVisibility(0);
                }
            } else if (string3 == null || Intrinsics.areEqual(string3, GuestType.DAY_GUEST.getValue())) {
                if (getRecommenderThemer().getBoolean(MerlinBooleanType.GetGeniePlusEnableTicketModFlow) && getRecommenderThemer().getDestinationCode() == DestinationCode.WDW && (oldOnboardingViewModel = this.viewModel) != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) != null && (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) != null) {
                    long jLongValue = l.longValue();
                    OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
                    if (((oldOnboardingViewModel6 == null || (r0VarGuestsInParty$recommender_lib_release2 = oldOnboardingViewModel6.guestsInParty$recommender_lib_release()) == null) ? null : (List) r0VarGuestsInParty$recommender_lib_release2.getValue()) == null) {
                        oldOnboardingViewModel2 = this.viewModel;
                        if (oldOnboardingViewModel2 != null || (r0VarLinkedGuests$recommender_lib_release2 = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) == null) {
                            list = null;
                        } else {
                            list = (List) r0VarLinkedGuests$recommender_lib_release2.getValue();
                        }
                        if (list == null) {
                            oldOnboardingViewModel3 = this.viewModel;
                            if (oldOnboardingViewModel3 != null && (r0VarPassedInGuestIds$recommender_lib_release = oldOnboardingViewModel3.passedInGuestIds$recommender_lib_release()) != null) {
                                string2 = (String) r0VarPassedInGuestIds$recommender_lib_release.getValue();
                            }
                            if (string2 != null) {
                                this.awaitingLinkedGuestsInfo = true;
                                oldOnboardingViewModel4 = this.viewModel;
                                if (oldOnboardingViewModel4 != null) {
                                    oldOnboardingViewModel4.getLinkedGuests$recommender_lib_release();
                                }
                            } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                makeModTicketsCall();
                            }
                        } else {
                            oldOnboardingViewModel5 = this.viewModel;
                            if (oldOnboardingViewModel5 != null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel5.linkedGuests$recommender_lib_release()) == null) {
                                list2 = null;
                            } else {
                                list2 = (List) r0VarLinkedGuests$recommender_lib_release.getValue();
                            }
                            Intrinsics.checkNotNull(list2);
                            if (list2.isEmpty()) {
                                oldOnboardingViewModel3 = this.viewModel;
                                if (oldOnboardingViewModel3 != null) {
                                    string2 = (String) r0VarPassedInGuestIds$recommender_lib_release.getValue();
                                }
                                if (string2 != null) {
                                    this.awaitingLinkedGuestsInfo = true;
                                    oldOnboardingViewModel4 = this.viewModel;
                                    if (oldOnboardingViewModel4 != null) {
                                        oldOnboardingViewModel4.getLinkedGuests$recommender_lib_release();
                                    }
                                } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                    makeModTicketsCall();
                                }
                            } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                makeModTicketsCall();
                            }
                        }
                    } else {
                        OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
                        List list3 = (oldOnboardingViewModel7 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel7.guestsInParty$recommender_lib_release()) == null) ? null : (List) r0VarGuestsInParty$recommender_lib_release.getValue();
                        Intrinsics.checkNotNull(list3);
                        if (list3.isEmpty()) {
                            oldOnboardingViewModel2 = this.viewModel;
                            if (oldOnboardingViewModel2 != null) {
                                list = null;
                            } else {
                                list = null;
                            }
                            if (list == null) {
                                oldOnboardingViewModel3 = this.viewModel;
                                if (oldOnboardingViewModel3 != null) {
                                    string2 = (String) r0VarPassedInGuestIds$recommender_lib_release.getValue();
                                }
                                if (string2 != null) {
                                    this.awaitingLinkedGuestsInfo = true;
                                    oldOnboardingViewModel4 = this.viewModel;
                                    if (oldOnboardingViewModel4 != null) {
                                        oldOnboardingViewModel4.getLinkedGuests$recommender_lib_release();
                                    }
                                } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                    makeModTicketsCall();
                                }
                            } else {
                                oldOnboardingViewModel5 = this.viewModel;
                                if (oldOnboardingViewModel5 != null) {
                                    list2 = null;
                                } else {
                                    list2 = null;
                                }
                                Intrinsics.checkNotNull(list2);
                                if (list2.isEmpty()) {
                                    oldOnboardingViewModel3 = this.viewModel;
                                    if (oldOnboardingViewModel3 != null) {
                                        string2 = (String) r0VarPassedInGuestIds$recommender_lib_release.getValue();
                                    }
                                    if (string2 != null) {
                                        this.awaitingLinkedGuestsInfo = true;
                                        oldOnboardingViewModel4 = this.viewModel;
                                        if (oldOnboardingViewModel4 != null) {
                                            oldOnboardingViewModel4.getLinkedGuests$recommender_lib_release();
                                        }
                                    } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                        makeModTicketsCall();
                                    }
                                } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                                    makeModTicketsCall();
                                }
                            }
                        } else if (!Intrinsics.areEqual(getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().j(jLongValue).getTime())), getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getTime().i().getTimeInMillis())))) {
                            makeModTicketsCall();
                        }
                    }
                }
                getBinding().howToPurchaseDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionExistingReservation));
                setUpPurchaseButton$default(this, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessage), PurchaseButtonState.PURCHASE_ENABLED, null, 4, null);
                getBinding().howToPurchaseContainer.setVisibility(0);
            }
        }
        if (getBinding().purchaseButton.isEnabled()) {
            setVisibleGeniePlus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUpLayouts() throws NoWhenBranchMatchedException {
        String title;
        String description;
        FragmentPreplanningBinding binding;
        TextView textView;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (String.valueOf((prePlanningFragment == null || (binding = prePlanningFragment.getBinding()) == null || (textView = binding.fragmentNameDisplay) == null) ? null : textView.getText()).length() == 0) {
            onCurrentPageActivate();
        }
        getBinding().screenHeaderImage.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityImage, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getRecommenderThemer().getString(MerlinStringType.GetDisneyGeniePlus)))));
        getBinding().headerTitle.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHeaderTitle));
        getBinding().headerTitle.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().headerTitle.getText()))));
        getBinding().headerDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHeaderDescription));
        updatePriceLabel(this.price);
        LinearLayout linearLayout = getBinding().upsellBulletsContainerView;
        List<GeniePlusUpsellBulletData> geniePlusUpsellBullets = getRecommenderThemer().getGeniePlusUpsellBullets();
        if (geniePlusUpsellBullets != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : geniePlusUpsellBullets) {
                GeniePlusUpsellBulletData geniePlusUpsellBulletData = (GeniePlusUpsellBulletData) obj;
                if (geniePlusUpsellBulletData.getMinAppVersion() != null && getAppVersionUtils().b(geniePlusUpsellBulletData.getMinAppVersion(), false)) {
                    arrayList.add(obj);
                }
            }
            ArrayList<GeniePlusUpsellBulletData> arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!Intrinsics.areEqual(((GeniePlusUpsellBulletData) obj2).getHide(), Boolean.TRUE)) {
                    arrayList2.add(obj2);
                }
            }
            for (final GeniePlusUpsellBulletData geniePlusUpsellBulletData2 : arrayList2) {
                if (this.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
                    title = geniePlusUpsellBulletData2.getStandaloneTitle();
                    if (title == null) {
                        title = geniePlusUpsellBulletData2.getTitle();
                    }
                    description = geniePlusUpsellBulletData2.getStandaloneDescription();
                    if (description == null) {
                        description = geniePlusUpsellBulletData2.getDescription();
                    }
                } else {
                    title = geniePlusUpsellBulletData2.getTitle();
                    description = geniePlusUpsellBulletData2.getDescription();
                }
                String str = title;
                String str2 = description;
                ViewHolderUtils viewHolderUtils = ViewHolderUtils.INSTANCE;
                Intrinsics.checkNotNull(linearLayout);
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GeniePlusUpsellBulletItemBinding geniePlusUpsellBulletItemBindingAddImageTitleDescriptionLinkBlob = viewHolderUtils.addImageTitleDescriptionLinkBlob(linearLayout, context, geniePlusUpsellBulletData2.getImage(), str, str2, geniePlusUpsellBulletData2.getLinkTitle(), getPicassoUtils(), getRecommenderThemer());
                if (geniePlusUpsellBulletItemBindingAddImageTitleDescriptionLinkBlob != null) {
                    String linkUrl = geniePlusUpsellBulletData2.getLinkUrl();
                    if (linkUrl != null && !StringsKt.isBlank(linkUrl)) {
                        geniePlusUpsellBulletItemBindingAddImageTitleDescriptionLinkBlob.bulletItemsLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.w0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                GetGeniePlusFragment.setUpLayouts$lambda$0$2$0$0(geniePlusUpsellBulletData2, this, view);
                            }
                        });
                    } else if (Intrinsics.areEqual(geniePlusUpsellBulletData2.getLinkType(), "EA")) {
                        geniePlusUpsellBulletItemBindingAddImageTitleDescriptionLinkBlob.bulletItemsLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.x0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                GetGeniePlusFragment.setUpLayouts$lambda$0$2$0$1(this.a, view);
                            }
                        });
                    }
                }
            }
        }
        getBinding().termsDescription.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusTermsDescription));
        getBinding().termsLink.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusTermsLink));
        getBinding().termsLink.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().termsLink.getText()))));
        getBinding().termsLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GetGeniePlusFragment.setUpLayouts$lambda$1(this.a, view);
            }
        });
        if (this.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
            getBinding().skipButton.setVisibility(8);
        } else {
            getBinding().purchaseButton.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessage));
            getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.z0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.navigateToPurchaseGeniePlus();
                }
            });
            getBinding().skipButton.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusSkipButtonMessage));
            getBinding().skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.m0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoWhenBranchMatchedException {
                    GetGeniePlusFragment.setUpLayouts$lambda$3(this.a, view);
                }
            });
        }
        String imageUrl = RecommenderImageUtils.INSTANCE.getImageUrl(getRecommenderThemer().getImage(MerlinImageType.GeniePlusLogo), getContext());
        if (imageUrl != null) {
            PicassoUtils picassoUtils = getPicassoUtils();
            ImageView imageView = getBinding().screenHeaderImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "screenHeaderImage");
            picassoUtils.loadImage(imageUrl, imageView, new GetGeniePlusFragment$setUpLayouts$5$1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLayouts$lambda$0$2$0$0(GeniePlusUpsellBulletData geniePlusUpsellBulletData, GetGeniePlusFragment getGeniePlusFragment, View view) {
        String linkUrl = geniePlusUpsellBulletData.getLinkUrl();
        Intrinsics.checkNotNull(linkUrl);
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(linkUrl);
        if (StringsKt.startsWith$default(linkUrl, RecommenderConstants.HTTP, false, 2, (Object) null)) {
            bVar.l();
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK = bVar.k();
        com.disney.wdpro.commons.d dVarRequireActivity = getGeniePlusFragment.requireActivity();
        com.disney.wdpro.commons.d dVar = dVarRequireActivity instanceof com.disney.wdpro.commons.d ? dVarRequireActivity : null;
        if (dVar != null) {
            dVar.setTitle("");
            dVar.navigate("", deepLinkNavigationEntryK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLayouts$lambda$0$2$0$1(GetGeniePlusFragment getGeniePlusFragment, View view) {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        com.disney.wdpro.commons.x time = getGeniePlusFragment.getTime();
        OldOnboardingViewModel oldOnboardingViewModel = getGeniePlusFragment.viewModel;
        getGeniePlusFragment.getGeniePlusAnalytics().trackGeniePlusSeeEligibleExperiences(DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue()));
        getGeniePlusFragment.getRecommenderSubMenuSharedViewModel().setPeekViewSubMenuInputArguments(new RecommenderPeekViewSubMenuInputArguments(R.layout.itinerary_submenu_popup_dialog, null, null, PeekViewSubMenuFragment.StateEnum.ExpeditedAccess, null, null, 54, null));
        PeekViewSubMenuFragment peekViewSubMenuFragmentNewInstance = PeekViewSubMenuFragment.INSTANCE.newInstance();
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showPeekViewNow(peekViewSubMenuFragmentNewInstance);
        }
        peekViewSubMenuFragmentNewInstance.getExpeditedAccessAdapter().setEAExperiences();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLayouts$lambda$1(GetGeniePlusFragment getGeniePlusFragment, View view) {
        getGeniePlusFragment.getGeniePlusAnalytics().trackGeniePlusTermsAndConditions();
        getGeniePlusFragment.getRecommenderSubMenuSharedViewModel().setPeekViewSubMenuInputArguments(new RecommenderPeekViewSubMenuInputArguments(R.layout.itinerary_submenu_popup_dialog, null, null, PeekViewSubMenuFragment.StateEnum.TermsAndConditions, null, null, 54, null));
        PeekViewSubMenuFragment peekViewSubMenuFragmentNewInstance = PeekViewSubMenuFragment.INSTANCE.newInstance();
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showPeekViewNow(peekViewSubMenuFragmentNewInstance);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setUpLayouts$lambda$3(GetGeniePlusFragment getGeniePlusFragment, View view) throws NoWhenBranchMatchedException {
        getGeniePlusFragment.getGeniePlusAnalytics().trackGeniePlusSkip();
        getGeniePlusFragment.handleContinue(true);
    }

    private final void setUpObserving() {
        androidx.lifecycle.r0<Float> r0VarGeniePlusPrice$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.m0<Event<ModTicketsV3Attempt>> modTicketsV3Attempt;
        androidx.lifecycle.m0<Event<CheckGeniePlusEligibilityAttempt>> checkGeniePlusEligibilityAttempt;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (checkGeniePlusEligibilityAttempt = oldOnboardingViewModel.getCheckGeniePlusEligibilityAttempt()) != null) {
            checkGeniePlusEligibilityAttempt.observe(getViewLifecycleOwner(), new GetGeniePlusFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.n0
                public final Object invoke(Object obj) {
                    return GetGeniePlusFragment.setUpObserving$lambda$0(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (modTicketsV3Attempt = oldOnboardingViewModel2.getModTicketsV3Attempt()) != null) {
            modTicketsV3Attempt.observe(getViewLifecycleOwner(), new GetGeniePlusFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.o0
                public final Object invoke(Object obj) {
                    return GetGeniePlusFragment.setUpObserving$lambda$1(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel3.linkedGuests$recommender_lib_release()) != null) {
            r0VarLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new GetGeniePlusFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.p0
                public final Object invoke(Object obj) {
                    return GetGeniePlusFragment.setUpObserving$lambda$2(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 == null || (r0VarGeniePlusPrice$recommender_lib_release = oldOnboardingViewModel4.geniePlusPrice$recommender_lib_release()) == null) {
            return;
        }
        r0VarGeniePlusPrice$recommender_lib_release.observe(getViewLifecycleOwner(), new GetGeniePlusFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.q0
            public final Object invoke(Object obj) {
                return GetGeniePlusFragment.setUpObserving$lambda$3(this.a, (Float) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    public static final Unit setUpObserving$lambda$0(GetGeniePlusFragment getGeniePlusFragment, Event event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        CheckGeniePlusEligibilityAttempt checkGeniePlusEligibilityAttempt = (CheckGeniePlusEligibilityAttempt) event.peekContent();
        if (checkGeniePlusEligibilityAttempt.getError() != null) {
            checkGeniePlusEligibilityAttempt.getError();
        } else {
            boolean z = (getGeniePlusFragment.getAppVersionUtils().b(getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GeniePlusTilePriceMinAppVersion), false) && checkGeniePlusEligibilityAttempt.getGeniePlusPrice().getValue() == null) ? false : true;
            Object value = checkGeniePlusEligibilityAttempt.getShowGeniePlusUpsell().getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) || !z || Intrinsics.areEqual(checkGeniePlusEligibilityAttempt.getGeniePlusStopSales(), bool) || checkGeniePlusEligibilityAttempt.getGeniePlusBannerState() == null) {
                Object[] objArr = (Object[]) checkGeniePlusEligibilityAttempt.getGeniePlusNextAvailableEAExperiences().getValue();
                if (objArr == null || objArr.length == 0) {
                    getGeniePlusFragment.handleContinue(true);
                } else if (getGeniePlusFragment.getDestinationCode() != DestinationCode.DLR) {
                    OldOnboardingViewModel oldOnboardingViewModel = getGeniePlusFragment.viewModel;
                    getGeniePlusFragment.handleContinue(oldOnboardingViewModel != null ? oldOnboardingViewModel.skipFEAs$recommender_lib_release() : false);
                } else {
                    OldOnboardingViewModel oldOnboardingViewModel2 = getGeniePlusFragment.viewModel;
                    if ((oldOnboardingViewModel2 == null || (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel2.hasEnteredPark$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasEnteredPark$recommender_lib_release.getValue(), bool)) {
                        OldOnboardingViewModel oldOnboardingViewModel3 = getGeniePlusFragment.viewModel;
                        getGeniePlusFragment.handleContinue(oldOnboardingViewModel3 != null ? oldOnboardingViewModel3.skipFEAs$recommender_lib_release() : false);
                    } else {
                        getGeniePlusFragment.handleContinue(true);
                    }
                }
            } else {
                getGeniePlusFragment.price = (Float) checkGeniePlusEligibilityAttempt.getGeniePlusPrice().getValue();
                getGeniePlusFragment.logGeniePlusScreenLoaded();
                getGeniePlusFragment.setUpLayouts();
                getGeniePlusFragment.setVisibleGeniePlus();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x0128  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:45:0x012d  */
    public static final Unit setUpObserving$lambda$1(GetGeniePlusFragment getGeniePlusFragment, Event event) throws NoWhenBranchMatchedException {
        GetGeniePlusFragment getGeniePlusFragment2;
        V3TicketModsResponse modticketsResponse;
        V3TicketModsItem[] items;
        boolean z;
        Conflict[] conflicts;
        ModTicketsV3Attempt modTicketsV3Attempt = (ModTicketsV3Attempt) event.peekContent();
        if (modTicketsV3Attempt.getError() != null) {
            modTicketsV3Attempt.getError();
            getGeniePlusFragment.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement));
            setUpPurchaseButton$default(getGeniePlusFragment, getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.PURCHASE_DISABLED, null, 4, null);
            getGeniePlusFragment2 = getGeniePlusFragment;
        } else {
            getGeniePlusFragment2 = getGeniePlusFragment;
            V3TicketModsResponse modticketsResponse2 = modTicketsV3Attempt.getModticketsResponse();
            if (modticketsResponse2 == null || (conflicts = modticketsResponse2.getConflicts()) == null) {
                modticketsResponse = modTicketsV3Attempt.getModticketsResponse();
                if (modticketsResponse != null && (items = modticketsResponse.getItems()) != null) {
                    if (items.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        getGeniePlusFragment2.getBinding().howToPurchaseTitle.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToUpgradeTitle));
                        getGeniePlusFragment2.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionExistingReservation));
                        getGeniePlusFragment2.getBinding().howToPurchaseContainer.setVisibility(0);
                        getGeniePlusFragment2.setUpPurchaseButton(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusModifyTicketsCta), PurchaseButtonState.MODIFY_TICKETS, items);
                    }
                }
            } else {
                if (!(conflicts.length == 0)) {
                    Conflict[] conflicts2 = modTicketsV3Attempt.getModticketsResponse().getConflicts();
                    if (conflicts2 != null) {
                        if (!(conflicts2.length == 0)) {
                            V3TicketModsItem[] items2 = modTicketsV3Attempt.getModticketsResponse().getItems();
                            if (items2 == null || items2.length == 0) {
                                int i = WhenMappings.$EnumSwitchMapping$0[((Conflict) ArraysKt.first(conflicts2)).getConflictType().ordinal()];
                                if (i == 1) {
                                    getGeniePlusFragment2.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionStackedEntitlements));
                                    setUpPurchaseButton$default(getGeniePlusFragment2, getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonStackedEntitlements), PurchaseButtonState.CONFLICT_STACKED_ENTITLEMENT, null, 4, null);
                                    getGeniePlusFragment2.getBinding().howToPurchaseContainer.setVisibility(0);
                                } else if (i == 2) {
                                    getGeniePlusFragment2.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement));
                                    setUpPurchaseButton$default(getGeniePlusFragment2, getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty), PurchaseButtonState.CONFLICT_NON_MODIFIABLE_ENTITLEMENT, null, 4, null);
                                    getGeniePlusFragment2.getBinding().howToPurchaseContainer.setVisibility(0);
                                }
                            } else {
                                getGeniePlusFragment2.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionMixedEntitlements));
                                setUpPurchaseButton$default(getGeniePlusFragment2, getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMixedEntitlements), PurchaseButtonState.MIXED_ENTITLEMENTS, null, 4, null);
                                getGeniePlusFragment2.getBinding().howToPurchaseContainer.setVisibility(0);
                            }
                        }
                    }
                } else {
                    modticketsResponse = modTicketsV3Attempt.getModticketsResponse();
                    if (modticketsResponse != null) {
                        if (items.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            getGeniePlusFragment2.getBinding().howToPurchaseTitle.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToUpgradeTitle));
                            getGeniePlusFragment2.getBinding().howToPurchaseDescription.setText(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusHowToPurchaseDescriptionExistingReservation));
                            getGeniePlusFragment2.getBinding().howToPurchaseContainer.setVisibility(0);
                            getGeniePlusFragment2.setUpPurchaseButton(getGeniePlusFragment2.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusModifyTicketsCta), PurchaseButtonState.MODIFY_TICKETS, items);
                        }
                    }
                }
            }
        }
        getGeniePlusFragment2.getBinding().purchaseButton.setEnabled(true);
        getGeniePlusFragment2.setVisibleGeniePlus();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setUpObserving$lambda$2(GetGeniePlusFragment getGeniePlusFragment, List list) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        if (getGeniePlusFragment.awaitingLinkedGuestsInfo) {
            getGeniePlusFragment.awaitingLinkedGuestsInfo = false;
            OldOnboardingViewModel oldOnboardingViewModel = getGeniePlusFragment.viewModel;
            if (oldOnboardingViewModel != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) != null && (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) != null) {
                if (!Intrinsics.areEqual(getGeniePlusFragment.getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getGeniePlusFragment.getTime().j(l.longValue()).getTime())), getGeniePlusFragment.getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(getGeniePlusFragment.getTime().i().getTimeInMillis())))) {
                    getGeniePlusFragment.makeModTicketsCall();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setUpObserving$lambda$3(GetGeniePlusFragment getGeniePlusFragment, Float f) throws NoWhenBranchMatchedException {
        if (f != null) {
            Float fValueOf = Float.valueOf(f.floatValue());
            getGeniePlusFragment.price = fValueOf;
            getGeniePlusFragment.updatePriceLabel(fValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setUpPurchaseButton(String buttonText, PurchaseButtonState purchaseState, V3TicketModsItem[] ticketModItems) throws NoWhenBranchMatchedException {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && oldOnboardingViewModel.isPreArrival$recommender_lib_release() && getDestinationCode() == DestinationCode.DLR) {
            getBinding().purchaseButton.setText(getRecommenderThemer().getString(MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty));
            getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GetGeniePlusFragment.setUpPurchaseButton$lambda$0(this.a, view);
                }
            });
            return;
        }
        getBinding().purchaseButton.setText(buttonText);
        switch (WhenMappings.$EnumSwitchMapping$1[purchaseState.ordinal()]) {
            case 1:
                getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.r0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GetGeniePlusFragment.setUpPurchaseButton$lambda$1(this.a, view);
                    }
                });
                return;
            case 2:
                getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.s0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GetGeniePlusFragment.setUpPurchaseButton$lambda$2(this.a, view);
                    }
                });
                return;
            case 3:
            case 4:
                getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.t0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GetGeniePlusFragment.setUpPurchaseButton$lambda$3(this.a, view);
                    }
                });
                return;
            case 5:
                getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.u0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GetGeniePlusFragment.setUpPurchaseButton$lambda$4(this.a, view);
                    }
                });
                return;
            case 6:
                return;
            case 7:
                getBinding().purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.v0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GetGeniePlusFragment.setUpPurchaseButton$lambda$5(this.a, view);
                    }
                });
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void setUpPurchaseButton$default(GetGeniePlusFragment getGeniePlusFragment, String str, PurchaseButtonState purchaseButtonState, V3TicketModsItem[] v3TicketModsItemArr, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            v3TicketModsItemArr = null;
        }
        getGeniePlusFragment.setUpPurchaseButton(str, purchaseButtonState, v3TicketModsItemArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$0(GetGeniePlusFragment getGeniePlusFragment, View view) {
        getGeniePlusFragment.requireActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$1(GetGeniePlusFragment getGeniePlusFragment, View view) {
        ActivityActions activityActions;
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusStackedEntitlementsDeeplink, MapsKt.mapOf(TuplesKt.to("site", getGeniePlusFragment.siteScheme)))).withAnimations(new com.disney.wdpro.support.anim.c()).k();
            PrePlanningFragment prePlanningFragment2 = getGeniePlusFragment.getPrePlanningFragment();
            if (prePlanningFragment2 == null || (activityActions = prePlanningFragment2.getActivityActions()) == null) {
                return;
            }
            activityActions.navigateTo(deepLinkNavigationEntryK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$2(GetGeniePlusFragment getGeniePlusFragment, View view) {
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            getGeniePlusFragment.navigateToPurchaseGeniePlus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$3(GetGeniePlusFragment getGeniePlusFragment, View view) {
        getGeniePlusFragment.requireActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$4(GetGeniePlusFragment getGeniePlusFragment, View view) {
        ActivityActions activityActions;
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusMixedEntitlementsDeeplink, MapsKt.mapOf(TuplesKt.to("site", getGeniePlusFragment.siteScheme)))).withAnimations(new com.disney.wdpro.support.anim.c()).k();
            PrePlanningFragment prePlanningFragment2 = getGeniePlusFragment.getPrePlanningFragment();
            if (prePlanningFragment2 == null || (activityActions = prePlanningFragment2.getActivityActions()) == null) {
                return;
            }
            activityActions.navigateTo(deepLinkNavigationEntryK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPurchaseButton$lambda$5(GetGeniePlusFragment getGeniePlusFragment, View view) {
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<String> r0VarPassedInConfirmationNumber$recommender_lib_release;
        String str;
        ActivityActions activityActions;
        PrePlanningFragment prePlanningFragment = getGeniePlusFragment.getPrePlanningFragment();
        if ((prePlanningFragment != null && prePlanningFragment.isDownForMaintenance()) || (oldOnboardingViewModel = getGeniePlusFragment.viewModel) == null || (r0VarPassedInConfirmationNumber$recommender_lib_release = oldOnboardingViewModel.passedInConfirmationNumber$recommender_lib_release()) == null || (str = (String) r0VarPassedInConfirmationNumber$recommender_lib_release.getValue()) == null) {
            return;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getGeniePlusFragment.getRecommenderThemer().getString(MerlinStringType.GetGeniePlusModifyPackagesDeeplink, MapsKt.mapOf(new Pair[]{TuplesKt.to("confirmationNumber", str), TuplesKt.to("site", getGeniePlusFragment.getCommonsEnvironment().getWebBaseUrl())}))).l().k();
        PrePlanningFragment prePlanningFragment2 = getGeniePlusFragment.getPrePlanningFragment();
        if (prePlanningFragment2 == null || (activityActions = prePlanningFragment2.getActivityActions()) == null) {
            return;
        }
        activityActions.navigateTo(deepLinkNavigationEntryK);
        Unit unit = Unit.INSTANCE;
    }

    private final void setVisibleGeniePlus() {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        getBinding().screenHeaderImage.setVisibility(0);
        RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.INSTANCE;
        ImageView imageView = getBinding().screenHeaderImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "screenHeaderImage");
        companion.requestAccessibilityFocus(imageView);
        getBinding().geniePlusGroup.setVisibility(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updatePriceLabel(Float price) throws NoWhenBranchMatchedException {
        if (getAppVersionUtils().b(getRecommenderThemer().getString(MerlinStringType.GeniePlusTilePriceMinAppVersion), false)) {
            addPricing(price);
        } else {
            getBinding().price.setVisibility(8);
        }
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

    @NotNull
    public final com.disney.wdpro.commons.j getCommonsEnvironment() {
        com.disney.wdpro.commons.j jVar = this.commonsEnvironment;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnvironment");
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
    public final GeniePlusAnalytics getGeniePlusAnalytics() {
        GeniePlusAnalytics geniePlusAnalytics = this.geniePlusAnalytics;
        if (geniePlusAnalytics != null) {
            return geniePlusAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("geniePlusAnalytics");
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
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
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
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final Vendomatic getVendomatic() {
        Vendomatic vendomatic = this.vendomatic;
        if (vendomatic != null) {
            return vendomatic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vendomatic");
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

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.GetGeniePlusActions
    public void navigateToPurchaseGeniePlus() {
        List<String> currentGuestIds$recommender_lib_release;
        String strJoinWithCommas;
        ActivityActions activityActions;
        ActivityActions activityActions2;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        String ancestorLand;
        List<ParkHeaderData> parkHeaders;
        Object next;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        boolean zAreEqual = false;
        if (oldOnboardingViewModel != null) {
            String str = (String) oldOnboardingViewModel.selectedParkId$recommender_lib_release().getValue();
            String parkName = null;
            if (str != null && (parkHeaders = getRecommenderThemer().getParkHeaders()) != null) {
                Iterator<T> it = parkHeaders.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default(str, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
                ParkHeaderData parkHeaderData = (ParkHeaderData) next;
                if (parkHeaderData != null) {
                    parkName = parkHeaderData.getParkName();
                }
            }
            RecommenderEntryPoint recommenderEntryPoint = this.entryPoint;
            String str2 = (recommenderEntryPoint == null ? -1 : WhenMappings.$EnumSwitchMapping$2[recommenderEntryPoint.ordinal()]) == 1 ? "MyDay" : "BuildMyDay";
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue());
            FacilityManager facilityManager = oldOnboardingViewModel.getFacilityManager();
            String str3 = (String) oldOnboardingViewModel.selectedParkId$recommender_lib_release().getValue();
            if (str3 == null) {
                str3 = "";
            }
            Facility facility = facilityManager.getFacility(str3);
            getGeniePlusAnalytics().trackGeniePlusPurchase(jOrTodayTrimedTime, parkName == null ? "" : parkName, str2, (facility == null || (ancestorLand = facility.getAncestorLand()) == null) ? "" : ancestorLand);
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel2.hasOnboarded$recommender_lib_release()) != null) {
            zAreEqual = Intrinsics.areEqual(r0VarHasOnboarded$recommender_lib_release.getValue(), Boolean.TRUE);
        }
        if (!zAreEqual && this.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
            DeepLinkNavigationEntry deepLinkNavigationEntryGenerateGeniePlusPurchaseDeepLinkEntry = generateGeniePlusPurchaseDeepLinkEntry("");
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment == null || (activityActions2 = prePlanningFragment.getActivityActions()) == null) {
                return;
            }
            activityActions2.navigateTo(deepLinkNavigationEntryGenerateGeniePlusPurchaseDeepLinkEntry);
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (currentGuestIds$recommender_lib_release = oldOnboardingViewModel3.getCurrentGuestIds$recommender_lib_release()) == null || (strJoinWithCommas = ListExtensionsKt.joinWithCommas(currentGuestIds$recommender_lib_release)) == null) {
            return;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryGenerateGeniePlusPurchaseDeepLinkEntry2 = generateGeniePlusPurchaseDeepLinkEntry(strJoinWithCommas);
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 == null || (activityActions = prePlanningFragment2.getActivityActions()) == null) {
            return;
        }
        activityActions.navigateTo(deepLinkNavigationEntryGenerateGeniePlusPurchaseDeepLinkEntry2);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
        setRecommenderSubMenuSharedViewModel((RecommenderSubMenuSharedViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(RecommenderSubMenuSharedViewModel.class));
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_get_genie_plus, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        FragmentPreplanningBinding binding;
        TextView textView;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || (binding = prePlanningFragment.getBinding()) == null || (textView = binding.fragmentNameDisplay) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        FragmentPreplanningBinding binding;
        TextView textView;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || (binding = prePlanningFragment.getBinding()) == null || (textView = binding.fragmentNameDisplay) == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public void onResume() {
        if (this.entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
            setInvisibleGeniePlus();
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        } else {
            checkGeniePlusEligibility();
        }
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RecommenderEntryPoint recommenderEntryPointValueOf;
        String string;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null || (recommenderEntryPointValueOf = (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == null) {
            Bundle arguments = getArguments();
            recommenderEntryPointValueOf = (arguments == null || (string = arguments.getString(RecommenderConstants.ENTRY_POINT, RecommenderEntryPoint.GeniePlusStandalone.toString())) == null) ? null : RecommenderEntryPoint.valueOf(string);
        }
        this.entryPoint = recommenderEntryPointValueOf;
        this.siteScheme = getRecommenderThemer().getDestinationCode() == DestinationCode.WDW ? RecommenderConstants.WDW_SCHEME : RecommenderConstants.DLR_SCHEME;
        setUpObserving();
    }

    public final void retryGetGeniePlus() {
        checkGeniePlusEligibility();
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommonsEnvironment(@NotNull com.disney.wdpro.commons.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setGeniePlusAnalytics(@NotNull GeniePlusAnalytics geniePlusAnalytics) {
        Intrinsics.checkNotNullParameter(geniePlusAnalytics, "<set-?>");
        this.geniePlusAnalytics = geniePlusAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderSubMenuSharedViewModel(@NotNull RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel) {
        Intrinsics.checkNotNullParameter(recommenderSubMenuSharedViewModel, "<set-?>");
        this.recommenderSubMenuSharedViewModel = recommenderSubMenuSharedViewModel;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setVendomatic(@NotNull Vendomatic vendomatic) {
        Intrinsics.checkNotNullParameter(vendomatic, "<set-?>");
        this.vendomatic = vendomatic;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
