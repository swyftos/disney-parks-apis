package com.go.disney.disneycruise.onboard.folio.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioNewRelicHandler;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityConflictError;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityFailed;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityGeneralServiceError;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityLocked;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityNoResponseCode;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuitySuccess;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityUnAuthorized;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData;
import com.go.disney.disneycruise.onboard.folio.data.model.NetworkConnectionFailed;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderFailed;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.OrderSuccess;
import com.go.disney.disneycruise.onboard.folio.data.model.UnAuthorized;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioConfig;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import com.go.disney.disneycruise.onboard.model.folio.FolioResponse;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddRequest;
import com.go.disney.disneycruise.onboard.model.folio.GratuityAddResponse;
import com.go.disney.disneycruise.onboard.model.folio.HomeScreenOrder;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import com.go.disney.disneycruise.onboard.settings.MoreAlertSettings;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import com.go.disney.disneycruise.util.badge.BadgeModel;
import com.go.disney.disneycruise.vo.Resource;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.ResponseBody;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: FolioRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B{\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0086@¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020)2\b\u0010/\u001a\u0004\u0018\u000100J\u0015\u00101\u001a\u00020)2\b\u00102\u001a\u0004\u0018\u000103¢\u0006\u0002\u00104J\u0018\u00105\u001a\u00020)2\b\u00106\u001a\u0004\u0018\u000107H\u0082@¢\u0006\u0002\u00108J\u0012\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0#J\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0#J\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0#J\f\u0010@\u001a\b\u0012\u0004\u0012\u0002030AJ\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020;0#2\u0006\u0010C\u001a\u00020DJ\u0010\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0AH\u0007J\u0010\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0AH\u0007J.\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u0002032\u0006\u0010C\u001a\u00020D2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020DH\u0086@¢\u0006\u0002\u0010OJ\b\u0010P\u001a\u00020)H\u0002J \u0010Q\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010:2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:H\u0002J \u0010T\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010:H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006U"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "folioDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioDao;", "folioContentDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao;", "folioConfigDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioConfigDao;", "folioOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioOrderDao;", "folioHomeScreenOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenOrderDao;", "folioPersonDetailDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao;", "folioHomeScreenDataDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenDataDao;", "folioPaymentListDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPaymentListDao;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "folioNewRelicHandler", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler;", "badgeHelper", "Lcom/go/disney/disneycruise/util/badge/BadgeHelper;", "moreAlertSettings", "Lcom/go/disney/disneycruise/onboard/settings/MoreAlertSettings;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioConfigDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioOrderDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenOrderDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenDataDao;Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPaymentListDao;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler;Lcom/go/disney/disneycruise/util/badge/BadgeHelper;Lcom/go/disney/disneycruise/onboard/settings/MoreAlertSettings;)V", "repoScope", "Lkotlinx/coroutines/CoroutineScope;", "guestFolioDownload", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "Lokhttp3/ResponseBody;", "getGuestFolioDownload", "()Landroidx/lifecycle/LiveData;", "fetchFolioOrders", "", "_orderResponseState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/OrderResponseState;", "(Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveRecentTransactions", "recentTransactionsModel", "Lcom/go/disney/disneycruise/home/HomeScreenContent$RecentTransactionsModel;", "postBadgeCount", "count", "", "(Ljava/lang/Integer;)V", "saveFolioResponse", SaslNonza.Response.ELEMENT, "Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;", "(Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentOrders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "getContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "getConfig", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioConfig;", "getRecentOrdersCount", "Lkotlinx/coroutines/flow/Flow;", "getSelectedOrder", "orderId", "", "getFolioHomeScreenData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "getFolioOverviewData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "addGratuity", "Lcom/go/disney/disneycruise/onboard/folio/data/model/AddGratuityResponseState;", "id", "amount", "", "pin", "(ILjava/lang/String;DLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAppData", "convertOrderToHomeScreen", "Lcom/go/disney/disneycruise/onboard/model/folio/HomeScreenOrder;", "orders", "convertHomeScreenToOrder", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1#2:368\n1557#3:369\n1628#3,3:370\n1557#3:373\n1628#3,3:374\n*S KotlinDebug\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository\n*L\n332#1:369\n332#1:370,3\n350#1:373\n350#1:374,3\n*E\n"})
public final class FolioRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final BadgeHelper badgeHelper;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final FolioConfigDao folioConfigDao;
    private final FolioContentDao folioContentDao;
    private final FolioDao folioDao;
    private final FolioHomeScreenDataDao folioHomeScreenDataDao;
    private final FolioHomeScreenOrderDao folioHomeScreenOrderDao;
    private final FolioNewRelicHandler folioNewRelicHandler;
    private final FolioOrderDao folioOrderDao;
    private final FolioPaymentListDao folioPaymentListDao;
    private final FolioPersonDetailDao folioPersonDetailDao;
    private final GuestData guestData;
    private final MoreAlertSettings moreAlertSettings;
    private final CoroutineScope repoScope;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$addGratuity$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository", f = "FolioRepository.kt", i = {0, 0, 1, 1}, l = {289, 299, 301}, m = "addGratuity", n = {"this", "id", "this", "it"}, s = {"L$0", "I$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FolioRepository.this.addGratuity(0, null, FolioConstants.AMOUNT_ZERO, null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$fetchFolioOrders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository", f = "FolioRepository.kt", i = {0, 0, 0, 1}, l = {113, 124}, m = "fetchFolioOrders", n = {"this", "_orderResponseState", "startTime", "_orderResponseState"}, s = {"L$0", "L$1", "J$0", "L$0"})
    static final class C14301 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14301(Continuation<? super C14301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FolioRepository.this.fetchFolioOrders(null, this);
        }
    }

    @Inject
    public FolioRepository(AssemblyServiceApiClient assemblyServiceApiClient, FolioDao folioDao, FolioContentDao folioContentDao, FolioConfigDao folioConfigDao, FolioOrderDao folioOrderDao, FolioHomeScreenOrderDao folioHomeScreenOrderDao, FolioPersonDetailDao folioPersonDetailDao, FolioHomeScreenDataDao folioHomeScreenDataDao, FolioPaymentListDao folioPaymentListDao, GuestData guestData, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, FolioNewRelicHandler folioNewRelicHandler, BadgeHelper badgeHelper, MoreAlertSettings moreAlertSettings) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(folioDao, "folioDao");
        Intrinsics.checkNotNullParameter(folioContentDao, "folioContentDao");
        Intrinsics.checkNotNullParameter(folioConfigDao, "folioConfigDao");
        Intrinsics.checkNotNullParameter(folioOrderDao, "folioOrderDao");
        Intrinsics.checkNotNullParameter(folioHomeScreenOrderDao, "folioHomeScreenOrderDao");
        Intrinsics.checkNotNullParameter(folioPersonDetailDao, "folioPersonDetailDao");
        Intrinsics.checkNotNullParameter(folioHomeScreenDataDao, "folioHomeScreenDataDao");
        Intrinsics.checkNotNullParameter(folioPaymentListDao, "folioPaymentListDao");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(folioNewRelicHandler, "folioNewRelicHandler");
        Intrinsics.checkNotNullParameter(badgeHelper, "badgeHelper");
        Intrinsics.checkNotNullParameter(moreAlertSettings, "moreAlertSettings");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.folioDao = folioDao;
        this.folioContentDao = folioContentDao;
        this.folioConfigDao = folioConfigDao;
        this.folioOrderDao = folioOrderDao;
        this.folioHomeScreenOrderDao = folioHomeScreenOrderDao;
        this.folioPersonDetailDao = folioPersonDetailDao;
        this.folioHomeScreenDataDao = folioHomeScreenDataDao;
        this.folioPaymentListDao = folioPaymentListDao;
        this.guestData = guestData;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
        this.folioNewRelicHandler = folioNewRelicHandler;
        this.badgeHelper = badgeHelper;
        this.moreAlertSettings = moreAlertSettings;
        this.repoScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    }

    public final LiveData<Resource<ResponseBody>> getGuestFolioDownload() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.assemblyServiceApiClient.getGuestFolioDownload(new Callback<ResponseBody>() { // from class: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$guestFolioDownload$1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.code() == 200) {
                    if (response.body() != null) {
                        mutableLiveData.setValue(Resource.success(response.body()));
                        return;
                    }
                    mutableLiveData.setValue(Resource.error("Error code: " + response.code(), null));
                    return;
                }
                mutableLiveData.setValue(Resource.error("Error code: " + response.code(), null));
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
                mutableLiveData.setValue(Resource.error("Error message: " + t.getMessage(), null));
            }
        });
        return mutableLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchFolioOrders(MutableLiveData<OrderResponseState> mutableLiveData, Continuation<? super Unit> continuation) {
        C14301 c14301;
        long jCurrentTimeMillis;
        Exception e;
        Response response;
        MutableLiveData<OrderResponseState> mutableLiveData2;
        if (continuation instanceof C14301) {
            c14301 = (C14301) continuation;
            int i = c14301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14301.label = i - Integer.MIN_VALUE;
            } else {
                c14301 = new C14301(continuation);
            }
        } else {
            c14301 = new C14301(continuation);
        }
        Object folioOrders = c14301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14301.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(folioOrders);
            jCurrentTimeMillis = System.currentTimeMillis();
            try {
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                c14301.L$0 = this;
                c14301.L$1 = mutableLiveData;
                c14301.J$0 = jCurrentTimeMillis;
                c14301.label = 1;
                folioOrders = assemblyServiceApiClient.getFolioOrders(c14301);
                if (folioOrders == coroutine_suspended) {
                }
            } catch (Exception e2) {
                e = e2;
                this.folioNewRelicHandler.recordHandledException(e);
                e.printStackTrace();
                response = null;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            long j = c14301.J$0;
            MutableLiveData<OrderResponseState> mutableLiveData3 = (MutableLiveData) c14301.L$1;
            FolioRepository folioRepository = (FolioRepository) c14301.L$0;
            try {
                ResultKt.throwOnFailure(folioOrders);
                jCurrentTimeMillis = j;
                mutableLiveData = mutableLiveData3;
                this = folioRepository;
            } catch (Exception e3) {
                e = e3;
                jCurrentTimeMillis = j;
                mutableLiveData = mutableLiveData3;
                this = folioRepository;
                this.folioNewRelicHandler.recordHandledException(e);
                e.printStackTrace();
                response = null;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData2 = (MutableLiveData) c14301.L$0;
            ResultKt.throwOnFailure(folioOrders);
        }
        mutableLiveData2.postValue(OrderSuccess.INSTANCE);
        return Unit.INSTANCE;
        response = (Response) folioOrders;
        if (response != null && response.isSuccessful()) {
            this.folioNewRelicHandler.trackRetrieveOrdersLoadingTime(DateUtils.getTimeSinceStartOfEvent(jCurrentTimeMillis));
            FolioResponse folioResponse = (FolioResponse) response.body();
            c14301.L$0 = mutableLiveData;
            c14301.L$1 = null;
            c14301.label = 2;
            if (this.saveFolioResponse(folioResponse, c14301) != coroutine_suspended) {
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.postValue(OrderSuccess.INSTANCE);
            }
            return coroutine_suspended;
        }
        if (response != null && response.code() == 401) {
            mutableLiveData.postValue(UnAuthorized.INSTANCE);
            this.clearAppData();
        } else if (response != null && response.code() == 504) {
            mutableLiveData.postValue(NetworkConnectionFailed.INSTANCE);
        } else {
            mutableLiveData.postValue(OrderFailed.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$saveRecentTransactions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$saveRecentTransactions$1", f = "FolioRepository.kt", i = {0}, l = {151, 152}, m = "invokeSuspend", n = {"folioHomeScreenData"}, s = {"L$1"})
    static final class C14351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeScreenContent.RecentTransactionsModel $recentTransactionsModel;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FolioRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14351(HomeScreenContent.RecentTransactionsModel recentTransactionsModel, FolioRepository folioRepository, Continuation<? super C14351> continuation) {
            super(2, continuation);
            this.$recentTransactionsModel = recentTransactionsModel;
            this.this$0 = folioRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14351(this.$recentTransactionsModel, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
        
            if (r6.setOrders(r1, r5) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FolioRepository folioRepository;
            FolioHomeScreenData folioHomeScreenData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HomeScreenContent.RecentTransactionsModel recentTransactionsModel = this.$recentTransactionsModel;
                if (recentTransactionsModel == null) {
                    this.this$0.folioHomeScreenOrderDao.deleteOrders();
                } else {
                    FolioRepository folioRepository2 = this.this$0;
                    FolioHomeScreenData folioHomeScreenData2 = FolioUtils.INSTANCE.getFolioHomeScreenData(recentTransactionsModel);
                    folioRepository2.folioNewRelicHandler.trackFolioHomeScreenData(folioHomeScreenData2);
                    FolioHomeScreenDataDao folioHomeScreenDataDao = folioRepository2.folioHomeScreenDataDao;
                    this.L$0 = folioRepository2;
                    this.L$1 = folioHomeScreenData2;
                    this.label = 1;
                    if (folioHomeScreenDataDao.setFolioHomeScreenData(folioHomeScreenData2, this) != coroutine_suspended) {
                        folioRepository = folioRepository2;
                        folioHomeScreenData = folioHomeScreenData2;
                        FolioHomeScreenOrderDao folioHomeScreenOrderDao = folioRepository.folioHomeScreenOrderDao;
                        List<HomeScreenOrder> listConvertOrderToHomeScreen = folioRepository.convertOrderToHomeScreen(folioHomeScreenData.getOrders());
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                folioHomeScreenData = (FolioHomeScreenData) this.L$1;
                folioRepository = (FolioRepository) this.L$0;
                ResultKt.throwOnFailure(obj);
                FolioHomeScreenOrderDao folioHomeScreenOrderDao2 = folioRepository.folioHomeScreenOrderDao;
                List<HomeScreenOrder> listConvertOrderToHomeScreen2 = folioRepository.convertOrderToHomeScreen(folioHomeScreenData.getOrders());
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void saveRecentTransactions(HomeScreenContent.RecentTransactionsModel recentTransactionsModel) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14351(recentTransactionsModel, this, null), 3, null);
    }

    public final void postBadgeCount(Integer count) {
        if (this.moreAlertSettings.isMoreAlertIconEnabled()) {
            BadgeHelper badgeHelper = this.badgeHelper;
            if (!((count != null ? count.intValue() : 0) > 0)) {
                count = null;
            }
            badgeHelper.postBadge(new BadgeModel(count, 100));
            return;
        }
        this.badgeHelper.postBadge(new BadgeModel(null, 100));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$saveFolioResponse$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$saveFolioResponse$2", f = "FolioRepository.kt", i = {3}, l = {194, 197, 200, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, 219, 221}, m = "invokeSuspend", n = {"personDetails"}, s = {"L$2"})
    @SourceDebugExtension({"SMAP\nFolioRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository$saveFolioResponse$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1#2:368\n774#3:369\n865#3,2:370\n1567#3:372\n1598#3,4:373\n1368#3:377\n1454#3,2:378\n1557#3:380\n1628#3,3:381\n1456#3,3:384\n*S KotlinDebug\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository$saveFolioResponse$2\n*L\n205#1:369\n205#1:370,2\n208#1:372\n208#1:373,4\n213#1:377\n213#1:378,2\n214#1:380\n214#1:381,3\n213#1:384,3\n*E\n"})
    static final class C14342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FolioResponse $response;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ FolioRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14342(FolioResponse folioResponse, FolioRepository folioRepository, Continuation<? super C14342> continuation) {
            super(2, continuation);
            this.$response = folioResponse;
            this.this$0 = folioRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14342(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0231  */
        /* JADX WARN: Code duplicated, block: B:101:0x0236  */
        /* JADX WARN: Code duplicated, block: B:20:0x009f A[PHI: r1 r5
  0x009f: PHI (r1v2 com.go.disney.disneycruise.onboard.model.folio.FolioResponse) = 
  (r1v1 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v1 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v4 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
 binds: [B:16:0x0087, B:18:0x009b, B:12:0x005e] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r5v1 com.go.disney.disneycruise.onboard.folio.data.FolioRepository) = 
  (r5v0 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v0 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v3 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
 binds: [B:16:0x0087, B:18:0x009b, B:12:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:25:0x00bc A[PHI: r1 r5
  0x00bc: PHI (r1v5 com.go.disney.disneycruise.onboard.model.folio.FolioResponse) = 
  (r1v2 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v2 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v7 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
 binds: [B:21:0x00a3, B:23:0x00b8, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x00bc: PHI (r5v4 com.go.disney.disneycruise.onboard.folio.data.FolioRepository) = 
  (r5v1 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v1 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v6 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
 binds: [B:21:0x00a3, B:23:0x00b8, B:11:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d9 A[PHI: r1 r5
  0x00d9: PHI (r1v8 com.go.disney.disneycruise.onboard.model.folio.FolioResponse) = 
  (r1v5 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v11 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
 binds: [B:28:0x00d5, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x00d9: PHI (r5v7 com.go.disney.disneycruise.onboard.folio.data.FolioRepository) = 
  (r5v4 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v9 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
 binds: [B:28:0x00d5, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x00df  */
        /* JADX WARN: Code duplicated, block: B:51:0x0141  */
        /* JADX WARN: Code duplicated, block: B:55:0x0157  */
        /* JADX WARN: Code duplicated, block: B:59:0x0173  */
        /* JADX WARN: Code duplicated, block: B:61:0x017b  */
        /* JADX WARN: Code duplicated, block: B:64:0x0186  */
        /* JADX WARN: Code duplicated, block: B:67:0x0191  */
        /* JADX WARN: Code duplicated, block: B:72:0x01af  */
        /* JADX WARN: Code duplicated, block: B:75:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:92:0x0212  */
        /* JADX WARN: Code duplicated, block: B:96:0x0225  */
        /* JADX WARN: Code duplicated, block: B:98:0x0227 A[PHI: r1 r5
  0x0227: PHI (r1v22 com.go.disney.disneycruise.onboard.model.folio.FolioResponse) = 
  (r1v8 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v8 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
  (r1v27 com.go.disney.disneycruise.onboard.model.folio.FolioResponse)
 binds: [B:31:0x00dd, B:33:0x00e3, B:97:0x0226] A[DONT_GENERATE, DONT_INLINE]
  0x0227: PHI (r5v16 com.go.disney.disneycruise.onboard.folio.data.FolioRepository) = 
  (r5v7 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v7 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
  (r5v17 com.go.disney.disneycruise.onboard.folio.data.FolioRepository)
 binds: [B:31:0x00dd, B:33:0x00e3, B:97:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v7 java.lang.Object, still in use, count: 2, list:
              (r8v7 java.lang.Object) from 0x010d: PHI (r8 I:??) = (r8v1 java.lang.Object), (r8v7 java.lang.Object) binds: [B:40:0x010c, B:117:0x010d] A[DONT_GENERATE, DONT_INLINE]
              (r8v7 java.lang.Object) from 0x00fb: CHECK_CAST (com.go.disney.disneycruise.onboard.model.folio.PersonDetail) (r8v7 java.lang.Object)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 606
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.go.disney.disneycruise.onboard.folio.data.FolioRepository.C14342.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveFolioResponse(FolioResponse folioResponse, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C14342(folioResponse, this, null), continuation);
    }

    public final LiveData<List<Order>> getRecentOrders() {
        return this.folioOrderDao.getRecentOrders();
    }

    public final LiveData<FolioContent> getContent() {
        return this.folioContentDao.getContent();
    }

    public final LiveData<FolioConfig> getConfig() {
        return this.folioConfigDao.getConfig();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getRecentOrdersCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getRecentOrdersCount$1", f = "FolioRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14331 extends SuspendLambda implements Function2<Integer, Continuation<? super Integer>, Object> {
        /* synthetic */ int I$0;
        int label;

        C14331(Continuation<? super C14331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14331 c14331 = FolioRepository.this.new C14331(continuation);
            c14331.I$0 = ((Number) obj).intValue();
            return c14331;
        }

        public final Object invoke(int i, Continuation<? super Integer> continuation) {
            return ((C14331) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Integer> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = this.I$0;
            FolioRepository.this.postBadgeCount(Boxing.boxInt(i));
            return Boxing.boxInt(i);
        }
    }

    public final Flow<Integer> getRecentOrdersCount() {
        return FlowKt.mapLatest(this.folioOrderDao.getRecentOrdersCount(), new C14331(null));
    }

    public final LiveData<Order> getSelectedOrder(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return this.folioOrderDao.getSelectedOrder(orderId);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioHomeScreenData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "folioHomeScreenData", "orders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/HomeScreenOrder;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioHomeScreenData$1", f = "FolioRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14311 extends SuspendLambda implements Function3<FolioHomeScreenData, List<? extends HomeScreenOrder>, Continuation<? super FolioHomeScreenData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C14311(Continuation<? super C14311> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FolioHomeScreenData folioHomeScreenData, List<HomeScreenOrder> list, Continuation<? super FolioHomeScreenData> continuation) {
            C14311 c14311 = FolioRepository.this.new C14311(continuation);
            c14311.L$0 = folioHomeScreenData;
            c14311.L$1 = list;
            return c14311.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FolioHomeScreenData folioHomeScreenData, List<? extends HomeScreenOrder> list, Continuation<? super FolioHomeScreenData> continuation) {
            return invoke2(folioHomeScreenData, (List<HomeScreenOrder>) list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FolioHomeScreenData folioHomeScreenData = (FolioHomeScreenData) this.L$0;
            List list = (List) this.L$1;
            FolioRepository.this.postBadgeCount(Boxing.boxInt(list.size()));
            if (folioHomeScreenData != null) {
                folioHomeScreenData.setOrders(FolioRepository.this.convertHomeScreenToOrder(list));
            }
            return folioHomeScreenData;
        }
    }

    public final Flow<FolioHomeScreenData> getFolioHomeScreenData() {
        return FlowKt.flowCombine(this.folioHomeScreenDataDao.get(), this.folioHomeScreenOrderDao.getRecentOrdersForHomeScreen(), new C14311(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "folioContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$1", f = "FolioRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14321 extends SuspendLambda implements Function3<Folio, FolioContent, Continuation<? super FolioOverviewData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C14321(Continuation<? super C14321> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Folio folio, FolioContent folioContent, Continuation<? super FolioOverviewData> continuation) {
            C14321 c14321 = new C14321(continuation);
            c14321.L$0 = folio;
            c14321.L$1 = folioContent;
            return c14321.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Folio folio = (Folio) this.L$0;
            FolioContent folioContent = (FolioContent) this.L$1;
            FolioOverviewData folioOverviewData = new FolioOverviewData(null, null, null, null, 15, null);
            folioOverviewData.setFolio(folio);
            folioOverviewData.setFolioContent(folioContent);
            return folioOverviewData;
        }
    }

    public final Flow<FolioOverviewData> getFolioOverviewData() {
        return FlowKt.flowCombine(FlowKt.flowCombine(FlowKt.zip(this.folioDao.getFolio(), this.folioContentDao.getContentAsFlow(), new C14321(null)), this.folioPersonDetailDao.getPersonalDetails(), new AnonymousClass2(null)), this.folioPaymentListDao.getPaymentList(), new AnonymousClass3(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$2, reason: invalid class name */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "folioOverviewData", "personDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$2", f = "FolioRepository.kt", i = {0, 0, 0}, l = {270}, m = "invokeSuspend", n = {"folioOverviewData", "destination$iv$iv", "it"}, s = {"L$0", "L$2", "L$4"})
    @SourceDebugExtension({"SMAP\nFolioRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository$getFolioOverviewData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1557#2:368\n1628#2,3:369\n*S KotlinDebug\n*F\n+ 1 FolioRepository.kt\ncom/go/disney/disneycruise/onboard/folio/data/FolioRepository$getFolioOverviewData$2\n*L\n269#1:368\n269#1:369,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FolioOverviewData, List<? extends PersonDetail>, Continuation<? super FolioOverviewData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FolioOverviewData folioOverviewData, List<PersonDetail> list, Continuation<? super FolioOverviewData> continuation) {
            AnonymousClass2 anonymousClass2 = FolioRepository.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = folioOverviewData;
            anonymousClass2.L$1 = list;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FolioOverviewData folioOverviewData, List<? extends PersonDetail> list, Continuation<? super FolioOverviewData> continuation) {
            return invoke2(folioOverviewData, (List<PersonDetail>) list, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0060  */
        /* JADX WARN: Code duplicated, block: B:13:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0088  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0088 -> B:15:0x008a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L37
                if (r1 != r2) goto L2f
                java.lang.Object r1 = r12.L$7
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r3 = r12.L$6
                com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData r3 = (com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData) r3
                java.lang.Object r4 = r12.L$5
                com.go.disney.disneycruise.onboard.model.folio.PersonDetail r4 = (com.go.disney.disneycruise.onboard.model.folio.PersonDetail) r4
                java.lang.Object r5 = r12.L$4
                com.go.disney.disneycruise.onboard.model.folio.PersonDetail r5 = (com.go.disney.disneycruise.onboard.model.folio.PersonDetail) r5
                java.lang.Object r6 = r12.L$3
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r12.L$2
                java.util.Collection r7 = (java.util.Collection) r7
                java.lang.Object r8 = r12.L$1
                com.go.disney.disneycruise.onboard.folio.data.FolioRepository r8 = (com.go.disney.disneycruise.onboard.folio.data.FolioRepository) r8
                java.lang.Object r9 = r12.L$0
                com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData r9 = (com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData) r9
                kotlin.ResultKt.throwOnFailure(r13)
                goto L8a
            L2f:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L37:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData r13 = (com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData) r13
                java.lang.Object r1 = r12.L$1
                java.util.List r1 = (java.util.List) r1
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                com.go.disney.disneycruise.onboard.folio.data.FolioRepository r3 = com.go.disney.disneycruise.onboard.folio.data.FolioRepository.this
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r5)
                r4.<init>(r5)
                java.util.Iterator r1 = r1.iterator()
                r9 = r13
                r6 = r1
                r8 = r3
                r1 = r4
                r3 = r9
            L5a:
                boolean r13 = r6.hasNext()
                if (r13 == 0) goto L94
                java.lang.Object r13 = r6.next()
                r4 = r13
                com.go.disney.disneycruise.onboard.model.folio.PersonDetail r4 = (com.go.disney.disneycruise.onboard.model.folio.PersonDetail) r4
                com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao r13 = com.go.disney.disneycruise.onboard.folio.data.FolioRepository.access$getFolioOrderDao$p(r8)
                long r10 = r4.getPersonId()
                r12.L$0 = r9
                r12.L$1 = r8
                r12.L$2 = r1
                r12.L$3 = r6
                r12.L$4 = r4
                r12.L$5 = r4
                r12.L$6 = r3
                r12.L$7 = r1
                r12.label = r2
                java.lang.Object r13 = r13.getOrders(r10, r12)
                if (r13 != r0) goto L88
                return r0
            L88:
                r7 = r1
                r5 = r4
            L8a:
                java.util.List r13 = (java.util.List) r13
                r4.setOrder(r13)
                r1.add(r5)
                r1 = r7
                goto L5a
            L94:
                java.util.List r1 = (java.util.List) r1
                r3.setPersonalDetails(r1)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.go.disney.disneycruise.onboard.folio.data.FolioRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$3, reason: invalid class name */
    /* JADX INFO: compiled from: FolioRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "folioOverviewData", "paymentList", "", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioPayment;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.FolioRepository$getFolioOverviewData$3", f = "FolioRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FolioOverviewData, List<? extends FolioPayment>, Continuation<? super FolioOverviewData>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FolioOverviewData folioOverviewData, List<FolioPayment> list, Continuation<? super FolioOverviewData> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = folioOverviewData;
            anonymousClass3.L$1 = list;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FolioOverviewData folioOverviewData, List<? extends FolioPayment> list, Continuation<? super FolioOverviewData> continuation) {
            return invoke2(folioOverviewData, (List<FolioPayment>) list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FolioOverviewData folioOverviewData = (FolioOverviewData) this.L$0;
            folioOverviewData.setPaymentList((List) this.L$1);
            return folioOverviewData;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e1, code lost:
    
        if (r9.updateOrder(r10, r8, r0) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addGratuity(int i, String str, double d, String str2, Continuation<? super AddGratuityResponseState> continuation) {
        AnonymousClass1 anonymousClass1;
        FolioRepository folioRepository;
        int i2;
        Response response;
        Order order;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAddGratuity = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objAddGratuity);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                GratuityAddRequest gratuityAddRequest = new GratuityAddRequest(Boxing.boxDouble(d), str2);
                anonymousClass1.L$0 = this;
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 1;
                objAddGratuity = assemblyServiceApiClient.addGratuity(str, gratuityAddRequest, anonymousClass1);
                if (objAddGratuity == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                i = anonymousClass1.I$0;
                this = (FolioRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAddGratuity);
            } else if (i4 == 2) {
                order = (Order) anonymousClass1.L$1;
                folioRepository = (FolioRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAddGratuity);
                if (order.getOrderId() != null && order.getGratuityEligible() != null) {
                    FolioHomeScreenOrderDao folioHomeScreenOrderDao = folioRepository.folioHomeScreenOrderDao;
                    String orderId = order.getOrderId();
                    Boolean gratuityEligible = order.getGratuityEligible();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAddGratuity);
            }
            return AddGratuitySuccess.INSTANCE;
            response = (Response) objAddGratuity;
            int i5 = i;
            folioRepository = this;
            i2 = i5;
        } catch (Exception e) {
            this.folioNewRelicHandler.recordHandledException(e);
            e.printStackTrace();
            int i6 = i;
            folioRepository = this;
            i2 = i6;
            response = null;
        }
        if (response == null || !response.isSuccessful()) {
            if (response != null) {
                int iCode = response.code();
                if (iCode == 400) {
                    return AddGratuityGeneralServiceError.INSTANCE;
                }
                if (iCode == 401) {
                    folioRepository.clearAppData();
                    return AddGratuityUnAuthorized.INSTANCE;
                }
                if (iCode == 404) {
                    return AddGratuityGeneralServiceError.INSTANCE;
                }
                if (iCode == 409) {
                    return AddGratuityConflictError.INSTANCE;
                }
                if (iCode == 423) {
                    return AddGratuityLocked.INSTANCE;
                }
                if (iCode == 500) {
                    return AddGratuityGeneralServiceError.INSTANCE;
                }
                return AddGratuityFailed.INSTANCE;
            }
            return AddGratuityNoResponseCode.INSTANCE;
        }
        GratuityAddResponse gratuityAddResponse = (GratuityAddResponse) response.body();
        Order order2 = gratuityAddResponse != null ? gratuityAddResponse.getOrder() : null;
        if (order2 != null) {
            order2.setId(i2);
            String personId = folioRepository.guestData.getPersonId();
            Intrinsics.checkNotNullExpressionValue(personId, "getPersonId(...)");
            order2.setPersonId(Boxing.boxLong(Long.parseLong(personId)));
            FolioOrderDao folioOrderDao = folioRepository.folioOrderDao;
            anonymousClass1.L$0 = folioRepository;
            anonymousClass1.L$1 = order2;
            anonymousClass1.label = 2;
            if (folioOrderDao.updateOrder(order2, anonymousClass1) != coroutine_suspended) {
                order = order2;
                if (order.getOrderId() != null) {
                    FolioHomeScreenOrderDao folioHomeScreenOrderDao2 = folioRepository.folioHomeScreenOrderDao;
                    String orderId2 = order.getOrderId();
                    Boolean gratuityEligible2 = order.getGratuityEligible();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                }
            }
            return coroutine_suspended;
        }
        return AddGratuitySuccess.INSTANCE;
    }

    private final void clearAppData() {
        DclApplicationGlobalActionListener dclApplicationGlobalActionListener = this.dclApplicationGlobalActionListener;
        if (dclApplicationGlobalActionListener != null) {
            dclApplicationGlobalActionListener.clearAppData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<HomeScreenOrder> convertOrderToHomeScreen(List<Order> orders) {
        if (orders == null) {
            return null;
        }
        List<Order> list = orders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Order order : list) {
            arrayList.add(new HomeScreenOrder(order.getCrewMember(), order.getExpireTime(), order.getPersonName(), order.getCabin(), order.getFinancialInfo(), order.getLedgerDetails(), order.getGratuityEligible(), order.getOrderId(), order.getPurchaseDetails(), order.getPersonId(), order.getId()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Order> convertHomeScreenToOrder(List<HomeScreenOrder> orders) {
        if (orders == null) {
            return null;
        }
        List<HomeScreenOrder> list = orders;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HomeScreenOrder homeScreenOrder : list) {
            arrayList.add(new Order(homeScreenOrder.getCrewMember(), homeScreenOrder.getExpireTime(), homeScreenOrder.getPersonName(), homeScreenOrder.getCabin(), homeScreenOrder.getFinancialInfo(), homeScreenOrder.getLedgerDetails(), homeScreenOrder.getGratuityEligible(), homeScreenOrder.getOrderId(), homeScreenOrder.getPurchaseDetails(), homeScreenOrder.getPersonId(), homeScreenOrder.getId()));
        }
        return arrayList;
    }
}
