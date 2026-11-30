package com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyBannerState;
import com.disney.wdpro.ma.orion.compose.ui.party.MAModifyYourPartyDialogState;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.model.OrionGeniePlusGuests;
import com.disney.wdpro.ma.orion.domain.repositories.order.OrderExpiredException;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderWithItemsInformation;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCase;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModelKt;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.party.common.MaxPartyState;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.analytics.OrionConfirmPartyGO2AnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyErrorBannerStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyDemographics;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionChangePartyGO2NavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0083\u0001\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020%2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J\u001c\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0004\b0\u00101J5\u00109\u001a\u00020%2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\f\u00107\u001a\b\u0012\u0004\u0012\u000206052\b\u00108\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020;2\f\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0002¢\u0006\u0004\b<\u0010=J;\u0010C\u001a\u00020%2\f\u00104\u001a\b\u0012\u0004\u0012\u00020>022\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>022\u0006\u0010@\u001a\u00020!2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020%H\u0002¢\u0006\u0004\bE\u0010-J\u000f\u0010F\u001a\u00020%H\u0002¢\u0006\u0004\bF\u0010-J1\u0010H\u001a\u00020%2\b\u00108\u001a\u0004\u0018\u00010#2\u0006\u00104\u001a\u00020A2\u0006\u0010?\u001a\u00020A2\u0006\u0010G\u001a\u00020AH\u0002¢\u0006\u0004\bH\u0010IJ\u0013\u0010L\u001a\u00020K*\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020%H\u0002¢\u0006\u0004\bN\u0010-J;\u0010S\u001a\u00020%2\b\u0010O\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u00020%0P2\u0010\b\u0002\u0010R\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010PH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020%2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020%2\u0006\u0010W\u001a\u00020AH\u0002¢\u0006\u0004\bX\u0010VJ\u000f\u0010Y\u001a\u00020%H\u0002¢\u0006\u0004\bY\u0010-J\u000f\u0010Z\u001a\u00020%H\u0002¢\u0006\u0004\bZ\u0010-J\u000f\u0010[\u001a\u00020%H\u0002¢\u0006\u0004\b[\u0010-J\u000f\u0010\\\u001a\u00020%H\u0002¢\u0006\u0004\b\\\u0010-J\u0013\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00070]¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020%2\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0015\u0010e\u001a\u00020%2\u0006\u0010d\u001a\u00020!¢\u0006\u0004\be\u0010+J\r\u0010f\u001a\u00020%¢\u0006\u0004\bf\u0010-J\r\u0010g\u001a\u00020!¢\u0006\u0004\bg\u0010hR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010iR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010jR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010kR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010lR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010mR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010nR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010oR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010pR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010qR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010rR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010sR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010tR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010uR\u0016\u0010v\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010xR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00070y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020}0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001d\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u001b\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020}0\u0082\u00018F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0080\u00010\u0082\u00018F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "contentRepository", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "screenFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "partyManager", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/OrionGeniePlusGuestsRepository;", "guestRepository", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "maxPartyLimiter", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionConfirmPartyGO2NavOutputs;", "navOutputs", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory;", "bannerStateFactory", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCase;", "orderInformationV2UseCase", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/analytics/OrionConfirmPartyGO2AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;", "orderDetailsUseCase", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/OrionGeniePlusGuestsRepository;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionConfirmPartyGO2NavOutputs;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCase;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/analytics/OrionConfirmPartyGO2AnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;)V", "", "isSelected", "", "guestId", "", "selectGuest", "(ZLjava/lang/String;)V", "getScreenState", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "selectAll", "(Z)V", "retrieveAllGuests", "()V", OrionDeepLinkConstants.ORDER_ID_KEY, "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "getSubTotalPriceFromOrderDetails", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "eligibleGuests", "Lcom/disney/wdpro/ma/support/core/result/Result$Success;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/model/OrionGeniePlusGuests;", "result", "parkGuestPerPrice", "trackChangePartyScreenLoad", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/result/Result$Success;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "getSelectionState", "(Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper$OrionSelectionState;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "ineligibleGuests", "isAtSelectionLimit", "", "maxCartLimit", "onAllGuestsReceived", "(Ljava/util/List;Ljava/util/List;ZI)V", "onContinueCtaClicked", "continueWithOrderCreation", "selectedSize", "trackChangePartyConfirmAction", "(Ljava/lang/String;III)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "getConflictType", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;)Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "showOfferExpired", "content", "Lkotlin/Function0;", "closeTask", "retryTask", "showInteractiveBanner", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "showPurchaseBasketLimitBanner", "(I)V", "selectionLimit", "onPartySelectedAboveBasketLimit", "onAddAGuestClicked", "onBannerCloseListener", "onStartOverListener", "showFullScreenLoader", "Landroidx/lifecycle/m0;", "getPartyUIStateChanges", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;)V", "isLinkingSuccess", "onLinkAGuestResult", "navigateOneStepBack", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionPartySelectUIMapper;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/OrionGeniePlusGuestsRepository;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionConfirmPartyGO2NavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyErrorBannerStateFactory;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCase;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/analytics/OrionConfirmPartyGO2AnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionChangePartyGO2NavData;", "Landroidx/lifecycle/r0;", "partyUIStateLiveData", "Landroidx/lifecycle/r0;", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyBannerState;", "_bannerState", "Lzm0/d0;", "Lcom/disney/wdpro/ma/orion/compose/ui/party/MAModifyYourPartyDialogState;", "_dialogState", "Lkotlinx/coroutines/flow/StateFlow;", "getBannerStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "bannerStateFlow", "getDialogStateFlow", "dialogStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyGO2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyGO2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,455:1\n1669#2,8:456\n1491#2:464\n1516#2,3:465\n1519#2,3:475\n1740#2,3:482\n1491#2:485\n1516#2,3:486\n1519#2,3:496\n382#3,7:468\n382#3,7:489\n126#4:478\n153#4,3:479\n126#4:499\n153#4,3:500\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyGO2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel\n*L\n213#1:456,8\n217#1:464\n217#1:465,3\n217#1:475,3\n229#1:482,3\n331#1:485\n331#1:486,3\n331#1:496,3\n217#1:468,7\n331#1:489,7\n219#1:478\n219#1:479,3\n333#1:499\n333#1:500,3\n*E\n"})
public final class OrionConfirmPartyGO2ViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MAModifyYourPartyBannerState> _bannerState;

    @NotNull
    private final d0<MAModifyYourPartyDialogState> _dialogState;

    @NotNull
    private final OrionConfirmPartyGO2AnalyticsHelper analyticsHelper;

    @NotNull
    private final OrionConfirmPartyErrorBannerStateFactory bannerStateFactory;

    @NotNull
    private final MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> contentRepository;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final OrionGeniePlusGuestsRepository guestRepository;

    @NotNull
    private final OrionGuestToOrionPartySelectUIMapper mapper;

    @NotNull
    private final OrionMaxPartyLimiter maxPartyLimiter;
    private OrionChangePartyGO2NavData navData;

    @NotNull
    private final OrionConfirmPartyGO2NavOutputs navOutputs;

    @NotNull
    private final OrionGeniePlusGetOrderDetailsUseCase orderDetailsUseCase;

    @NotNull
    private final OrionOrderInformationV2UseCase orderInformationV2UseCase;

    @NotNull
    private final OrionPartyManagerForCompose partyManager;

    @NotNull
    private final r0<MAModifyYourPartyScreen> partyUIStateLiveData;
    private OrionGeniePlusV2PartySelectionScreenContent screenContent;

    @NotNull
    private final OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> screenFactory;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$continueWithOrderCreation$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$continueWithOrderCreation$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {0}, l = {281}, m = "invokeSuspend", n = {"selectedGuests"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionConfirmPartyGO2ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyGO2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel$continueWithOrderCreation$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,455:1\n1563#2:456\n1634#2,3:457\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyGO2ViewModel.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/ui/OrionConfirmPartyGO2ViewModel$continueWithOrderCreation$1\n*L\n280#1:456\n280#1:457,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $productId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$productId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new AnonymousClass1(this.$productId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List arrayList;
            Object objInvoke;
            OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionChangePartyGO2NavData orionChangePartyGO2NavData = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionConfirmPartyGO2ViewModel.this.showFullScreenLoader();
                Set<OrionPartyUIModel> selectedGuests = OrionConfirmPartyGO2ViewModel.this.partyManager.getSelectedGuests();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedGuests, 10));
                Iterator<T> it = selectedGuests.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OrionPartyUIModel) it.next()).getGuestId());
                }
                OrionOrderInformationV2UseCase orionOrderInformationV2UseCase = OrionConfirmPartyGO2ViewModel.this.orderInformationV2UseCase;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData2 = null;
                }
                String orderId = orionChangePartyGO2NavData2.getOrderId();
                String str = this.$productId;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData3 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData3 = null;
                }
                LocalDate date = orionChangePartyGO2NavData3.getProductHeaderDataRaw().getDate();
                this.L$0 = arrayList;
                this.label = 1;
                objInvoke = orionOrderInformationV2UseCase.invoke(orderId, str, arrayList, date, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                arrayList = list;
                objInvoke = obj;
            }
            Result.Success success = (Result) objInvoke;
            if (success instanceof Result.Success) {
                OrionConfirmPartyGO2NavOutputs orionConfirmPartyGO2NavOutputs = OrionConfirmPartyGO2ViewModel.this.navOutputs;
                String orderId2 = ((OrionOrderWithItemsInformation) success.getData()).getOrderId();
                OrionChangePartyGO2NavData orionChangePartyGO2NavData4 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData4 = null;
                }
                String completionDeepLink = orionChangePartyGO2NavData4.getCompletionDeepLink();
                Set<String> set = CollectionsKt.toSet(CollectionsKt.distinct(arrayList));
                OrionChangePartyGO2NavData orionChangePartyGO2NavData5 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData5 = null;
                }
                LocalDate date2 = orionChangePartyGO2NavData5.getProductHeaderDataRaw().getDate();
                OrionChangePartyGO2NavData orionChangePartyGO2NavData6 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData6 = null;
                }
                Set<String> onboardedIds = orionChangePartyGO2NavData6.getOnboardedIds();
                OrionChangePartyGO2NavData orionChangePartyGO2NavData7 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData7 = null;
                }
                orionConfirmPartyGO2NavOutputs.navigateToReviewDetails(orderId2, completionDeepLink, set, date2, onboardedIds, orionChangePartyGO2NavData7.getCameFromIntroScreen());
                int size = OrionConfirmPartyGO2ViewModel.this.partyManager.getSelectedGuests().size() + OrionConfirmPartyGO2ViewModel.this.partyManager.getNotSelectedGuests().size();
                int size2 = OrionConfirmPartyGO2ViewModel.this.partyManager.getNotEligibleGuests().size();
                OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel = OrionConfirmPartyGO2ViewModel.this;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData8 = orionConfirmPartyGO2ViewModel.navData;
                if (orionChangePartyGO2NavData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                } else {
                    orionChangePartyGO2NavData = orionChangePartyGO2NavData8;
                }
                orionConfirmPartyGO2ViewModel.trackChangePartyConfirmAction(orionChangePartyGO2NavData.getParkGuestPerPrice(), size, size2, arrayList.size());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionConfirmPartyGO2ViewModel.this.partyUIStateLiveData.setValue(OrionConfirmPartyGO2ViewModel.this.getScreenState());
                if (((Result.Failure) success).getException() instanceof OrderExpiredException) {
                    OrionConfirmPartyGO2ViewModel.this.showOfferExpired();
                } else {
                    OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel2 = OrionConfirmPartyGO2ViewModel.this;
                    OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent2 = orionConfirmPartyGO2ViewModel2.screenContent;
                    if (orionGeniePlusV2PartySelectionScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionGeniePlusV2PartySelectionScreenContent = null;
                    } else {
                        orionGeniePlusV2PartySelectionScreenContent = orionGeniePlusV2PartySelectionScreenContent2;
                    }
                    OrionConfirmPartyGO2ViewModel.showInteractiveBanner$default(orionConfirmPartyGO2ViewModel2, orionGeniePlusV2PartySelectionScreenContent, null, null, 6, null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$getScreenState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01381 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        C01381(Object obj) {
            super(1, obj, OrionConfirmPartyGO2ViewModel.class, "selectAll", "selectAll(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).selectAll(z);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$getScreenState$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Boolean, String, Unit> {
        AnonymousClass2(Object obj) {
            super(2, obj, OrionConfirmPartyGO2ViewModel.class, "selectGuest", "selectGuest(ZLjava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Boolean) obj).booleanValue(), (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "p1");
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).selectGuest(z, str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$getScreenState$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onContinueCtaClicked", "onContinueCtaClicked()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m702invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m702invoke() throws NoWhenBranchMatchedException {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onContinueCtaClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$getScreenState$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onAddAGuestClicked", "onAddAGuestClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m703invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m703invoke() {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onAddAGuestClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$getSubTotalPriceFromOrderDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel", f = "OrionConfirmPartyGO2ViewModel.kt", i = {0}, l = {197}, m = "getSubTotalPriceFromOrderDetails", n = {OrionDeepLinkConstants.ORDER_ID_KEY}, s = {"L$0"}, v = 1)
    static final class C01391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01391(Continuation<? super C01391> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionConfirmPartyGO2ViewModel.this.getSubTotalPriceFromOrderDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$initFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$initFlow$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01401 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01401(Continuation<? super C01401> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01401(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MAScreenContentSuspendRepository mAScreenContentSuspendRepository = OrionConfirmPartyGO2ViewModel.this.contentRepository;
                this.label = 1;
                obj = mAScreenContentSuspendRepository.getScreenContent(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                OrionConfirmPartyGO2ViewModel.this.screenContent = (OrionGeniePlusV2PartySelectionScreenContent) success.getData();
                r0 r0Var = OrionConfirmPartyGO2ViewModel.this.partyUIStateLiveData;
                OrionUIStateFactory orionUIStateFactory = OrionConfirmPartyGO2ViewModel.this.screenFactory;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent = null;
                }
                r0Var.setValue(orionUIStateFactory.getUIStateFor(new OrionConfirmPartyUIStateFactory.ChangePartyInput.Loading(orionGeniePlusV2PartySelectionScreenContent)));
                OrionConfirmPartyGO2ViewModel.this.retrieveAllGuests();
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionConfirmPartyGO2ViewModel.showInteractiveBanner$default(OrionConfirmPartyGO2ViewModel.this, null, null, null, 6, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onAllGuestsReceived$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01411 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        C01411(Object obj) {
            super(1, obj, OrionConfirmPartyGO2ViewModel.class, "selectAll", "selectAll(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).selectAll(z);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onAllGuestsReceived$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01422 extends FunctionReferenceImpl implements Function2<Boolean, String, Unit> {
        C01422(Object obj) {
            super(2, obj, OrionConfirmPartyGO2ViewModel.class, "selectGuest", "selectGuest(ZLjava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Boolean) obj).booleanValue(), (String) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            Intrinsics.checkNotNullParameter(str, "p1");
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).selectGuest(z, str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onAllGuestsReceived$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01433 extends FunctionReferenceImpl implements Function0<Unit> {
        C01433(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onContinueCtaClicked", "onContinueCtaClicked()V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
            m704invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m704invoke() throws NoWhenBranchMatchedException {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onContinueCtaClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onAllGuestsReceived$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01444 extends FunctionReferenceImpl implements Function0<Unit> {
        C01444(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onAddAGuestClicked", "onAddAGuestClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m705invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m705invoke() {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onAddAGuestClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onLinkAGuestResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01451 extends FunctionReferenceImpl implements Function0<Unit> {
        C01451(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "navigateOneStepBack", "navigateOneStepBack()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m706invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m706invoke() {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).navigateOneStepBack();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onPartySelectedAboveBasketLimit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onPartySelectedAboveBasketLimit$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01461 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $selectionLimit;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onPartySelectedAboveBasketLimit$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00041 extends FunctionReferenceImpl implements Function0<Unit> {
            C00041(Object obj) {
                super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onBannerCloseListener", "onBannerCloseListener()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m707invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m707invoke() {
                ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onBannerCloseListener();
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$onPartySelectedAboveBasketLimit$1$2, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
            AnonymousClass2(Object obj) {
                super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onBannerCloseListener", "onBannerCloseListener()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m708invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m708invoke() {
                ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onBannerCloseListener();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01461(int i, Continuation<? super C01461> continuation) {
            super(2, continuation);
            this.$selectionLimit = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01461(this.$selectionLimit, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            MAModifyYourPartyBannerState uIStateFor;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = OrionConfirmPartyGO2ViewModel.this._bannerState;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData = OrionConfirmPartyGO2ViewModel.this.navData;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = null;
                if (orionChangePartyGO2NavData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData = null;
                }
                if (orionChangePartyGO2NavData.getOrderId() != null) {
                    OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent2 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                    if (orionGeniePlusV2PartySelectionScreenContent2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                        orionGeniePlusV2PartySelectionScreenContent2 = null;
                    }
                    int basketLimit = orionGeniePlusV2PartySelectionScreenContent2.getBasketLimit() - this.$selectionLimit;
                    OrionConfirmPartyErrorBannerStateFactory orionConfirmPartyErrorBannerStateFactory = OrionConfirmPartyGO2ViewModel.this.bannerStateFactory;
                    OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent3 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                    if (orionGeniePlusV2PartySelectionScreenContent3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionGeniePlusV2PartySelectionScreenContent = orionGeniePlusV2PartySelectionScreenContent3;
                    }
                    uIStateFor = orionConfirmPartyErrorBannerStateFactory.getUIStateFor((OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput) new OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput.BannerWithCloseCta(orionGeniePlusV2PartySelectionScreenContent.getBannerContentWithItemsInBasket(basketLimit).getMessage(), new C00041(OrionConfirmPartyGO2ViewModel.this)));
                } else {
                    OrionConfirmPartyErrorBannerStateFactory orionConfirmPartyErrorBannerStateFactory2 = OrionConfirmPartyGO2ViewModel.this.bannerStateFactory;
                    OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent4 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                    if (orionGeniePlusV2PartySelectionScreenContent4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    } else {
                        orionGeniePlusV2PartySelectionScreenContent = orionGeniePlusV2PartySelectionScreenContent4;
                    }
                    uIStateFor = orionConfirmPartyErrorBannerStateFactory2.getUIStateFor((OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput) new OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput.BannerWithCloseCta(orionGeniePlusV2PartySelectionScreenContent.getPurchaseTransactionLimitBannerContent(this.$selectionLimit).getMessage(), new AnonymousClass2(OrionConfirmPartyGO2ViewModel.this)));
                }
                this.label = 1;
                if (d0Var.emit(uIStateFor, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$retrieveAllGuests$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$retrieveAllGuests$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01471 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01471(Continuation<? super C01471> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel) {
            OrionChangePartyGO2NavData orionChangePartyGO2NavData = orionConfirmPartyGO2ViewModel.navData;
            if (orionChangePartyGO2NavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                orionChangePartyGO2NavData = null;
            }
            if (orionChangePartyGO2NavData.getCameFromMultiProductScreen()) {
                orionConfirmPartyGO2ViewModel.navigateOneStepBack();
            } else {
                orionConfirmPartyGO2ViewModel.onStartOverListener();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel) {
            orionConfirmPartyGO2ViewModel.showFullScreenLoader();
            orionConfirmPartyGO2ViewModel.retrieveAllGuests();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01471(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            OrionChangePartyGO2NavData orionChangePartyGO2NavData = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionGeniePlusGuestsRepository orionGeniePlusGuestsRepository = OrionConfirmPartyGO2ViewModel.this.guestRepository;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData2 = null;
                }
                String productId = orionChangePartyGO2NavData2.getProductId();
                OrionChangePartyGO2NavData orionChangePartyGO2NavData3 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData3 = null;
                }
                String orderId = orionChangePartyGO2NavData3.getOrderId();
                OrionChangePartyGO2NavData orionChangePartyGO2NavData4 = OrionConfirmPartyGO2ViewModel.this.navData;
                if (orionChangePartyGO2NavData4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                    orionChangePartyGO2NavData4 = null;
                }
                LocalDate date = orionChangePartyGO2NavData4.getProductHeaderDataRaw().getDate();
                this.label = 1;
                obj = orionGeniePlusGuestsRepository.getGuests(productId, orderId, date, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                OrionGeniePlusGuests orionGeniePlusGuests = (OrionGeniePlusGuests) success2.getData();
                OrionConfirmPartyGO2ViewModel.this.maxPartyLimiter.setSelectionLimit(Boxing.boxInt(orionGeniePlusGuests.getSelectionLimit()));
                List<OrionGuestModel> eligibleGuests = orionGeniePlusGuests.getEligibleGuests();
                OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel = OrionConfirmPartyGO2ViewModel.this;
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper = orionConfirmPartyGO2ViewModel.mapper;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent = null;
                }
                List<OrionPartySelectUIModel> map = orionGuestToOrionPartySelectUIMapper.map(orionGeniePlusV2PartySelectionScreenContent, eligibleGuests, OrionConfirmPartyGO2ViewModel.this.getSelectionState(eligibleGuests));
                OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper2 = OrionConfirmPartyGO2ViewModel.this.mapper;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent2 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent2 = null;
                }
                orionConfirmPartyGO2ViewModel.onAllGuestsReceived(map, orionGuestToOrionPartySelectUIMapper2.map(orionGeniePlusV2PartySelectionScreenContent2, orionGeniePlusGuests.getIneligibleGuests(), OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.NoGuestsSelected.INSTANCE), orionGeniePlusGuests.getSelectionLimit() == 0, orionGeniePlusGuests.getMaxCartLimit());
                OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel2 = OrionConfirmPartyGO2ViewModel.this;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData5 = orionConfirmPartyGO2ViewModel2.navData;
                if (orionChangePartyGO2NavData5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navData");
                } else {
                    orionChangePartyGO2NavData = orionChangePartyGO2NavData5;
                }
                orionConfirmPartyGO2ViewModel2.trackChangePartyScreenLoad(eligibleGuests, success2, orionChangePartyGO2NavData.getParkGuestPerPrice());
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionConfirmPartyGO2ViewModel.this.partyUIStateLiveData.setValue(OrionConfirmPartyGO2ViewModel.this.screenFactory.getUIStateFor(OrionConfirmPartyUIStateFactory.ChangePartyInput.GuestRetrievalFailed.INSTANCE));
                OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel3 = OrionConfirmPartyGO2ViewModel.this;
                OrionChangePartyGO2NavData orionChangePartyGO2NavData6 = orionConfirmPartyGO2ViewModel3.screenContent;
                if (orionChangePartyGO2NavData6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionChangePartyGO2NavData = orionChangePartyGO2NavData6;
                }
                final OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel4 = OrionConfirmPartyGO2ViewModel.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.d
                    public final Object invoke() {
                        return OrionConfirmPartyGO2ViewModel.C01471.invokeSuspend$lambda$0(orionConfirmPartyGO2ViewModel4);
                    }
                };
                final OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel5 = OrionConfirmPartyGO2ViewModel.this;
                orionConfirmPartyGO2ViewModel3.showInteractiveBanner(orionChangePartyGO2NavData, function0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.e
                    public final Object invoke() {
                        return OrionConfirmPartyGO2ViewModel.C01471.invokeSuspend$lambda$1(orionConfirmPartyGO2ViewModel5);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showInteractiveBanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01481 extends FunctionReferenceImpl implements Function0<Unit> {
        C01481(Object obj) {
            super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onBannerCloseListener", "onBannerCloseListener()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m709invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m709invoke() {
            ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onBannerCloseListener();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showInteractiveBanner$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showInteractiveBanner$2", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01492 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $closeTask;
        final /* synthetic */ OrionGeniePlusV2PartySelectionScreenContent $content;
        final /* synthetic */ Function0<Unit> $retryTask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01492(OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super C01492> continuation) {
            super(2, continuation);
            this.$content = orionGeniePlusV2PartySelectionScreenContent;
            this.$closeTask = function0;
            this.$retryTask = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01492(this.$content, this.$closeTask, this.$retryTask, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = OrionConfirmPartyGO2ViewModel.this._bannerState;
                MAModifyYourPartyBannerState uIStateFor = OrionConfirmPartyGO2ViewModel.this.bannerStateFactory.getUIStateFor((OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput) new OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput.ChangePartyServiceErrorBannerInput(this.$content, this.$closeTask, this.$retryTask));
                this.label = 1;
                if (d0Var.emit(uIStateFor, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showOfferExpired$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showOfferExpired$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01501 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showOfferExpired$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00051 extends FunctionReferenceImpl implements Function0<Unit> {
            C00051(Object obj) {
                super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onStartOverListener", "onStartOverListener()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m710invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m710invoke() {
                ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onStartOverListener();
            }
        }

        C01501(Continuation<? super C01501> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01501(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = OrionConfirmPartyGO2ViewModel.this._dialogState;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = OrionConfirmPartyGO2ViewModel.this.screenContent;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent2 = null;
                if (orionGeniePlusV2PartySelectionScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent = null;
                }
                TextWithAccessibility title = orionGeniePlusV2PartySelectionScreenContent.getExpired().getTitle();
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent3 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent3 = null;
                }
                TextWithAccessibility message = orionGeniePlusV2PartySelectionScreenContent3.getExpired().getMessage();
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent4 = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    orionGeniePlusV2PartySelectionScreenContent2 = orionGeniePlusV2PartySelectionScreenContent4;
                }
                MAModifyYourPartyDialogState.DialogWithDismiss dialogWithDismiss = new MAModifyYourPartyDialogState.DialogWithDismiss(title, message, orionGeniePlusV2PartySelectionScreenContent2.getExpired().getCta(), new C00051(OrionConfirmPartyGO2ViewModel.this));
                this.label = 1;
                if (d0Var.emit(dialogWithDismiss, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showPurchaseBasketLimitBanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showPurchaseBasketLimitBanner$1", f = "OrionConfirmPartyGO2ViewModel.kt", i = {}, l = {380}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01511 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $maxCartLimit;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui.OrionConfirmPartyGO2ViewModel$showPurchaseBasketLimitBanner$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00061 extends FunctionReferenceImpl implements Function0<Unit> {
            C00061(Object obj) {
                super(0, obj, OrionConfirmPartyGO2ViewModel.class, "onBannerCloseListener", "onBannerCloseListener()V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m711invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m711invoke() {
                ((OrionConfirmPartyGO2ViewModel) ((CallableReference) this).receiver).onBannerCloseListener();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01511(int i, Continuation<? super C01511> continuation) {
            super(2, continuation);
            this.$maxCartLimit = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionConfirmPartyGO2ViewModel.this.new C01511(this.$maxCartLimit, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var = OrionConfirmPartyGO2ViewModel.this._bannerState;
                OrionConfirmPartyErrorBannerStateFactory orionConfirmPartyErrorBannerStateFactory = OrionConfirmPartyGO2ViewModel.this.bannerStateFactory;
                OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = OrionConfirmPartyGO2ViewModel.this.screenContent;
                if (orionGeniePlusV2PartySelectionScreenContent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    orionGeniePlusV2PartySelectionScreenContent = null;
                }
                MAModifyYourPartyBannerState uIStateFor = orionConfirmPartyErrorBannerStateFactory.getUIStateFor((OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput) new OrionConfirmPartyErrorBannerStateFactory.ChangePartyErrorBannerInput.BannerWithCloseCta(orionGeniePlusV2PartySelectionScreenContent.getPurchaseBasketLimitBannerContent(this.$maxCartLimit).getMessage(), new C00061(OrionConfirmPartyGO2ViewModel.this)));
                this.label = 1;
                if (d0Var.emit(uIStateFor, this) == coroutine_suspended) {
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

    @Inject
    public OrionConfirmPartyGO2ViewModel(@NotNull MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> mAScreenContentSuspendRepository, @NotNull OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> orionUIStateFactory, @NotNull OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, @NotNull OrionPartyManagerForCompose orionPartyManagerForCompose, @NotNull OrionGeniePlusGuestsRepository orionGeniePlusGuestsRepository, @NotNull OrionMaxPartyLimiter orionMaxPartyLimiter, @NotNull OrionConfirmPartyGO2NavOutputs orionConfirmPartyGO2NavOutputs, @NotNull OrionConfirmPartyErrorBannerStateFactory orionConfirmPartyErrorBannerStateFactory, @NotNull OrionOrderInformationV2UseCase orionOrderInformationV2UseCase, @NotNull OrionConfirmPartyGO2AnalyticsHelper orionConfirmPartyGO2AnalyticsHelper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase) {
        Intrinsics.checkNotNullParameter(mAScreenContentSuspendRepository, "contentRepository");
        Intrinsics.checkNotNullParameter(orionUIStateFactory, "screenFactory");
        Intrinsics.checkNotNullParameter(orionGuestToOrionPartySelectUIMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionPartyManagerForCompose, "partyManager");
        Intrinsics.checkNotNullParameter(orionGeniePlusGuestsRepository, "guestRepository");
        Intrinsics.checkNotNullParameter(orionMaxPartyLimiter, "maxPartyLimiter");
        Intrinsics.checkNotNullParameter(orionConfirmPartyGO2NavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(orionConfirmPartyErrorBannerStateFactory, "bannerStateFactory");
        Intrinsics.checkNotNullParameter(orionOrderInformationV2UseCase, "orderInformationV2UseCase");
        Intrinsics.checkNotNullParameter(orionConfirmPartyGO2AnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(orionGeniePlusGetOrderDetailsUseCase, "orderDetailsUseCase");
        this.contentRepository = mAScreenContentSuspendRepository;
        this.screenFactory = orionUIStateFactory;
        this.mapper = orionGuestToOrionPartySelectUIMapper;
        this.partyManager = orionPartyManagerForCompose;
        this.guestRepository = orionGeniePlusGuestsRepository;
        this.maxPartyLimiter = orionMaxPartyLimiter;
        this.navOutputs = orionConfirmPartyGO2NavOutputs;
        this.bannerStateFactory = orionConfirmPartyErrorBannerStateFactory;
        this.orderInformationV2UseCase = orionOrderInformationV2UseCase;
        this.analyticsHelper = orionConfirmPartyGO2AnalyticsHelper;
        this.screenNavigationHelper = screenNavigationHelper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.orderDetailsUseCase = orionGeniePlusGetOrderDetailsUseCase;
        this.partyUIStateLiveData = new r0<>();
        this._bannerState = s0.a(MAModifyYourPartyBannerState.NoBanner.INSTANCE);
        this._dialogState = s0.a(MAModifyYourPartyDialogState.NoDialog.INSTANCE);
    }

    private final void continueWithOrderCreation() {
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = this.navData;
        if (orionChangePartyGO2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData = null;
        }
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(orionChangePartyGO2NavData.getProductId(), null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionConflictType getConflictType(OrionPartyUIModel.OrionEligibilityState orionEligibilityState) throws NoWhenBranchMatchedException {
        if (orionEligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.Eligible) {
            return OrionConflictType.INSTANCE.getELIGIBLE();
        }
        if (orionEligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            return new OrionConflictType(((OrionPartyUIModel.OrionEligibilityState.NotEligible) orionEligibilityState).getNotEligibleReason());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MAModifyYourPartyScreen getScreenState() {
        OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> orionUIStateFactory = this.screenFactory;
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = this.screenContent;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = null;
        if (orionGeniePlusV2PartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusV2PartySelectionScreenContent = null;
        }
        Set<OrionPartyUIModel> selectedGuests = this.partyManager.getSelectedGuests();
        Set<OrionPartyUIModel> notSelectedGuests = this.partyManager.getNotSelectedGuests();
        Set<OrionPartyUIModel> notEligibleGuests = this.partyManager.getNotEligibleGuests();
        boolean zHasGuestSelected = this.partyManager.hasGuestSelected();
        boolean zIsAllSelected = this.partyManager.isAllSelected();
        OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = this.navData;
        if (orionChangePartyGO2NavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionChangePartyGO2NavData = orionChangePartyGO2NavData2;
        }
        return orionUIStateFactory.getUIStateFor(new OrionConfirmPartyUIStateFactory.ChangePartyInput.PartySelectionChange(orionGeniePlusV2PartySelectionScreenContent, selectedGuests, notSelectedGuests, notEligibleGuests, zHasGuestSelected, zIsAllSelected, orionChangePartyGO2NavData.getProductHeaderDataRaw(), new C01381(this), new AnonymousClass2(this), new AnonymousClass3(this), new AnonymousClass4(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionGuestToOrionPartySelectUIMapper.OrionSelectionState getSelectionState(List<OrionGuestModel> eligibleGuests) {
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = this.navData;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = null;
        if (orionChangePartyGO2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData = null;
        }
        if (orionChangePartyGO2NavData.getOnboardedIds().isEmpty()) {
            List<OrionGuestModel> list = eligibleGuests;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((OrionGuestModel) it.next()).getAdmissionType() == null);
            }
            return OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.OnlyAccountHolderSelected.INSTANCE;
        }
        OrionChangePartyGO2NavData orionChangePartyGO2NavData3 = this.navData;
        if (orionChangePartyGO2NavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionChangePartyGO2NavData2 = orionChangePartyGO2NavData3;
        }
        return new OrionGuestToOrionPartySelectUIMapper.OrionSelectionState.PreSelectedGuestsSelected(CollectionsKt.toList(orionChangePartyGO2NavData2.getOnboardedIds()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSubTotalPriceFromOrderDetails(String str, Continuation<? super OrionGeniePlusOrderDetails> continuation) throws NoWhenBranchMatchedException {
        C01391 c01391;
        if (continuation instanceof C01391) {
            c01391 = (C01391) continuation;
            int i = c01391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01391.label = i - Integer.MIN_VALUE;
            } else {
                c01391 = new C01391(continuation);
            }
        } else {
            c01391 = new C01391(continuation);
        }
        Object objInvoke = c01391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            if (str == null) {
                return null;
            }
            OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase = this.orderDetailsUseCase;
            c01391.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01391.label = 1;
            objInvoke = orionGeniePlusGetOrderDetailsUseCase.invoke(str, c01391);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            return (OrionGeniePlusOrderDetails) success.getData();
        }
        if (success instanceof Result.Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddAGuestClicked() {
        com.disney.wdpro.aligator.c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(OrionExternalDeepLinkFactory.OrionDeepLinkConfig.AddGuest.INSTANCE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAllGuestsReceived(List<OrionPartySelectUIModel> eligibleGuests, List<OrionPartySelectUIModel> ineligibleGuests, boolean isAtSelectionLimit, int maxCartLimit) {
        this.partyManager.init(eligibleGuests, ineligibleGuests);
        r0<MAModifyYourPartyScreen> r0Var = this.partyUIStateLiveData;
        OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> orionUIStateFactory = this.screenFactory;
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = this.screenContent;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = null;
        if (orionGeniePlusV2PartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusV2PartySelectionScreenContent = null;
        }
        OrionPartyDemographics.OrionPartyDemographic partyDemographic = this.partyManager.getPartyDemographic();
        Set<OrionPartyUIModel> selectedGuests = this.partyManager.getSelectedGuests();
        Set<OrionPartyUIModel> notSelectedGuests = this.partyManager.getNotSelectedGuests();
        Set<OrionPartyUIModel> notEligibleGuests = this.partyManager.getNotEligibleGuests();
        boolean zHasGuestSelected = this.partyManager.hasGuestSelected();
        boolean zIsAllSelected = this.partyManager.isAllSelected();
        OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = this.navData;
        if (orionChangePartyGO2NavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionChangePartyGO2NavData = orionChangePartyGO2NavData2;
        }
        r0Var.setValue(orionUIStateFactory.getUIStateFor(new OrionConfirmPartyUIStateFactory.ChangePartyInput.AllGuestRetrieved(orionGeniePlusV2PartySelectionScreenContent, partyDemographic, selectedGuests, notSelectedGuests, notEligibleGuests, zHasGuestSelected, zIsAllSelected, orionChangePartyGO2NavData.getProductHeaderDataRaw(), new C01411(this), new C01422(this), new C01433(this), new C01444(this))));
        if (isAtSelectionLimit) {
            showPurchaseBasketLimitBanner(maxCartLimit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBannerCloseListener() {
        this._bannerState.setValue(MAModifyYourPartyBannerState.NoBanner.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContinueCtaClicked() throws NoWhenBranchMatchedException {
        MaxPartyState maxPartyStateCalculateMaxPartyState = this.maxPartyLimiter.calculateMaxPartyState(this.partyManager.getSelectedCount());
        if (maxPartyStateCalculateMaxPartyState instanceof MaxPartyState.AboveLimit) {
            onPartySelectedAboveBasketLimit(((MaxPartyState.AboveLimit) maxPartyStateCalculateMaxPartyState).getSizeLimit());
        } else {
            if (!Intrinsics.areEqual(maxPartyStateCalculateMaxPartyState, MaxPartyState.BelowLimit.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            continueWithOrderCreation();
        }
    }

    private final void onPartySelectedAboveBasketLimit(int selectionLimit) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01461(selectionLimit, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStartOverListener() {
        this._dialogState.setValue(MAModifyYourPartyDialogState.NoDialog.INSTANCE);
        OrionConfirmPartyGO2NavOutputs orionConfirmPartyGO2NavOutputs = this.navOutputs;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = this.navData;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = null;
        if (orionChangePartyGO2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData = null;
        }
        String completionDeepLink = orionChangePartyGO2NavData.getCompletionDeepLink();
        OrionChangePartyGO2NavData orionChangePartyGO2NavData3 = this.navData;
        if (orionChangePartyGO2NavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData3 = null;
        }
        Set<String> onboardedIds = orionChangePartyGO2NavData3.getOnboardedIds();
        OrionChangePartyGO2NavData orionChangePartyGO2NavData4 = this.navData;
        if (orionChangePartyGO2NavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionChangePartyGO2NavData2 = orionChangePartyGO2NavData4;
        }
        orionConfirmPartyGO2NavOutputs.navigateToPurchaseFlow(completionDeepLink, onboardedIds, orionChangePartyGO2NavData2.getProductHeaderDataRaw().getDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveAllGuests() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01471(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectAll(boolean isSelected) {
        this.partyManager.setAllPartyMembers(isSelected);
        this.analyticsHelper.trackChangePartySelectAllAction(isSelected);
        this.partyUIStateLiveData.setValue(getScreenState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectGuest(boolean isSelected, String guestId) {
        this.partyManager.selectGuest(guestId, isSelected);
        this.analyticsHelper.trackChangePartySelectGuestAction(isSelected);
        this.partyUIStateLiveData.setValue(getScreenState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFullScreenLoader() {
        r0<MAModifyYourPartyScreen> r0Var = this.partyUIStateLiveData;
        OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> orionUIStateFactory = this.screenFactory;
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = this.screenContent;
        if (orionGeniePlusV2PartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusV2PartySelectionScreenContent = null;
        }
        r0Var.setValue(orionUIStateFactory.getUIStateFor(new OrionConfirmPartyUIStateFactory.ChangePartyInput.Loading(orionGeniePlusV2PartySelectionScreenContent)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInteractiveBanner(OrionGeniePlusV2PartySelectionScreenContent content, Function0<Unit> closeTask, Function0<Unit> retryTask) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01492(content, closeTask, retryTask, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showInteractiveBanner$default(OrionConfirmPartyGO2ViewModel orionConfirmPartyGO2ViewModel, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new C01481(orionConfirmPartyGO2ViewModel);
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        orionConfirmPartyGO2ViewModel.showInteractiveBanner(orionGeniePlusV2PartySelectionScreenContent, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOfferExpired() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01501(null), 3, (Object) null);
    }

    private final void showPurchaseBasketLimitBanner(int maxCartLimit) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01511(maxCartLimit, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackChangePartyConfirmAction(String parkGuestPerPrice, int eligibleGuests, int ineligibleGuests, int selectedSize) {
        OrionConfirmPartyGO2AnalyticsHelper orionConfirmPartyGO2AnalyticsHelper = this.analyticsHelper;
        String strValueOf = String.valueOf(eligibleGuests + ineligibleGuests);
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = this.navData;
        if (orionChangePartyGO2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData = null;
        }
        String productId = orionChangePartyGO2NavData.getProductId();
        Set<OrionPartyUIModel> notEligibleGuests = this.partyManager.getNotEligibleGuests();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : notEligibleGuests) {
            String type = getConflictType(((OrionPartyUIModel) obj).getEligibilityState()).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(entry.getKey() + ":" + ((Collection) entry.getValue()).size());
        }
        orionConfirmPartyGO2AnalyticsHelper.trackChangePartyConfirmAction(parkGuestPerPrice, productId, selectedSize, strValueOf, eligibleGuests, ineligibleGuests, ListExtensionsKt.joinWithCommas(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackChangePartyScreenLoad(List<OrionGuestModel> eligibleGuests, Result.Success<OrionGeniePlusGuests> result, String parkGuestPerPrice) {
        OrionConfirmPartyGO2AnalyticsHelper orionConfirmPartyGO2AnalyticsHelper = this.analyticsHelper;
        OrionGuestToOrionPartySelectUIMapper.OrionSelectionState selectionState = getSelectionState(eligibleGuests);
        List listPlus = CollectionsKt.plus(((OrionGeniePlusGuests) result.getData()).getEligibleGuests(), ((OrionGeniePlusGuests) result.getData()).getIneligibleGuests());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(((OrionGuestModel) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        String strValueOf = String.valueOf(arrayList.size());
        OrionChangePartyGO2NavData orionChangePartyGO2NavData = this.navData;
        OrionChangePartyGO2NavData orionChangePartyGO2NavData2 = null;
        if (orionChangePartyGO2NavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionChangePartyGO2NavData = null;
        }
        String productId = orionChangePartyGO2NavData.getProductId();
        int size = ((OrionGeniePlusGuests) result.getData()).getEligibleGuests().size();
        int size2 = ((OrionGeniePlusGuests) result.getData()).getIneligibleGuests().size();
        List ineligibleGuests = ((OrionGeniePlusGuests) result.getData()).getIneligibleGuests();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : ineligibleGuests) {
            String type = OrionGuestModelKt.getConflictType(((OrionGuestModel) obj2).getEligibilityState()).getType();
            Object arrayList2 = linkedHashMap.get(type);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(type, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap);
        ArrayList arrayList3 = new ArrayList(sortedMap.size());
        for (Map.Entry entry : sortedMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            arrayList3.add(key + ":" + ((Collection) value).size());
        }
        String strJoinWithCommas = ListExtensionsKt.joinWithCommas(arrayList3);
        OrionChangePartyGO2NavData orionChangePartyGO2NavData3 = this.navData;
        if (orionChangePartyGO2NavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionChangePartyGO2NavData2 = orionChangePartyGO2NavData3;
        }
        orionConfirmPartyGO2AnalyticsHelper.trackChangePartyScreenLoad(parkGuestPerPrice, selectionState, strValueOf, productId, size, size2, strJoinWithCommas, !orionChangePartyGO2NavData2.getOnboardedIds().isEmpty());
    }

    @NotNull
    public final StateFlow<MAModifyYourPartyBannerState> getBannerStateFlow() {
        return k.c(this._bannerState);
    }

    @NotNull
    public final StateFlow<MAModifyYourPartyDialogState> getDialogStateFlow() {
        return k.c(this._dialogState);
    }

    @NotNull
    public final m0<MAModifyYourPartyScreen> getPartyUIStateChanges() {
        return this.partyUIStateLiveData;
    }

    public final void initFlow(@NotNull OrionChangePartyGO2NavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C01401(null), 3, (Object) null);
    }

    public final void navigateOneStepBack() {
        this.screenNavigationHelper.navigateOneStepBack();
    }

    public final boolean onBackPressed() {
        return !(this._bannerState.getValue() instanceof MAModifyYourPartyBannerState.NoBanner);
    }

    public final void onLinkAGuestResult(boolean isLinkingSuccess) {
        if (isLinkingSuccess) {
            showFullScreenLoader();
            retrieveAllGuests();
            return;
        }
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = this.screenContent;
        if (orionGeniePlusV2PartySelectionScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            orionGeniePlusV2PartySelectionScreenContent = null;
        }
        showInteractiveBanner$default(this, orionGeniePlusV2PartySelectionScreenContent, new C01451(this), null, 4, null);
    }
}
