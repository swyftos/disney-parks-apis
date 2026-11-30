package com.go.disney.disneycruise.app.navigation.viewmodels;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.net.ConnectivityManager;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.analytics.ShipTimeAnalytics;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.ext.LocalDateTimeUtils;
import com.go.disney.disneycruise.data.repository.ShipNetworkServiceRepository;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.model.NetworkVoyageStatus;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.Reader;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: compiled from: ShipNetworkViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0083\u00012\u00020\u0001:\u0002\u0083\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u001a\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010#\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00192\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00192\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\u00192\u0006\u0010-\u001a\u00020,2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0002002\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0014¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0019¢\u0006\u0004\b5\u00104J\r\u00106\u001a\u000200¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0019¢\u0006\u0004\b8\u00104J\r\u00109\u001a\u000200¢\u0006\u0004\b9\u00107J\r\u0010:\u001a\u00020!¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u000200¢\u0006\u0004\b<\u00107J\r\u0010=\u001a\u00020\u0019¢\u0006\u0004\b=\u00104J\r\u0010>\u001a\u000200¢\u0006\u0004\b>\u00107J\u0015\u0010A\u001a\u0002002\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u0004\u0018\u00010?¢\u0006\u0004\bC\u0010DJ%\u0010I\u001a\u00020\u00192\u0006\u0010E\u001a\u00020!2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u000200¢\u0006\u0004\bI\u0010JJ\u001d\u0010L\u001a\u00020\u00192\u0006\u0010K\u001a\u00020!2\u0006\u0010H\u001a\u000200¢\u0006\u0004\bL\u0010MJ%\u0010P\u001a\u00020\u00192\u0006\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020!2\u0006\u0010H\u001a\u000200¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010XR\u001b\u0010^\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010g\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010hR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002000j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR(\u0010n\u001a\b\u0012\u0004\u0012\u0002000m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bn\u0010p\"\u0004\bq\u0010rR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020!0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010lR(\u0010t\u001a\b\u0012\u0004\u0012\u00020!0m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010o\u001a\u0004\bu\u0010p\"\u0004\bv\u0010rR\u001c\u0010w\u001a\b\u0012\u0004\u0012\u0002000j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010lR(\u0010x\u001a\b\u0012\u0004\u0012\u0002000m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010o\u001a\u0004\bx\u0010p\"\u0004\by\u0010rR(\u0010z\u001a\b\u0012\u0004\u0012\u0002000m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010o\u001a\u0004\b{\u0010p\"\u0004\b|\u0010rR\u001c\u0010}\u001a\b\u0012\u0004\u0012\u0002000j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010lR(\u0010~\u001a\b\u0012\u0004\u0012\u0002000m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b~\u0010o\u001a\u0004\b~\u0010p\"\u0004\b\u007f\u0010rR\u001a\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/go/disney/disneycruise/data/repository/ShipNetworkServiceRepository;", "shipNetworkServiceRepository", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "dclCommonsComponent", "Lkotlinx/coroutines/CoroutineDispatcher;", "defaultDispatcher", "Lcom/go/disney/disneycruise/analytics/ShipTimeAnalytics;", "shipTimeAnalytics", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Landroid/app/Application;", "application", "<init>", "(Lcom/go/disney/disneycruise/data/repository/ShipNetworkServiceRepository;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/di/DclCommonsComponent;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/analytics/ShipTimeAnalytics;Lcom/go/disney/disneycruise/cache/GuestData;Landroid/app/Application;)V", "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/model/NetworkVoyageStatus;", SaslNonza.Response.ELEMENT, "", "elapsedRealTime", "", "handleSuccessfulVoyageResponse", "(Lretrofit2/Response;J)V", "body", "Lcom/go/disney/disneycruise/settings/ShipTimeCache;", "shipTimeCache", "applyShipTimeFromVoyageBody", "(Lcom/go/disney/disneycruise/model/NetworkVoyageStatus;Lcom/go/disney/disneycruise/settings/ShipTimeCache;J)V", "", "voyageStatusShipName", "applyVoyageStatusConnectionOutcome", "(Ljava/lang/String;Lcom/go/disney/disneycruise/model/NetworkVoyageStatus;Lcom/go/disney/disneycruise/settings/ShipTimeCache;)V", "handleFailedVoyageResponse", "(Lretrofit2/Response;)V", "trackVoyageStatusServiceError", Range.ATTR_OFFSET, "Ljava/time/ZoneOffset;", "parseShipTimeOffset", "(Ljava/lang/String;)Ljava/time/ZoneOffset;", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageShipData", "determineConnectedToWrongShip", "(Lcom/go/disney/disneycruise/cache/VoyageShipData;Ljava/lang/String;)V", "", "isVoyageStatusShipNameMissing", "(Ljava/lang/String;)Z", "onCleared", "()V", "onBackgrounded", "onForegrounded", "()Z", "fetchVoyageStatus", "isFetchingVoyage", "getCurrentShipName", "()Ljava/lang/String;", "hasVoyageStatusServiceFailed", "setNotConnectedToShipNetwork", "updateClock", "Ljava/time/LocalDateTime;", "shipNow", "postShipTimeLiveData", "(Ljava/time/LocalDateTime;)Z", "calculateShipTimeFromTimeStamp", "()Ljava/time/LocalDateTime;", "errorService", "", "code", "isAuthenticated", "trackServiceError", "(Ljava/lang/String;IZ)V", "dataError", "trackDataError", "(Ljava/lang/String;Z)V", "now", "actual", "trackDataTimeError", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/go/disney/disneycruise/data/repository/ShipNetworkServiceRepository;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/go/disney/disneycruise/analytics/ShipTimeAnalytics;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Landroid/content/ContentResolver;", "contentResolver$delegate", "Lkotlin/Lazy;", "getContentResolver", "()Landroid/content/ContentResolver;", "contentResolver", "Landroid/net/ConnectivityManager;", "connectivityManager$delegate", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "connectivityManager", "Ljava/util/concurrent/ScheduledExecutorService;", "_executor", "Ljava/util/concurrent/ScheduledExecutorService;", "_timerInterval", "J", "_errorStateAllowedTimeVarianceInMinutes", "Landroidx/lifecycle/MutableLiveData;", "_isConnectedToShipNetwork", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "isConnectedToShipNetwork", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "setConnectedToShipNetwork", "(Landroidx/lifecycle/LiveData;)V", "_shipTime", "shipTime", "getShipTime", "setShipTime", "_isShipTimeErrorState", "isShipTimeErrorState", "setShipTimeErrorState", "shipNetworkObserver", "getShipNetworkObserver", "setShipNetworkObserver", "_isFetchingVoyageStatus", "isFetchingVoyageStatus", "setFetchingVoyageStatus", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nShipNetworkViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShipNetworkViewModel.kt\ncom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,389:1\n1#2:390\n*E\n"})
public final class ShipNetworkViewModel extends AndroidViewModel {
    private static LocalDateTime currentShipDateAndTime;
    private static ZoneOffset currentShipTimeOffset;
    private static Long elapsedMillis;
    private static boolean hasFetchedVoyageStatus;
    private static ShipNetworkViewModel instance;
    private static boolean isVoyageStatusFailure;
    private final long _errorStateAllowedTimeVarianceInMinutes;
    private ScheduledExecutorService _executor;
    private final MutableLiveData<Boolean> _isConnectedToShipNetwork;
    private MutableLiveData<Boolean> _isFetchingVoyageStatus;
    private MutableLiveData<Boolean> _isShipTimeErrorState;
    private MutableLiveData<String> _shipTime;
    private final long _timerInterval;

    /* JADX INFO: renamed from: connectivityManager$delegate, reason: from kotlin metadata */
    private final Lazy connectivityManager;

    /* JADX INFO: renamed from: contentResolver$delegate, reason: from kotlin metadata */
    private final Lazy contentResolver;
    private CoroutineScope coroutineScope;
    private final DclCommonsComponent dclCommonsComponent;
    private final CoroutineDispatcher defaultDispatcher;
    private final GtmConfig gtmConfig;
    private final GuestData guestData;
    private LiveData<Boolean> isConnectedToShipNetwork;
    private LiveData<Boolean> isFetchingVoyageStatus;
    private LiveData<Boolean> isShipTimeErrorState;
    private final NetworkConnectionHelper networkConnectionHelper;
    private LiveData<Boolean> shipNetworkObserver;
    private final ShipNetworkServiceRepository shipNetworkServiceRepository;
    private LiveData<String> shipTime;
    private final ShipTimeAnalytics shipTimeAnalytics;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MutableLiveData<Boolean> _shipNetworkObserver = new MutableLiveData<>(Boolean.FALSE);
    private static boolean isErrorRegister = true;

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ShipNetworkViewModel(ShipNetworkServiceRepository shipNetworkServiceRepository, GtmConfig gtmConfig, NetworkConnectionHelper networkConnectionHelper, DclCommonsComponent dclCommonsComponent, CoroutineDispatcher defaultDispatcher, ShipTimeAnalytics shipTimeAnalytics, GuestData guestData, final Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(shipNetworkServiceRepository, "shipNetworkServiceRepository");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(dclCommonsComponent, "dclCommonsComponent");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(shipTimeAnalytics, "shipTimeAnalytics");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(application, "application");
        this.shipNetworkServiceRepository = shipNetworkServiceRepository;
        this.gtmConfig = gtmConfig;
        this.networkConnectionHelper = networkConnectionHelper;
        this.dclCommonsComponent = dclCommonsComponent;
        this.defaultDispatcher = defaultDispatcher;
        this.shipTimeAnalytics = shipTimeAnalytics;
        this.guestData = guestData;
        this.contentResolver = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return application.getContentResolver();
            }
        });
        this.connectivityManager = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShipNetworkViewModel.connectivityManager_delegate$lambda$1(application);
            }
        });
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        this._executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this._timerInterval = 500L;
        this._errorStateAllowedTimeVarianceInMinutes = 5L;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._isConnectedToShipNetwork = mutableLiveData;
        this.isConnectedToShipNetwork = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._shipTime = mutableLiveData2;
        this.shipTime = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._isShipTimeErrorState = mutableLiveData3;
        this.isShipTimeErrorState = mutableLiveData3;
        this.shipNetworkObserver = _shipNetworkObserver;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._isFetchingVoyageStatus = mutableLiveData4;
        this.isFetchingVoyageStatus = mutableLiveData4;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this._isFetchingVoyageStatus.postValue(Boolean.FALSE);
        isVoyageStatusFailure = false;
        this._executor.scheduleAtFixedRate(new Runnable() { // from class: com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.updateClock();
            }
        }, 0L, 500L, TimeUnit.MILLISECONDS);
    }

    private final ConnectivityManager getConnectivityManager() {
        return (ConnectivityManager) this.connectivityManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConnectivityManager connectivityManager_delegate$lambda$1(Application application) {
        Object systemService = application.getSystemService(AnalyticsConstants.CONNECTIVITY);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    public final LiveData<Boolean> isConnectedToShipNetwork() {
        return this.isConnectedToShipNetwork;
    }

    public final LiveData<String> getShipTime() {
        return this.shipTime;
    }

    public final LiveData<Boolean> isShipTimeErrorState() {
        return this.isShipTimeErrorState;
    }

    public final LiveData<Boolean> getShipNetworkObserver() {
        return this.shipNetworkObserver;
    }

    public final LiveData<Boolean> isFetchingVoyageStatus() {
        return this.isFetchingVoyageStatus;
    }

    public final void onBackgrounded() {
        hasFetchedVoyageStatus = false;
    }

    public final boolean onForegrounded() {
        if (getConnectivityManager().getActiveNetwork() == null || getConnectivityManager().getNetworkCapabilities(getConnectivityManager().getActiveNetwork()) == null || !this.networkConnectionHelper.isConnectedToShipNetwork()) {
            setNotConnectedToShipNetwork();
            return false;
        }
        if (hasFetchedVoyageStatus || Intrinsics.areEqual(this._isFetchingVoyageStatus.getValue(), Boolean.TRUE)) {
            return false;
        }
        fetchVoyageStatus();
        return true;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel$fetchVoyageStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: ShipNetworkViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel$fetchVoyageStatus$1", f = "ShipNetworkViewModel.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShipNetworkViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShipNetworkViewModel.this._isFetchingVoyageStatus.postValue(Boxing.boxBoolean(true));
                ShipNetworkServiceRepository shipNetworkServiceRepository = ShipNetworkViewModel.this.shipNetworkServiceRepository;
                this.label = 1;
                obj = shipNetworkServiceRepository.fetchVoyageStatus(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Response response = (Response) obj;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (response == null || !response.isSuccessful()) {
                ShipNetworkViewModel.this.handleFailedVoyageResponse(response);
            } else {
                ShipNetworkViewModel.this.handleSuccessfulVoyageResponse(response, jElapsedRealtime);
            }
            ShipNetworkViewModel.hasFetchedVoyageStatus = true;
            return Unit.INSTANCE;
        }
    }

    public final void fetchVoyageStatus() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, this.defaultDispatcher, null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessfulVoyageResponse(Response<NetworkVoyageStatus> response, long elapsedRealTime) {
        ShipTimeCache shipTimeCacheProvideShipTimeCache = this.dclCommonsComponent.provideShipTimeCache();
        VoyageShipData voyageShipDataProvideVoyageShipData = this.dclCommonsComponent.provideVoyageShipData();
        NetworkVoyageStatus networkVoyageStatusBody = response.body();
        String currentShipName = networkVoyageStatusBody != null ? networkVoyageStatusBody.getCurrentShipName() : null;
        if (networkVoyageStatusBody != null) {
            this.gtmConfig.setConnectedToShipNetwork(networkVoyageStatusBody.getConnectedToShipNetwork());
        }
        Intrinsics.checkNotNull(voyageShipDataProvideVoyageShipData);
        determineConnectedToWrongShip(voyageShipDataProvideVoyageShipData, currentShipName);
        Intrinsics.checkNotNull(shipTimeCacheProvideShipTimeCache);
        applyShipTimeFromVoyageBody(networkVoyageStatusBody, shipTimeCacheProvideShipTimeCache, elapsedRealTime);
        applyVoyageStatusConnectionOutcome(currentShipName, networkVoyageStatusBody, shipTimeCacheProvideShipTimeCache);
        this._isFetchingVoyageStatus.postValue(Boolean.FALSE);
        isErrorRegister = false;
    }

    private final void applyShipTimeFromVoyageBody(NetworkVoyageStatus body, ShipTimeCache shipTimeCache, long elapsedRealTime) {
        String currentShipTimeOffset2;
        String currentShipDateAndTime2;
        if (body != null && (currentShipDateAndTime2 = body.getCurrentShipDateAndTime()) != null) {
            elapsedMillis = Long.valueOf(elapsedRealTime);
            shipTimeCache.setShipTimeElapsedMillis(elapsedRealTime);
            LocalDateTime localDateTimePlusSeconds = LocalDateTime.parse(currentShipDateAndTime2, DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm a", Locale.US)).plusSeconds(LocalDateTime.now().getSecond());
            currentShipDateAndTime = localDateTimePlusSeconds;
            shipTimeCache.setCurrentShipDateAndTime(String.valueOf(localDateTimePlusSeconds));
        }
        if (body == null || (currentShipTimeOffset2 = body.getCurrentShipTimeOffset()) == null) {
            return;
        }
        ZoneOffset shipTimeOffset = parseShipTimeOffset(currentShipTimeOffset2);
        currentShipTimeOffset = shipTimeOffset;
        Intrinsics.checkNotNull(shipTimeOffset);
        String id = shipTimeOffset.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        shipTimeCache.setCurrentShipTimeOffset(id);
    }

    private final void applyVoyageStatusConnectionOutcome(String voyageStatusShipName, NetworkVoyageStatus body, ShipTimeCache shipTimeCache) {
        if (isVoyageStatusShipNameMissing(voyageStatusShipName)) {
            isVoyageStatusFailure = true;
            setNotConnectedToShipNetwork();
            return;
        }
        if (voyageStatusShipName != null) {
            shipTimeCache.setVoyageStatusShipName(voyageStatusShipName);
        }
        this._isConnectedToShipNetwork.postValue(body != null ? Boolean.valueOf(body.getConnectedToShipNetwork()) : null);
        _shipNetworkObserver.postValue(body != null ? Boolean.valueOf(body.getConnectedToShipNetwork()) : null);
        isVoyageStatusFailure = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailedVoyageResponse(Response<NetworkVoyageStatus> response) {
        trackVoyageStatusServiceError(response);
        isVoyageStatusFailure = true;
        setNotConnectedToShipNetwork();
        this._isFetchingVoyageStatus.postValue(Boolean.FALSE);
    }

    private final void trackVoyageStatusServiceError(Response<NetworkVoyageStatus> response) {
        Reader readerCharStream;
        String text;
        if (response == null) {
            trackServiceError("response == null", 500, this.guestData.isAuthenticated());
            return;
        }
        ResponseBody responseBodyErrorBody = response.errorBody();
        if (responseBodyErrorBody == null || (readerCharStream = responseBodyErrorBody.charStream()) == null || (text = TextStreamsKt.readText(readerCharStream)) == null) {
            return;
        }
        try {
            String string = JSONObjectInstrumentation.toString(new JSONObject(text));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            trackServiceError(string, response.code(), this.guestData.isAuthenticated());
        } catch (JSONException unused) {
            trackServiceError("Error response json not valid", response.code(), this.guestData.isAuthenticated());
        }
    }

    private final ZoneOffset parseShipTimeOffset(String offset) {
        if (StringsKt.startsWith$default(offset, "+", false, 2, (Object) null) || StringsKt.startsWith$default(offset, "-", false, 2, (Object) null)) {
            ZoneOffset zoneOffsetOf = ZoneOffset.of(offset);
            Intrinsics.checkNotNull(zoneOffsetOf);
            return zoneOffsetOf;
        }
        ZoneOffset zoneOffsetOf2 = ZoneOffset.of('+' + offset);
        Intrinsics.checkNotNull(zoneOffsetOf2);
        return zoneOffsetOf2;
    }

    public final boolean isFetchingVoyage() {
        Boolean value = this._isFetchingVoyageStatus.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final String getCurrentShipName() {
        return this.dclCommonsComponent.provideShipTimeCache().formattedCurrentShipName();
    }

    public final boolean hasVoyageStatusServiceFailed() {
        return isVoyageStatusFailure;
    }

    public final void setNotConnectedToShipNetwork() {
        this.networkConnectionHelper.setConnectedToWrongShip(false);
        this.gtmConfig.setConnectedToShipNetwork(false);
        MutableLiveData<Boolean> mutableLiveData = this._isConnectedToShipNetwork;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        _shipNetworkObserver.postValue(bool);
    }

    public final boolean updateClock() {
        LocalDateTime localDateTimeCalculateShipTimeFromTimeStamp = calculateShipTimeFromTimeStamp();
        if (localDateTimeCalculateShipTimeFromTimeStamp == null) {
            return false;
        }
        return postShipTimeLiveData(localDateTimeCalculateShipTimeFromTimeStamp);
    }

    public final boolean postShipTimeLiveData(LocalDateTime shipNow) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(shipNow, "shipNow");
        try {
            str = DateTimeFormatter.ofPattern(FolioConstants.PATTERN_DISPLAY_TIME, Locale.getDefault()).format(shipNow);
        } catch (Exception e) {
            if (!isErrorRegister) {
                isErrorRegister = true;
                trackDataError(ExceptionsKt.stackTraceToString(e), this.guestData.isAuthenticated());
            }
            str = "";
        }
        if (this._shipTime.getValue() == null || !Intrinsics.areEqual(this._shipTime.getValue(), str)) {
            this._shipTime.postValue(str);
            z = true;
        } else {
            z = false;
        }
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        boolean zIsWithin = LocalDateTimeUtils.isWithin(localDateTimeNow, this._errorStateAllowedTimeVarianceInMinutes, ChronoUnit.MINUTES, shipNow);
        boolean z2 = !zIsWithin;
        if (this._isShipTimeErrorState.getValue() != null && Intrinsics.areEqual(this._isShipTimeErrorState.getValue(), Boolean.valueOf(z2))) {
            return z;
        }
        if (!isErrorRegister && !zIsWithin) {
            isErrorRegister = true;
            String str2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(LocalDateTime.now());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(shipNow);
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            trackDataTimeError(str2, str3, this.guestData.isAuthenticated());
        }
        this._isShipTimeErrorState.postValue(Boolean.valueOf(z2));
        return true;
    }

    public final LocalDateTime calculateShipTimeFromTimeStamp() {
        long jShipTimeElapsedMillis;
        ShipTimeCache shipTimeCacheProvideShipTimeCache = this.dclCommonsComponent.provideShipTimeCache();
        LocalDateTime localDateTime = currentShipDateAndTime;
        if (localDateTime != null) {
            Intrinsics.checkNotNull(localDateTime);
        } else if (shipTimeCacheProvideShipTimeCache.currentShipDateAndTime().length() > 0) {
            localDateTime = LocalDateTime.parse(shipTimeCacheProvideShipTimeCache.currentShipDateAndTime());
            Intrinsics.checkNotNull(localDateTime);
        } else {
            if (!isErrorRegister) {
                isErrorRegister = true;
                trackDataError("VoyageStatus & Settings variables failed to load", this.guestData.isAuthenticated());
            }
            return null;
        }
        Long l = elapsedMillis;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            jShipTimeElapsedMillis = l.longValue();
        } else {
            if (shipTimeCacheProvideShipTimeCache.shipTimeElapsedMillis() == 0) {
                return null;
            }
            jShipTimeElapsedMillis = shipTimeCacheProvideShipTimeCache.shipTimeElapsedMillis();
        }
        return localDateTime.plus(SystemClock.elapsedRealtime() - jShipTimeElapsedMillis, (TemporalUnit) ChronoUnit.MILLIS);
    }

    private final void determineConnectedToWrongShip(VoyageShipData voyageShipData, String voyageStatusShipName) {
        boolean z = false;
        if (isVoyageStatusShipNameMissing(voyageStatusShipName)) {
            this.networkConnectionHelper.setConnectedToWrongShip(false);
            return;
        }
        NetworkConnectionHelper networkConnectionHelper = this.networkConnectionHelper;
        String shipName = voyageShipData.getShipName();
        if (shipName != null && shipName.length() != 0 && !StringsKt.equals(voyageShipData.getShipName(), voyageStatusShipName, true)) {
            z = true;
        }
        networkConnectionHelper.setConnectedToWrongShip(z);
    }

    private final boolean isVoyageStatusShipNameMissing(String voyageStatusShipName) {
        return voyageStatusShipName == null || StringsKt.isBlank(voyageStatusShipName);
    }

    public final void trackServiceError(String errorService, int code, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(errorService, "errorService");
        this.shipTimeAnalytics.trackShipServiceErrorState(errorService, code, isAuthenticated);
    }

    public final void trackDataError(String dataError, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(dataError, "dataError");
        this.shipTimeAnalytics.trackShipDataErrorState(dataError, isAuthenticated);
    }

    public final void trackDataTimeError(String now, String actual, boolean isAuthenticated) {
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(actual, "actual");
        this.shipTimeAnalytics.trackShipDataErrorTimeDifferenceState(now, actual, isAuthenticated);
    }

    /* JADX INFO: compiled from: ShipNetworkViewModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "getInstance", "(Landroidx/fragment/app/FragmentActivity;)Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "", "hasFetchedVoyageStatus", "Z", "isVoyageStatusFailure", "", "elapsedMillis", "Ljava/lang/Long;", "Ljava/time/LocalDateTime;", "currentShipDateAndTime", "Ljava/time/LocalDateTime;", "Ljava/time/ZoneOffset;", "currentShipTimeOffset", "Ljava/time/ZoneOffset;", "Landroidx/lifecycle/MutableLiveData;", "_shipNetworkObserver", "Landroidx/lifecycle/MutableLiveData;", "instance", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShipNetworkViewModel getInstance(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (ShipNetworkViewModel.instance != null) {
                ShipNetworkViewModel shipNetworkViewModel = ShipNetworkViewModel.instance;
                if (shipNetworkViewModel != null) {
                    return shipNetworkViewModel;
                }
                Intrinsics.throwUninitializedPropertyAccessException("instance");
                return null;
            }
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
            ShipNetworkViewModel.instance = (ShipNetworkViewModel) ViewModelProviders.of(activity, ((DclCommonsComponentProvider) application).getDclCommonsComponent().provideViewModelFactory()).get(ShipNetworkViewModel.class);
            ShipNetworkViewModel shipNetworkViewModel2 = ShipNetworkViewModel.instance;
            if (shipNetworkViewModel2 != null) {
                return shipNetworkViewModel2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
    }
}
