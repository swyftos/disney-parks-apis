package com.disney.wdpro.ma.das.ui.booking.party_selection.ui;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartyScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartyScreenContentRepository;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.das.domain.model.DasEligibilityRule;
import com.disney.wdpro.ma.das.domain.model.DasGuestConflict;
import com.disney.wdpro.ma.das.domain.model.DasGuestEligibilityResponse;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.domain.repositories.party_selection.DasGuestEligibilityRepository;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamNavData;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamViewModelInitData;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModelKt;
import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasGuestModelToDasJamGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.booking.party_selection.analytics.DasPartySelectionAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.party_selection.factory.DasBookingPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.das.ui.booking.party_selection.model.DasPartySelectUiModel;
import com.disney.wdpro.ma.das.ui.booking.party_selection.navigation.DasBookingPartyNavData;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmNavData;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasGuestModelToReviewSelectionGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.models.DasFullScreenLoaderConfig;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.facility.model.MAParkExperience;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\b\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001B\u008f\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\b\u0001\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J3\u00103\u001a\u00020*2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020*0-H\u0082@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020*H\u0002¢\u0006\u0004\b5\u0010,J\u001d\u00109\u001a\u00020*2\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020*H\u0002¢\u0006\u0004\b;\u0010,J\u0017\u0010>\u001a\u00020*2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u00020*2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010F\u001a\b\u0012\u0004\u0012\u00020E062\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0002¢\u0006\u0004\bF\u0010GJ5\u0010L\u001a\u0012\u0012\u0004\u0012\u00020J0Ij\b\u0012\u0004\u0012\u00020J`K2\u0006\u0010H\u001a\u0002072\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0002¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020O2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020E06H\u0002¢\u0006\u0004\bP\u0010QJ\u001d\u0010T\u001a\u00020S2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020E06H\u0002¢\u0006\u0004\bT\u0010UJ\u0013\u0010V\u001a\u00020**\u00020OH\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Z\u001a\u00020*2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020*0XH\u0002¢\u0006\u0004\bZ\u0010[J\u001b\u0010^\u001a\u000207*\u00020\\2\u0006\u0010]\u001a\u00020SH\u0002¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020*2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020E06H\u0002¢\u0006\u0004\b`\u0010:J\u001d\u0010a\u001a\u00020*2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\\0@H\u0002¢\u0006\u0004\ba\u0010DJ\u0013\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b¢\u0006\u0004\bd\u0010eJ\u0015\u0010h\u001a\u00020*2\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020*¢\u0006\u0004\bj\u0010,J\u0015\u0010k\u001a\u00020*2\u0006\u0010]\u001a\u00020S¢\u0006\u0004\bk\u0010lJ\u001d\u0010o\u001a\u00020*2\u0006\u0010n\u001a\u00020m2\u0006\u0010]\u001a\u00020S¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020*¢\u0006\u0004\bq\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010sR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010tR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010uR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010vR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010wR\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010xR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010yR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010zR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010{R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010|R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010}R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010~R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u007fR\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0080\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u0081\u0001R\u0017\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b1\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bg\u0010\u008a\u0001R\u0019\u0010\u008b\u0001\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0089\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020c0\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "screenActionController", "Ljava/lang/Class;", "navigationClass", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasGuestModelToDasJamGuestModelTransformer;", "jamGuestModelTransformer", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasGuestModelToReviewSelectionGuestModelTransformer;", "reviewSelectionGuestModelTransformer", "Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepository;", "dasGuestEligibilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "userEligibilityCache", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/analytics/DasPartySelectionAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "nameFormatter", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContentRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;Ljava/lang/Class;Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasGuestModelToDasJamGuestModelTransformer;Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasGuestModelToReviewSelectionGuestModelTransformer;Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/analytics/DasPartySelectionAnalyticsHelper;Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState;", "isUnderMaxPartySize", "()Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getChangePrimaryCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "onChangePrimaryGuest", "()V", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContent;", "Lkotlin/ParameterName;", "name", "screenContent", "onSuccessTask", "retrieveScreenContent", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveAllGuests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "selectableGuests", "onAllGuestsReceived", "(Ljava/util/List;)V", "retrieveGuestsEligibility", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "bannerAction", "partyEligibilityBannerAction", "(Lcom/disney/wdpro/ma/support/banner/MABannerAction;)V", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/domain/model/DasGuestConflict;", "conflicts", "onEligibilityReceived", "(Ljava/util/Set;)V", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$DasGuestModelWithConflict;", "getGuestModels", "(Ljava/util/Set;)Ljava/util/List;", "partyGuest", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getConflictType", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;Ljava/util/Set;)Lcom/disney/wdpro/ma/support/core/result/Result;", "guestsWithConflicts", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;", "getEligibilityState", "(Ljava/util/List;)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "isAllEligible", "(Ljava/util/List;)Z", "navigateToNextScreen", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;)V", "Lkotlin/Function0;", "task", "onUnderMaxPartySizeVerified", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "isSelected", "toDasPartyGuest", "(Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;Z)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "navigateToJam", "navigateToReviewAndConfirm", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "navData", "initBookingPartyFlow", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;)V", "onResumeFlow", "selectAll", "(Z)V", _UrlKt.FRAGMENT_ENCODE_SET, "guestId", "selectGuest", "(Ljava/lang/String;Z)V", "onContinuePressed", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContentRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "Ljava/lang/Class;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasGuestModelToDasJamGuestModelTransformer;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasGuestModelToReviewSelectionGuestModelTransformer;", "Lcom/disney/wdpro/ma/das/domain/repositories/party_selection/DasGuestEligibilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/cache/FdsUserEligibilityCache;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/analytics/DasPartySelectionAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContent;", "primaryGuest", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "attractionName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "facilityOneSourceId", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "parkId", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "MaxPartyState", "EligibilityState", "DasGuestModelWithConflict", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,564:1\n295#2,2:565\n1563#2:567\n1634#2,3:568\n1617#2,9:571\n1869#2:580\n1870#2:582\n1626#2:583\n774#2:586\n865#2,2:587\n295#2,2:589\n1563#2:593\n1634#2,3:594\n1761#2,3:597\n1740#2,3:600\n1563#2:603\n1634#2,3:604\n1761#2,3:607\n774#2:610\n865#2,2:611\n1563#2:613\n1634#2,3:614\n1563#2:617\n1634#2,3:618\n1#3:581\n138#4,2:584\n140#4,2:591\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel\n*L\n282#1:565,2\n353#1:567\n353#1:568,3\n450#1:571,9\n450#1:580\n450#1:582\n450#1:583\n478#1:586\n478#1:587,2\n486#1:589,2\n493#1:593\n493#1:594,3\n499#1:597,3\n504#1:600,3\n532#1:603\n532#1:604,3\n537#1:607,3\n557#1:610\n557#1:611,2\n557#1:613\n557#1:614,3\n558#1:617\n558#1:618,3\n450#1:581\n477#1:584,2\n477#1:591,2\n*E\n"})
public final class DasBookingPartyViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final MAPartySelectionAccessibilityManager accessibilityManager;

    @NotNull
    private final MAAccessibilityPartyMessageHelper accessibilityMessageHelper;

    @NotNull
    private final DasPartySelectionAnalyticsHelper analyticsHelper;
    private TextWithAccessibility attractionName;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasDestination dasDestination;

    @NotNull
    private final DasGuestEligibilityRepository dasGuestEligibilityRepository;
    private String facilityOneSourceId;

    @NotNull
    private final MAFacilityRepository facilityRepository;

    @NotNull
    private final DasGuestModelToDasJamGuestModelTransformer jamGuestModelTransformer;

    @NotNull
    private final DasGuestNameFormatter nameFormatter;
    private DasBookingPartyNavData navData;

    @NotNull
    private final Class<?> navigationClass;
    private String parkId;

    @NotNull
    private final DasBookingPartyManager partyManager;
    private DasPartySelectUiModel primaryGuest;

    @NotNull
    private final DasGuestModelToReviewSelectionGuestModelTransformer reviewSelectionGuestModelTransformer;

    @NotNull
    private final DasGraphActionControllerWithBackNavigation screenActionController;
    private DasBookingPartyScreenContent screenContent;

    @NotNull
    private final DasBookingPartyScreenContentRepository screenContentRepository;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final FdsUserEligibilityCache userEligibilityCache;

    @NotNull
    private final DasBookingPartyViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$DasGuestModelWithConflict;", _UrlKt.FRAGMENT_ENCODE_SET, "guestModel", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "conflictType", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "<init>", "(Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;)V", "getGuestModel", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "getConflictType", "()Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class DasGuestModelWithConflict {

        @NotNull
        private final DasEligibilityRule.Type conflictType;

        @NotNull
        private final DasGuestModel guestModel;

        public DasGuestModelWithConflict(@NotNull DasGuestModel dasGuestModel, @NotNull DasEligibilityRule.Type type) {
            Intrinsics.checkNotNullParameter(dasGuestModel, "guestModel");
            Intrinsics.checkNotNullParameter(type, "conflictType");
            this.guestModel = dasGuestModel;
            this.conflictType = type;
        }

        public static /* synthetic */ DasGuestModelWithConflict copy$default(DasGuestModelWithConflict dasGuestModelWithConflict, DasGuestModel dasGuestModel, DasEligibilityRule.Type type, int i, Object obj) {
            if ((i & 1) != 0) {
                dasGuestModel = dasGuestModelWithConflict.guestModel;
            }
            if ((i & 2) != 0) {
                type = dasGuestModelWithConflict.conflictType;
            }
            return dasGuestModelWithConflict.copy(dasGuestModel, type);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasGuestModel getGuestModel() {
            return this.guestModel;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DasEligibilityRule.Type getConflictType() {
            return this.conflictType;
        }

        @NotNull
        public final DasGuestModelWithConflict copy(@NotNull DasGuestModel guestModel, @NotNull DasEligibilityRule.Type conflictType) {
            Intrinsics.checkNotNullParameter(guestModel, "guestModel");
            Intrinsics.checkNotNullParameter(conflictType, "conflictType");
            return new DasGuestModelWithConflict(guestModel, conflictType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasGuestModelWithConflict)) {
                return false;
            }
            DasGuestModelWithConflict dasGuestModelWithConflict = (DasGuestModelWithConflict) other;
            return Intrinsics.areEqual(this.guestModel, dasGuestModelWithConflict.guestModel) && this.conflictType == dasGuestModelWithConflict.conflictType;
        }

        @NotNull
        public final DasEligibilityRule.Type getConflictType() {
            return this.conflictType;
        }

        @NotNull
        public final DasGuestModel getGuestModel() {
            return this.guestModel;
        }

        public int hashCode() {
            return (this.guestModel.hashCode() * 31) + this.conflictType.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasGuestModelWithConflict(guestModel=" + this.guestModel + ", conflictType=" + this.conflictType + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "AllEligible", "InEligibleFound", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState$AllEligible;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState$InEligibleFound;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class EligibilityState {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState$AllEligible;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "<init>", "(Ljava/util/Set;)V", "getGuests", "()Ljava/util/Set;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllEligible extends EligibilityState {
            public static final int $stable = 8;

            @NotNull
            private final Set<DasGuestModel> guests;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllEligible(@NotNull Set<DasGuestModel> set) {
                super(null);
                Intrinsics.checkNotNullParameter(set, "guests");
                this.guests = set;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllEligible copy$default(AllEligible allEligible, Set set, int i, Object obj) {
                if ((i & 1) != 0) {
                    set = allEligible.guests;
                }
                return allEligible.copy(set);
            }

            @NotNull
            public final Set<DasGuestModel> component1() {
                return this.guests;
            }

            @NotNull
            public final AllEligible copy(@NotNull Set<DasGuestModel> guests) {
                Intrinsics.checkNotNullParameter(guests, "guests");
                return new AllEligible(guests);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AllEligible) && Intrinsics.areEqual(this.guests, ((AllEligible) other).guests);
            }

            @NotNull
            public final Set<DasGuestModel> getGuests() {
                return this.guests;
            }

            public int hashCode() {
                return this.guests.hashCode();
            }

            @NotNull
            public String toString() {
                return "AllEligible(guests=" + this.guests + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState$InEligibleFound;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$EligibilityState;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$DasGuestModelWithConflict;", "primaryGuestConflicted", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Z)V", "getGuests", "()Ljava/util/List;", "getPrimaryGuestConflicted", "()Z", "component1", "component2", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InEligibleFound extends EligibilityState {
            public static final int $stable = 8;

            @NotNull
            private final List<DasGuestModelWithConflict> guests;
            private final boolean primaryGuestConflicted;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InEligibleFound(@NotNull List<DasGuestModelWithConflict> list, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "guests");
                this.guests = list;
                this.primaryGuestConflicted = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ InEligibleFound copy$default(InEligibleFound inEligibleFound, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = inEligibleFound.guests;
                }
                if ((i & 2) != 0) {
                    z = inEligibleFound.primaryGuestConflicted;
                }
                return inEligibleFound.copy(list, z);
            }

            @NotNull
            public final List<DasGuestModelWithConflict> component1() {
                return this.guests;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getPrimaryGuestConflicted() {
                return this.primaryGuestConflicted;
            }

            @NotNull
            public final InEligibleFound copy(@NotNull List<DasGuestModelWithConflict> guests, boolean primaryGuestConflicted) {
                Intrinsics.checkNotNullParameter(guests, "guests");
                return new InEligibleFound(guests, primaryGuestConflicted);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InEligibleFound)) {
                    return false;
                }
                InEligibleFound inEligibleFound = (InEligibleFound) other;
                return Intrinsics.areEqual(this.guests, inEligibleFound.guests) && this.primaryGuestConflicted == inEligibleFound.primaryGuestConflicted;
            }

            @NotNull
            public final List<DasGuestModelWithConflict> getGuests() {
                return this.guests;
            }

            public final boolean getPrimaryGuestConflicted() {
                return this.primaryGuestConflicted;
            }

            public int hashCode() {
                return (this.guests.hashCode() * 31) + Boolean.hashCode(this.primaryGuestConflicted);
            }

            @NotNull
            public String toString() {
                return "InEligibleFound(guests=" + this.guests + ", primaryGuestConflicted=" + this.primaryGuestConflicted + ")";
            }
        }

        public /* synthetic */ EligibilityState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private EligibilityState() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "ReachedMaxPartySize", "UnderMaxPartySize", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState$ReachedMaxPartySize;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState$UnderMaxPartySize;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MaxPartyState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState$ReachedMaxPartySize;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState;", "error", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;)V", "getError", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ReachedMaxPartySize extends MaxPartyState {
            public static final int $stable = 8;

            @NotNull
            private final DasErrors error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReachedMaxPartySize(@NotNull DasErrors dasErrors) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "error");
                this.error = dasErrors;
            }

            public static /* synthetic */ ReachedMaxPartySize copy$default(ReachedMaxPartySize reachedMaxPartySize, DasErrors dasErrors, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = reachedMaxPartySize.error;
                }
                return reachedMaxPartySize.copy(dasErrors);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getError() {
                return this.error;
            }

            @NotNull
            public final ReachedMaxPartySize copy(@NotNull DasErrors error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new ReachedMaxPartySize(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ReachedMaxPartySize) && Intrinsics.areEqual(this.error, ((ReachedMaxPartySize) other).error);
            }

            @NotNull
            public final DasErrors getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReachedMaxPartySize(error=" + this.error + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState$UnderMaxPartySize;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$MaxPartyState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UnderMaxPartySize extends MaxPartyState {
            public static final int $stable = 0;

            @NotNull
            public static final UnderMaxPartySize INSTANCE = new UnderMaxPartySize();

            private UnderMaxPartySize() {
                super(null);
            }
        }

        public /* synthetic */ MaxPartyState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MaxPartyState() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "DismissLoader", "ScreenContentObtained", "AllGuestsRetrieved", "GuestSelected", "SelectAllSelected", "ResumeScreenState", "Error", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$SelectAllSelected;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$AllGuestsRetrieved;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isAllGuestsSelected", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityFocusId", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityMessage", "<init>", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getAccessibilityFocusId", "()Ljava/lang/String;", "getAccessibilityMessage", "component1", "component2", "component3", "component4", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestsRetrieved extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;
            private final boolean isAllGuestsSelected;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestsRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(str2, "accessibilityMessage");
                this.viewTypes = list;
                this.isAllGuestsSelected = z;
                this.accessibilityFocusId = str;
                this.accessibilityMessage = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestsRetrieved copy$default(AllGuestsRetrieved allGuestsRetrieved, List list, boolean z, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestsRetrieved.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = allGuestsRetrieved.isAllGuestsSelected;
                }
                if ((i & 4) != 0) {
                    str = allGuestsRetrieved.accessibilityFocusId;
                }
                if ((i & 8) != 0) {
                    str2 = allGuestsRetrieved.accessibilityMessage;
                }
                return allGuestsRetrieved.copy(list, z, str, str2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final AllGuestsRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isAllGuestsSelected, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new AllGuestsRetrieved(viewTypes, isAllGuestsSelected, accessibilityFocusId, accessibilityMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestsRetrieved)) {
                    return false;
                }
                AllGuestsRetrieved allGuestsRetrieved = (AllGuestsRetrieved) other;
                return Intrinsics.areEqual(this.viewTypes, allGuestsRetrieved.viewTypes) && this.isAllGuestsSelected == allGuestsRetrieved.isAllGuestsSelected && Intrinsics.areEqual(this.accessibilityFocusId, allGuestsRetrieved.accessibilityFocusId) && Intrinsics.areEqual(this.accessibilityMessage, allGuestsRetrieved.accessibilityMessage);
            }

            @NotNull
            public final String getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isAllGuestsSelected)) * 31) + this.accessibilityFocusId.hashCode()) * 31) + this.accessibilityMessage.hashCode();
            }

            public final boolean isAllGuestsSelected() {
                return this.isAllGuestsSelected;
            }

            @NotNull
            public String toString() {
                return "AllGuestsRetrieved(viewTypes=" + this.viewTypes + ", isAllGuestsSelected=" + this.isAllGuestsSelected + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissLoader extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final DismissLoader INSTANCE = new DismissLoader();

            private DismissLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "getAccessibilityFocusId", "()Ljava/lang/String;", "getAccessibilityMessage", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(str2, "accessibilityMessage");
                this.viewTypes = list;
                this.accessibilityFocusId = str;
                this.accessibilityMessage = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, List list, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    str = guestSelected.accessibilityFocusId;
                }
                if ((i & 4) != 0) {
                    str2 = guestSelected.accessibilityMessage;
                }
                return guestSelected.copy(list, str, str2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final GuestSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new GuestSelected(viewTypes, accessibilityFocusId, accessibilityMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && Intrinsics.areEqual(this.accessibilityFocusId, guestSelected.accessibilityFocusId) && Intrinsics.areEqual(this.accessibilityMessage, guestSelected.accessibilityMessage);
            }

            @NotNull
            public final String getAccessibilityFocusId() {
                return this.accessibilityFocusId;
            }

            @NotNull
            public final String getAccessibilityMessage() {
                return this.accessibilityMessage;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.viewTypes.hashCode() * 31) + this.accessibilityFocusId.hashCode()) * 31) + this.accessibilityMessage.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestSelected(viewTypes=" + this.viewTypes + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading extends UIState {
            public static final int $stable = 0;

            @NotNull
            private final DasFullScreenLoaderConfig loaderConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loading(@NotNull DasFullScreenLoaderConfig dasFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(dasFullScreenLoaderConfig, "loaderConfig");
                this.loaderConfig = dasFullScreenLoaderConfig;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasFullScreenLoaderConfig = loading.loaderConfig;
                }
                return loading.copy(dasFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Loading copy(@NotNull DasFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new Loading(loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.loaderConfig, ((Loading) other).loaderConfig);
            }

            @NotNull
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            public int hashCode() {
                return this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "continueButtonText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getViewTypes", "()Ljava/util/List;", "getContinueButtonText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "continueButtonText");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "screenTitle");
                this.viewTypes = list;
                this.continueButtonText = textWithAccessibility;
                this.screenTitle = textWithAccessibility2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = resumeScreenState.continueButtonText;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = resumeScreenState.screenTitle;
                }
                return resumeScreenState.copy(list, textWithAccessibility, textWithAccessibility2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull TextWithAccessibility continueButtonText, @NotNull TextWithAccessibility screenTitle) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                return new ResumeScreenState(viewTypes, continueButtonText, screenTitle);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && Intrinsics.areEqual(this.continueButtonText, resumeScreenState.continueButtonText) && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle);
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((this.viewTypes.hashCode() * 31) + this.continueButtonText.hashCode()) * 31) + this.screenTitle.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", continueButtonText=" + this.continueButtonText + ", screenTitle=" + this.screenTitle + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenContentObtained extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;

            @NotNull
            private final DasFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final TextWithAccessibility screenTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentObtained(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull DasFullScreenLoaderConfig dasFullScreenLoaderConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                Intrinsics.checkNotNullParameter(dasFullScreenLoaderConfig, "loaderConfig");
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.loaderConfig = dasFullScreenLoaderConfig;
            }

            public static /* synthetic */ ScreenContentObtained copy$default(ScreenContentObtained screenContentObtained, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = screenContentObtained.screenTitle;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = screenContentObtained.continueButtonText;
                }
                if ((i & 4) != 0) {
                    dasFullScreenLoaderConfig = screenContentObtained.loaderConfig;
                }
                return screenContentObtained.copy(textWithAccessibility, textWithAccessibility2, dasFullScreenLoaderConfig);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final ScreenContentObtained copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, @NotNull DasFullScreenLoaderConfig loaderConfig) {
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new ScreenContentObtained(screenTitle, continueButtonText, loaderConfig);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenContentObtained)) {
                    return false;
                }
                ScreenContentObtained screenContentObtained = (ScreenContentObtained) other;
                return Intrinsics.areEqual(this.screenTitle, screenContentObtained.screenTitle) && Intrinsics.areEqual(this.continueButtonText, screenContentObtained.continueButtonText) && Intrinsics.areEqual(this.loaderConfig, screenContentObtained.loaderConfig);
            }

            @NotNull
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            @NotNull
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            public int hashCode() {
                return (((this.screenTitle.hashCode() * 31) + this.continueButtonText.hashCode()) * 31) + this.loaderConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenContentObtained(screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", loaderConfig=" + this.loaderConfig + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "isAllSelected", _UrlKt.FRAGMENT_ENCODE_SET, "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityText", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(ZLjava/util/List;Ljava/lang/String;)V", "()Z", "getViewTypes", "()Ljava/util/List;", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;
            private final boolean isAllSelected;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(boolean z, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.isAllSelected = z;
                this.viewTypes = list;
                this.accessibilityText = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, boolean z, List list, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = selectAllSelected.isAllSelected;
                }
                if ((i & 2) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 4) != 0) {
                    str = selectAllSelected.accessibilityText;
                }
                return selectAllSelected.copy(z, list, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component2() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final SelectAllSelected copy(boolean isAllSelected, @NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull String accessibilityText) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                return new SelectAllSelected(isAllSelected, viewTypes, accessibilityText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return this.isAllSelected == selectAllSelected.isAllSelected && Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && Intrinsics.areEqual(this.accessibilityText, selectAllSelected.accessibilityText);
            }

            @NotNull
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((Boolean.hashCode(this.isAllSelected) * 31) + this.viewTypes.hashCode()) * 31) + this.accessibilityText.hashCode();
            }

            public final boolean isAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(isAllSelected=" + this.isAllSelected + ", viewTypes=" + this.viewTypes + ", accessibilityText=" + this.accessibilityText + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$UIState;", "errorType", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "isContinueEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;ZLkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "()Z", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<MABannerAction, Unit> bannerActionListener;

            @NotNull
            private final DasErrors errorType;
            private final boolean isContinueEnabled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull DasErrors dasErrors, boolean z, @Nullable Function1<? super MABannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "errorType");
                this.errorType = dasErrors;
                this.isContinueEnabled = z;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, DasErrors dasErrors, boolean z, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    z = error.isContinueEnabled;
                }
                if ((i & 4) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(dasErrors, z, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsContinueEnabled() {
                return this.isContinueEnabled;
            }

            @Nullable
            public final Function1<MABannerAction, Unit> component3() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull DasErrors errorType, boolean isContinueEnabled, @Nullable Function1<? super MABannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Error(errorType, isContinueEnabled, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && this.isContinueEnabled == error.isContinueEnabled && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<MABannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final DasErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = ((this.errorType.hashCode() * 31) + Boolean.hashCode(this.isContinueEnabled)) * 31;
                Function1<MABannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            public final boolean isContinueEnabled() {
                return this.isContinueEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", isContinueEnabled=" + this.isContinueEnabled + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(DasErrors dasErrors, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(dasErrors, z, (i & 4) != 0 ? null : function1);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$getChangePrimaryCtaConfig$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, DasBookingPartyViewModel.class, "onChangePrimaryGuest", "onChangePrimaryGuest()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m65invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m65invoke() {
            ((DasBookingPartyViewModel) ((CallableReference) this).receiver).onChangePrimaryGuest();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$initBookingPartyFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$initBookingPartyFlow$1", f = "DasBookingPartyViewModel.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasBookingPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$initBookingPartyFlow$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,564:1\n62#2,2:565\n71#2,2:567\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$initBookingPartyFlow$1\n*L\n181#1:565,2\n203#1:567,2\n*E\n"})
    static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DasBookingPartyNavData $navData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00121(DasBookingPartyNavData dasBookingPartyNavData, Continuation<? super C00121> continuation) {
            super(2, continuation);
            this.$navData = dasBookingPartyNavData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(final DasBookingPartyViewModel dasBookingPartyViewModel, DasBookingPartyNavData dasBookingPartyNavData, DasBookingPartyScreenContent dasBookingPartyScreenContent) {
            dasBookingPartyViewModel.stateLiveData.setValue(new UIState.ScreenContentObtained(dasBookingPartyScreenContent.getScreenTitle(), dasBookingPartyScreenContent.getContinueCta(), new DasFullScreenLoaderConfig(false, dasBookingPartyScreenContent.getLoader().getText(), R.style.DasOnlyFadeOutAnimation)));
            dasBookingPartyViewModel.primaryGuest = dasBookingPartyViewModel.toDasPartyGuest(dasBookingPartyNavData.getPrimaryGuest(), true);
            Result.Success successFindWithId = dasBookingPartyViewModel.facilityRepository.findWithId(dasBookingPartyNavData.getFacilityInfo().getDbId());
            if (successFindWithId instanceof Result.Success) {
                MAParkExperience mAParkExperience = (MAFacility) successFindWithId.getData();
                dasBookingPartyViewModel.attractionName = new TextWithAccessibility(mAParkExperience.getName(), (String) null, 2, (DefaultConstructorMarker) null);
                if (mAParkExperience instanceof MAParkExperience) {
                    dasBookingPartyViewModel.parkId = mAParkExperience.getParkId();
                    dasBookingPartyViewModel.facilityOneSourceId = mAParkExperience.getOneSourceId();
                    dasBookingPartyViewModel.retrieveAllGuests();
                } else {
                    dasBookingPartyViewModel.crashHelper.recordHandledException(new Exception("The facility with id " + dasBookingPartyNavData.getFacilityInfo().getDbId() + " is not a park experience."));
                    dasBookingPartyViewModel.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, null, 2, null), false, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.h
                        public final Object invoke(Object obj) {
                            return DasBookingPartyViewModel.C00121.invokeSuspend$lambda$0$0$0(dasBookingPartyViewModel, (MABannerAction) obj);
                        }
                    }));
                }
            }
            if (successFindWithId instanceof Result.Failure) {
                dasBookingPartyViewModel.crashHelper.recordHandledException(new Exception(((Result.Failure) successFindWithId).getException()));
                dasBookingPartyViewModel.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, null, 2, null), false, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.i
                    public final Object invoke(Object obj) {
                        return DasBookingPartyViewModel.C00121.invokeSuspend$lambda$0$1$0(dasBookingPartyViewModel, (MABannerAction) obj);
                    }
                }));
            }
            dasBookingPartyViewModel.analyticsHelper.trackStatePartySelectionScreenLoad(dasBookingPartyNavData.getGuests().size() + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(DasBookingPartyViewModel dasBookingPartyViewModel, MABannerAction mABannerAction) {
            dasBookingPartyViewModel.screenActionController.navigateOneStepBack();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1$0(DasBookingPartyViewModel dasBookingPartyViewModel, MABannerAction mABannerAction) {
            dasBookingPartyViewModel.screenActionController.navigateOneStepBack();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasBookingPartyViewModel.this.new C00121(this.$navData, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final DasBookingPartyViewModel dasBookingPartyViewModel = DasBookingPartyViewModel.this;
                final DasBookingPartyNavData dasBookingPartyNavData = this.$navData;
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.j
                    public final Object invoke(Object obj2) {
                        return DasBookingPartyViewModel.C00121.invokeSuspend$lambda$0(dasBookingPartyViewModel, dasBookingPartyNavData, (DasBookingPartyScreenContent) obj2);
                    }
                };
                this.label = 1;
                if (dasBookingPartyViewModel.retrieveScreenContent(function1, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$retrieveGuestsEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$retrieveGuestsEligibility$1", f = "DasBookingPartyViewModel.kt", i = {}, l = {397}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nDasBookingPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$retrieveGuestsEligibility$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,564:1\n1563#2:565\n1634#2,3:566\n1374#2:570\n1460#2,2:571\n1563#2:573\n1634#2,3:574\n1462#2,3:577\n62#3:569\n63#3:580\n71#3,2:581\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyViewModel$retrieveGuestsEligibility$1\n*L\n398#1:565\n398#1:566,3\n404#1:570\n404#1:571,2\n405#1:573\n405#1:574,3\n404#1:577,3\n402#1:569\n402#1:580\n413#1:581,2\n*E\n"})
    static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasBookingPartyViewModel.this.new C00131(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String str;
            String str2;
            C00131 c00131;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var = DasBookingPartyViewModel.this.stateLiveData;
                DasBookingPartyScreenContent dasBookingPartyScreenContent = DasBookingPartyViewModel.this.screenContent;
                if (dasBookingPartyScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    dasBookingPartyScreenContent = null;
                }
                r0Var.setValue(new UIState.Loading(new DasFullScreenLoaderConfig(true, dasBookingPartyScreenContent.getLoader().getText(), R.style.DasOnlyFadeOutAnimation)));
                DasGuestEligibilityRepository dasGuestEligibilityRepository = DasBookingPartyViewModel.this.dasGuestEligibilityRepository;
                SortedSet<DasPartySelectUiModel> selectedParty = DasBookingPartyViewModel.this.partyManager.getSelectedParty();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
                Iterator<T> it = selectedParty.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DasPartySelectUiModel) it.next()).getId());
                }
                List listPlus = CollectionsKt.plus(arrayList, DasBookingPartyViewModel.this.partyManager.getPrimaryGuest().getId());
                String id = DasBookingPartyViewModel.this.partyManager.getPrimaryGuest().getId();
                String str3 = DasBookingPartyViewModel.this.facilityOneSourceId;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("facilityOneSourceId");
                    str = null;
                } else {
                    str = str3;
                }
                String str4 = DasBookingPartyViewModel.this.parkId;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parkId");
                    str2 = null;
                } else {
                    str2 = str4;
                }
                this.label = 1;
                c00131 = this;
                obj = dasGuestEligibilityRepository.getGuestEligibility(listPlus, id, str, str2, c00131);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c00131 = this;
            }
            Result.Success success = (Result) obj;
            DasBookingPartyViewModel dasBookingPartyViewModel = DasBookingPartyViewModel.this;
            if (success instanceof Result.Success) {
                List<DasEligibilityRule> eligibility = ((DasGuestEligibilityResponse) success.getData()).getEligibility();
                ArrayList arrayList2 = new ArrayList();
                for (DasEligibilityRule dasEligibilityRule : eligibility) {
                    List guestIds = dasEligibilityRule.getGuestIds();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestIds, 10));
                    Iterator it2 = guestIds.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new DasGuestConflict((String) it2.next(), dasEligibilityRule.getType()));
                    }
                    CollectionsKt.addAll(arrayList2, arrayList3);
                }
                dasBookingPartyViewModel.onEligibilityReceived(CollectionsKt.toSet(arrayList2));
            }
            DasBookingPartyViewModel dasBookingPartyViewModel2 = DasBookingPartyViewModel.this;
            if (success instanceof Result.Failure) {
                ((Result.Failure) success).getException();
                dasBookingPartyViewModel2.stateLiveData.setValue(new UIState.Error(new DasErrors.PartySelectionErrors.EligibilityFailure(true, null, 2, null), true, new DasBookingPartyViewModel$retrieveGuestsEligibility$1$3$1(dasBookingPartyViewModel2)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel$retrieveScreenContent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyViewModel", f = "DasBookingPartyViewModel.kt", i = {0}, l = {337}, m = "retrieveScreenContent", n = {"onSuccessTask"}, s = {"L$0"}, v = 1)
    static final class C00141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00141(Continuation<? super C00141> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasBookingPartyViewModel.this.retrieveScreenContent(null, this);
        }
    }

    @Inject
    public DasBookingPartyViewModel(@NotNull o oVar, @NotNull DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory, @NotNull DasBookingPartyScreenContentRepository dasBookingPartyScreenContentRepository, @NotNull MAFacilityRepository mAFacilityRepository, @NotNull DasBookingPartyManager dasBookingPartyManager, @NotNull DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigation, @MANavigationClass @NotNull Class<?> cls, @NotNull DasGuestModelToDasJamGuestModelTransformer dasGuestModelToDasJamGuestModelTransformer, @NotNull DasGuestModelToReviewSelectionGuestModelTransformer dasGuestModelToReviewSelectionGuestModelTransformer, @NotNull DasGuestEligibilityRepository dasGuestEligibilityRepository, @NotNull FdsUserEligibilityCache fdsUserEligibilityCache, @NotNull MAPartySelectionAccessibilityManager mAPartySelectionAccessibilityManager, @NotNull MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper, @NotNull DasPartySelectionAnalyticsHelper dasPartySelectionAnalyticsHelper, @NotNull DasGuestNameFormatter dasGuestNameFormatter, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasBookingPartyViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(dasBookingPartyScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(dasBookingPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(dasGraphActionControllerWithBackNavigation, "screenActionController");
        Intrinsics.checkNotNullParameter(cls, "navigationClass");
        Intrinsics.checkNotNullParameter(dasGuestModelToDasJamGuestModelTransformer, "jamGuestModelTransformer");
        Intrinsics.checkNotNullParameter(dasGuestModelToReviewSelectionGuestModelTransformer, "reviewSelectionGuestModelTransformer");
        Intrinsics.checkNotNullParameter(dasGuestEligibilityRepository, "dasGuestEligibilityRepository");
        Intrinsics.checkNotNullParameter(fdsUserEligibilityCache, "userEligibilityCache");
        Intrinsics.checkNotNullParameter(mAPartySelectionAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(mAAccessibilityPartyMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(dasPartySelectionAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dasGuestNameFormatter, "nameFormatter");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        this.crashHelper = oVar;
        this.viewTypeFactory = dasBookingPartyViewTypeFactory;
        this.screenContentRepository = dasBookingPartyScreenContentRepository;
        this.facilityRepository = mAFacilityRepository;
        this.partyManager = dasBookingPartyManager;
        this.screenActionController = dasGraphActionControllerWithBackNavigation;
        this.navigationClass = cls;
        this.jamGuestModelTransformer = dasGuestModelToDasJamGuestModelTransformer;
        this.reviewSelectionGuestModelTransformer = dasGuestModelToReviewSelectionGuestModelTransformer;
        this.dasGuestEligibilityRepository = dasGuestEligibilityRepository;
        this.userEligibilityCache = fdsUserEligibilityCache;
        this.accessibilityManager = mAPartySelectionAccessibilityManager;
        this.accessibilityMessageHelper = mAAccessibilityPartyMessageHelper;
        this.analyticsHelper = dasPartySelectionAnalyticsHelper;
        this.nameFormatter = dasGuestNameFormatter;
        this.dasDestination = dasDestination;
        this.stateLiveData = new r0<>();
    }

    private final MACtaConfig getChangePrimaryCtaConfig() {
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        DasBookingPartyScreenContent dasBookingPartyScreenContent = null;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        if (!dasBookingPartyNavData.getHasMorePrimariesAvailable()) {
            return null;
        }
        DasBookingPartyScreenContent dasBookingPartyScreenContent2 = this.screenContent;
        if (dasBookingPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            dasBookingPartyScreenContent = dasBookingPartyScreenContent2;
        }
        return new MACtaConfig(dasBookingPartyScreenContent.getPrimaryGuestCta(), R.style.DasChangeCtaStyle, false, new AnonymousClass1(this), 4, (DefaultConstructorMarker) null);
    }

    private final Result<DasEligibilityRule.Type> getConflictType(DasPartySelectUiModel partyGuest, Set<DasGuestConflict> conflicts) {
        Object next;
        DasEligibilityRule.Type type;
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : conflicts) {
                if (Intrinsics.areEqual(((DasGuestConflict) obj).getId(), partyGuest.getId())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException(("GuestId: " + partyGuest.getId() + " not found in the conflicts that were returned from the Service").toString());
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DasGuestConflict) next).getType() == DasEligibilityRule.Type.ELIGIBLE);
            DasGuestConflict dasGuestConflict = (DasGuestConflict) next;
            if (dasGuestConflict == null || (type = dasGuestConflict.getType()) == null) {
                type = ((DasGuestConflict) CollectionsKt.first(arrayList)).getType();
            }
            return new Result.Success(type);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    private final EligibilityState getEligibilityState(List<DasGuestModelWithConflict> guestsWithConflicts) {
        List<DasGuestModelWithConflict> list = guestsWithConflicts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DasGuestModelWithConflict) it.next()).getGuestModel());
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (isAllEligible(guestsWithConflicts)) {
            return new EligibilityState.AllEligible(set);
        }
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (DasGuestModelWithConflict dasGuestModelWithConflict : list) {
                if (dasGuestModelWithConflict.getGuestModel().isDasPrimary() && dasGuestModelWithConflict.getConflictType() != DasEligibilityRule.Type.ELIGIBLE) {
                    z = true;
                    break;
                }
            }
        }
        return new EligibilityState.InEligibleFound(guestsWithConflicts, z);
    }

    private final List<DasGuestModelWithConflict> getGuestModels(Set<DasGuestConflict> conflicts) {
        DasBookingPartyViewModel dasBookingPartyViewModel = this;
        SortedSet<DasPartySelectUiModel> primaryAndSelectedParty = dasBookingPartyViewModel.partyManager.getPrimaryAndSelectedParty();
        ArrayList arrayList = new ArrayList();
        for (DasPartySelectUiModel dasPartySelectUiModel : primaryAndSelectedParty) {
            Intrinsics.checkNotNull(dasPartySelectUiModel);
            DasEligibilityRule.Type type = (DasEligibilityRule.Type) com.disney.wdpro.ma.support.core.result.ResultKt.getData(dasBookingPartyViewModel.getConflictType(dasPartySelectUiModel, conflicts));
            DasBookingPartyScreenContent dasGuestModelWithConflict = null;
            if (type != null) {
                String id = dasPartySelectUiModel.getId();
                MAAssetType avatar = dasPartySelectUiModel.getAvatar();
                DasGuestNameFormatter dasGuestNameFormatter = dasBookingPartyViewModel.nameFormatter;
                DasBookingPartyScreenContent dasBookingPartyScreenContent = dasBookingPartyViewModel.screenContent;
                if (dasBookingPartyScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    dasBookingPartyScreenContent = null;
                }
                String requiredGuestQualifier = dasBookingPartyScreenContent.getRequiredGuestQualifier();
                DasBookingPartyScreenContent dasBookingPartyScreenContent2 = dasBookingPartyViewModel.screenContent;
                if (dasBookingPartyScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    dasGuestModelWithConflict = dasBookingPartyScreenContent2;
                }
                DasGuestQualifierContent dasGuestQualifierContent = new DasGuestQualifierContent(requiredGuestQualifier, dasGuestModelWithConflict.getCurrentUserSuffix());
                String displayedName = dasPartySelectUiModel.getDisplayedName();
                Boolean boolValueOf = Boolean.valueOf(dasPartySelectUiModel.isAccountHolder());
                Boolean boolValueOf2 = Boolean.valueOf(dasPartySelectUiModel.isDasPrimary());
                DasDestination dasDestination = dasBookingPartyViewModel.dasDestination;
                dasGuestModelWithConflict = new DasGuestModelWithConflict(new DasGuestModel(id, avatar, dasGuestNameFormatter.formatDisplayedText(dasGuestQualifierContent, displayedName, boolValueOf, boolValueOf2, dasDestination == DasDestination.DLR || dasDestination == DasDestination.HKDL), dasPartySelectUiModel.isDasPrimary(), dasPartySelectUiModel.isAccountHolder(), dasPartySelectUiModel.getAdmissionType()), type);
            }
            if (dasGuestModelWithConflict != null) {
                arrayList.add(dasGuestModelWithConflict);
            }
            dasBookingPartyViewModel = this;
        }
        return arrayList;
    }

    private final boolean isAllEligible(List<DasGuestModelWithConflict> guests) {
        List<DasGuestModelWithConflict> list = guests;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((DasGuestModelWithConflict) it.next()).getConflictType() != DasEligibilityRule.Type.ELIGIBLE) {
                return false;
            }
        }
        return true;
    }

    private final MaxPartyState isUnderMaxPartySize() {
        Object next;
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        Iterator<T> it = dasBookingPartyNavData.getPrimaries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasPrimaryParty) next).getPrimaryGuest().getGuestId(), this.partyManager.getPrimaryGuest().getId()));
        DasPrimaryParty dasPrimaryParty = (DasPrimaryParty) next;
        if (dasPrimaryParty != null) {
            MaxPartyState reachedMaxPartySize = this.partyManager.getSelectedPartyCount() > dasPrimaryParty.getSelectionLimit() ? new MaxPartyState.ReachedMaxPartySize(new DasErrors.PartySelectionErrors.MaxPartyError(dasPrimaryParty.getSelectionLimit(), null, 2, null)) : MaxPartyState.UnderMaxPartySize.INSTANCE;
            if (reachedMaxPartySize != null) {
                return reachedMaxPartySize;
            }
        }
        return new MaxPartyState.ReachedMaxPartySize(new DasErrors.General(false, null, 2, null));
    }

    private final void navigateToJam(List<DasGuestModelWithConflict> guests) {
        List<DasGuestModelWithConflict> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DasGuestModelWithConflict dasGuestModelWithConflict : list) {
            arrayList.add(this.jamGuestModelTransformer.invoke(dasGuestModelWithConflict.getGuestModel(), dasGuestModelWithConflict.getConflictType()));
        }
        Bundle bundle = new Bundle();
        boolean z = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (DasJamGuestModelKt.isPrimaryAndConflicted((DasJamGuestModel) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = z;
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        DasBookingPartyNavData dasBookingPartyNavData2 = null;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        String bookingGuestId = dasBookingPartyNavData.getBookingGuestId();
        TextWithAccessibility textWithAccessibility = this.attractionName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        }
        String text = textWithAccessibility.getText();
        DasBookingPartyNavData dasBookingPartyNavData3 = this.navData;
        if (dasBookingPartyNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData3 = null;
        }
        MAFacility facilityInfo = dasBookingPartyNavData3.getFacilityInfo();
        DasBookingPartyNavData dasBookingPartyNavData4 = this.navData;
        if (dasBookingPartyNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData4 = null;
        }
        LocalDate validOnDate = dasBookingPartyNavData4.getValidOnDate();
        DasBookingPartyNavData dasBookingPartyNavData5 = this.navData;
        if (dasBookingPartyNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData5 = null;
        }
        DasJamViewModelInitData dasJamViewModelInitData = new DasJamViewModelInitData(bookingGuestId, text, facilityInfo, arrayList, validOnDate, dasBookingPartyNavData5.getReturnTime());
        DasBookingPartyNavData dasBookingPartyNavData6 = this.navData;
        if (dasBookingPartyNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            dasBookingPartyNavData2 = dasBookingPartyNavData6;
        }
        MAGraphActionController.handleAction$default(this.screenActionController, this.navigationClass, new DasNavigationScreenAction.JamAction(new DasJamNavData(bundle, z2, dasJamViewModelInitData, dasBookingPartyNavData2.getCompletionDeeplink())), (List) null, 4, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToNextScreen(EligibilityState eligibilityState) throws NoWhenBranchMatchedException {
        if (eligibilityState instanceof EligibilityState.AllEligible) {
            navigateToReviewAndConfirm(((EligibilityState.AllEligible) eligibilityState).getGuests());
        } else {
            if (!(eligibilityState instanceof EligibilityState.InEligibleFound)) {
                throw new NoWhenBranchMatchedException();
            }
            navigateToJam(((EligibilityState.InEligibleFound) eligibilityState).getGuests());
        }
    }

    private final void navigateToReviewAndConfirm(Set<DasGuestModel> guests) {
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        DasBookingPartyNavData dasBookingPartyNavData2 = null;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        String bookingGuestId = dasBookingPartyNavData.getBookingGuestId();
        DasBookingPartyNavData dasBookingPartyNavData3 = this.navData;
        if (dasBookingPartyNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData3 = null;
        }
        MAFacility facilityInfo = dasBookingPartyNavData3.getFacilityInfo();
        DasBookingPartyNavData dasBookingPartyNavData4 = this.navData;
        if (dasBookingPartyNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData4 = null;
        }
        LocalDate validOnDate = dasBookingPartyNavData4.getValidOnDate();
        DasBookingPartyNavData dasBookingPartyNavData5 = this.navData;
        if (dasBookingPartyNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData5 = null;
        }
        LocalTime returnTime = dasBookingPartyNavData5.getReturnTime();
        Set<DasGuestModel> set = guests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((DasGuestModel) obj).isDasPrimary()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((DasGuestModel) it.next()).getGuestId());
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList2);
        if (str == null) {
            str = "-1";
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList3.add(this.reviewSelectionGuestModelTransformer.invoke((DasGuestModel) it2.next()));
        }
        DasBookingPartyNavData dasBookingPartyNavData6 = this.navData;
        if (dasBookingPartyNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            dasBookingPartyNavData2 = dasBookingPartyNavData6;
        }
        MAGraphActionController.handleAction$default(this.screenActionController, this.navigationClass, new DasNavigationScreenAction.ReviewAndConfirmAction(new DasReviewAndConfirmNavData(bookingGuestId, facilityInfo, validOnDate, returnTime, str, arrayList3, dasBookingPartyNavData2.getCompletionDeeplink())), (List) null, 4, (Object) null);
    }

    private final void onAllGuestsReceived(List<DasPartySelectUiModel> selectableGuests) {
        DasBookingPartyScreenContent dasBookingPartyScreenContent;
        TextWithAccessibility textWithAccessibility;
        DasPartySelectUiModel dasPartySelectUiModel;
        DasBookingPartyManager dasBookingPartyManager = this.partyManager;
        DasPartySelectUiModel dasPartySelectUiModel2 = this.primaryGuest;
        if (dasPartySelectUiModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel2 = null;
        }
        dasBookingPartyManager.initPartyManager(dasPartySelectUiModel2, selectableGuests);
        DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory = this.viewTypeFactory;
        DasBookingPartyScreenContent dasBookingPartyScreenContent2 = this.screenContent;
        if (dasBookingPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent = null;
        } else {
            dasBookingPartyScreenContent = dasBookingPartyScreenContent2;
        }
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        DasPartySelectUiModel dasPartySelectUiModel3 = this.primaryGuest;
        if (dasPartySelectUiModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel = null;
        } else {
            dasPartySelectUiModel = dasPartySelectUiModel3;
        }
        this.stateLiveData.setValue(new UIState.AllGuestsRetrieved(dasBookingPartyViewTypeFactory.getViewTypes(dasBookingPartyScreenContent, textWithAccessibility, dasPartySelectUiModel, this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), getChangePrimaryCtaConfig()), DasBookingPartyManager.isAllGuestsSelected$default(this.partyManager, 0, 1, null), this.accessibilityManager.getAccessibilityFocusId(), _UrlKt.FRAGMENT_ENCODE_SET));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangePrimaryGuest() {
        DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigation = this.screenActionController;
        Class<?> cls = this.navigationClass;
        DasPartySelectUiModel dasPartySelectUiModel = this.primaryGuest;
        DasBookingPartyNavData dasBookingPartyNavData = null;
        if (dasPartySelectUiModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel = null;
        }
        String uniqueId = dasPartySelectUiModel.getUniqueId();
        DasBookingPartyNavData dasBookingPartyNavData2 = this.navData;
        if (dasBookingPartyNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData2 = null;
        }
        String bookingGuestId = dasBookingPartyNavData2.getBookingGuestId();
        DasBookingPartyNavData dasBookingPartyNavData3 = this.navData;
        if (dasBookingPartyNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData3 = null;
        }
        List<DasPrimaryParty> primaries = dasBookingPartyNavData3.getPrimaries();
        DasBookingPartyNavData dasBookingPartyNavData4 = this.navData;
        if (dasBookingPartyNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData4 = null;
        }
        MAFacility facilityInfo = dasBookingPartyNavData4.getFacilityInfo();
        DasBookingPartyNavData dasBookingPartyNavData5 = this.navData;
        if (dasBookingPartyNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData5 = null;
        }
        LocalDate validOnDate = dasBookingPartyNavData5.getValidOnDate();
        DasBookingPartyNavData dasBookingPartyNavData6 = this.navData;
        if (dasBookingPartyNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData6 = null;
        }
        LocalTime returnTime = dasBookingPartyNavData6.getReturnTime();
        DasBookingPartyNavData dasBookingPartyNavData7 = this.navData;
        if (dasBookingPartyNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            dasBookingPartyNavData = dasBookingPartyNavData7;
        }
        MAGraphActionController.handleAction$default(dasGraphActionControllerWithBackNavigation, cls, new DasNavigationScreenAction.SelectPrimaryGuestAction(new DasPrimarySelectionNavData(uniqueId, bookingGuestId, primaries, facilityInfo, validOnDate, returnTime, dasBookingPartyNavData.getCompletionDeeplink()), true), (List) null, 4, (Object) null);
        this.analyticsHelper.trackActionPrimaryChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onContinuePressed$lambda$0(DasBookingPartyViewModel dasBookingPartyViewModel) {
        dasBookingPartyViewModel.retrieveGuestsEligibility();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onEligibilityReceived(Set<DasGuestConflict> conflicts) throws NoWhenBranchMatchedException {
        List<DasGuestModelWithConflict> guestModels = getGuestModels(conflicts);
        if (!guestModels.isEmpty()) {
            this.stateLiveData.setValue(UIState.DismissLoader.INSTANCE);
            navigateToNextScreen(getEligibilityState(guestModels));
            return;
        }
        this.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, null, 2, null), this.partyManager.hasSelectedGuests(), null, 4, null));
        this.crashHelper.recordHandledException(new IllegalStateException("The returned conflicts didn't contain any of the selected guests: " + conflicts));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUnderMaxPartySizeVerified(Function0<Unit> task) throws NoWhenBranchMatchedException {
        MaxPartyState maxPartyStateIsUnderMaxPartySize = isUnderMaxPartySize();
        if (maxPartyStateIsUnderMaxPartySize instanceof MaxPartyState.ReachedMaxPartySize) {
            this.stateLiveData.setValue(new UIState.Error(((MaxPartyState.ReachedMaxPartySize) maxPartyStateIsUnderMaxPartySize).getError(), this.partyManager.hasSelectedGuests(), null, 4, null));
        } else {
            if (!(maxPartyStateIsUnderMaxPartySize instanceof MaxPartyState.UnderMaxPartySize)) {
                throw new NoWhenBranchMatchedException();
            }
            task.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void partyEligibilityBannerAction(MABannerAction bannerAction) {
        if (bannerAction instanceof MABannerAction.Retry) {
            retrieveGuestsEligibility();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveAllGuests() {
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        List<DasGuestModel> guests = dasBookingPartyNavData.getGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        for (DasGuestModel dasGuestModel : guests) {
            arrayList.add(new DasPartySelectUiModel(dasGuestModel.getGuestId(), dasGuestModel.getGuestImage(), dasGuestModel.getDisplayedText(), false, false, dasGuestModel.isAccountHolder(), dasGuestModel.getAdmissionType()));
        }
        onAllGuestsReceived(arrayList);
    }

    private final void retrieveGuestsEligibility() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00131(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object retrieveScreenContent(Function1<? super DasBookingPartyScreenContent, Unit> function1, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00141 c00141;
        if (continuation instanceof C00141) {
            c00141 = (C00141) continuation;
            int i = c00141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00141.label = i - Integer.MIN_VALUE;
            } else {
                c00141 = new C00141(continuation);
            }
        } else {
            c00141 = new C00141(continuation);
        }
        Object screenContent = c00141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(screenContent);
            DasBookingPartyScreenContentRepository dasBookingPartyScreenContentRepository = this.screenContentRepository;
            c00141.L$0 = function1;
            c00141.label = 1;
            screenContent = dasBookingPartyScreenContentRepository.getScreenContent(c00141);
            if (screenContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) c00141.L$0;
            ResultKt.throwOnFailure(screenContent);
        }
        Result.Success success = (Result) screenContent;
        if (success instanceof Result.Success) {
            Result.Success success2 = success;
            this.screenContent = (DasBookingPartyScreenContent) success2.getData();
            function1.invoke(success2.getData());
        } else {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Result.Failure failure = (Result.Failure) success;
            this.crashHelper.recordHandledException(failure.getException());
            failure.getException().toString();
            this.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, null, 2, null), false, new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.g
                public final Object invoke(Object obj) {
                    return DasBookingPartyViewModel.retrieveScreenContent$lambda$0(this.a, (MABannerAction) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retrieveScreenContent$lambda$0(DasBookingPartyViewModel dasBookingPartyViewModel, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        dasBookingPartyViewModel.screenActionController.navigateOneStepBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DasPartySelectUiModel toDasPartyGuest(DasGuestModel dasGuestModel, boolean z) {
        return new DasPartySelectUiModel(dasGuestModel.getGuestId(), dasGuestModel.getGuestImage(), dasGuestModel.getDisplayedText(), z, dasGuestModel.isDasPrimary(), dasGuestModel.isAccountHolder(), dasGuestModel.getAdmissionType());
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initBookingPartyFlow(@NotNull DasBookingPartyNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00121(navData, null), 3, (Object) null);
    }

    public final void onContinuePressed() {
        onUnderMaxPartySizeVerified(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.ui.f
            public final Object invoke() {
                return DasBookingPartyViewModel.onContinuePressed$lambda$0(this.a);
            }
        });
        DasPartySelectionAnalyticsHelper dasPartySelectionAnalyticsHelper = this.analyticsHelper;
        int selectedPartyCount = this.partyManager.getSelectedPartyCount();
        DasBookingPartyNavData dasBookingPartyNavData = this.navData;
        String str = null;
        if (dasBookingPartyNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasBookingPartyNavData = null;
        }
        int size = dasBookingPartyNavData.getGuests().size() + 1;
        TextWithAccessibility textWithAccessibility = this.attractionName;
        if (textWithAccessibility == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        }
        String text = textWithAccessibility.getText();
        String str2 = this.facilityOneSourceId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityOneSourceId");
        } else {
            str = str2;
        }
        dasPartySelectionAnalyticsHelper.trackActionContinue(selectedPartyCount, size, text, str);
    }

    public final void onResumeFlow() {
        DasBookingPartyScreenContent dasBookingPartyScreenContent;
        TextWithAccessibility textWithAccessibility;
        DasPartySelectUiModel dasPartySelectUiModel;
        this.userEligibilityCache.invalidate();
        DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory = this.viewTypeFactory;
        DasBookingPartyScreenContent dasBookingPartyScreenContent2 = this.screenContent;
        DasBookingPartyScreenContent dasBookingPartyScreenContent3 = null;
        if (dasBookingPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent = null;
        } else {
            dasBookingPartyScreenContent = dasBookingPartyScreenContent2;
        }
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        DasPartySelectUiModel dasPartySelectUiModel2 = this.primaryGuest;
        if (dasPartySelectUiModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel = null;
        } else {
            dasPartySelectUiModel = dasPartySelectUiModel2;
        }
        List<MADiffUtilAdapterItem> viewTypes = dasBookingPartyViewTypeFactory.getViewTypes(dasBookingPartyScreenContent, textWithAccessibility, dasPartySelectUiModel, this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), getChangePrimaryCtaConfig());
        r0<UIState> r0Var = this.stateLiveData;
        DasBookingPartyScreenContent dasBookingPartyScreenContent4 = this.screenContent;
        if (dasBookingPartyScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent4 = null;
        }
        TextWithAccessibility continueCta = dasBookingPartyScreenContent4.getContinueCta();
        DasBookingPartyScreenContent dasBookingPartyScreenContent5 = this.screenContent;
        if (dasBookingPartyScreenContent5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            dasBookingPartyScreenContent3 = dasBookingPartyScreenContent5;
        }
        r0Var.setValue(new UIState.ResumeScreenState(viewTypes, continueCta, dasBookingPartyScreenContent3.getScreenTitle()));
    }

    public final void selectAll(boolean isSelected) {
        DasBookingPartyScreenContent dasBookingPartyScreenContent;
        TextWithAccessibility textWithAccessibility;
        DasPartySelectUiModel dasPartySelectUiModel;
        this.partyManager.setAllPartyMembers(isSelected);
        DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory = this.viewTypeFactory;
        DasBookingPartyScreenContent dasBookingPartyScreenContent2 = this.screenContent;
        if (dasBookingPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent = null;
        } else {
            dasBookingPartyScreenContent = dasBookingPartyScreenContent2;
        }
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        DasPartySelectUiModel dasPartySelectUiModel2 = this.primaryGuest;
        if (dasPartySelectUiModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel = null;
        } else {
            dasPartySelectUiModel = dasPartySelectUiModel2;
        }
        List<MADiffUtilAdapterItem> viewTypes = dasBookingPartyViewTypeFactory.getViewTypes(dasBookingPartyScreenContent, textWithAccessibility, dasPartySelectUiModel, this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), getChangePrimaryCtaConfig());
        MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper = this.accessibilityMessageHelper;
        DasBookingPartyScreenContent dasBookingPartyScreenContent3 = this.screenContent;
        if (dasBookingPartyScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent3 = null;
        }
        String text = dasBookingPartyScreenContent3.getSelectAllCta().getText();
        DasBookingPartyScreenContent dasBookingPartyScreenContent4 = this.screenContent;
        if (dasBookingPartyScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent4 = null;
        }
        this.stateLiveData.setValue(new UIState.SelectAllSelected(DasBookingPartyManager.isAllGuestsSelected$default(this.partyManager, 0, 1, null), viewTypes, mAAccessibilityPartyMessageHelper.createSelectAllMessage(text, dasBookingPartyScreenContent4.getSelectAllCta().getAccessibilityText(), isSelected)));
        this.analyticsHelper.trackActionSelectAllSelection(isSelected);
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String guestRemovedAccessibilityAnnouncement;
        TextWithAccessibility textWithAccessibility;
        DasPartySelectUiModel dasPartySelectUiModel;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        DasPartySelectUiModel guest = this.partyManager.getGuest(guestId);
        this.accessibilityManager.setNextGuestToFocus(guestId);
        this.partyManager.selectGuest(guestId, isSelected);
        DasBookingPartyScreenContent dasBookingPartyScreenContent = this.screenContent;
        if (isSelected) {
            if (dasBookingPartyScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasBookingPartyScreenContent = null;
            }
            guestRemovedAccessibilityAnnouncement = dasBookingPartyScreenContent.getGuestAddedAccessibilityAnnouncement();
        } else {
            if (dasBookingPartyScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasBookingPartyScreenContent = null;
            }
            guestRemovedAccessibilityAnnouncement = dasBookingPartyScreenContent.getGuestRemovedAccessibilityAnnouncement();
        }
        String accessibilityMessage = this.accessibilityManager.getAccessibilityMessage(guest, guestRemovedAccessibilityAnnouncement);
        DasBookingPartyViewTypeFactory dasBookingPartyViewTypeFactory = this.viewTypeFactory;
        DasBookingPartyScreenContent dasBookingPartyScreenContent2 = this.screenContent;
        if (dasBookingPartyScreenContent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasBookingPartyScreenContent2 = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
            textWithAccessibility = null;
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        DasPartySelectUiModel dasPartySelectUiModel2 = this.primaryGuest;
        if (dasPartySelectUiModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
            dasPartySelectUiModel = null;
        } else {
            dasPartySelectUiModel = dasPartySelectUiModel2;
        }
        this.stateLiveData.setValue(new UIState.GuestSelected(dasBookingPartyViewTypeFactory.getViewTypes(dasBookingPartyScreenContent2, textWithAccessibility, dasPartySelectUiModel, this.partyManager.getSelectedParty(), this.partyManager.getUnselectedParty(), getChangePrimaryCtaConfig()), this.accessibilityManager.getAccessibilityFocusId(), accessibilityMessage));
        this.analyticsHelper.trackActionGuestSelection(isSelected);
    }
}
