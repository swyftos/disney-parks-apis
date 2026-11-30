package com.disney.wdpro.profile_ui.identity;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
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
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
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
import kotlin.coroutines.jvm.internal.Boxing;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.e;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020\u00182\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b,\u0010-J\u0018\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\b0\u00101J'\u00106\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b8\u00107J\u001b\u00109\u001a\u00020\u00182\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b;\u00107J'\u0010<\u001a\u00020\u00182\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b<\u00107J1\u0010>\u001a\u00020\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u0002020=2\b\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u00020\u00182\n\u0010+\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\b@\u0010AJ\u0018\u0010D\u001a\u00020\u00182\u0006\u0010C\u001a\u00020BH\u0096@¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0018H\u0016¢\u0006\u0004\bF\u0010\u001eJ\u0018\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020GH\u0096@¢\u0006\u0004\bJ\u0010KJ\u001a\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010H\u001a\u00020GH\u0096@¢\u0006\u0004\bM\u0010KJ\u001a\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010N\u001a\u00020GH\u0096@¢\u0006\u0004\bP\u0010KJ\u0018\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bT\u0010UJ\u0018\u0010V\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bV\u0010UJ\u0010\u0010W\u001a\u00020SH\u0096@¢\u0006\u0004\bW\u0010XJ\u0018\u0010Y\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bY\u0010UR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010_R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010`R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010aR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010bR(\u0010d\u001a\b\u0012\u0004\u0012\u0002020c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iRW\u0010m\u001aB\u0012\f\u0012\n k*\u0004\u0018\u00010202\u0012\f\u0012\n k*\u0004\u0018\u00010202 k* \u0012\f\u0012\n k*\u0004\u0018\u00010202\u0012\f\u0012\n k*\u0004\u0018\u00010202\u0018\u00010l0j8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR$\u0010q\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010z\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0016\u0010}\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010tR\u0016\u0010\u0081\u0001\u001a\u00020~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0017\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0082\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityManagerImpl;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "oAuthNotifier", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "invocationCache", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "newRelicLogger", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/midichlorian/InvocationCache;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;)V", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "userMinimumProfile", "", "postLoginActions", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)V", "postRegistrationActions", "postReauthActions", "postLogoutActions", "()V", "postUpdateProfileActions", "getExpandedProfile", "()Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "identityProfile", "storeProfile", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;)V", "updateProfile", "Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "getUserMinimumProfileBuilder", "(Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;)Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityFlowEvent;", "event", "validateLoginEvent", "(Lcom/disney/wdpro/profile_ui/identity/events/IdentityFlowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/g;", "sessionEvent", "validateRefreshEvent", "(Lcom/disney/wdpro/httpclient/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "swid", "", "throwable", "triggerOneIdLoginEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "triggerLoginDataEvent", "triggerLogoutDataEvent", "(Ljava/lang/Throwable;)V", "triggerOneIdCreateAccountEvent", "triggerCreateAccountEvent", "Lcom/disney/wdpro/commons/t;", "updateEvent", "(Lcom/disney/wdpro/commons/t;Ljava/lang/String;Ljava/lang/Throwable;)V", "postEvent", "(Lcom/disney/wdpro/commons/t;)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;", "identityInitializationListener", "initialize", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityInitializationListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "forceRefresh", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "getGuest", "serverUpdate", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "getToken", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "launchSecondarySignIn", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchIdentityFlow", "launchProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/profile_ui/utils/ProfileNewRelicLogger;", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "", "kotlin.jvm.PlatformType", "", "analyticsContext", "Ljava/util/Map;", "getAnalyticsContext", "()Ljava/util/Map;", "cachedSwidForLogout", "Ljava/lang/String;", "getCachedSwidForLogout", "()Ljava/lang/String;", "setCachedSwidForLogout", "(Ljava/lang/String;)V", "Landroidx/lifecycle/r0;", "_userMinimumProfile", "Landroidx/lifecycle/r0;", "isLoggedIn", "()Z", "getGuestSwid", "guestSwid", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "trustLevel", "Landroidx/lifecycle/m0;", "getUserMinimumProfile", "()Landroidx/lifecycle/m0;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityManagerImpl.kt\ncom/disney/wdpro/profile_ui/identity/IdentityManagerImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,523:1\n4002#2:524\n4101#2:525\n13870#2,2:526\n4102#2,2:528\n13872#2:530\n4104#2:531\n1#3:532\n*S KotlinDebug\n*F\n+ 1 IdentityManagerImpl.kt\ncom/disney/wdpro/profile_ui/identity/IdentityManagerImpl\n*L\n170#1:524\n170#1:525\n170#1:526,2\n170#1:528,2\n170#1:530\n170#1:531\n*E\n"})
public final class IdentityManagerImpl implements IdentityManager {

    @NotNull
    private static final String ACTION_CREATE_ACCOUNT_FAILURE = "Create_AccountFailure";

    @NotNull
    private static final String ACTION_CREATE_ACCOUNT_START = "SignIn_CreateAccountStart";

    @NotNull
    private static final String ACTION_CREATE_ACCOUNT_SUCCESS = "Create_AccountSuccess";

    @NotNull
    private static final String ACTION_SIGNIN_COMPLETE = "SignIn_Complete";

    @NotNull
    private static final String ACTION_SIGNIN_FAIL = "Signin_Fail";

    @NotNull
    public static final String ERROR_NO_INTERNET = "ERROR_NO_INTERNET";

    @NotNull
    private static final String LINK_CATEGORY_LOGIN = "Login";

    @NotNull
    private static final String STATE_SIGNIN = "tools/signin";

    @NotNull
    private final r0<UserMinimumProfile> _userMinimumProfile;

    @NotNull
    private final AffiliationsCache affiliationsCache;
    private final Map<String, String> analyticsContext;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final StickyEventBus bus;

    @Nullable
    private String cachedSwidForLogout;

    @NotNull
    private IdentityClient identityClient;

    @NotNull
    private final InvocationCache invocationCache;

    @NotNull
    private final ProfileNewRelicLogger newRelicLogger;

    @NotNull
    private final OAuthNotifier oAuthNotifier;

    @NotNull
    private Set<String> stickyEventListenerIds;

    @NotNull
    private final UserDataStorage userDataStorage;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {176}, m = "getGuest", n = {"forceRefresh"}, s = {"Z$0"}, v = 1)
    static final class C00971 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00971(Continuation<? super C00971> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getGuest(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 0}, l = {166}, m = "getProfile", n = {"callerStackTrace", "forceRefresh"}, s = {"L$0", "Z$0"}, v = 1)
    static final class C00981 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00981(Continuation<? super C00981> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getProfile(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$getToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {182}, m = "getToken", n = {"serverUpdate"}, s = {"Z$0"}, v = 1)
    static final class C00991 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00991(Continuation<? super C00991> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.getToken(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 1, 1, 1}, l = {204, 209}, m = "launchIdentityFlow", n = {"eventData", "eventData", "identityEvent", "$i$a$-let-IdentityManagerImpl$launchIdentityFlow$2"}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class C01001 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchIdentityFlow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {}, l = {243}, m = "launchProfile", n = {}, s = {}, v = 1)
    static final class C01011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01011(Continuation<? super C01011> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchProfile(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0, 1}, l = {274, 277}, m = "launchReauth", n = {"eventData", "eventData"}, s = {"L$0", "L$0"}, v = 1)
    static final class C01021 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01021(Continuation<? super C01021> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.launchReauth(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$logout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$logout$1", f = "IdentityManagerImpl.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01031 extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
        int label;

        C01031(Continuation<? super C01031> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityManagerImpl.this.new C01031(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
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
            } catch (Exception e) {
                return Boxing.boxInt(e.b(e, "IdentityManager logout() -> Failed logout with exception:", new Object[0]));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$validateRefreshEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl", f = "IdentityManagerImpl.kt", i = {0}, l = {438}, m = "validateRefreshEvent", n = {"sessionEvent"}, s = {"L$0"}, v = 1)
    static final class C01041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01041(Continuation<? super C01041> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityManagerImpl.this.validateRefreshEvent(null, this);
        }
    }

    @Inject
    public IdentityManagerImpl(@NotNull IdentityClient identityClient, @NotNull AuthenticationManager authenticationManager, @NotNull StickyEventBus stickyEventBus, @NotNull OAuthNotifier oAuthNotifier, @NotNull AffiliationsCache affiliationsCache, @NotNull InvocationCache invocationCache, @NotNull UserDataStorage userDataStorage, @NotNull k kVar, @NotNull ProfileNewRelicLogger profileNewRelicLogger) {
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(oAuthNotifier, "oAuthNotifier");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileNewRelicLogger, "newRelicLogger");
        this.identityClient = identityClient;
        this.authenticationManager = authenticationManager;
        this.bus = stickyEventBus;
        this.oAuthNotifier = oAuthNotifier;
        this.affiliationsCache = affiliationsCache;
        this.invocationCache = invocationCache;
        this.userDataStorage = userDataStorage;
        this.analyticsHelper = kVar;
        this.newRelicLogger = profileNewRelicLogger;
        this.stickyEventListenerIds = SetsKt.emptySet();
        Map<String, String> mapR = kVar.r();
        mapR.put("link.category", LINK_CATEGORY_LOGIN);
        this.analyticsContext = mapR;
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
        UserMinimumProfile.Builder builderRegion = new UserMinimumProfile.Builder().swid(identityProfile.getSwid()).title(identityProfile.getPrefix()).firstName(identityProfile.getFirstName()).middleName(identityProfile.getMiddleName()).lastName(identityProfile.getLastName()).suffix(identityProfile.getSuffix()).countryCodeDetected(identityProfile.getCountryCodeDetected()).region(identityProfile.getRegion());
        String ageBand = identityProfile.getAgeBand();
        return builderRegion.adult((ageBand != null ? AgeBand.valueOf(ageBand) : null) == AgeBand.ADULT);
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
            identityManagerImpl.bus.postSticky(new v.c(false, (wm.a.b) null), identityManagerImpl.getStickyEventListenerIds());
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
            userMinimumProfileBuilder.characterVal(userMinimumProfile.getCharacterVal()).avatar(userMinimumProfile.getAvatar()).xid(userMinimumProfile.getXid());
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
        C01041 c01041;
        if (continuation instanceof C01041) {
            c01041 = (C01041) continuation;
            int i = c01041.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01041.label = i - Integer.MIN_VALUE;
            } else {
                c01041 = new C01041(continuation);
            }
        } else {
            c01041 = new C01041(continuation);
        }
        Object token$default = c01041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01041.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(token$default);
            if (this.userDataStorage.getSessionEvent() != g.REFRESH) {
                this.userDataStorage.setSessionEvent(gVar);
            }
            c01041.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
            c01041.label = 1;
            token$default = IdentityManager.getToken$default(this, false, c01041, 1, null);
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
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) Constants.MILLIS_PER_SECOND);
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

    @Nullable
    public final String getCachedSwidForLogout() {
        return this.cachedSwidForLogout;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @Nullable
    public Object getGuest(boolean z, @NotNull Continuation<? super IdentityGuest> continuation) {
        C00971 c00971;
        if (continuation instanceof C00971) {
            c00971 = (C00971) continuation;
            int i = c00971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00971.label = i - Integer.MIN_VALUE;
            } else {
                c00971 = new C00971(continuation);
            }
        } else {
            c00971 = new C00971(continuation);
        }
        Object guest = c00971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00971.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(guest);
                IdentityClient identityClient = this.identityClient;
                c00971.Z$0 = z;
                c00971.label = 1;
                guest = identityClient.getGuest(z, c00971);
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
    @Nullable
    public String getGuestSwid() {
        return this.identityClient.getGuestSwid();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @Nullable
    public Object getProfile(boolean z, @NotNull Continuation<? super Profile> continuation) throws Throwable {
        C00981 c00981;
        StackTraceElement[] stackTraceElementArr;
        ArrayList arrayList;
        int length;
        int i;
        int i2;
        StackTraceElement stackTraceElement;
        if (continuation instanceof C00981) {
            c00981 = (C00981) continuation;
            int i3 = c00981.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00981.label = i3 - Integer.MIN_VALUE;
            } else {
                c00981 = new C00981(continuation);
            }
        } else {
            c00981 = new C00981(continuation);
        }
        Object obj = c00981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00981.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            try {
                IdentityClient identityClient = this.identityClient;
                c00981.L$0 = stackTrace;
                c00981.Z$0 = z;
                c00981.label = 1;
                Object guest = identityClient.getGuest(z, c00981);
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
            stackTraceElementArr = (StackTraceElement[]) c00981.L$0;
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
    @NotNull
    public Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @Nullable
    public Object getToken(boolean z, @NotNull Continuation<? super IdentityToken> continuation) {
        C00991 c00991;
        if (continuation instanceof C00991) {
            c00991 = (C00991) continuation;
            int i = c00991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00991.label = i - Integer.MIN_VALUE;
            } else {
                c00991 = new C00991(continuation);
            }
        } else {
            c00991 = new C00991(continuation);
        }
        Object token = c00991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00991.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(token);
                IdentityClient identityClient = this.identityClient;
                c00991.Z$0 = z;
                c00991.label = 1;
                token = identityClient.getToken(z, c00991);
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
    @NotNull
    public TrustLevel getTrustLevel() {
        return this.identityClient.getTrustLevel();
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @NotNull
    public m0<UserMinimumProfile> getUserMinimumProfile() {
        return this._userMinimumProfile;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @Nullable
    public Object initialize(@NotNull final IdentityManager.IdentityInitializationListener identityInitializationListener, @NotNull Continuation<? super Unit> continuation) {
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
    @Nullable
    public Object launchIdentityFlow(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws Exception {
        C01001 c01001;
        IdentityEvent identityEvent;
        UserMinimumProfile expandedProfile;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            int i = c01001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01001.label = i - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        Object objLaunchIdentityFlow = c01001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01001.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchIdentityFlow);
                if (eventData.getCreateAccount()) {
                    this.analyticsHelper.b(ACTION_CREATE_ACCOUNT_START, this.analyticsContext);
                } else {
                    this.analyticsHelper.d(STATE_SIGNIN, IdentityManager.class.toString(), this.analyticsHelper.r());
                }
                IdentityClient identityClient = this.identityClient;
                c01001.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
                c01001.label = 1;
                objLaunchIdentityFlow = identityClient.launchIdentityFlow(eventData, c01001);
                if (objLaunchIdentityFlow == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                eventData = (NewRelicLogger.EventData) c01001.L$0;
                ResultKt.throwOnFailure(objLaunchIdentityFlow);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                identityEvent = (IdentityEvent) c01001.L$1;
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
            c01001.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c01001.L$1 = identityEvent2;
            c01001.I$0 = 0;
            c01001.label = 2;
            if (validateLoginEvent((IdentityFlowEvent) identityEvent2, c01001) != coroutine_suspended) {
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
    @Nullable
    public Object launchProfile(@NotNull Continuation<? super IdentityEvent> continuation) throws Exception {
        C01011 c01011;
        if (continuation instanceof C01011) {
            c01011 = (C01011) continuation;
            int i = c01011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01011.label = i - Integer.MIN_VALUE;
            } else {
                c01011 = new C01011(continuation);
            }
        } else {
            c01011 = new C01011(continuation);
        }
        Object objLaunchProfile = c01011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01011.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchProfile);
                IdentityClient identityClient = this.identityClient;
                c01011.label = 1;
                objLaunchProfile = identityClient.launchProfile(c01011);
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object launchReauth(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws Exception {
        C01021 c01021;
        if (continuation instanceof C01021) {
            c01021 = (C01021) continuation;
            int i = c01021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01021.label = i - Integer.MIN_VALUE;
            } else {
                c01021 = new C01021(continuation);
            }
        } else {
            c01021 = new C01021(continuation);
        }
        Object objLaunchReauth = c01021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01021.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLaunchReauth);
                this.analyticsHelper.d(STATE_SIGNIN, IdentityManager.class.toString(), this.analyticsHelper.r());
                g gVar = g.REAUTH;
                c01021.L$0 = eventData;
                c01021.label = 1;
                if (validateRefreshEvent(gVar, c01021) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                eventData = (NewRelicLogger.EventData) c01021.L$0;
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
            c01021.L$0 = SpillingKt.nullOutSpilledVariable(eventData);
            c01021.label = 2;
            objLaunchReauth = identityClient.launchReauth(eventData, c01021);
        } catch (Exception e) {
            e.toString();
            this.analyticsHelper.b(ACTION_SIGNIN_FAIL, this.analyticsContext);
            triggerLoginDataEvent(getGuestSwid(), e);
            throw e;
        }
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    @Nullable
    public Object launchSecondarySignIn(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) {
        return !this.authenticationManager.isUserAuthenticated() ? launchIdentityFlow(eventData, continuation) : launchReauth(eventData, continuation);
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public void logout() {
        this.cachedSwidForLogout = getGuestSwid();
        i.f((CoroutineContext) null, new C01031(null), 1, (Object) null);
    }

    public final void setCachedSwidForLogout(@Nullable String str) {
        this.cachedSwidForLogout = str;
    }

    @Override // com.disney.wdpro.profile_ui.identity.IdentityManager
    public void setStickyEventListenerIds(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }
}
