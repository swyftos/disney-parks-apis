package com.disney.wdpro.profile_ui.identity;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.httpclient.g;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.identity.events.DeleteProfileEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityFlowEvent;
import com.disney.wdpro.profile_ui.identity.events.ReauthEvent;
import com.disney.wdpro.profile_ui.identity.events.UpdateProfileEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityProfile;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020\u00182\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b,\u0010-J\u0018\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\b0\u00101J'\u00106\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b8\u00107J\u001b\u00109\u001a\u00020\u00182\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b;\u00107J'\u0010<\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b<\u00107J1\u0010>\u001a\u00020\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u0002020=2\b\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u00020\u00182\n\u0010+\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\b@\u0010AJ\u0018\u0010D\u001a\u00020\u00182\u0006\u0010C\u001a\u00020BH\u0096@¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0018H\u0016¢\u0006\u0004\bF\u0010\u001eJ\u0018\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020GH\u0096@¢\u0006\u0004\bJ\u0010KJ\u001a\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010H\u001a\u00020GH\u0096@¢\u0006\u0004\bM\u0010KJ\u001a\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010N\u001a\u00020GH\u0096@¢\u0006\u0004\bP\u0010KJ\u0018\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bT\u0010UJ\u0018\u0010V\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bV\u0010UJ\u0010\u0010W\u001a\u00020SH\u0096@¢\u0006\u0004\bW\u0010XJ\u0018\u0010Y\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bY\u0010UR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010_R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010`R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010aR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010bR(\u0010d\u001a\b\u0012\u0004\u0012\u0002020c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iRW\u0010m\u001aB\u0012\f\u0012\n k*\u0004\u0018\u00010202\u0012\f\u0012\n k*\u0004\u0018\u00010202 k* \u0012\f\u0012\n k*\u0004\u0018\u00010202\u0012\f\u0012\n k*\u0004\u0018\u00010202\u0018\u00010l0j8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR$\u0010q\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010z\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0016\u0010}\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010tR\u0016\u0010\u0081\u0001\u001a\u00020~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0017\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "oAuthNotifier", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "invocationCache", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "newRelicLogger", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/midichlorian/InvocationCache;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lqm/j;Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;)V", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "userMinimumProfile", "", "postLoginActions", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)V", "postRegistrationActions", "postReauthActions", "postLogoutActions", "()V", "postUpdateProfileActions", "getExpandedProfile", "()Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "identityProfile", "storeProfile", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;)V", "updateProfile", "Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "getUserMinimumProfileBuilder", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;)Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityFlowEvent;", "event", "validateLoginEvent", "(Lcom/disney/wdpro/profile_ui/identity/events/IdentityFlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "validateRefreshEvent", "(Lcom/disney/wdpro/httpclient/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "swid", "", "throwable", "triggerOneIdLoginEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "triggerLoginDataEvent", "triggerLogoutDataEvent", "(Ljava/lang/Throwable;)V", "triggerOneIdCreateAccountEvent", "triggerCreateAccountEvent", "Lcom/disney/wdpro/commons/t;", "updateEvent", "(Lcom/disney/wdpro/commons/t;Ljava/lang/String;Ljava/lang/Throwable;)V", "postEvent", "(Lcom/disney/wdpro/commons/t;)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;", "identityInitializationListener", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "forceRefresh", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "launchSecondarySignIn", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchIdentityFlow", "launchProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lqm/j;", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "", "kotlin.jvm.PlatformType", "", "analyticsContext", "Ljava/util/Map;", "getAnalyticsContext", "()Ljava/util/Map;", "cachedSwidForLogout", "Ljava/lang/String;", "getCachedSwidForLogout", "()Ljava/lang/String;", "setCachedSwidForLogout", "(Ljava/lang/String;)V", "Landroidx/lifecycle/r0;", "_userMinimumProfile", "Landroidx/lifecycle/r0;", "isLoggedIn", "()Z", "getGuestSwid", VirtualQueueConstants.GUEST_SWID_PARAM, "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "Landroidx/lifecycle/m0;", "getUserMinimumProfile", "()Landroidx/lifecycle/m0;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityManagerImpl.kt\ncom/disney/wdpro/profile_ui/identity/IdentityManagerImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n4002#2:520\n4101#2:521\n13870#2,2:522\n4102#2,2:524\n13872#2:526\n4104#2:527\n1#3:528\n*S KotlinDebug\n*F\n+ 1 IdentityManagerImpl.kt\ncom/disney/wdpro/profile_ui/identity/IdentityManagerImpl\n*L\n166#1:520\n166#1:521\n166#1:522,2\n166#1:524,2\n166#1:526\n166#1:527\n*E\n"})
public final class IdentityManagerImpl implements IdentityManager {
    private static final String ACTION_CREATE_ACCOUNT_FAILURE = "Create_AccountFailure";
    private static final String ACTION_CREATE_ACCOUNT_START = "SignIn_CreateAccountStart";
    private static final String ACTION_CREATE_ACCOUNT_SUCCESS = "Create_AccountSuccess";
    private static final String ACTION_SIGNIN_COMPLETE = "SignIn_Complete";
    private static final String ACTION_SIGNIN_FAIL = "Signin_Fail";
    public static final String ERROR_NO_INTERNET = "ERROR_NO_INTERNET";
    private static final String LINK_CATEGORY_LOGIN = "Login";
    private static final String STATE_SIGNIN = "tools/signin";
    private final r0<UserMinimumProfile> _userMinimumProfile;
    private final AffiliationsCache affiliationsCache;
    private final Map<String, String> analyticsContext;
    private final j analyticsHelper;
    private final AuthenticationManager authenticationManager;
    private final StickyEventBus bus;
    private String cachedSwidForLogout;
    private IdentityClient identityClient;
    private final InvocationCache invocationCache;
    private final ProfileNewRelicLogger newRelicLogger;
    private final OAuthNotifier oAuthNotifier;
    private Set<String> stickyEventListenerIds;
    private final UserDataStorage userDataStorage;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {172}, m = "getGuest", n = {"forceRefresh"}, s = {"Z$0"}, v = 1)
    static final class C00831 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00831(Continuation<? super C00831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getGuest(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 0}, l = {162}, m = "getProfile", n = {"callerStackTrace", "forceRefresh"}, s = {"L$0", "Z$0"}, v = 1)
    static final class C00841 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00841(Continuation<? super C00841> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getProfile(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {178}, m = "getToken", n = {"serverUpdate"}, s = {"Z$0"}, v = 1)
    static final class C00851 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00851(Continuation<? super C00851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getToken(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 1, 1, 1}, l = {DiningApiClientImpl.STATUS_CODE_OK, 205}, m = "launchIdentityFlow", n = {"eventData", "eventData", "identityEvent", "$i$a$-let-IdentityManagerImpl$launchIdentityFlow$2"}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class C00861 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00861(Continuation<? super C00861> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchIdentityFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {}, l = {239}, m = "launchProfile", n = {}, s = {}, v = 1)
    static final class C00871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchProfile(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 1}, l = {270, 273}, m = "launchReauth", n = {"eventData", "eventData"}, s = {"L$0", "L$0"}, v = 1)
    static final class C00881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchReauth(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$logout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$logout$1", f = "IdentityManagerImpl.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00891 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00891(Continuation<? super C00891> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityManagerImpl.this.new C00891(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IdentityClient identityClient = IdentityManagerImpl.this.identityClient;
                this.label = 1;
                if (identityClient.logout(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            IdentityManagerImpl.this.postLogoutActions();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$validateRefreshEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {434}, m = "validateRefreshEvent", n = {"sessionEvent"}, s = {"L$0"}, v = 1)
    static final class C00901 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00901(Continuation<? super C00901> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.validateRefreshEvent(null, this);
        }
    }

    @Inject
    public IdentityManagerImpl(IdentityClient identityClient, AuthenticationManager authenticationManager, StickyEventBus stickyEventBus, OAuthNotifier oAuthNotifier, AffiliationsCache affiliationsCache, InvocationCache invocationCache, UserDataStorage userDataStorage, j jVar, ProfileNewRelicLogger profileNewRelicLogger) {
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(oAuthNotifier, "oAuthNotifier");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileNewRelicLogger, "newRelicLogger");
        this.identityClient = identityClient;
        this.authenticationManager = authenticationManager;
        this.bus = stickyEventBus;
        this.oAuthNotifier = oAuthNotifier;
        this.affiliationsCache = affiliationsCache;
        this.invocationCache = invocationCache;
        this.userDataStorage = userDataStorage;
        this.analyticsHelper = jVar;
        this.newRelicLogger = profileNewRelicLogger;
        this.stickyEventListenerIds = SetsKt.emptySet();
        Map<String, String> mapO = jVar.o();
        mapO.put("link.category", LINK_CATEGORY_LOGIN);
        this.analyticsContext = mapO;
        this._userMinimumProfile = new r0<>();
        profileNewRelicLogger.setNewRelicLoggerDataProvider(new NewRelicLogger.NewRelicLoggerDataProvider() { // from class: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl.1
            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public String getSwid() {
                return IdentityManagerImpl.this.getGuestSwid();
            }

            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public boolean isGuestLoggedIn() {
                return IdentityManagerImpl.this.isLoggedIn();
            }
        });
    }

    private final UserMinimumProfile getExpandedProfile() throws Exception {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        UserMinimumProfile userMinimumProfile2 = (UserMinimumProfile) this.authenticationManager.refreshUserData(userMinimumProfile);
        if (userMinimumProfile2 == null) {
            Exception exc = new Exception("Error getting merged profile");
            NewRelicLogger.logErrorEvent$default(this.newRelicLogger, NewRelicLogger.EventName.ExpandedProfileFailure, exc, null, 4, null);
            throw exc;
        }
        GsonInstrumentation.toJson(new Gson(), userMinimumProfile, UserMinimumProfile.class);
        GsonInstrumentation.toJson(new Gson(), userMinimumProfile2, UserMinimumProfile.class);
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.ExpandedProfileSuccess, null, 2, null);
        return userMinimumProfile2;
    }

    private final UserMinimumProfile.Builder getUserMinimumProfileBuilder(IdentityProfile identityProfile) {
        UserMinimumProfile.Builder builderRegion = ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) new UserMinimumProfile.Builder().swid(identityProfile.getSwid())).title(identityProfile.getPrefix())).firstName(identityProfile.getFirstName())).middleName(identityProfile.getMiddleName())).lastName(identityProfile.getLastName())).suffix(identityProfile.getSuffix())).countryCodeDetected(identityProfile.getCountryCodeDetected()).region(identityProfile.getRegion());
        String ageBand = identityProfile.getAgeBand();
        return (UserMinimumProfile.Builder) builderRegion.adult((ageBand != null ? AgeBand.valueOf(ageBand) : null) == AgeBand.ADULT);
    }

    private final void postEvent(final t<?> event) {
        event.getClass();
        event.isSuccess();
        Objects.toString(getStickyEventListenerIds());
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.profile_ui.identity.a
            @Override // java.lang.Runnable
            public final void run() {
                IdentityManagerImpl.postEvent$lambda$0(this.a, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postEvent$lambda$0(IdentityManagerImpl identityManagerImpl, t tVar) {
        identityManagerImpl.bus.postSticky(tVar, identityManagerImpl.getStickyEventListenerIds());
        Throwable throwable = tVar.getThrowable();
        if (StringsKt.equals$default(throwable != null ? throwable.getMessage() : null, ERROR_NO_INTERNET, false, 2, (Object) null)) {
            Objects.toString(identityManagerImpl.getStickyEventListenerIds());
            identityManagerImpl.bus.postSticky(new v.c(false, (lo.a.b) null), identityManagerImpl.getStickyEventListenerIds());
        }
    }

    private final void postLoginActions(UserMinimumProfile userMinimumProfile) {
        Objects.toString(userMinimumProfile);
        this.oAuthNotifier.notifySubscribersLogIn();
        triggerLoginDataEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postLogoutActions() {
        String str = this.cachedSwidForLogout;
        if (str != null) {
            this.cachedSwidForLogout = null;
            this._userMinimumProfile.postValue((Object) null);
            this.userDataStorage.deleteCompactProfile();
            this.userDataStorage.resetSessionEvent();
            this.authenticationManager.logout();
            this.invocationCache.invalidateAll();
            this.affiliationsCache.cleanCache(str);
            this.oAuthNotifier.notifySubscribersLogOut();
            triggerLogoutDataEvent$default(this, null, 1, null);
            this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LogoutPostActionSuccess, new NewRelicLogger.EventData(null, str, null, null, null, null, null, null, null, null, null, false, 4093, null));
        }
    }

    private final void postReauthActions(UserMinimumProfile userMinimumProfile) {
        Objects.toString(userMinimumProfile);
        this.authenticationManager.continuePendingRequest();
        EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes = userMinimumProfile.getCompactAffiliationsSubtypes();
        if (compactAffiliationsSubtypes != null) {
            this.affiliationsCache.updateCache(userMinimumProfile.getSwid(), compactAffiliationsSubtypes);
        }
        triggerLoginDataEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
    }

    private final void postRegistrationActions(UserMinimumProfile userMinimumProfile) {
        Objects.toString(userMinimumProfile);
        this.oAuthNotifier.notifySubscribersLogIn();
        triggerCreateAccountEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
    }

    private final void postUpdateProfileActions(UserMinimumProfile userMinimumProfile) {
        Objects.toString(userMinimumProfile);
        EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes = userMinimumProfile.getCompactAffiliationsSubtypes();
        if (compactAffiliationsSubtypes != null) {
            this.affiliationsCache.updateCache(userMinimumProfile.getSwid(), compactAffiliationsSubtypes);
        }
    }

    private final void storeProfile(IdentityProfile identityProfile) {
        UserMinimumProfile userMinimumProfileBuild = getUserMinimumProfileBuilder(identityProfile).build();
        GsonInstrumentation.toJson(new Gson(), identityProfile, IdentityProfile.class);
        GsonInstrumentation.toJson(new Gson(), userMinimumProfileBuild, UserMinimumProfile.class);
        this.authenticationManager.saveUserData(identityProfile.getSwid(), identityProfile.getEmail(), userMinimumProfileBuild);
    }

    private final void triggerCreateAccountEvent(String swid, Throwable throwable) {
        ProfileManager.CreateAccountDataEvent createAccountDataEvent = new ProfileManager.CreateAccountDataEvent();
        updateEvent(createAccountDataEvent, swid, throwable);
        postEvent(createAccountDataEvent);
    }

    static /* synthetic */ void triggerCreateAccountEvent$default(IdentityManagerImpl identityManagerImpl, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        identityManagerImpl.triggerCreateAccountEvent(str, th);
    }

    private final void triggerLoginDataEvent(String swid, Throwable throwable) {
        ProfileManager.LoginDataEvent loginDataEvent = new ProfileManager.LoginDataEvent();
        updateEvent(loginDataEvent, swid, throwable);
        postEvent(loginDataEvent);
    }

    static /* synthetic */ void triggerLoginDataEvent$default(IdentityManagerImpl identityManagerImpl, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        identityManagerImpl.triggerLoginDataEvent(str, th);
    }

    private final void triggerLogoutDataEvent(Throwable throwable) {
        ProfileManager.LogoutDataEvent logoutDataEvent = new ProfileManager.LogoutDataEvent();
        if (throwable == null) {
            logoutDataEvent.setResult(true);
        } else {
            logoutDataEvent.setException(throwable);
        }
        postEvent(logoutDataEvent);
    }

    static /* synthetic */ void triggerLogoutDataEvent$default(IdentityManagerImpl identityManagerImpl, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        identityManagerImpl.triggerLogoutDataEvent(th);
    }

    private final void triggerOneIdCreateAccountEvent(String swid, Throwable throwable) {
        ProfileManager.OneIdCreateAccountEvent oneIdCreateAccountEvent = new ProfileManager.OneIdCreateAccountEvent();
        updateEvent(oneIdCreateAccountEvent, swid, throwable);
        postEvent(oneIdCreateAccountEvent);
    }

    static /* synthetic */ void triggerOneIdCreateAccountEvent$default(IdentityManagerImpl identityManagerImpl, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        identityManagerImpl.triggerOneIdCreateAccountEvent(str, th);
    }

    private final void triggerOneIdLoginEvent(String swid, Throwable throwable) {
        ProfileManager.OneIdLoginEvent oneIdLoginEvent = new ProfileManager.OneIdLoginEvent();
        updateEvent(oneIdLoginEvent, swid, throwable);
        postEvent(oneIdLoginEvent);
    }

    static /* synthetic */ void triggerOneIdLoginEvent$default(IdentityManagerImpl identityManagerImpl, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        identityManagerImpl.triggerOneIdLoginEvent(str, th);
    }

    private final void updateEvent(t<String> event, String swid, Throwable throwable) {
        if (swid == null) {
            event.setException(throwable);
            return;
        }
        event.setResult(swid);
        if (throwable != null) {
            event.setException(throwable);
        }
    }

    private final void updateProfile(IdentityProfile identityProfile) {
        UserMinimumProfile.Builder userMinimumProfileBuilder = getUserMinimumProfileBuilder(identityProfile);
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null) {
            ((UserMinimumProfile.Builder) userMinimumProfileBuilder.characterVal(userMinimumProfile.getCharacterVal())).avatar(userMinimumProfile.getAvatar()).xid(userMinimumProfile.getXid());
        }
        UserMinimumProfile userMinimumProfileBuild = userMinimumProfileBuilder.build();
        GsonInstrumentation.toJson(new Gson(), identityProfile, IdentityProfile.class);
        GsonInstrumentation.toJson(new Gson(), userMinimumProfile, UserMinimumProfile.class);
        GsonInstrumentation.toJson(new Gson(), userMinimumProfileBuild, UserMinimumProfile.class);
        this.authenticationManager.updateUserData(userMinimumProfileBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object validateLoginEvent(IdentityFlowEvent identityFlowEvent, Continuation<? super Unit> continuation) throws IdentityException {
        if (identityFlowEvent.getRegistrationPerformed()) {
            this.userDataStorage.setSessionEvent(g.CREATE);
            return Unit.INSTANCE;
        }
        Object objValidateRefreshEvent = validateRefreshEvent(g.LOGIN, continuation);
        return objValidateRefreshEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objValidateRefreshEvent : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object validateRefreshEvent(g gVar, Continuation<? super Unit> continuation) throws IdentityException {
        C00901 c00901;
        if (continuation instanceof C00901) {
            c00901 = (C00901) continuation;
            int i = c00901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00901.label = i - Integer.MIN_VALUE;
            } else {
                c00901 = new C00901(continuation);
            }
        } else {
            c00901 = new C00901(continuation);
        }
        Object token$default = c00901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00901.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(token$default);
            if (this.userDataStorage.getSessionEvent() != g.REFRESH) {
                this.userDataStorage.setSessionEvent(gVar);
            }
            c00901.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
            c00901.label = 1;
            token$default = IdentityManager.getToken$default(this, false, c00901, 1, null);
            if (token$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(token$default);
        }
        IdentityToken identityToken = (IdentityToken) token$default;
        if (identityToken != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            Long authenticationTime = identityToken.getAuthenticationTime();
            long jLongValue = authenticationTime != null ? authenticationTime.longValue() : 0L;
            Long accessTokenTTL = identityToken.getAccessTokenTTL();
            if ((jLongValue + (accessTokenTTL != null ? accessTokenTTL.longValue() : 0L)) - jCurrentTimeMillis <= 0) {
                this.userDataStorage.setSessionEvent(g.REFRESH);
            }
        }
        return Unit.INSTANCE;
    }

    public final Map<String, String> getAnalyticsContext() {
        return this.analyticsContext;
    }

    public final String getCachedSwidForLogout() {
        return this.cachedSwidForLogout;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object getGuest(boolean z, Continuation<? super IdentityGuest> continuation) {
        C00831 c00831;
        if (continuation instanceof C00831) {
            c00831 = (C00831) continuation;
            int i = c00831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00831.label = i - Integer.MIN_VALUE;
            } else {
                c00831 = new C00831(continuation);
            }
        } else {
            c00831 = new C00831(continuation);
        }
        Object guest = c00831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00831.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(guest);
                IdentityClient identityClient = this.identityClient;
                c00831.Z$0 = z;
                c00831.label = 1;
                guest = identityClient.getGuest(z, c00831);
                if (guest == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(guest);
            }
            return (IdentityGuest) guest;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public String getGuestSwid() {
        return this.identityClient.getGuestSwid();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object getProfile(boolean z, Continuation<? super Profile> continuation) throws Throwable {
        C00841 c00841;
        StackTraceElement[] stackTraceElementArr;
        ArrayList arrayList;
        int length;
        int i;
        int i2;
        StackTraceElement stackTraceElement;
        if (continuation instanceof C00841) {
            c00841 = (C00841) continuation;
            int i3 = c00841.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00841.label = i3 - Integer.MIN_VALUE;
            } else {
                c00841 = new C00841(continuation);
            }
        } else {
            c00841 = new C00841(continuation);
        }
        Object obj = c00841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00841.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            try {
                IdentityClient identityClient = this.identityClient;
                c00841.L$0 = stackTrace;
                c00841.Z$0 = z;
                c00841.label = 1;
                Object guest = identityClient.getGuest(z, c00841);
                if (guest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = guest;
            } catch (Throwable th) {
                th = th;
                stackTraceElementArr = stackTrace;
                StackTraceElement[] stackTrace2 = th.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
                Intrinsics.checkNotNull(stackTraceElementArr);
                arrayList = new ArrayList();
                length = stackTraceElementArr.length;
                i = 0;
                i2 = 0;
                while (i < length) {
                    stackTraceElement = stackTraceElementArr[i];
                    int i5 = i2 + 1;
                    if (i2 > 1) {
                        arrayList.add(stackTraceElement);
                    }
                    i++;
                    i2 = i5;
                }
                th.setStackTrace((StackTraceElement[]) ArraysKt.plus(stackTrace2, arrayList));
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            stackTraceElementArr = (StackTraceElement[]) c00841.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                StackTraceElement[] stackTrace3 = th.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace3, "getStackTrace(...)");
                Intrinsics.checkNotNull(stackTraceElementArr);
                arrayList = new ArrayList();
                length = stackTraceElementArr.length;
                i = 0;
                i2 = 0;
                while (i < length) {
                    stackTraceElement = stackTraceElementArr[i];
                    int i6 = i2 + 1;
                    if (i2 > 1) {
                        arrayList.add(stackTraceElement);
                    }
                    i++;
                    i2 = i6;
                }
                th.setStackTrace((StackTraceElement[]) ArraysKt.plus(stackTrace3, arrayList));
                throw th;
            }
        }
        return ((IdentityGuest) obj).toProfile();
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object getToken(boolean z, Continuation<? super IdentityToken> continuation) {
        C00851 c00851;
        if (continuation instanceof C00851) {
            c00851 = (C00851) continuation;
            int i = c00851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00851.label = i - Integer.MIN_VALUE;
            } else {
                c00851 = new C00851(continuation);
            }
        } else {
            c00851 = new C00851(continuation);
        }
        Object token = c00851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00851.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(token);
                IdentityClient identityClient = this.identityClient;
                c00851.Z$0 = z;
                c00851.label = 1;
                token = identityClient.getToken(z, c00851);
                if (token == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(token);
            }
            return (IdentityToken) token;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public TrustLevel getTrustLevel() {
        return this.identityClient.getTrustLevel();
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public m0<UserMinimumProfile> getUserMinimumProfile() {
        return this._userMinimumProfile;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object initialize(final IdentityManager.IdentityInitializationListener identityInitializationListener, Continuation<? super Unit> continuation) {
        Object objInitialize = this.identityClient.initialize(new IdentityManager.IdentityListener() { // from class: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl.initialize.2
            @Override // com.disney.wdpro.profile_ui.identity.IdentityManager.IdentityInitializationListener
            public void onInitialized(boolean success) {
                if (success && IdentityManagerImpl.this.isLoggedIn()) {
                    i.f((CoroutineContext) null, new IdentityManagerImpl$initialize$2$onInitialized$1(IdentityManagerImpl.this, null), 1, (Object) null);
                }
                identityInitializationListener.onInitialized(success);
                if (success) {
                    IdentityManagerImpl.this.oAuthNotifier.notifySubscribersStartup(IdentityManagerImpl.this.isLoggedIn(), IdentityManagerImpl.this.getTrustLevel());
                } else {
                    IdentityManagerImpl.this.oAuthNotifier.notifySubscribersStartup(false, TrustLevel.Anonymous);
                }
            }

            @Override // com.disney.wdpro.profile_ui.identity.IdentityManager.IdentityListener
            public void onLogout() {
                IdentityManagerImpl.this.postLogoutActions();
            }

            @Override // com.disney.wdpro.profile_ui.identity.IdentityManager.IdentityListener
            public void onTokenRefreshFailure() {
                IdentityManagerImpl.this.postLogoutActions();
            }

            @Override // com.disney.wdpro.profile_ui.identity.IdentityManager.IdentityListener
            public void onTokenRefreshSuccess() {
                IdentityManagerImpl.this.userDataStorage.setSessionEvent(g.REFRESH);
            }
        }, continuation);
        return objInitialize == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInitialize : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public boolean isLoggedIn() {
        return this.identityClient.isLoggedIn();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:35:0x00a6, B:37:0x00c1, B:39:0x00d0, B:41:0x00e2, B:43:0x00ef, B:38:0x00c9, B:20:0x0044, B:29:0x007f, B:31:0x0088, B:26:0x006e), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:35:0x00a6, B:37:0x00c1, B:39:0x00d0, B:41:0x00e2, B:43:0x00ef, B:38:0x00c9, B:20:0x0044, B:29:0x007f, B:31:0x0088, B:26:0x006e), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:35:0x00a6, B:37:0x00c1, B:39:0x00d0, B:41:0x00e2, B:43:0x00ef, B:38:0x00c9, B:20:0x0044, B:29:0x007f, B:31:0x0088, B:26:0x006e), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ef A[Catch: Exception -> 0x0035, TRY_LEAVE, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0030, B:35:0x00a6, B:37:0x00c1, B:39:0x00d0, B:41:0x00e2, B:43:0x00ef, B:38:0x00c9, B:20:0x0044, B:29:0x007f, B:31:0x0088, B:26:0x006e), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object launchIdentityFlow(NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) throws Exception {
        C00861 c00861;
        IdentityEvent identityEvent;
        UserMinimumProfile expandedProfile;
        if (continuation instanceof C00861) {
            c00861 = (C00861) continuation;
            int i = c00861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00861.label = i - Integer.MIN_VALUE;
            } else {
                c00861 = new C00861(continuation);
            }
        } else {
            c00861 = new C00861(continuation);
        }
        Object objLaunchIdentityFlow = c00861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00861.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchIdentityFlow);
                if (eventData.getCreateAccount()) {
                    this.analyticsHelper.b(ACTION_CREATE_ACCOUNT_START, this.analyticsContext);
                } else {
                    this.analyticsHelper.d(STATE_SIGNIN, IdentityManager.class.toString(), this.analyticsHelper.o());
                }
                IdentityClient identityClient = this.identityClient;
                c00861.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
                c00861.label = 1;
                objLaunchIdentityFlow = identityClient.launchIdentityFlow(eventData, c00861);
                if (objLaunchIdentityFlow == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                eventData = (NewRelicLogger.EventData) c00861.L$0;
                ResultKt.throwOnFailure(objLaunchIdentityFlow);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                identityEvent = (IdentityEvent) c00861.L$1;
                ResultKt.throwOnFailure(objLaunchIdentityFlow);
            }
            IdentityProfile profile = ((IdentityFlowEvent) identityEvent).getGuest().getProfile();
            Intrinsics.checkNotNull(profile);
            storeProfile(profile);
            if (((IdentityFlowEvent) identityEvent).getRegistrationPerformed()) {
                triggerOneIdCreateAccountEvent$default(this, getGuestSwid(), null, 2, null);
            } else {
                triggerOneIdLoginEvent$default(this, getGuestSwid(), null, 2, null);
            }
            expandedProfile = getExpandedProfile();
            this._userMinimumProfile.postValue(expandedProfile);
            if (((IdentityFlowEvent) identityEvent).getRegistrationPerformed()) {
                this.analyticsHelper.b(ACTION_CREATE_ACCOUNT_SUCCESS, this.analyticsContext);
                postRegistrationActions(expandedProfile);
                return identityEvent;
            }
            this.analyticsHelper.b(ACTION_SIGNIN_COMPLETE, this.analyticsContext);
            postLoginActions(expandedProfile);
            return identityEvent;
            IdentityEvent identityEvent2 = (IdentityEvent) objLaunchIdentityFlow;
            Objects.toString(identityEvent2);
            if (!(identityEvent2 instanceof IdentityFlowEvent)) {
                return identityEvent2;
            }
            this.cachedSwidForLogout = getGuestSwid();
            c00861.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c00861.L$1 = identityEvent2;
            c00861.I$0 = 0;
            c00861.label = 2;
            if (validateLoginEvent((IdentityFlowEvent) identityEvent2, c00861) != coroutine_suspended) {
                identityEvent = identityEvent2;
                IdentityProfile profile2 = ((IdentityFlowEvent) identityEvent).getGuest().getProfile();
                Intrinsics.checkNotNull(profile2);
                storeProfile(profile2);
                if (((IdentityFlowEvent) identityEvent).getRegistrationPerformed()) {
                    triggerOneIdCreateAccountEvent$default(this, getGuestSwid(), null, 2, null);
                } else {
                    triggerOneIdLoginEvent$default(this, getGuestSwid(), null, 2, null);
                }
                expandedProfile = getExpandedProfile();
                this._userMinimumProfile.postValue(expandedProfile);
                if (((IdentityFlowEvent) identityEvent).getRegistrationPerformed()) {
                    this.analyticsHelper.b(ACTION_CREATE_ACCOUNT_SUCCESS, this.analyticsContext);
                    postRegistrationActions(expandedProfile);
                    return identityEvent;
                }
                this.analyticsHelper.b(ACTION_SIGNIN_COMPLETE, this.analyticsContext);
                postLoginActions(expandedProfile);
                return identityEvent;
            }
            return coroutine_suspended;
        } catch (Exception e) {
            e.toString();
            this.analyticsHelper.b(ACTION_SIGNIN_FAIL, this.analyticsContext);
            this.analyticsHelper.b(ACTION_CREATE_ACCOUNT_FAILURE, this.analyticsContext);
            triggerLoginDataEvent(getGuestSwid(), e);
            triggerCreateAccountEvent(getGuestSwid(), e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object launchProfile(Continuation<? super IdentityEvent> continuation) throws Exception {
        C00871 c00871;
        if (continuation instanceof C00871) {
            c00871 = (C00871) continuation;
            int i = c00871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00871.label = i - Integer.MIN_VALUE;
            } else {
                c00871 = new C00871(continuation);
            }
        } else {
            c00871 = new C00871(continuation);
        }
        Object objLaunchProfile = c00871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00871.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchProfile);
                IdentityClient identityClient = this.identityClient;
                c00871.label = 1;
                objLaunchProfile = identityClient.launchProfile(c00871);
                if (objLaunchProfile == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLaunchProfile);
            }
            IdentityEvent identityEvent = (IdentityEvent) objLaunchProfile;
            Objects.toString(identityEvent);
            if (!(identityEvent instanceof UpdateProfileEvent)) {
                if (identityEvent instanceof DeleteProfileEvent) {
                    postLogoutActions();
                }
                return identityEvent;
            }
            this.cachedSwidForLogout = getGuestSwid();
            IdentityProfile profile = ((UpdateProfileEvent) identityEvent).getGuest().getProfile();
            Intrinsics.checkNotNull(profile);
            updateProfile(profile);
            UserMinimumProfile expandedProfile = getExpandedProfile();
            this._userMinimumProfile.postValue(expandedProfile);
            postUpdateProfileActions(expandedProfile);
            return identityEvent;
        } catch (Exception e) {
            e.toString();
            triggerLoginDataEvent(getGuestSwid(), e);
            triggerCreateAccountEvent(getGuestSwid(), e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r9 == r1) goto L25;
     */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object launchReauth(NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) throws Exception {
        C00881 c00881;
        if (continuation instanceof C00881) {
            c00881 = (C00881) continuation;
            int i = c00881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00881.label = i - Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        } else {
            c00881 = new C00881(continuation);
        }
        Object objLaunchReauth = c00881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00881.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchReauth);
                this.analyticsHelper.d(STATE_SIGNIN, IdentityManager.class.toString(), this.analyticsHelper.o());
                g gVar = g.REAUTH;
                c00881.L$0 = eventData;
                c00881.label = 1;
                if (validateRefreshEvent(gVar, c00881) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                eventData = (NewRelicLogger.EventData) c00881.L$0;
                ResultKt.throwOnFailure(objLaunchReauth);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLaunchReauth);
            }
            IdentityEvent identityEvent = (IdentityEvent) objLaunchReauth;
            Objects.toString(identityEvent);
            if (!(identityEvent instanceof ReauthEvent)) {
                this.authenticationManager.removePendingRequests();
                return identityEvent;
            }
            this.cachedSwidForLogout = getGuestSwid();
            IdentityProfile profile = ((ReauthEvent) identityEvent).getGuest().getProfile();
            Intrinsics.checkNotNull(profile);
            storeProfile(profile);
            triggerOneIdLoginEvent$default(this, getGuestSwid(), null, 2, null);
            UserMinimumProfile expandedProfile = getExpandedProfile();
            this._userMinimumProfile.postValue(expandedProfile);
            postReauthActions(expandedProfile);
            this.analyticsHelper.b(ACTION_SIGNIN_COMPLETE, this.analyticsContext);
            return identityEvent;
            IdentityClient identityClient = this.identityClient;
            c00881.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c00881.label = 2;
            objLaunchReauth = identityClient.launchReauth(eventData, c00881);
        } catch (Exception e) {
            e.toString();
            this.analyticsHelper.b(ACTION_SIGNIN_FAIL, this.analyticsContext);
            triggerLoginDataEvent(getGuestSwid(), e);
            throw e;
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public Object launchSecondarySignIn(NewRelicLogger.EventData eventData, Continuation<? super IdentityEvent> continuation) {
        return !this.authenticationManager.isUserAuthenticated() ? launchIdentityFlow(eventData, continuation) : launchReauth(eventData, continuation);
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public void logout() {
        this.cachedSwidForLogout = getGuestSwid();
        i.f((CoroutineContext) null, new C00891(null), 1, (Object) null);
    }

    public final void setCachedSwidForLogout(String str) {
        this.cachedSwidForLogout = str;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public void setStickyEventListenerIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }
}
