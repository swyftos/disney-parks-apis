package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartyScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartyScreenContentRepository;
import com.disney.wdpro.ma.das.domain.common.DasGuestAccountTypeHelper;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.domain.type.DasGuestAccountType;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.DasPartyCancelAnalyticsHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory.DasCancelPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.model.DasCancelPartyUIModel;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.navigation.DasCancelPartyNavData;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.models.DasFullScreenLoaderConfig;
import com.disney.wdpro.ma.das.ui.di.DasDeepLinkingModule;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0097\u0001B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020*2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b0\u00101J:\u0010:\u001a\u0002092\u0006\u00103\u001a\u0002022!\u00108\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020*04H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u0002092\u0006\u0010<\u001a\u000202H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020*2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020*2\u0006\u0010<\u001a\u000202H\u0002¢\u0006\u0004\bA\u0010@J\u0018\u0010D\u001a\u00020*2\u0006\u0010C\u001a\u00020BH\u0082@¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010HJF\u0010N\u001a\u00020*2!\u0010K\u001a\u001d\u0012\u0013\u0012\u00110I¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020*042\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020*04H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00020LH\u0002¢\u0006\u0004\bR\u0010SJ/\u0010W\u001a\u00020Q2\u0006\u0010P\u001a\u00020L2\b\b\u0002\u0010T\u001a\u00020F2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020*0UH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020Y2\u0006\u0010\\\u001a\u00020IH\u0002¢\u0006\u0004\b]\u0010^J\u0015\u0010`\u001a\b\u0012\u0004\u0012\u00020_0-H\u0002¢\u0006\u0004\b`\u0010aJ'\u0010d\u001a\b\u0012\u0004\u0012\u00020c0-*\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010b\u001a\u00020FH\u0002¢\u0006\u0004\bd\u0010eJ'\u0010g\u001a\b\u0012\u0004\u0012\u00020c0-*\b\u0012\u0004\u0012\u00020f0-2\u0006\u0010b\u001a\u00020FH\u0002¢\u0006\u0004\bg\u0010eJ\u0015\u0010j\u001a\u0004\u0018\u00010i*\u00020hH\u0002¢\u0006\u0004\bj\u0010kJ\u0013\u0010n\u001a\b\u0012\u0004\u0012\u00020m0l¢\u0006\u0004\bn\u0010oJ\u0015\u0010r\u001a\u00020*2\u0006\u0010q\u001a\u00020p¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020*¢\u0006\u0004\bt\u0010uJ\u0015\u0010w\u001a\u00020*2\u0006\u0010v\u001a\u00020F¢\u0006\u0004\bw\u0010xJ\u001d\u0010z\u001a\u00020*2\u0006\u0010y\u001a\u0002022\u0006\u0010v\u001a\u00020F¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u000209¢\u0006\u0004\b|\u0010}R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010~R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u007fR\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0080\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0084\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0085\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0086\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0087\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0088\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0089\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u008a\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u008b\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u008c\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u008d\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u008e\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u008f\u0001R\u0017\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bJ\u0010\u0090\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020m0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository;", "screenContentRepository", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "hkdlDasFacilityLookup", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", "partyManager", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "entitlementRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;", "entitlementDetailRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/cancel/CancelPlansRepository;", "cancelPlansRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", "accountTypeHelper", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "nameFormatter", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "guestImageAssetHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/DasPartyCancelAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository;Loo/m;Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;Lcom/disney/wdpro/ma/das/domain/repositories/cancel/CancelPlansRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/DasPartyCancelAnalyticsHelper;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "entitlementDetails", _UrlKt.FRAGMENT_ENCODE_SET, "onItineraryEntitlementLoaded", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;)V", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "guests", "onAllGuestDetailsReceived", "(Ljava/util/List;)V", _UrlKt.FRAGMENT_ENCODE_SET, "planId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "details", "onSuccessTask", "Lkotlinx/coroutines/f2;", "retrieveItineraryEntitlementDetails", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/f2;", DasDeepLinkingModule.BOOKING_ID_KEY, "loadVasBookingDetail", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "retryItineraryEntitlementDetails", "(Ljava/lang/String;)V", "retryVasBookingDetail", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "detail", "onVasBookingDetailReceived", "(Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", _UrlKt.FRAGMENT_ENCODE_SET, "usesVasBookingDetail", "()Z", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", "screenContent", "onSuccess", _UrlKt.FRAGMENT_ENCODE_SET, "onFailure", "retrieveScreenContent", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "throwable", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Error;", "cancelFailureError", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Error;", "retryable", "Lkotlin/Function0;", "retryTask", "loadFailureError", "(Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "loadingLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "content", "cancellingLoaderConfig", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;)Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getViewTypes", "()Ljava/util/List;", "usesAdmissionTypeIcons", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/model/DasCancelPartyUIModel;", "mapToUiModel", "(Ljava/util/List;Z)Ljava/util/List;", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "mapToVasUiModel", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "toAdmissionType", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;)Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "getStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/navigation/DasCancelPartyNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/navigation/DasCancelPartyNavData;)V", "onResumeFlow", "()V", "isSelected", "selectAll", "(Z)V", "guestId", "selectGuest", "(Ljava/lang/String;Z)V", "cancelPlan", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository;", "Loo/m;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/detail/DasEntitlementDetailRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/cancel/CancelPlansRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/DasPartyCancelAnalyticsHelper;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "attractionName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Landroidx/lifecycle/r0;", "stateLiveData", "Landroidx/lifecycle/r0;", "UIState", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,482:1\n62#2,2:483\n71#2,2:485\n1563#3:487\n1634#3,3:488\n1563#3:491\n1634#3,3:492\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel\n*L\n362#1:483,2\n363#1:485,2\n415#1:487\n415#1:488,3\n443#1:491\n443#1:492,3\n*E\n"})
public final class DasCancelPartyViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final MAPartySelectionAccessibilityManager accessibilityManager;

    @NotNull
    private final MAAccessibilityPartyMessageHelper accessibilityMessageHelper;

    @NotNull
    private final DasGuestAccountTypeHelper accountTypeHelper;

    @NotNull
    private final DasPartyCancelAnalyticsHelper analyticsHelper;
    private TextWithAccessibility attractionName;

    @NotNull
    private final CancelPlansRepository cancelPlansRepository;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final DasDestination dasDestination;

    @NotNull
    private final DasEntitlementDetailRepository entitlementDetailRepository;

    @NotNull
    private final MADetailsEntitlementRepository entitlementRepository;

    @NotNull
    private final oo.m facilityRepository;

    @NotNull
    private final DasGuestImageAssetHelper guestImageAssetHelper;

    @NotNull
    private final HkdlDasFacilityLookup hkdlDasFacilityLookup;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final DasGuestNameFormatter nameFormatter;

    @NotNull
    private final DasCancelPartyManager partyManager;

    @NotNull
    private final DasCancelPartyScreenConfig screenConfig;
    private DasCancelPartyScreenContent screenContent;

    @NotNull
    private final DasCancelPartyScreenContentRepository screenContentRepository;

    @NotNull
    private final r0<UIState> stateLiveData;

    @NotNull
    private final DasCancelPartyViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "Loading", "DismissLoader", "ScreenContentObtained", "AllGuestRetrieved", "GuestSelected", "SelectAllSelected", "ResumeScreenState", "CancelPlansResult", "Error", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$CancelPlansResult;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$SelectAllSelected;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UIState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "accessibilityFocusId", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "getAccessibilityFocusId", "()Ljava/lang/String;", "getAccessibilityMessage", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestRetrieved extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AllGuestRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(str2, "accessibilityMessage");
                this.viewTypes = list;
                this.accessibilityFocusId = str;
                this.accessibilityMessage = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestRetrieved copy$default(AllGuestRetrieved allGuestRetrieved, List list, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = allGuestRetrieved.viewTypes;
                }
                if ((i & 2) != 0) {
                    str = allGuestRetrieved.accessibilityFocusId;
                }
                if ((i & 4) != 0) {
                    str2 = allGuestRetrieved.accessibilityMessage;
                }
                return allGuestRetrieved.copy(list, str, str2);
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
            public final AllGuestRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new AllGuestRetrieved(viewTypes, accessibilityFocusId, accessibilityMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestRetrieved)) {
                    return false;
                }
                AllGuestRetrieved allGuestRetrieved = (AllGuestRetrieved) other;
                return Intrinsics.areEqual(this.viewTypes, allGuestRetrieved.viewTypes) && Intrinsics.areEqual(this.accessibilityFocusId, allGuestRetrieved.accessibilityFocusId) && Intrinsics.areEqual(this.accessibilityMessage, allGuestRetrieved.accessibilityMessage);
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
                return "AllGuestRetrieved(viewTypes=" + this.viewTypes + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$CancelPlansResult;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "planIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "isAnyPartyMemberUnselected", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Z)V", "getPlanIds", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CancelPlansResult extends UIState {
            public static final int $stable = 8;
            private final boolean isAnyPartyMemberUnselected;

            @NotNull
            private final List<String> planIds;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CancelPlansResult(@NotNull List<String> list, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "planIds");
                this.planIds = list;
                this.isAnyPartyMemberUnselected = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CancelPlansResult copy$default(CancelPlansResult cancelPlansResult, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = cancelPlansResult.planIds;
                }
                if ((i & 2) != 0) {
                    z = cancelPlansResult.isAnyPartyMemberUnselected;
                }
                return cancelPlansResult.copy(list, z);
            }

            @NotNull
            public final List<String> component1() {
                return this.planIds;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            @NotNull
            public final CancelPlansResult copy(@NotNull List<String> planIds, boolean isAnyPartyMemberUnselected) {
                Intrinsics.checkNotNullParameter(planIds, "planIds");
                return new CancelPlansResult(planIds, isAnyPartyMemberUnselected);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CancelPlansResult)) {
                    return false;
                }
                CancelPlansResult cancelPlansResult = (CancelPlansResult) other;
                return Intrinsics.areEqual(this.planIds, cancelPlansResult.planIds) && this.isAnyPartyMemberUnselected == cancelPlansResult.isAnyPartyMemberUnselected;
            }

            @NotNull
            public final List<String> getPlanIds() {
                return this.planIds;
            }

            public int hashCode() {
                return (this.planIds.hashCode() * 31) + Boolean.hashCode(this.isAnyPartyMemberUnselected);
            }

            public final boolean isAnyPartyMemberUnselected() {
                return this.isAnyPartyMemberUnselected;
            }

            @NotNull
            public String toString() {
                return "CancelPlansResult(planIds=" + this.planIds + ", isAnyPartyMemberUnselected=" + this.isAnyPartyMemberUnselected + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$DismissLoader;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "<init>", "()V", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissLoader extends UIState {
            public static final int $stable = 0;

            @NotNull
            public static final DismissLoader INSTANCE = new DismissLoader();

            private DismissLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$GuestSelected;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isCancelButtonEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityFocusId", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityMessage", "<init>", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getAccessibilityFocusId", "()Ljava/lang/String;", "getAccessibilityMessage", "component1", "component2", "component3", "component4", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityFocusId;

            @NotNull
            private final String accessibilityMessage;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GuestSelected(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(str2, "accessibilityMessage");
                this.viewTypes = list;
                this.isCancelButtonEnabled = z;
                this.accessibilityFocusId = str;
                this.accessibilityMessage = str2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GuestSelected copy$default(GuestSelected guestSelected, List list, boolean z, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = guestSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = guestSelected.isCancelButtonEnabled;
                }
                if ((i & 4) != 0) {
                    str = guestSelected.accessibilityFocusId;
                }
                if ((i & 8) != 0) {
                    str2 = guestSelected.accessibilityMessage;
                }
                return guestSelected.copy(list, z, str, str2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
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
            public final GuestSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isCancelButtonEnabled, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
                Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
                return new GuestSelected(viewTypes, isCancelButtonEnabled, accessibilityFocusId, accessibilityMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestSelected)) {
                    return false;
                }
                GuestSelected guestSelected = (GuestSelected) other;
                return Intrinsics.areEqual(this.viewTypes, guestSelected.viewTypes) && this.isCancelButtonEnabled == guestSelected.isCancelButtonEnabled && Intrinsics.areEqual(this.accessibilityFocusId, guestSelected.accessibilityFocusId) && Intrinsics.areEqual(this.accessibilityMessage, guestSelected.accessibilityMessage);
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
                return (((((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31) + this.accessibilityFocusId.hashCode()) * 31) + this.accessibilityMessage.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "GuestSelected(viewTypes=" + this.viewTypes + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", accessibilityFocusId=" + this.accessibilityFocusId + ", accessibilityMessage=" + this.accessibilityMessage + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Loading;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$ResumeScreenState;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "isCancelButtonEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "getViewTypes", "()Ljava/util/List;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ResumeScreenState extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility continueButtonText;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final TextWithAccessibility screenTitle;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResumeScreenState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "continueButtonText");
                this.viewTypes = list;
                this.screenTitle = textWithAccessibility;
                this.continueButtonText = textWithAccessibility2;
                this.isCancelButtonEnabled = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ResumeScreenState copy$default(ResumeScreenState resumeScreenState, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resumeScreenState.viewTypes;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = resumeScreenState.screenTitle;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = resumeScreenState.continueButtonText;
                }
                if ((i & 8) != 0) {
                    z = resumeScreenState.isCancelButtonEnabled;
                }
                return resumeScreenState.copy(list, textWithAccessibility, textWithAccessibility2, z);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getScreenTitle() {
                return this.screenTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getContinueButtonText() {
                return this.continueButtonText;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public final ResumeScreenState copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, @NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility continueButtonText, boolean isCancelButtonEnabled) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
                Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
                return new ResumeScreenState(viewTypes, screenTitle, continueButtonText, isCancelButtonEnabled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResumeScreenState)) {
                    return false;
                }
                ResumeScreenState resumeScreenState = (ResumeScreenState) other;
                return Intrinsics.areEqual(this.viewTypes, resumeScreenState.viewTypes) && Intrinsics.areEqual(this.screenTitle, resumeScreenState.screenTitle) && Intrinsics.areEqual(this.continueButtonText, resumeScreenState.continueButtonText) && this.isCancelButtonEnabled == resumeScreenState.isCancelButtonEnabled;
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
                return (((((this.viewTypes.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.continueButtonText.hashCode()) * 31) + Boolean.hashCode(this.isCancelButtonEnabled);
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "ResumeScreenState(viewTypes=" + this.viewTypes + ", screenTitle=" + this.screenTitle + ", continueButtonText=" + this.continueButtonText + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$ScreenContentObtained;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButtonText", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButtonText", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$SelectAllSelected;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "viewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "isCancelButtonEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "accessibilityText", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/util/List;ZLjava/lang/String;)V", "getViewTypes", "()Ljava/util/List;", "()Z", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectAllSelected extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final String accessibilityText;
            private final boolean isCancelButtonEnabled;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectAllSelected(@NotNull List<? extends MADiffUtilAdapterItem> list, boolean z, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                Intrinsics.checkNotNullParameter(str, "accessibilityText");
                this.viewTypes = list;
                this.isCancelButtonEnabled = z;
                this.accessibilityText = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SelectAllSelected copy$default(SelectAllSelected selectAllSelected, List list, boolean z, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = selectAllSelected.viewTypes;
                }
                if ((i & 2) != 0) {
                    z = selectAllSelected.isCancelButtonEnabled;
                }
                if ((i & 4) != 0) {
                    str = selectAllSelected.accessibilityText;
                }
                return selectAllSelected.copy(list, z, str);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibilityText() {
                return this.accessibilityText;
            }

            @NotNull
            public final SelectAllSelected copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes, boolean isCancelButtonEnabled, @NotNull String accessibilityText) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
                return new SelectAllSelected(viewTypes, isCancelButtonEnabled, accessibilityText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SelectAllSelected)) {
                    return false;
                }
                SelectAllSelected selectAllSelected = (SelectAllSelected) other;
                return Intrinsics.areEqual(this.viewTypes, selectAllSelected.viewTypes) && this.isCancelButtonEnabled == selectAllSelected.isCancelButtonEnabled && Intrinsics.areEqual(this.accessibilityText, selectAllSelected.accessibilityText);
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
                return (((this.viewTypes.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31) + this.accessibilityText.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "SelectAllSelected(viewTypes=" + this.viewTypes + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", accessibilityText=" + this.accessibilityText + ")";
            }
        }

        public /* synthetic */ UIState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UIState() {
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState$Error;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$UIState;", "error", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "isCancelButtonEnabled", _UrlKt.FRAGMENT_ENCODE_SET, "throwable", _UrlKt.FRAGMENT_ENCODE_SET, "goBackOnDismiss", "loaderConfig", "Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "retryTask", "Lkotlin/Function0;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;ZLjava/lang/Throwable;ZLcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "()Z", "getThrowable", "()Ljava/lang/Throwable;", "getGoBackOnDismiss", "getLoaderConfig", "()Lcom/disney/wdpro/ma/das/ui/common/models/DasFullScreenLoaderConfig;", "getRetryTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UIState {
            public static final int $stable = 8;

            @NotNull
            private final DasErrors error;
            private final boolean goBackOnDismiss;
            private final boolean isCancelButtonEnabled;

            @Nullable
            private final DasFullScreenLoaderConfig loaderConfig;

            @NotNull
            private final Function0<Unit> retryTask;

            @Nullable
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull DasErrors dasErrors, boolean z, @Nullable Throwable th, boolean z2, @Nullable DasFullScreenLoaderConfig dasFullScreenLoaderConfig, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(dasErrors, "error");
                Intrinsics.checkNotNullParameter(function0, "retryTask");
                this.error = dasErrors;
                this.isCancelButtonEnabled = z;
                this.throwable = th;
                this.goBackOnDismiss = z2;
                this.loaderConfig = dasFullScreenLoaderConfig;
                this.retryTask = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, DasErrors dasErrors, boolean z, Throwable th, boolean z2, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    dasErrors = error.error;
                }
                if ((i & 2) != 0) {
                    z = error.isCancelButtonEnabled;
                }
                if ((i & 4) != 0) {
                    th = error.throwable;
                }
                if ((i & 8) != 0) {
                    z2 = error.goBackOnDismiss;
                }
                if ((i & 16) != 0) {
                    dasFullScreenLoaderConfig = error.loaderConfig;
                }
                if ((i & 32) != 0) {
                    function0 = error.retryTask;
                }
                DasFullScreenLoaderConfig dasFullScreenLoaderConfig2 = dasFullScreenLoaderConfig;
                Function0 function1 = function0;
                return error.copy(dasErrors, z, th, z2, dasFullScreenLoaderConfig2, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DasErrors getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.retryTask;
            }

            @NotNull
            public final Error copy(@NotNull DasErrors error, boolean isCancelButtonEnabled, @Nullable Throwable throwable, boolean goBackOnDismiss, @Nullable DasFullScreenLoaderConfig loaderConfig, @NotNull Function0<Unit> retryTask) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(retryTask, "retryTask");
                return new Error(error, isCancelButtonEnabled, throwable, goBackOnDismiss, loaderConfig, retryTask);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.error, error.error) && this.isCancelButtonEnabled == error.isCancelButtonEnabled && Intrinsics.areEqual(this.throwable, error.throwable) && this.goBackOnDismiss == error.goBackOnDismiss && Intrinsics.areEqual(this.loaderConfig, error.loaderConfig) && Intrinsics.areEqual(this.retryTask, error.retryTask);
            }

            @NotNull
            public final DasErrors getError() {
                return this.error;
            }

            public final boolean getGoBackOnDismiss() {
                return this.goBackOnDismiss;
            }

            @Nullable
            public final DasFullScreenLoaderConfig getLoaderConfig() {
                return this.loaderConfig;
            }

            @NotNull
            public final Function0<Unit> getRetryTask() {
                return this.retryTask;
            }

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                int iHashCode = ((this.error.hashCode() * 31) + Boolean.hashCode(this.isCancelButtonEnabled)) * 31;
                Throwable th = this.throwable;
                int iHashCode2 = (((iHashCode + (th == null ? 0 : th.hashCode())) * 31) + Boolean.hashCode(this.goBackOnDismiss)) * 31;
                DasFullScreenLoaderConfig dasFullScreenLoaderConfig = this.loaderConfig;
                return ((iHashCode2 + (dasFullScreenLoaderConfig != null ? dasFullScreenLoaderConfig.hashCode() : 0)) * 31) + this.retryTask.hashCode();
            }

            public final boolean isCancelButtonEnabled() {
                return this.isCancelButtonEnabled;
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", isCancelButtonEnabled=" + this.isCancelButtonEnabled + ", throwable=" + this.throwable + ", goBackOnDismiss=" + this.goBackOnDismiss + ", loaderConfig=" + this.loaderConfig + ", retryTask=" + this.retryTask + ")";
            }

            public /* synthetic */ Error(DasErrors dasErrors, boolean z, Throwable th, boolean z2, DasFullScreenLoaderConfig dasFullScreenLoaderConfig, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(dasErrors, z, (i & 4) != 0 ? null : th, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? null : dasFullScreenLoaderConfig, (i & 32) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.n
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                } : function0);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$cancelPlan$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$cancelPlan$1", f = "DasCancelPartyViewModel.kt", i = {0, 0, 0, 0}, l = {252}, m = "invokeSuspend", n = {"crashHelper$iv", "planIds", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-DasCancelPartyViewModel$cancelPlan$1$1"}, s = {"L$0", "L$2", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDasCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$cancelPlan$1\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,482:1\n59#2,2:483\n61#2,3:493\n1563#3:485\n1634#3,3:486\n62#4,2:489\n71#4,2:491\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$cancelPlan$1\n*L\n249#1:483,2\n249#1:493,3\n251#1:485\n251#1:486,3\n253#1:489,2\n259#1:491,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasCancelPartyViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.analytics.o oVar;
            DasCancelPartyViewModel dasCancelPartyViewModel;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    oVar = DasCancelPartyViewModel.this.crashHelper;
                    dasCancelPartyViewModel = DasCancelPartyViewModel.this;
                    r0 r0Var = dasCancelPartyViewModel.stateLiveData;
                    DasCancelPartyScreenContent dasCancelPartyScreenContent = dasCancelPartyViewModel.screenContent;
                    if (dasCancelPartyScreenContent == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        dasCancelPartyScreenContent = null;
                    }
                    r0Var.setValue(new UIState.Loading(dasCancelPartyViewModel.cancellingLoaderConfig(dasCancelPartyScreenContent)));
                    Set<DasCancelPartyUIModel> selectedParty = dasCancelPartyViewModel.partyManager.getSelectedParty();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
                    Iterator<T> it = selectedParty.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((DasCancelPartyUIModel) it.next()).getPlanId());
                    }
                    CancelPlansRepository cancelPlansRepository = dasCancelPartyViewModel.cancelPlansRepository;
                    this.L$0 = oVar;
                    this.L$1 = dasCancelPartyViewModel;
                    this.L$2 = arrayList;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = cancelPlansRepository.cancelPlans(arrayList, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = arrayList;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.L$2;
                    dasCancelPartyViewModel = (DasCancelPartyViewModel) this.L$1;
                    oVar = (com.disney.wdpro.analytics.o) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Result.Success success = (Result) obj;
                if (success instanceof Result.Success) {
                    dasCancelPartyViewModel.entitlementRepository.invalidateCache();
                    dasCancelPartyViewModel.stateLiveData.setValue(new UIState.CancelPlansResult(list, true ^ dasCancelPartyViewModel.partyManager.getUnSelectedParty().isEmpty()));
                }
                if (success instanceof Result.Failure) {
                    Exception exception = ((Result.Failure) success).getException();
                    dasCancelPartyViewModel.crashHelper.recordHandledException(new Exception(exception));
                    dasCancelPartyViewModel.stateLiveData.setValue(dasCancelPartyViewModel.cancelFailureError(exception));
                }
                new Result.Success(success);
            } catch (Exception e) {
                oVar.recordHandledException(e);
                new Result.Failure(e);
            }
            DasCancelPartyViewModel.this.analyticsHelper.trackActionContinue(DasCancelPartyViewModel.this.partyManager.getUnSelectedParty().size());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$loadVasBookingDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$loadVasBookingDetail$1", f = "DasCancelPartyViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {315, 316}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-DasCancelPartyViewModel$loadVasBookingDetail$1$1", "crashHelper$iv", "result", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-DasCancelPartyViewModel$loadVasBookingDetail$1$1"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDasCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$loadVasBookingDetail$1\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n*L\n1#1,482:1\n59#2,5:483\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$loadVasBookingDetail$1\n*L\n314#1:483,5\n*E\n"})
    static final class C00211 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookingId;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00211(String str, Continuation<? super C00211> continuation) {
            super(2, continuation);
            this.$bookingId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(DasCancelPartyViewModel dasCancelPartyViewModel, String str) {
            dasCancelPartyViewModel.retryVasBookingDetail(str);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasCancelPartyViewModel.this.new C00211(this.$bookingId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:26:0x0072 A[Catch: Exception -> 0x0093, TryCatch #2 {Exception -> 0x0093, blocks: (B:24:0x006c, B:26:0x0072, B:31:0x0099, B:33:0x009d, B:37:0x00bf, B:38:0x00c4, B:20:0x0052), top: B:46:0x0052 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: Exception -> 0x0093, TryCatch #2 {Exception -> 0x0093, blocks: (B:24:0x006c, B:26:0x0072, B:31:0x0099, B:33:0x009d, B:37:0x00bf, B:38:0x00c4, B:20:0x0052), top: B:46:0x0052 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: Exception -> 0x0093, TRY_LEAVE, TryCatch #2 {Exception -> 0x0093, blocks: (B:24:0x006c, B:26:0x0072, B:31:0x0099, B:33:0x009d, B:37:0x00bf, B:38:0x00c4, B:20:0x0052), top: B:46:0x0052 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00bf A[Catch: Exception -> 0x0093, TRY_ENTER, TryCatch #2 {Exception -> 0x0093, blocks: (B:24:0x006c, B:26:0x0072, B:31:0x0099, B:33:0x009d, B:37:0x00bf, B:38:0x00c4, B:20:0x0052), top: B:46:0x0052 }] */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
        
            if (r7.onVasBookingDetailReceived(r4, r14) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.analytics.o oVar;
            DasCancelPartyViewModel dasCancelPartyViewModel;
            final String str;
            Exception exc;
            com.disney.wdpro.analytics.o oVar2;
            int i;
            Object entitlementDetail;
            int i2;
            final DasCancelPartyViewModel dasCancelPartyViewModel2;
            Result.Success success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                oVar = DasCancelPartyViewModel.this.crashHelper;
                dasCancelPartyViewModel = DasCancelPartyViewModel.this;
                str = this.$bookingId;
                try {
                    DasEntitlementDetailRepository dasEntitlementDetailRepository = dasCancelPartyViewModel.entitlementDetailRepository;
                    this.L$0 = oVar;
                    this.L$1 = dasCancelPartyViewModel;
                    this.L$2 = str;
                    i = 0;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    entitlementDetail = dasEntitlementDetailRepository.getEntitlementDetail(str, this);
                    if (entitlementDetail != coroutine_suspended) {
                        i2 = 0;
                        dasCancelPartyViewModel2 = dasCancelPartyViewModel;
                        success = (Result) entitlementDetail;
                        if (success instanceof Result.Success) {
                            DasEntitlementDetail dasEntitlementDetail = (DasEntitlementDetail) success.getData();
                            this.L$0 = oVar;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                            this.L$2 = null;
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.label = 2;
                        } else {
                            if (success instanceof Result.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            dasCancelPartyViewModel2.stateLiveData.setValue(DasCancelPartyViewModel.loadFailureError$default(dasCancelPartyViewModel2, ((Result.Failure) success).getException(), false, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.o
                                public final Object invoke() {
                                    return DasCancelPartyViewModel.C00211.invokeSuspend$lambda$0$0(dasCancelPartyViewModel2, str);
                                }
                            }, 2, null));
                        }
                        oVar2 = oVar;
                        new Result.Success(Unit.INSTANCE);
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    exc = e;
                    oVar2 = oVar;
                    oVar2.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            } else if (i3 == 1) {
                int i4 = this.I$1;
                i2 = this.I$0;
                str = (String) this.L$2;
                dasCancelPartyViewModel = (DasCancelPartyViewModel) this.L$1;
                com.disney.wdpro.analytics.o oVar3 = (com.disney.wdpro.analytics.o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    entitlementDetail = obj;
                    oVar = oVar3;
                    i = i4;
                    dasCancelPartyViewModel2 = dasCancelPartyViewModel;
                    success = (Result) entitlementDetail;
                    if (success instanceof Result.Success) {
                        DasEntitlementDetail dasEntitlementDetail2 = (DasEntitlementDetail) success.getData();
                        this.L$0 = oVar;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$2 = null;
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.label = 2;
                    } else {
                        if (success instanceof Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        dasCancelPartyViewModel2.stateLiveData.setValue(DasCancelPartyViewModel.loadFailureError$default(dasCancelPartyViewModel2, ((Result.Failure) success).getException(), false, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.o
                            public final Object invoke() {
                                return DasCancelPartyViewModel.C00211.invokeSuspend$lambda$0$0(dasCancelPartyViewModel2, str);
                            }
                        }, 2, null));
                    }
                    oVar2 = oVar;
                    new Result.Success(Unit.INSTANCE);
                } catch (Exception e2) {
                    exc = e2;
                    oVar2 = oVar3;
                    oVar2.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar2 = (com.disney.wdpro.analytics.o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    new Result.Success(Unit.INSTANCE);
                } catch (Exception e3) {
                    exc = e3;
                    oVar2.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$onVasBookingDetailReceived$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel", f = "DasCancelPartyViewModel.kt", i = {0}, l = {336}, m = "onVasBookingDetailReceived", n = {"detail"}, s = {"L$0"}, v = 1)
    static final class C00221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00221(Continuation<? super C00221> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasCancelPartyViewModel.this.onVasBookingDetailReceived(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$retrieveItineraryEntitlementDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$retrieveItineraryEntitlementDetails$1", f = "DasCancelPartyViewModel.kt", i = {0, 0, 0}, l = {301}, m = "invokeSuspend", n = {"crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-DasCancelPartyViewModel$retrieveItineraryEntitlementDetails$1$1"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDasCancelPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$retrieveItineraryEntitlementDetails$1\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,482:1\n59#2,2:483\n61#2,3:489\n62#3,2:485\n71#3,2:487\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyViewModel.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyViewModel$retrieveItineraryEntitlementDetails$1\n*L\n300#1:483,2\n300#1:489,3\n302#1:485,2\n304#1:487,2\n*E\n"})
    static final class C00231 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<MAEntitlementDetails, Unit> $onSuccessTask;
        final /* synthetic */ String $planId;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00231(String str, Function1<? super MAEntitlementDetails, Unit> function1, Continuation<? super C00231> continuation) {
            super(2, continuation);
            this.$planId = str;
            this.$onSuccessTask = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1$0(DasCancelPartyViewModel dasCancelPartyViewModel, String str) {
            dasCancelPartyViewModel.retryItineraryEntitlementDetails(str);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DasCancelPartyViewModel.this.new C00231(this.$planId, this.$onSuccessTask, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Exception exc;
            com.disney.wdpro.analytics.o oVar;
            final DasCancelPartyViewModel dasCancelPartyViewModel;
            final String str;
            Function1<MAEntitlementDetails, Unit> function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.analytics.o oVar2 = DasCancelPartyViewModel.this.crashHelper;
                DasCancelPartyViewModel dasCancelPartyViewModel2 = DasCancelPartyViewModel.this;
                String str2 = this.$planId;
                Function1<MAEntitlementDetails, Unit> function2 = this.$onSuccessTask;
                try {
                    MADetailsEntitlementRepository mADetailsEntitlementRepository = dasCancelPartyViewModel2.entitlementRepository;
                    this.L$0 = oVar2;
                    this.L$1 = dasCancelPartyViewModel2;
                    this.L$2 = str2;
                    this.L$3 = function2;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 1;
                    Object entitlementDetails = mADetailsEntitlementRepository.getEntitlementDetails(str2, this);
                    if (entitlementDetails == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = entitlementDetails;
                    oVar = oVar2;
                    dasCancelPartyViewModel = dasCancelPartyViewModel2;
                    str = str2;
                    function1 = function2;
                } catch (Exception e) {
                    exc = e;
                    oVar = oVar2;
                    oVar.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.L$3;
                str = (String) this.L$2;
                dasCancelPartyViewModel = (DasCancelPartyViewModel) this.L$1;
                oVar = (com.disney.wdpro.analytics.o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    exc = e2;
                    oVar.recordHandledException(exc);
                    new Result.Failure(exc);
                }
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                function1.invoke((MAEntitlementDetails) success.getData());
            }
            if (success instanceof Result.Failure) {
                dasCancelPartyViewModel.stateLiveData.setValue(DasCancelPartyViewModel.loadFailureError$default(dasCancelPartyViewModel, ((Result.Failure) success).getException(), false, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.p
                    public final Object invoke() {
                        return DasCancelPartyViewModel.C00231.invokeSuspend$lambda$0$1$0(dasCancelPartyViewModel, str);
                    }
                }, 2, null));
            }
            new Result.Success(success);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$retryItineraryEntitlementDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C00241 extends FunctionReferenceImpl implements Function1<MAEntitlementDetails, Unit> {
        C00241(Object obj) {
            super(1, obj, DasCancelPartyViewModel.class, "onItineraryEntitlementLoaded", "onItineraryEntitlementLoaded(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((MAEntitlementDetails) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(MAEntitlementDetails mAEntitlementDetails) {
            Intrinsics.checkNotNullParameter(mAEntitlementDetails, "p0");
            ((DasCancelPartyViewModel) ((CallableReference) this).receiver).onItineraryEntitlementLoaded(mAEntitlementDetails);
        }
    }

    @Inject
    public DasCancelPartyViewModel(@NotNull DasCancelPartyViewTypeFactory dasCancelPartyViewTypeFactory, @NotNull DasCancelPartyScreenContentRepository dasCancelPartyScreenContentRepository, @NotNull oo.m mVar, @NotNull HkdlDasFacilityLookup hkdlDasFacilityLookup, @NotNull DasCancelPartyManager dasCancelPartyManager, @NotNull MADetailsEntitlementRepository mADetailsEntitlementRepository, @NotNull DasEntitlementDetailRepository dasEntitlementDetailRepository, @NotNull CancelPlansRepository cancelPlansRepository, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull DasGuestAccountTypeHelper dasGuestAccountTypeHelper, @NotNull DasGuestNameFormatter dasGuestNameFormatter, @NotNull DasGuestImageAssetHelper dasGuestImageAssetHelper, @NotNull MAPartySelectionAccessibilityManager mAPartySelectionAccessibilityManager, @NotNull MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper, @NotNull DasPartyCancelAnalyticsHelper dasPartyCancelAnalyticsHelper, @NotNull DasCancelPartyScreenConfig dasCancelPartyScreenConfig, @NotNull DasDestination dasDestination, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(dasCancelPartyViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(dasCancelPartyScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(hkdlDasFacilityLookup, "hkdlDasFacilityLookup");
        Intrinsics.checkNotNullParameter(dasCancelPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(mADetailsEntitlementRepository, "entitlementRepository");
        Intrinsics.checkNotNullParameter(dasEntitlementDetailRepository, "entitlementDetailRepository");
        Intrinsics.checkNotNullParameter(cancelPlansRepository, "cancelPlansRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasGuestAccountTypeHelper, "accountTypeHelper");
        Intrinsics.checkNotNullParameter(dasGuestNameFormatter, "nameFormatter");
        Intrinsics.checkNotNullParameter(dasGuestImageAssetHelper, "guestImageAssetHelper");
        Intrinsics.checkNotNullParameter(mAPartySelectionAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(mAAccessibilityPartyMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(dasPartyCancelAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dasCancelPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        this.viewTypeFactory = dasCancelPartyViewTypeFactory;
        this.screenContentRepository = dasCancelPartyScreenContentRepository;
        this.facilityRepository = mVar;
        this.hkdlDasFacilityLookup = hkdlDasFacilityLookup;
        this.partyManager = dasCancelPartyManager;
        this.entitlementRepository = mADetailsEntitlementRepository;
        this.entitlementDetailRepository = dasEntitlementDetailRepository;
        this.cancelPlansRepository = cancelPlansRepository;
        this.crashHelper = oVar;
        this.accountTypeHelper = dasGuestAccountTypeHelper;
        this.nameFormatter = dasGuestNameFormatter;
        this.guestImageAssetHelper = dasGuestImageAssetHelper;
        this.accessibilityManager = mAPartySelectionAccessibilityManager;
        this.accessibilityMessageHelper = mAAccessibilityPartyMessageHelper;
        this.analyticsHelper = dasPartyCancelAnalyticsHelper;
        this.screenConfig = dasCancelPartyScreenConfig;
        this.dasDestination = dasDestination;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.stateLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIState.Error cancelFailureError(Throwable throwable) {
        DasErrors.CancelEntitlementsFailure cancelEntitlementsFailure = new DasErrors.CancelEntitlementsFailure(true, throwable);
        boolean zHasSelectedGuests = this.partyManager.hasSelectedGuests();
        DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
        if (dasCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasCancelPartyScreenContent = null;
        }
        return new UIState.Error(cancelEntitlementsFailure, zHasSelectedGuests, throwable, false, cancellingLoaderConfig(dasCancelPartyScreenContent), new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.m
            public final Object invoke() {
                return DasCancelPartyViewModel.cancelFailureError$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelFailureError$lambda$0(DasCancelPartyViewModel dasCancelPartyViewModel) {
        dasCancelPartyViewModel.cancelPlan();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DasFullScreenLoaderConfig cancellingLoaderConfig(DasCancelPartyScreenContent content) {
        return new DasFullScreenLoaderConfig(true, content.getLoaderText().getText(), R.style.DasOnlyFadeOutAnimation);
    }

    private final List<MADiffUtilAdapterItem> getViewTypes() {
        DasCancelPartyViewTypeFactory dasCancelPartyViewTypeFactory = this.viewTypeFactory;
        DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
        TextWithAccessibility textWithAccessibility = null;
        if (dasCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasCancelPartyScreenContent = null;
        }
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        return dasCancelPartyViewTypeFactory.getViewTypes(dasCancelPartyScreenContent, textWithAccessibility, this.partyManager.getSelectedParty(), this.partyManager.getUnSelectedParty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initFlow$lambda$0(DasCancelPartyViewModel dasCancelPartyViewModel, String str, DasCancelPartyScreenContent dasCancelPartyScreenContent) {
        Intrinsics.checkNotNullParameter(dasCancelPartyScreenContent, "content");
        dasCancelPartyViewModel.screenContent = dasCancelPartyScreenContent;
        dasCancelPartyViewModel.stateLiveData.setValue(new UIState.ScreenContentObtained(dasCancelPartyScreenContent.getPageTitle(), dasCancelPartyScreenContent.getContinueCTA(), dasCancelPartyViewModel.loadingLoaderConfig()));
        if (dasCancelPartyViewModel.usesVasBookingDetail()) {
            dasCancelPartyViewModel.loadVasBookingDetail(str);
        } else {
            dasCancelPartyViewModel.retrieveItineraryEntitlementDetails(str, new DasCancelPartyViewModel$initFlow$1$1(dasCancelPartyViewModel));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initFlow$lambda$1(final DasCancelPartyViewModel dasCancelPartyViewModel, final DasCancelPartyNavData dasCancelPartyNavData, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "failure");
        dasCancelPartyViewModel.stateLiveData.setValue(dasCancelPartyViewModel.loadFailureError(th, !(th instanceof MagicAccessDocumentFieldsNotFoundException), new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.h
            public final Object invoke() {
                return DasCancelPartyViewModel.initFlow$lambda$1$0(this.a, dasCancelPartyNavData);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initFlow$lambda$1$0(DasCancelPartyViewModel dasCancelPartyViewModel, DasCancelPartyNavData dasCancelPartyNavData) {
        dasCancelPartyViewModel.initFlow(dasCancelPartyNavData);
        return Unit.INSTANCE;
    }

    private final UIState.Error loadFailureError(Throwable throwable, boolean retryable, final Function0<Unit> retryTask) {
        return new UIState.Error(new DasErrors.General(retryable, throwable), false, throwable, false, this.screenContent != null ? loadingLoaderConfig() : null, new Function0() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.k
            public final Object invoke() {
                return DasCancelPartyViewModel.loadFailureError$lambda$0(this.a, retryTask);
            }
        }, 8, null);
    }

    static /* synthetic */ UIState.Error loadFailureError$default(DasCancelPartyViewModel dasCancelPartyViewModel, Throwable th, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return dasCancelPartyViewModel.loadFailureError(th, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadFailureError$lambda$0(DasCancelPartyViewModel dasCancelPartyViewModel, Function0 function0) {
        kotlinx.coroutines.i.d(s1.a(dasCancelPartyViewModel), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new DasCancelPartyViewModel$loadFailureError$1$1(function0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final f2 loadVasBookingDetail(String bookingId) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00211(bookingId, null), 3, (Object) null);
    }

    private final DasFullScreenLoaderConfig loadingLoaderConfig() {
        return new DasFullScreenLoaderConfig(true, _UrlKt.FRAGMENT_ENCODE_SET, R.style.DasOnlyFadeOutAnimation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<DasCancelPartyUIModel> mapToUiModel(List<MAEntitlementGuestDetails> list, boolean z) throws NoWhenBranchMatchedException {
        List<MAEntitlementGuestDetails> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (MAEntitlementGuestDetails mAEntitlementGuestDetails : list2) {
            MAImageCropStrategy mAImageCropStrategy = z ? MAImageCropStrategy.NONE : MAImageCropStrategy.CIRCULAR;
            String guestId = mAEntitlementGuestDetails.getGuestId();
            String planId = mAEntitlementGuestDetails.getPlanId();
            if (planId == null) {
                planId = _UrlKt.FRAGMENT_ENCODE_SET;
            }
            String str = planId;
            MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(mAEntitlementGuestDetails.getAvatarImage(), mAImageCropStrategy);
            DasGuestNameFormatter dasGuestNameFormatter = this.nameFormatter;
            String guestId2 = mAEntitlementGuestDetails.getGuestId();
            DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
            DasGuestModel.AdmissionType admissionType = null;
            if (dasCancelPartyScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasCancelPartyScreenContent = null;
            }
            String requiredGuestQualifier = dasCancelPartyScreenContent.getRequiredGuestQualifier();
            DasCancelPartyScreenContent dasCancelPartyScreenContent2 = this.screenContent;
            if (dasCancelPartyScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasCancelPartyScreenContent2 = null;
            }
            DasGuestQualifierContent dasGuestQualifierContent = new DasGuestQualifierContent(requiredGuestQualifier, dasCancelPartyScreenContent2.getCurrentUserSuffix());
            String firstName = mAEntitlementGuestDetails.getFirstName();
            String lastName = mAEntitlementGuestDetails.getLastName();
            Boolean active = mAEntitlementGuestDetails.getActive();
            Boolean boolValueOf = Boolean.valueOf(mAEntitlementGuestDetails.isOwner());
            boolean zIsDLR = this.maParkAppConfiguration.isDLR();
            DasCancelPartyScreenContent dasCancelPartyScreenContent3 = this.screenContent;
            if (dasCancelPartyScreenContent3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasCancelPartyScreenContent3 = null;
            }
            String fullName = dasGuestNameFormatter.formatFullName(z, guestId2, dasGuestQualifierContent, firstName, lastName, active, boolValueOf, zIsDLR, dasCancelPartyScreenContent3.getIdEndingInText().getText());
            String firstName2 = mAEntitlementGuestDetails.getFirstName();
            String lastName2 = mAEntitlementGuestDetails.getLastName();
            DasGuestAccountType accountType = this.accountTypeHelper.getAccountType(mAEntitlementGuestDetails.getActive(), mAEntitlementGuestDetails.getMepSerialNumber());
            boolean zIsOwner = mAEntitlementGuestDetails.isOwner();
            MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = mAEntitlementGuestDetails.getGuestTicketType();
            if (guestTicketType != null) {
                admissionType = toAdmissionType(guestTicketType);
            }
            arrayList.add(new DasCancelPartyUIModel(guestId, false, str, mAImageAsset, fullName, firstName2, lastName2, accountType, zIsOwner, admissionType));
        }
        return arrayList;
    }

    private final List<DasCancelPartyUIModel> mapToVasUiModel(List<DasEntitlementDetailGuest> list, boolean z) {
        List<DasEntitlementDetailGuest> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DasEntitlementDetailGuest dasEntitlementDetailGuest : list2) {
            DasGuestModel.AdmissionType admissionType = dasEntitlementDetailGuest.getAdmissionType();
            DasPartyGuestSort.SortKey sortKeyKeyForEntitlementDetailGuest = DasPartyGuestSort.INSTANCE.keyForEntitlementDetailGuest(dasEntitlementDetailGuest);
            StringsKt.trim(dasEntitlementDetailGuest.getDisplayedText()).toString();
            String guestId = dasEntitlementDetailGuest.getGuestId();
            String guestEntitlementId = dasEntitlementDetailGuest.getGuestEntitlementId();
            if (guestEntitlementId == null) {
                guestEntitlementId = _UrlKt.FRAGMENT_ENCODE_SET;
            }
            String str = guestEntitlementId;
            MAAssetType guestAssetType = this.guestImageAssetHelper.getGuestAssetType((String) null, admissionType);
            DasGuestNameFormatter dasGuestNameFormatter = this.nameFormatter;
            DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
            if (dasCancelPartyScreenContent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasCancelPartyScreenContent = null;
            }
            String requiredGuestQualifier = dasCancelPartyScreenContent.getRequiredGuestQualifier();
            DasCancelPartyScreenContent dasCancelPartyScreenContent2 = this.screenContent;
            if (dasCancelPartyScreenContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                dasCancelPartyScreenContent2 = null;
            }
            DasGuestQualifierContent dasGuestQualifierContent = new DasGuestQualifierContent(requiredGuestQualifier, dasCancelPartyScreenContent2.getCurrentUserSuffix());
            String displayedText = dasEntitlementDetailGuest.getDisplayedText();
            Boolean bool = Boolean.FALSE;
            Boolean boolIsGWD = dasEntitlementDetailGuest.isGWD();
            Boolean bool2 = Boolean.TRUE;
            arrayList.add(new DasCancelPartyUIModel(guestId, false, str, guestAssetType, dasGuestNameFormatter.formatDisplayedText(dasGuestQualifierContent, displayedText, bool, Boolean.valueOf(Intrinsics.areEqual(boolIsGWD, bool2)), true), sortKeyKeyForEntitlementDetailGuest.getFirstName(), sortKeyKeyForEntitlementDetailGuest.getLastName(), this.accountTypeHelper.getAccountType(bool2, (String) null), Intrinsics.areEqual(dasEntitlementDetailGuest.isGWD(), bool2), admissionType));
        }
        return arrayList;
    }

    private final void onAllGuestDetailsReceived(List<MAEntitlementGuestDetails> guests) {
        this.partyManager.initPartyManager(mapToUiModel(CollectionsKt.sortedWith(guests, new Comparator() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DasCancelPartyViewModel.onAllGuestDetailsReceived$lambda$0((MAEntitlementGuestDetails) obj, (MAEntitlementGuestDetails) obj2);
            }
        }), this.screenConfig.getUsesAdmissionTypeIcons()));
        this.stateLiveData.setValue(new UIState.AllGuestRetrieved(getViewTypes(), this.accessibilityManager.getAccessibilityFocusId(), _UrlKt.FRAGMENT_ENCODE_SET));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onAllGuestDetailsReceived$lambda$0(MAEntitlementGuestDetails mAEntitlementGuestDetails, MAEntitlementGuestDetails mAEntitlementGuestDetails2) {
        DasPartyGuestSort dasPartyGuestSort = DasPartyGuestSort.INSTANCE;
        return dasPartyGuestSort.getComparator().compare(dasPartyGuestSort.keyForItineraryGuest(mAEntitlementGuestDetails.getGuestId(), mAEntitlementGuestDetails.getFirstName(), mAEntitlementGuestDetails.getLastName(), mAEntitlementGuestDetails.isOwner()), dasPartyGuestSort.keyForItineraryGuest(mAEntitlementGuestDetails2.getGuestId(), mAEntitlementGuestDetails2.getFirstName(), mAEntitlementGuestDetails2.getLastName(), mAEntitlementGuestDetails2.isOwner()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItineraryEntitlementLoaded(MAEntitlementDetails entitlementDetails) {
        String id;
        String name;
        Facility experienceFacility = entitlementDetails.getExperienceFacility();
        if (experienceFacility == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Itinerary entitlement is missing experience facility");
            this.crashHelper.recordHandledException(illegalStateException);
            this.stateLiveData.setValue(new UIState.Error(new DasErrors.General(false, illegalStateException), false, illegalStateException, false, null, null, 56, null));
            return;
        }
        String id2 = experienceFacility.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Regex regex = new Regex("[^0-9]");
        String str = _UrlKt.FRAGMENT_ENCODE_SET;
        String strReplace = regex.replace(id2, _UrlKt.FRAGMENT_ENCODE_SET);
        Facility facilityFindWithId = this.facilityRepository.findWithId(strReplace + ";entityType=" + experienceFacility.getType().getType());
        if (facilityFindWithId != null && (name = facilityFindWithId.getName()) != null) {
            str = name;
        }
        TextWithAccessibility textWithAccessibility = null;
        this.attractionName = new TextWithAccessibility(str, (String) null, 2, (DefaultConstructorMarker) null);
        DasPartyCancelAnalyticsHelper dasPartyCancelAnalyticsHelper = this.analyticsHelper;
        int size = entitlementDetails.getGuests().size();
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        String text = textWithAccessibility.getText();
        if (facilityFindWithId == null || (id = facilityFindWithId.getId()) == null) {
            id = experienceFacility.getId();
        }
        Intrinsics.checkNotNull(id);
        dasPartyCancelAnalyticsHelper.trackStateCancelSelectionScreenLoad(size, text, id);
        onAllGuestDetailsReceived(entitlementDetails.getGuests());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onVasBookingDetailReceived(DasEntitlementDetail dasEntitlementDetail, Continuation<? super Unit> continuation) {
        C00221 c00221;
        String name;
        String facilityId;
        if (continuation instanceof C00221) {
            c00221 = (C00221) continuation;
            int i = c00221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00221.label = i - Integer.MIN_VALUE;
            } else {
                c00221 = new C00221(continuation);
            }
        } else {
            c00221 = new C00221(continuation);
        }
        Object objResolve = c00221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objResolve);
            HkdlDasFacilityLookup hkdlDasFacilityLookup = this.hkdlDasFacilityLookup;
            String facilityId2 = dasEntitlementDetail.getFacilityId();
            c00221.L$0 = dasEntitlementDetail;
            c00221.label = 1;
            objResolve = hkdlDasFacilityLookup.resolve(facilityId2, c00221);
            if (objResolve == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dasEntitlementDetail = (DasEntitlementDetail) c00221.L$0;
            ResultKt.throwOnFailure(objResolve);
        }
        HkdlDasFacilityLookup.ResolvedFacility resolvedFacility = (HkdlDasFacilityLookup.ResolvedFacility) objResolve;
        TextWithAccessibility textWithAccessibility = null;
        MAFacility facility = resolvedFacility != null ? resolvedFacility.getFacility() : null;
        if (facility == null || (name = facility.getName()) == null) {
            name = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        this.attractionName = new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null);
        DasPartyCancelAnalyticsHelper dasPartyCancelAnalyticsHelper = this.analyticsHelper;
        int size = dasEntitlementDetail.getGuests().size();
        TextWithAccessibility textWithAccessibility2 = this.attractionName;
        if (textWithAccessibility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attractionName");
        } else {
            textWithAccessibility = textWithAccessibility2;
        }
        String text = textWithAccessibility.getText();
        if (facility == null || (facilityId = facility.getDbId()) == null) {
            facilityId = dasEntitlementDetail.getFacilityId();
        }
        dasPartyCancelAnalyticsHelper.trackStateCancelSelectionScreenLoad(size, text, facilityId);
        this.partyManager.initPartyManager(mapToVasUiModel(DasPartyGuestSort.INSTANCE.sortEntitlementDetailGuests(dasEntitlementDetail.getGuests()), this.screenConfig.getUsesAdmissionTypeIcons()));
        this.stateLiveData.setValue(new UIState.AllGuestRetrieved(getViewTypes(), this.accessibilityManager.getAccessibilityFocusId(), _UrlKt.FRAGMENT_ENCODE_SET));
        return Unit.INSTANCE;
    }

    private final f2 retrieveItineraryEntitlementDetails(String planId, Function1<? super MAEntitlementDetails, Unit> onSuccessTask) {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00231(planId, onSuccessTask, null), 3, (Object) null);
    }

    private final void retrieveScreenContent(Function1<? super DasCancelPartyScreenContent, Unit> onSuccess, Function1<? super Throwable, Unit> onFailure) {
        Result.Success screenContent = this.screenContentRepository.getScreenContent();
        if (screenContent instanceof Result.Success) {
            onSuccess.invoke((DasCancelPartyScreenContent) screenContent.getData());
        }
        if (screenContent instanceof Result.Failure) {
            onFailure.invoke(((Result.Failure) screenContent).getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryItineraryEntitlementDetails(String planId) {
        retrieveItineraryEntitlementDetails(planId, new C00241(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryVasBookingDetail(String bookingId) {
        loadVasBookingDetail(bookingId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DasGuestModel.AdmissionType toAdmissionType(MAEntitlementGuestDetails.MAEntitlementGuestTicketType mAEntitlementGuestTicketType) throws NoWhenBranchMatchedException {
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Ticket) {
            return DasGuestModel.AdmissionType.TICKET;
        }
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass) {
            return DasGuestModel.AdmissionType.PASS;
        }
        if (mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Special) {
            return DasGuestModel.AdmissionType.SPECIAL_EVENT;
        }
        if (!(mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Unknown)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Unknown Guest Ticket Type: " + mAEntitlementGuestTicketType.getId()));
        return null;
    }

    private final boolean usesVasBookingDetail() {
        return this.dasDestination == DasDestination.HKDL;
    }

    @NotNull
    public final f2 cancelPlan() {
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<UIState> getStateChanges() {
        return this.stateLiveData;
    }

    public final void initFlow(@NotNull final DasCancelPartyNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        final String planId = navData.getPlanId();
        retrieveScreenContent(new Function1() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.i
            public final Object invoke(Object obj) {
                return DasCancelPartyViewModel.initFlow$lambda$0(this.a, planId, (DasCancelPartyScreenContent) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.j
            public final Object invoke(Object obj) {
                return DasCancelPartyViewModel.initFlow$lambda$1(this.a, navData, (Throwable) obj);
            }
        });
    }

    public final void onResumeFlow() {
        r0<UIState> r0Var = this.stateLiveData;
        List<MADiffUtilAdapterItem> viewTypes = getViewTypes();
        DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
        DasCancelPartyScreenContent dasCancelPartyScreenContent2 = null;
        if (dasCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasCancelPartyScreenContent = null;
        }
        TextWithAccessibility pageTitle = dasCancelPartyScreenContent.getPageTitle();
        DasCancelPartyScreenContent dasCancelPartyScreenContent3 = this.screenContent;
        if (dasCancelPartyScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            dasCancelPartyScreenContent2 = dasCancelPartyScreenContent3;
        }
        r0Var.setValue(new UIState.ResumeScreenState(viewTypes, pageTitle, dasCancelPartyScreenContent2.getContinueCTA(), this.partyManager.hasSelectedGuests()));
    }

    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper = this.accessibilityMessageHelper;
        DasCancelPartyScreenContent dasCancelPartyScreenContent = this.screenContent;
        DasCancelPartyScreenContent dasCancelPartyScreenContent2 = null;
        if (dasCancelPartyScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            dasCancelPartyScreenContent = null;
        }
        String text = dasCancelPartyScreenContent.getSelectAllMessage().getText();
        DasCancelPartyScreenContent dasCancelPartyScreenContent3 = this.screenContent;
        if (dasCancelPartyScreenContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            dasCancelPartyScreenContent2 = dasCancelPartyScreenContent3;
        }
        this.stateLiveData.setValue(new UIState.SelectAllSelected(getViewTypes(), this.partyManager.hasSelectedGuests(), mAAccessibilityPartyMessageHelper.createSelectAllMessage(text, dasCancelPartyScreenContent2.getSelectAllMessage().getAccessibilityText(), isSelected)));
        this.analyticsHelper.trackActionSelectAllSelection(isSelected);
    }

    public final void selectGuest(@NotNull String guestId, boolean isSelected) {
        String guestRemovedAccessibilityAnnouncement;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        if (this.partyManager.isPrimaryGuest(guestId) && isSelected) {
            selectAll(isSelected);
        } else {
            DasCancelPartyUIModel guest = this.partyManager.getGuest(guestId);
            this.accessibilityManager.setNextGuestToFocus(guestId);
            this.partyManager.selectGuest(guestId, isSelected);
            DasCancelPartyScreenContent dasCancelPartyScreenContent = null;
            DasCancelPartyScreenContent dasCancelPartyScreenContent2 = this.screenContent;
            if (isSelected) {
                if (dasCancelPartyScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    dasCancelPartyScreenContent = dasCancelPartyScreenContent2;
                }
                guestRemovedAccessibilityAnnouncement = dasCancelPartyScreenContent.getGuestAddedAccessibilityAnnouncement();
            } else {
                if (dasCancelPartyScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    dasCancelPartyScreenContent = dasCancelPartyScreenContent2;
                }
                guestRemovedAccessibilityAnnouncement = dasCancelPartyScreenContent.getGuestRemovedAccessibilityAnnouncement();
            }
            this.stateLiveData.setValue(new UIState.GuestSelected(getViewTypes(), this.partyManager.hasSelectedGuests(), this.accessibilityManager.getAccessibilityFocusId(), this.accessibilityManager.getAccessibilityMessage(guest, guestRemovedAccessibilityAnnouncement)));
        }
        this.analyticsHelper.trackActionGuestSelection(isSelected);
    }
}
