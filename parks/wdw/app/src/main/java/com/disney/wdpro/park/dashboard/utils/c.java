package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.facility.dto.ThemeableHeaderCTADTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.facility.dto.ThemeableHeaderModuleDTO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.park.settings.u;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u0000 l2\u00020\u0001:\u0001mBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u00020\u0016*\u00020\u00162\u0006\u0010)\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001c¢\u0006\u0004\b,\u0010\u001eJ\u001f\u0010-\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b-\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R(\u00107\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010\u001e\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010>\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b>\u00108\u0012\u0004\bA\u0010\u001e\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R(\u0010B\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bB\u00108\u0012\u0004\bE\u0010\u001e\u001a\u0004\bC\u0010:\"\u0004\bD\u0010<R(\u0010$\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b$\u00108\u0012\u0004\bH\u0010\u001e\u001a\u0004\bF\u0010:\"\u0004\bG\u0010<R(\u0010I\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\bI\u00108\u0012\u0004\bL\u0010\u001e\u001a\u0004\bJ\u0010:\"\u0004\bK\u0010<R\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bN\u0010P\"\u0004\bQ\u0010RR\"\u0010S\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010O\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR\"\u0010V\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00108\u001a\u0004\bW\u0010:\"\u0004\bX\u0010<R$\u0010Y\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u00108\u001a\u0004\bZ\u0010:\"\u0004\b[\u0010<R\"\u0010\\\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u00108\u001a\u0004\b]\u0010:\"\u0004\b^\u0010<R$\u0010_\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u00108\u001a\u0004\b`\u0010:\"\u0004\ba\u0010<R\u001e\u0010b\u001a\u0004\u0018\u00010M8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010PR\"\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010h8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006n"}, d2 = {"Lcom/disney/wdpro/park/dashboard/utils/c;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/park/analytics/i;", c.APP_INSTANCE_ID, "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "Lcom/disney/wdpro/commons/utils/e;", "commonsLocationUtils", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/park/analytics/i;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/park/settings/u;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/k;Lcom/disney/wdpro/commons/utils/e;)V", "", "eventType", "action", "Lkotlinx/coroutines/f2;", "i", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "", "j", "()V", "m", "channelID", "imageDescription", "l", "(Ljava/lang/String;Ljava/lang/String;)V", "themeableSubscriber", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "themeableHeaderData", "g", "(Ljava/lang/String;Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)V", "prefix", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "k", "h", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/park/analytics/i;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/k;", "Lcom/disney/wdpro/commons/utils/e;", c.ID_REPLICATOR_STATUS, "Ljava/lang/String;", "getAppInstanceIdReplicatorStatus", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "getAppInstanceIdReplicatorStatus$annotations", c.SECURE_REPLICATOR_STATUS, "getSecureReplicatorStatus", "t", "getSecureReplicatorStatus$annotations", c.DASHBOARD_EVENT_TYPE, "getDashboardEventType", "r", "getDashboardEventType$annotations", "getThemeableSubscriber", "setThemeableSubscriber", "getThemeableSubscriber$annotations", c.ACTION_TYPE, "getActionType", "n", "getActionType$annotations", "", c.IS_VALID_DTO, "Z", "()Z", "u", "(Z)V", c.FEATURE_ENABLED, "getFeatureEnabled", "s", c.COMPONENT, "getComponent", "setComponent", c.AVATAR_NAME, "getAvatarName", "p", "channel", "getChannel", "q", "rev", "getRev", "setRev", "isOnProperty", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "d", c.DTO_MODULES_ENABLED, "", "e", "()Ljava/util/Map;", "themeableHeaderEventAttributes", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThemeableHeaderNewRelicHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeableHeaderNewRelicHelper.kt\ncom/disney/wdpro/park/dashboard/utils/ThemeableHeaderNewRelicHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
public final class c {

    @NotNull
    private static final String ACTION_TYPE = "actionType";

    @NotNull
    public static final String ACTION_TYPE_SYSTEM_ERROR = "systemError";

    @NotNull
    public static final String ACTION_TYPE_SYSTEM_LOG = "systemLog";

    @NotNull
    public static final String ACTION_TYPE_SYSTEM_WARNING = "systemWarning";

    @NotNull
    public static final String ACTION_TYPE_USER = "systemUser";

    @NotNull
    public static final String APP_INSTANCE_ID = "appInstanceId";

    @NotNull
    private static final String AVATAR_NAME = "avatarName";

    @NotNull
    public static final String CLOSED = "closed";

    @NotNull
    public static final String COMMONS = "common";

    @NotNull
    private static final String COMPONENT = "component";

    @NotNull
    public static final String CONNECTING = "connecting";

    @NotNull
    private static final String CURRENT_SUBSCRIBER = "currentSubscriber";

    @NotNull
    private static final String DASHBOARD_EVENT_TYPE = "dashboardEventType";

    @NotNull
    public static final String DASHBOARD_VIEW_UNDER_TUTORIAL = "dashboardViewUnderTutorial";

    @NotNull
    public static final String DID_APPEAR = "didAppear";

    @NotNull
    public static final String DID_DISAPPEAR = "didDisappear";

    @NotNull
    private static final String DTO_MODULES_ENABLED = "dtoModulesEnabled";

    @NotNull
    public static final String FAILED = "failed";

    @NotNull
    private static final String FEATURE_ENABLED = "featureEnabled";

    @NotNull
    public static final String GUEST_IS_ON_PROPERTY_CHANGED = "guestIsOnPropertyChanged";

    @NotNull
    private static final String HAS_INTERNET_CONNECTION = "hasInternetConnection";

    @NotNull
    private static final String ID = "id";

    @NotNull
    private static final String ID_REPLICATOR_STATUS = "appInstanceIdReplicatorStatus";

    @NotNull
    public static final String INITIAL_LOAD = "initialLoad";

    @NotNull
    private static final String IS_LOGGED_IN = "isLoggedIn";
    private static final boolean IS_ON_PROPERTY_BY_DEFAULT = true;

    @NotNull
    private static final String IS_VALID_DTO = "isValidDTO";

    @NotNull
    public static final String LOGIN = "login";

    @NotNull
    public static final String LOGOUT = "logout";

    @NotNull
    private static final String NEW_DTO_WRITE_REQUEST = "newDtoWriteRequest";

    @NotNull
    private static final String NEW_THEME = "newTheme";

    @NotNull
    private static final String ON_PROPERTY = "onProperty";

    @NotNull
    public static final String OPEN = "open";

    @NotNull
    private static final String REPLICATOR_FAILED = "replicatorFailed";

    @NotNull
    private static final String REV_DOC = "Rev_doc";

    @NotNull
    public static final String SECURE = "secure";

    @NotNull
    private static final String SECURE_REPLICATOR_STATUS = "secureReplicatorStatus";

    @NotNull
    private static final String SERVICE_ENVIRONMENT = "serviceEnvironment";

    @NotNull
    private static final String THEMEABLE_DTONOT_LOADED = "themeableDTONotLoaded";

    @NotNull
    private static final String THEMEABLE_HEADER_UPDATE = "themeableHeaderUpdate";

    @NotNull
    private static final String THEME_IMAGE_DESCRIPTION = "themeImageDescription";

    @NotNull
    public static final String WILL_APPEAR = "willAppear";

    @NotNull
    public static final String WILL_ENTER_FOREGROUND = "willEnterForeground";

    @NotNull
    private String actionType;

    @NotNull
    private final i appInstanceId;

    @NotNull
    private String appInstanceIdReplicatorStatus;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Nullable
    private String avatarName;

    @NotNull
    private String channel;

    @NotNull
    private final com.disney.wdpro.commons.utils.e commonsLocationUtils;

    @NotNull
    private String component;

    @NotNull
    private final o crashHelper;

    @NotNull
    private String dashboardEventType;
    private boolean featureEnabled;

    @Nullable
    private Boolean isOnProperty;
    private boolean isValidDTO;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final k mapConfiguration;

    @NotNull
    private final u parkLibSecretConfig;

    @NotNull
    private final v reachabilityMonitor;

    @Nullable
    private String rev;

    @NotNull
    private String secureReplicatorStatus;

    @NotNull
    private String themeableSubscriber;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.utils.ThemeableHeaderNewRelicHelper$recordCustomEvent$1", f = "ThemeableHeaderNewRelicHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $action;
        final /* synthetic */ String $eventType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$action = str;
            this.$eventType = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(this.$action, this.$eventType, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.n(this.$action);
            c.this.crashHelper.recordCustomEvent(this.$eventType, (String) null, com.disney.wdpro.support.util.l.c(c.this.e()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public c(@NotNull o oVar, @NotNull i iVar, @NotNull v vVar, @NotNull LiveConfigurations liveConfigurations, @NotNull AuthenticationManager authenticationManager, @NotNull u uVar, @NotNull l lVar, @NotNull k kVar, @NotNull com.disney.wdpro.commons.utils.e eVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(iVar, APP_INSTANCE_ID);
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(eVar, "commonsLocationUtils");
        this.crashHelper = oVar;
        this.appInstanceId = iVar;
        this.reachabilityMonitor = vVar;
        this.liveConfigurations = liveConfigurations;
        this.authenticationManager = authenticationManager;
        this.parkLibSecretConfig = uVar;
        this.locationMonitor = lVar;
        this.mapConfiguration = kVar;
        this.commonsLocationUtils = eVar;
        this.appInstanceIdReplicatorStatus = CLOSED;
        this.secureReplicatorStatus = CLOSED;
        this.dashboardEventType = INITIAL_LOAD;
        this.themeableSubscriber = COMMONS;
        this.actionType = ACTION_TYPE_USER;
        String name = c.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.component = name;
        this.channel = "";
    }

    private final String c(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(".");
        sb.append((CharSequence) sb);
        return sb.toString();
    }

    private final boolean d() {
        if (this.isValidDTO && this.featureEnabled) {
            return IS_ON_PROPERTY_BY_DEFAULT;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> e() {
        Pair pair = TuplesKt.to(APP_INSTANCE_ID, this.appInstanceId.getAppId());
        Pair pair2 = TuplesKt.to(ID_REPLICATOR_STATUS, this.appInstanceIdReplicatorStatus);
        Pair pair3 = TuplesKt.to(DTO_MODULES_ENABLED, Boolean.valueOf(d()));
        Pair pair4 = TuplesKt.to(FEATURE_ENABLED, Boolean.valueOf(this.featureEnabled));
        Pair pair5 = TuplesKt.to(SECURE_REPLICATOR_STATUS, this.secureReplicatorStatus);
        v.c cVarS = this.reachabilityMonitor.s();
        Pair pair6 = TuplesKt.to(HAS_INTERNET_CONNECTION, Boolean.valueOf(cVarS != null ? cVarS.b() : false));
        Pair pair7 = TuplesKt.to(IS_LOGGED_IN, Boolean.valueOf(this.authenticationManager.isUserAuthenticated()));
        Pair pair8 = TuplesKt.to(IS_VALID_DTO, Boolean.valueOf(this.isValidDTO));
        Boolean boolF = f();
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to("onProperty", Boolean.valueOf(boolF != null ? boolF.booleanValue() : IS_ON_PROPERTY_BY_DEFAULT)), TuplesKt.to(SERVICE_ENVIRONMENT, this.parkLibSecretConfig.getSelectedEnvironment()), TuplesKt.to(COMPONENT, this.component), TuplesKt.to(CURRENT_SUBSCRIBER, this.themeableSubscriber), TuplesKt.to(DASHBOARD_EVENT_TYPE, this.dashboardEventType), TuplesKt.to(ACTION_TYPE, this.actionType), TuplesKt.to(REV_DOC, this.rev)});
    }

    private final Boolean f() {
        boolean zBooleanValue;
        Boolean bool = this.isOnProperty;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            com.disney.wdpro.commons.utils.e eVar = this.commonsLocationUtils;
            Boolean boolIsOnPropertyByDefault = this.liveConfigurations.isOnPropertyByDefault();
            boolean zA = eVar.a(boolIsOnPropertyByDefault != null ? boolIsOnPropertyByDefault.booleanValue() : true, IS_ON_PROPERTY_BY_DEFAULT);
            this.isOnProperty = Boolean.valueOf(zA);
            zBooleanValue = zA;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    private final void g(String themeableSubscriber, ThemeableHeaderDataDTO themeableHeaderData) {
        String strC;
        ThemeableHeaderCTADTO centralImage;
        int iHashCode = themeableSubscriber.hashCode();
        if (iHashCode != -1912492655) {
            if (iHashCode != -1354814997) {
                if (iHashCode == -906273929 && themeableSubscriber.equals(SECURE)) {
                    String str = this.channel;
                    String userSwid = this.authenticationManager.getUserSwid();
                    if (userSwid == null) {
                        userSwid = "MISSING_SWID";
                    }
                    strC = c(str, userSwid);
                } else {
                    strC = this.channel;
                }
            } else if (themeableSubscriber.equals(COMMONS)) {
                strC = this.channel;
            } else {
                strC = this.channel;
            }
        } else if (themeableSubscriber.equals(APP_INSTANCE_ID)) {
            strC = c(this.channel, this.appInstanceId.getAppId());
        } else {
            strC = this.channel;
        }
        ThemeableHeaderModuleDTO themeHeaderModule = themeableHeaderData.getThemeHeaderModule();
        String accessibility = (themeHeaderModule == null || (centralImage = themeHeaderModule.getCentralImage()) == null) ? null : centralImage.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        l(strC, accessibility);
    }

    private final f2 i(String eventType, String action) {
        return kotlinx.coroutines.i.d(x1.a, (CoroutineContext) null, (r0) null, new b(action, eventType, null), 3, (Object) null);
    }

    private final void j() {
        i(NEW_DTO_WRITE_REQUEST, ACTION_TYPE_SYSTEM_LOG);
    }

    private final void l(String channelID, String imageDescription) {
        this.crashHelper.recordCustomEvent(NEW_THEME, ACTION_TYPE_SYSTEM_LOG, com.disney.wdpro.support.util.l.c(MapsKt.mapOf(new Pair[]{TuplesKt.to(AVATAR_NAME, this.avatarName), TuplesKt.to(ID, channelID), TuplesKt.to(THEME_IMAGE_DESCRIPTION, imageDescription)})));
    }

    private final void m() {
        i(THEMEABLE_DTONOT_LOADED, ACTION_TYPE_SYSTEM_WARNING);
    }

    public final void h(@NotNull String themeableSubscriber, @Nullable ThemeableHeaderDataDTO themeableHeaderData) {
        Intrinsics.checkNotNullParameter(themeableSubscriber, "themeableSubscriber");
        this.themeableSubscriber = themeableSubscriber;
        if (themeableHeaderData == null) {
            m();
            return;
        }
        String rev = themeableHeaderData.getRev();
        if (rev == null) {
            rev = "";
        }
        this.rev = rev;
        j();
        g(themeableSubscriber, themeableHeaderData);
    }

    public final void k() {
        i(REPLICATOR_FAILED, ACTION_TYPE_SYSTEM_ERROR);
    }

    public final void n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionType = str;
    }

    public final void o(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appInstanceIdReplicatorStatus = str;
    }

    public final void p(@Nullable String str) {
        this.avatarName = str;
    }

    public final void q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void r(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardEventType = str;
    }

    public final void s(boolean z) {
        this.featureEnabled = z;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secureReplicatorStatus = str;
    }

    public final void u(boolean z) {
        this.isValidDTO = z;
    }
}
