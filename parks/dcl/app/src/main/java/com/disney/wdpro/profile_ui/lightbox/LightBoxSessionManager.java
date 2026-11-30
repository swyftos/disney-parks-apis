package com.disney.wdpro.profile_ui.lightbox;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import com.disney.id.android.Guest;
import com.disney.id.android.Token;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.Constants$SessionEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LightBoxSessionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 |2\u00020\u0001:\u0001|BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ!\u0010 \u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u0017\u0010#\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u001aJ\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J'\u00109\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b;\u0010:J\u001b\u0010<\u001a\u00020\u00182\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b>\u0010:J'\u0010?\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b?\u0010:J1\u0010A\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0@2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010C\u001a\u00020\u00182\n\u00100\u001a\u0006\u0012\u0002\b\u00030@H\u0002¢\u0006\u0004\bC\u0010DJ\u0013\u0010F\u001a\b\u0012\u0004\u0012\u00020E0$¢\u0006\u0004\bF\u0010&J\u001b\u0010J\u001a\u0006\u0012\u0002\b\u00030I2\b\b\u0002\u0010H\u001a\u00020G¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\b\u0012\u0004\u0012\u00020/0I2\b\b\u0002\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bL\u0010KJ\u001f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0I2\b\b\u0002\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bN\u0010KJ\r\u0010O\u001a\u00020\u0018¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0I2\b\b\u0002\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bR\u0010KJ\u0013\u0010T\u001a\b\u0012\u0004\u0012\u00020S0I¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010[R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\\R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010]R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010^R(\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001c0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eRW\u0010i\u001aB\u0012\f\u0012\n g*\u0004\u0018\u00010\u001c0\u001c\u0012\f\u0012\n g*\u0004\u0018\u00010\u001c0\u001c g* \u0012\f\u0012\n g*\u0004\u0018\u00010\u001c0\u001c\u0012\f\u0012\n g*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010h0f8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR$\u0010m\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0011\u0010s\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0011\u0010u\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\bu\u0010tR\u0013\u0010y\u001a\u0004\u0018\u00010v8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0011\u0010{\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\bz\u0010p¨\u0006}"}, d2 = {"Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "lightBoxSession", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "oAuthNotifier", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "invocationCache", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "newRelicLogger", "<init>", "(Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/midichlorian/InvocationCache;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;)V", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "userMinimumProfile", "", "postLoginActions", "(Lcom/disney/wdpro/service/model/UserMinimumProfile;)V", "postReauthActions", "", "swid", "", "triggerEvent", "postLogoutActions", "(Ljava/lang/String;Z)V", "postRegistrationActions", "postUpdateProfileActions", "Lio/reactivex/Single;", "getExpandedProfile", "()Lio/reactivex/Single;", "Lcom/disney/id/android/Profile;", "oneIdProfile", "storeProfile", "(Lcom/disney/id/android/Profile;)V", "updateProfile", "Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "getUserMinimumProfileBuilder", "(Lcom/disney/id/android/Profile;)Lcom/disney/wdpro/service/model/UserMinimumProfile$Builder;", "Lcom/disney/wdpro/profile_ui/lightbox/LoginEvent;", "event", "validateLoginEvent", "(Lcom/disney/wdpro/profile_ui/lightbox/LoginEvent;)V", "Lcom/disney/wdpro/httpclient/Constants$SessionEvent;", "sessionEvent", "validateRefreshEvent", "(Lcom/disney/wdpro/httpclient/Constants$SessionEvent;)V", "", "throwable", "triggerOneIdLoginEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "triggerLoginDataEvent", "triggerLogoutDataEvent", "(Ljava/lang/Throwable;)V", "triggerOneIdCreateAccountEvent", "triggerCreateAccountEvent", "Lcom/disney/wdpro/commons/ResponseEvent;", "updateEvent", "(Lcom/disney/wdpro/commons/ResponseEvent;Ljava/lang/String;Ljava/lang/Throwable;)V", "postEvent", "(Lcom/disney/wdpro/commons/ResponseEvent;)V", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "Lio/reactivex/Maybe;", "startSecondarySignIn", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)Lio/reactivex/Maybe;", "startLogin", "Lcom/disney/wdpro/profile_ui/lightbox/ReauthEvent;", "startReauth", "startLogout", "()V", "Lcom/disney/wdpro/profile_ui/lightbox/RegistrationEvent;", "startRegistration", "Lcom/disney/wdpro/profile_ui/lightbox/UpdateProfileEvent;", "startUpdateProfile", "()Lio/reactivex/Maybe;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSession;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/midichlorian/InvocationCache;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "", "kotlin.jvm.PlatformType", "", "analyticsContext", "Ljava/util/Map;", "getAnalyticsContext", "()Ljava/util/Map;", "cachedSwidForLogout", "Ljava/lang/String;", "getCachedSwidForLogout", "()Ljava/lang/String;", "setCachedSwidForLogout", "(Ljava/lang/String;)V", "isLoggedIn", "()Z", AnalyticsConstants.LOW_TRUST_NAME, "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxToken;", "getToken", "()Lcom/disney/wdpro/profile_ui/lightbox/LightBoxToken;", "token", "getGuestSwid", "guestSwid", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nLightBoxSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightBoxSessionManager.kt\ncom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,576:1\n1#2:577\n*E\n"})
public final class LightBoxSessionManager {
    private final AffiliationsCache affiliationsCache;
    private final Map<String, String> analyticsContext;
    private final AnalyticsHelper analyticsHelper;
    private final AuthenticationManager authenticationManager;
    private final StickyEventBus bus;
    private String cachedSwidForLogout;
    private final InvocationCache invocationCache;
    private final LightBoxSession lightBoxSession;
    private final NewRelicLogger newRelicLogger;
    private final OAuthNotifier oAuthNotifier;
    private Set<String> stickyEventListenerIds;
    private final UserDataStorage userDataStorage;

    public LightBoxSessionManager(LightBoxSession lightBoxSession, AuthenticationManager authenticationManager, StickyEventBus bus, OAuthNotifier oAuthNotifier, AffiliationsCache affiliationsCache, InvocationCache invocationCache, UserDataStorage userDataStorage, AnalyticsHelper analyticsHelper, NewRelicLogger newRelicLogger) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(oAuthNotifier, "oAuthNotifier");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(invocationCache, "invocationCache");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(newRelicLogger, "newRelicLogger");
        this.lightBoxSession = lightBoxSession;
        this.authenticationManager = authenticationManager;
        this.bus = bus;
        this.oAuthNotifier = oAuthNotifier;
        this.affiliationsCache = affiliationsCache;
        this.invocationCache = invocationCache;
        this.userDataStorage = userDataStorage;
        this.analyticsHelper = analyticsHelper;
        this.newRelicLogger = newRelicLogger;
        this.stickyEventListenerIds = SetsKt.emptySet();
        Map<String, String> defaultContext = analyticsHelper.getDefaultContext();
        defaultContext.put(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Login");
        this.analyticsContext = defaultContext;
        newRelicLogger.setNewRelicLoggerDataProvider(new NewRelicLogger.NewRelicLoggerDataProvider() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.1
            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public String getSwid() {
                if (LightBoxSessionManager.this.isLoggedIn()) {
                    return LightBoxSessionManager.this.getGuestSwid();
                }
                return null;
            }

            @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger.NewRelicLoggerDataProvider
            public boolean isGuestLoggedIn() {
                return LightBoxSessionManager.this.isLoggedIn();
            }
        });
    }

    public final void setStickyEventListenerIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }

    public final boolean isLoggedIn() {
        return this.lightBoxSession.isLoggedIn$profile_ui_release();
    }

    public final boolean isLowTrust() {
        return this.lightBoxSession.isLowTrust$profile_ui_release();
    }

    public final LightBoxToken getToken() {
        Token token$profile_ui_release = this.lightBoxSession.getToken$profile_ui_release();
        if (token$profile_ui_release != null) {
            return LightboxExKt.toLightBoxToken(token$profile_ui_release);
        }
        return null;
    }

    public final Map<String, String> getAnalyticsContext() {
        return this.analyticsContext;
    }

    public final Single<Profile> getProfile() {
        Maybe guest$profile_ui_release$default = LightBoxSession.getGuest$profile_ui_release$default(this.lightBoxSession, false, false, 3, null);
        final C12801 c12801 = new Function1<Guest, Profile>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.getProfile.1
            @Override // kotlin.jvm.functions.Function1
            public final Profile invoke(Guest guest) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                return LightboxExKt.toProfile(guest);
            }
        };
        Single<Profile> single = guest$profile_ui_release$default.map(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.getProfile$lambda$1(c12801, obj);
            }
        }).toSingle();
        Intrinsics.checkNotNullExpressionValue(single, "lightBoxSession.getGuest…              .toSingle()");
        return single;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Profile getProfile$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Profile) tmp0.invoke(obj);
    }

    public final String getGuestSwid() {
        return this.lightBoxSession.getSwid$profile_ui_release();
    }

    public final void setCachedSwidForLogout(String str) {
        this.cachedSwidForLogout = str;
    }

    public final Maybe<?> startSecondarySignIn(NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        if (!this.authenticationManager.isUserAuthenticated()) {
            return startLogin(eventData);
        }
        return startReauth(eventData);
    }

    @SuppressLint({"CheckResult"})
    public final Maybe<LoginEvent> startLogin(final NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        getGuestSwid();
        this.analyticsHelper.trackStateWithSTEM("tools/signin", LightBoxSessionManager.class.toString(), this.analyticsHelper.getDefaultContext());
        Maybe<LoginEvent> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda7
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                LightBoxSessionManager.startLogin$lambda$5(this.f$0, eventData, maybeEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create { emitter ->\n    …              )\n        }");
        return maybeCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLogin$lambda$5(final LightBoxSessionManager this$0, NewRelicLogger.EventData eventData, final MaybeEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(eventData, "$eventData");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Observable<BaseEvent> observableStartLogin$profile_ui_release = this$0.lightBoxSession.startLogin$profile_ui_release(eventData);
        final Function1<BaseEvent, MaybeSource<? extends Guest>> function1 = new Function1<BaseEvent, MaybeSource<? extends Guest>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startLogin$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends Guest> invoke(BaseEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof LoginEvent) {
                    DLog.d("OneId logged in " + it, new Object[0]);
                    LightBoxSessionManager lightBoxSessionManager = this.this$0;
                    lightBoxSessionManager.setCachedSwidForLogout(lightBoxSessionManager.getGuestSwid());
                    LoginEvent loginEvent = (LoginEvent) it;
                    this.this$0.validateLoginEvent(loginEvent);
                    LightBoxSessionManager lightBoxSessionManager2 = this.this$0;
                    com.disney.id.android.Profile profile = loginEvent.getGuest().getProfile();
                    Intrinsics.checkNotNull(profile);
                    lightBoxSessionManager2.storeProfile(profile);
                    emitter.onSuccess(it);
                    LightBoxSessionManager lightBoxSessionManager3 = this.this$0;
                    LightBoxSessionManager.triggerOneIdLoginEvent$default(lightBoxSessionManager3, lightBoxSessionManager3.getGuestSwid(), null, 2, null);
                    return LightBoxSession.getGuest$profile_ui_release$default(this.this$0.lightBoxSession, false, false, 3, null);
                }
                emitter.onComplete();
                return Maybe.empty();
            }
        };
        Observable<R> observableFlatMapMaybe = observableStartLogin$profile_ui_release.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda15
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$5$lambda$2(function1, obj);
            }
        });
        final Function1<Guest, MaybeSource<? extends UserMinimumProfile>> function2 = new Function1<Guest, MaybeSource<? extends UserMinimumProfile>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startLogin$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends UserMinimumProfile> invoke(Guest guest) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                com.disney.id.android.Profile profile = guest.getProfile();
                Intrinsics.checkNotNull(profile);
                lightBoxSessionManager.storeProfile(profile);
                return this.this$0.getExpandedProfile().subscribeOn(Schedulers.io()).toMaybe();
            }
        };
        Maybe maybeFirstElement = observableFlatMapMaybe.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda16
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$5$lambda$3(function2, obj);
            }
        }).firstElement();
        final Function1<UserMinimumProfile, Unit> function3 = new Function1<UserMinimumProfile, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startLogin$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserMinimumProfile userMinimumProfile) {
                invoke2(userMinimumProfile);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserMinimumProfile profile) {
                Intrinsics.checkNotNullParameter(profile, "profile");
                this.this$0.postLoginActions(profile);
                this.this$0.analyticsHelper.trackAction("SignIn_Complete", this.this$0.getAnalyticsContext());
            }
        };
        Maybe map = maybeFirstElement.map(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda17
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$5$lambda$4(function3, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "@SuppressLint(\"CheckResu…        )\n        }\n    }");
        SubscribersKt.subscribeBy$default(map, new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startLogin$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.analyticsHelper.trackAction("Signin_Fail", this.this$0.getAnalyticsContext());
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                lightBoxSessionManager.triggerLoginDataEvent(lightBoxSessionManager.getGuestSwid(), it);
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(it);
            }
        }, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startLogin$lambda$5$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startLogin$lambda$5$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLogin$lambda$5$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Unit) tmp0.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    public final Maybe<ReauthEvent> startReauth(final NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        getGuestSwid();
        this.analyticsHelper.trackStateWithSTEM("tools/signin", LightBoxSessionManager.class.toString(), this.analyticsHelper.getDefaultContext());
        validateRefreshEvent(Constants$SessionEvent.REAUTH);
        Maybe<ReauthEvent> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda6
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                LightBoxSessionManager.startReauth$lambda$9(this.f$0, eventData, maybeEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create { emitter ->\n    …              )\n        }");
        return maybeCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReauth$lambda$9(final LightBoxSessionManager this$0, NewRelicLogger.EventData eventData, final MaybeEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(eventData, "$eventData");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Observable<BaseEvent> observableStartReauth$profile_ui_release = this$0.lightBoxSession.startReauth$profile_ui_release(eventData);
        final Function1<BaseEvent, MaybeSource<? extends Guest>> function1 = new Function1<BaseEvent, MaybeSource<? extends Guest>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startReauth$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends Guest> invoke(BaseEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!(it instanceof ReauthEvent)) {
                    this.this$0.authenticationManager.removePendingRequests();
                    emitter.onComplete();
                    return Maybe.empty();
                }
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                lightBoxSessionManager.setCachedSwidForLogout(lightBoxSessionManager.getGuestSwid());
                LightBoxSessionManager lightBoxSessionManager2 = this.this$0;
                com.disney.id.android.Profile profile = ((ReauthEvent) it).getGuest().getProfile();
                Intrinsics.checkNotNull(profile);
                lightBoxSessionManager2.storeProfile(profile);
                emitter.onSuccess(it);
                LightBoxSessionManager lightBoxSessionManager3 = this.this$0;
                LightBoxSessionManager.triggerOneIdLoginEvent$default(lightBoxSessionManager3, lightBoxSessionManager3.getGuestSwid(), null, 2, null);
                return LightBoxSession.getGuest$profile_ui_release$default(this.this$0.lightBoxSession, false, false, 3, null);
            }
        };
        Observable<R> observableFlatMapMaybe = observableStartReauth$profile_ui_release.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda11
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startReauth$lambda$9$lambda$6(function1, obj);
            }
        });
        final Function1<Guest, MaybeSource<? extends UserMinimumProfile>> function2 = new Function1<Guest, MaybeSource<? extends UserMinimumProfile>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startReauth$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends UserMinimumProfile> invoke(Guest guest) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                com.disney.id.android.Profile profile = guest.getProfile();
                Intrinsics.checkNotNull(profile);
                lightBoxSessionManager.storeProfile(profile);
                return this.this$0.getExpandedProfile().subscribeOn(Schedulers.io()).toMaybe();
            }
        };
        Maybe maybeFirstElement = observableFlatMapMaybe.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda12
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startReauth$lambda$9$lambda$7(function2, obj);
            }
        }).firstElement();
        final Function1<UserMinimumProfile, Unit> function3 = new Function1<UserMinimumProfile, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startReauth$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserMinimumProfile userMinimumProfile) {
                invoke2(userMinimumProfile);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserMinimumProfile profile) {
                Intrinsics.checkNotNullParameter(profile, "profile");
                this.this$0.postReauthActions(profile);
                this.this$0.analyticsHelper.trackAction("SignIn_Complete", this.this$0.getAnalyticsContext());
            }
        };
        Maybe map = maybeFirstElement.map(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startReauth$lambda$9$lambda$8(function3, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "@SuppressLint(\"CheckResu…        )\n        }\n    }");
        SubscribersKt.subscribeBy$default(map, new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startReauth$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.analyticsHelper.trackAction("Signin_Fail", this.this$0.getAnalyticsContext());
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                lightBoxSessionManager.triggerLoginDataEvent(lightBoxSessionManager.getGuestSwid(), it);
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(it);
            }
        }, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startReauth$lambda$9$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startReauth$lambda$9$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReauth$lambda$9$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Unit) tmp0.invoke(obj);
    }

    public final void startLogout() {
        this.cachedSwidForLogout = getGuestSwid();
        this.lightBoxSession.startLogout$profile_ui_release();
        String str = this.cachedSwidForLogout;
        if (str != null) {
            postLogoutActions(str, true);
        }
    }

    @SuppressLint({"CheckResult"})
    public final Maybe<RegistrationEvent> startRegistration(final NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        getGuestSwid();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.analyticsHelper.trackAction("SignIn_CreateAccountStart", this.analyticsContext);
        this.userDataStorage.setSessionEvent(Constants$SessionEvent.CREATE);
        Maybe<RegistrationEvent> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda5
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                LightBoxSessionManager.startRegistration$lambda$14(this.f$0, eventData, booleanRef, maybeEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create { emitter ->\n    …              )\n        }");
        return maybeCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRegistration$lambda$14(final LightBoxSessionManager this$0, NewRelicLogger.EventData eventData, final Ref.BooleanRef loginPerformed, final MaybeEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(eventData, "$eventData");
        Intrinsics.checkNotNullParameter(loginPerformed, "$loginPerformed");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Observable<BaseEvent> observableStartRegistration$profile_ui_release = this$0.lightBoxSession.startRegistration$profile_ui_release(eventData);
        final Function1<BaseEvent, MaybeSource<? extends Guest>> function1 = new Function1<BaseEvent, MaybeSource<? extends Guest>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startRegistration$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends Guest> invoke(BaseEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof RegistrationEvent) {
                    LightBoxSessionManager lightBoxSessionManager = this.this$0;
                    lightBoxSessionManager.setCachedSwidForLogout(lightBoxSessionManager.getGuestSwid());
                    LightBoxSessionManager lightBoxSessionManager2 = this.this$0;
                    RegistrationEvent registrationEvent = (RegistrationEvent) it;
                    com.disney.id.android.Profile profile = registrationEvent.getGuest().getProfile();
                    Intrinsics.checkNotNull(profile);
                    lightBoxSessionManager2.storeProfile(profile);
                    emitter.onSuccess(it);
                    LightBoxSessionManager lightBoxSessionManager3 = this.this$0;
                    LightBoxSessionManager.triggerOneIdCreateAccountEvent$default(lightBoxSessionManager3, lightBoxSessionManager3.getGuestSwid(), null, 2, null);
                    loginPerformed.element = registrationEvent.getLoginPerformed();
                    return LightBoxSession.getGuest$profile_ui_release$default(this.this$0.lightBoxSession, false, false, 3, null);
                }
                emitter.onComplete();
                return Maybe.empty();
            }
        };
        Observable<R> observableFlatMapMaybe = observableStartRegistration$profile_ui_release.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$14$lambda$11(function1, obj);
            }
        });
        final Function1<Guest, MaybeSource<? extends UserMinimumProfile>> function2 = new Function1<Guest, MaybeSource<? extends UserMinimumProfile>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startRegistration$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends UserMinimumProfile> invoke(Guest guest) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                this.this$0.analyticsHelper.trackAction("Create_AccountSuccess", this.this$0.getAnalyticsContext());
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                com.disney.id.android.Profile profile = guest.getProfile();
                Intrinsics.checkNotNull(profile);
                lightBoxSessionManager.storeProfile(profile);
                return this.this$0.getExpandedProfile().subscribeOn(Schedulers.io()).toMaybe();
            }
        };
        Maybe maybeFirstElement = observableFlatMapMaybe.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda9
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$14$lambda$12(function2, obj);
            }
        }).firstElement();
        final Function1<UserMinimumProfile, Unit> function3 = new Function1<UserMinimumProfile, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startRegistration$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserMinimumProfile userMinimumProfile) {
                invoke2(userMinimumProfile);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserMinimumProfile profile) {
                Intrinsics.checkNotNullParameter(profile, "profile");
                if (!loginPerformed.element) {
                    this$0.postRegistrationActions(profile);
                } else {
                    this$0.postLoginActions(profile);
                }
            }
        };
        Maybe map = maybeFirstElement.map(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda10
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$14$lambda$13(function3, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "@SuppressLint(\"CheckResu…        )\n        }\n    }");
        SubscribersKt.subscribeBy$default(map, new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$startRegistration$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.analyticsHelper.trackAction("Create_AccountFailure", this.this$0.getAnalyticsContext());
                LightBoxSessionManager lightBoxSessionManager = this.this$0;
                lightBoxSessionManager.triggerCreateAccountEvent(lightBoxSessionManager.getGuestSwid(), it);
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(it);
            }
        }, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startRegistration$lambda$14$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startRegistration$lambda$14$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRegistration$lambda$14$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Unit) tmp0.invoke(obj);
    }

    public final Maybe<UpdateProfileEvent> startUpdateProfile() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        getGuestSwid();
        Observable<BaseEvent> observableStartProfile$profile_ui_release = this.lightBoxSession.startProfile$profile_ui_release();
        final Function1<BaseEvent, MaybeSource<? extends Guest>> function1 = new Function1<BaseEvent, MaybeSource<? extends Guest>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.startUpdateProfile.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends Guest> invoke(BaseEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof UpdateProfileEvent) {
                    objectRef.element = it;
                    return LightBoxSession.getGuest$profile_ui_release$default(this.lightBoxSession, false, false, 3, null);
                }
                if (it instanceof ReauthEvent) {
                    this.getExpandedProfile().subscribeOn(Schedulers.io()).blockingGet();
                    return Maybe.empty();
                }
                return Maybe.empty();
            }
        };
        Observable<R> observableFlatMapMaybe = observableStartProfile$profile_ui_release.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$15(function1, obj);
            }
        });
        final Function1<Guest, MaybeSource<? extends UserMinimumProfile>> function2 = new Function1<Guest, MaybeSource<? extends UserMinimumProfile>>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.startUpdateProfile.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final MaybeSource<? extends UserMinimumProfile> invoke(Guest guest) {
                Intrinsics.checkNotNullParameter(guest, "guest");
                LightBoxSessionManager lightBoxSessionManager = LightBoxSessionManager.this;
                com.disney.id.android.Profile profile = guest.getProfile();
                Intrinsics.checkNotNull(profile);
                lightBoxSessionManager.updateProfile(profile);
                return LightBoxSessionManager.this.getExpandedProfile().subscribeOn(Schedulers.io()).toMaybe();
            }
        };
        Maybe maybeFirstElement = observableFlatMapMaybe.flatMapMaybe(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$16(function2, obj);
            }
        }).firstElement();
        final Function1<UserMinimumProfile, UpdateProfileEvent> function3 = new Function1<UserMinimumProfile, UpdateProfileEvent>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.startUpdateProfile.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final UpdateProfileEvent invoke(UserMinimumProfile profile) {
                Intrinsics.checkNotNullParameter(profile, "profile");
                LightBoxSessionManager.this.postUpdateProfileActions(profile);
                return objectRef.element;
            }
        };
        Maybe<UpdateProfileEvent> map = maybeFirstElement.map(new Function() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$17(function3, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "fun startUpdateProfile()…Event\n            }\n    }");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startUpdateProfile$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaybeSource startUpdateProfile$lambda$16(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (MaybeSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateProfileEvent startUpdateProfile$lambda$17(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (UpdateProfileEvent) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postLoginActions(UserMinimumProfile userMinimumProfile) {
        DLog.d("Notifying login subscribers", new Object[0]);
        this.oAuthNotifier.notifySubscribersLogIn();
        triggerLoginDataEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.LoginPostActionSuccess, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postReauthActions(UserMinimumProfile userMinimumProfile) {
        this.authenticationManager.continuePendingRequest();
        EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes = userMinimumProfile.getCompactAffiliationsSubtypes();
        if (compactAffiliationsSubtypes != null) {
            AffiliationsCache affiliationsCache = this.affiliationsCache;
            String swid = userMinimumProfile.getSwid();
            Intrinsics.checkNotNullExpressionValue(swid, "userMinimumProfile.swid");
            affiliationsCache.updateCache(swid, compactAffiliationsSubtypes);
        }
        triggerLoginDataEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.ReauthPostActionSuccess, null, 2, null);
    }

    private final void postLogoutActions(String swid, boolean triggerEvent) {
        DLog.d("clear user's cache", new Object[0]);
        this.userDataStorage.deleteCompactProfile();
        this.userDataStorage.resetSessionEvent();
        this.authenticationManager.logout();
        DLog.d("Invalidating cache", new Object[0]);
        this.invocationCache.invalidateAll();
        this.affiliationsCache.cleanCache(swid);
        DLog.d("Notifying logout subscribers", new Object[0]);
        this.oAuthNotifier.notifySubscribersLogOut();
        if (triggerEvent) {
            triggerLogoutDataEvent$default(this, null, 1, null);
        }
        this.newRelicLogger.logDebugEvent(NewRelicLogger.EventName.LogoutPostActionSuccess, new NewRelicLogger.EventData(null, swid, null, null, null, null, null, null, null, 509, null));
        this.cachedSwidForLogout = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRegistrationActions(UserMinimumProfile userMinimumProfile) {
        DLog.d("Notifying login subscribers", new Object[0]);
        this.oAuthNotifier.notifySubscribersLogIn();
        triggerCreateAccountEvent$default(this, userMinimumProfile.getSwid(), null, 2, null);
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.RegistrationPostActionSuccess, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postUpdateProfileActions(UserMinimumProfile userMinimumProfile) {
        NewRelicLogger.logDebugEvent$default(this.newRelicLogger, NewRelicLogger.EventName.UpdateProfilePostActionSuccess, null, 2, null);
        EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationsSubtypes = userMinimumProfile.getCompactAffiliationsSubtypes();
        if (compactAffiliationsSubtypes != null) {
            AffiliationsCache affiliationsCache = this.affiliationsCache;
            String swid = userMinimumProfile.getSwid();
            Intrinsics.checkNotNullExpressionValue(swid, "userMinimumProfile.swid");
            affiliationsCache.updateCache(swid, compactAffiliationsSubtypes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Single<UserMinimumProfile> getExpandedProfile() {
        Single<UserMinimumProfile> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda14
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                LightBoxSessionManager.getExpandedProfile$lambda$20(this.f$0, singleEmitter);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create { emitter: Single…)\n            }\n        }");
        return singleCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExpandedProfile$lambda$20(LightBoxSessionManager this$0, SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this$0.authenticationManager.getUserData();
        UserMinimumProfile userMinimumProfile2 = (UserMinimumProfile) this$0.authenticationManager.refreshUserData(userMinimumProfile);
        DLog.d("LightBoxSessionManager.getExpandedProfile() called...", new Object[0]);
        DLog.d("      old UserMinimumProfile: " + GsonInstrumentation.toJson(new Gson(), userMinimumProfile, UserMinimumProfile.class), new Object[0]);
        DLog.d("      new UserMinimumProfile: " + GsonInstrumentation.toJson(new Gson(), userMinimumProfile2, UserMinimumProfile.class), new Object[0]);
        DLog.d("   Saving user data in AuthenticationManager with new UserMinimumProfile...", new Object[0]);
        if (userMinimumProfile2 != null) {
            NewRelicLogger.logDebugEvent$default(this$0.newRelicLogger, NewRelicLogger.EventName.ExpandedProfileSuccess, null, 2, null);
            emitter.onSuccess(userMinimumProfile2);
        } else {
            Exception exc = new Exception("Error getting merged profile");
            NewRelicLogger.logErrorEvent$default(this$0.newRelicLogger, NewRelicLogger.EventName.ExpandedProfileFailure, exc, null, 4, null);
            emitter.onError(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storeProfile(com.disney.id.android.Profile oneIdProfile) {
        UserMinimumProfile userMinimumProfileBuild = getUserMinimumProfileBuilder(oneIdProfile).build();
        DLog.d("LightBoxSessionManager.storeProfile() called...", new Object[0]);
        DLog.d("   with OneIdProfile: " + GsonInstrumentation.toJson(new Gson(), oneIdProfile, com.disney.id.android.Profile.class), new Object[0]);
        DLog.d("      new UserMinimumProfile: " + GsonInstrumentation.toJson(new Gson(), userMinimumProfileBuild, UserMinimumProfile.class), new Object[0]);
        DLog.d("   Saving user data in AuthenticationManager with new UserMinimumProfile...", new Object[0]);
        this.authenticationManager.saveUserData(oneIdProfile.getSwid(), oneIdProfile.getEmail(), userMinimumProfileBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProfile(com.disney.id.android.Profile oneIdProfile) {
        UserMinimumProfile.Builder userMinimumProfileBuilder = getUserMinimumProfileBuilder(oneIdProfile);
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null) {
            userMinimumProfileBuilder.characterVal(userMinimumProfile.getCharacterVal()).avatar(userMinimumProfile.getAvatar()).xid(userMinimumProfile.getXid());
        }
        UserMinimumProfile userMinimumProfileBuild = userMinimumProfileBuilder.build();
        DLog.d("LightBoxSessionManager.updateProfile() called...", new Object[0]);
        DLog.d("   with OneIdProfile: " + GsonInstrumentation.toJson(new Gson(), oneIdProfile, com.disney.id.android.Profile.class), new Object[0]);
        DLog.d("      old UserMinimumProfile: " + GsonInstrumentation.toJson(new Gson(), userMinimumProfile, UserMinimumProfile.class), new Object[0]);
        DLog.d("      new UserMinimumProfile: " + GsonInstrumentation.toJson(new Gson(), userMinimumProfileBuild, UserMinimumProfile.class), new Object[0]);
        DLog.d("   Updating user data in AuthenticationManager with new UserMinimumProfile...", new Object[0]);
        this.authenticationManager.updateUserData(userMinimumProfileBuild);
    }

    private final UserMinimumProfile.Builder getUserMinimumProfileBuilder(com.disney.id.android.Profile oneIdProfile) {
        UserMinimumProfile.Builder builderRegion = new UserMinimumProfile.Builder().swid(oneIdProfile.getSwid()).title(oneIdProfile.getPrefix()).firstName(oneIdProfile.getFirstName()).middleName(oneIdProfile.getMiddleName()).lastName(oneIdProfile.getLastName()).suffix(oneIdProfile.getSuffix()).countryCodeDetected(oneIdProfile.getCountryCodeDetected()).region(oneIdProfile.getRegion());
        String ageBand = oneIdProfile.getAgeBand();
        UserMinimumProfile.Builder builderAdult = builderRegion.adult((ageBand != null ? AgeBand.valueOf(ageBand) : null) == AgeBand.ADULT);
        Intrinsics.checkNotNullExpressionValue(builderAdult, "Builder()\n            .s…f(it) } == AgeBand.ADULT)");
        return builderAdult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateLoginEvent(LoginEvent event) {
        if (event.getRegistrationPerformed()) {
            this.userDataStorage.setSessionEvent(Constants$SessionEvent.CREATE);
        } else {
            validateRefreshEvent(Constants$SessionEvent.LOGIN);
        }
    }

    private final void validateRefreshEvent(Constants$SessionEvent sessionEvent) {
        if (this.userDataStorage.getSessionEvent() != Constants$SessionEvent.REFRESH) {
            this.userDataStorage.setSessionEvent(sessionEvent);
        }
        ThreadsKt.thread$default(true, false, null, null, 0, new Function0<Unit>() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager.validateRefreshEvent.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Token token$profile_ui_release = LightBoxSessionManager.this.lightBoxSession.getToken$profile_ui_release();
                if (token$profile_ui_release != null) {
                    LightBoxSessionManager lightBoxSessionManager = LightBoxSessionManager.this;
                    long j = 1000;
                    long jCurrentTimeMillis = System.currentTimeMillis() / j;
                    Long initialGrantInChain = token$profile_ui_release.getInitialGrantInChain();
                    long jLongValue = (initialGrantInChain != null ? initialGrantInChain.longValue() : 0L) / j;
                    Long accessTokenTTL = token$profile_ui_release.getAccessTokenTTL();
                    if ((jLongValue + (accessTokenTTL != null ? accessTokenTTL.longValue() : 0L)) - jCurrentTimeMillis <= 0) {
                        lightBoxSessionManager.userDataStorage.setSessionEvent(Constants$SessionEvent.REFRESH);
                    }
                }
            }
        }, 30, null);
    }

    static /* synthetic */ void triggerOneIdLoginEvent$default(LightBoxSessionManager lightBoxSessionManager, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerOneIdLoginEvent(str, th);
    }

    private final void triggerOneIdLoginEvent(String swid, Throwable throwable) {
        ProfileManager.OneIdLoginEvent oneIdLoginEvent = new ProfileManager.OneIdLoginEvent();
        updateEvent(oneIdLoginEvent, swid, throwable);
        postEvent(oneIdLoginEvent);
    }

    static /* synthetic */ void triggerLoginDataEvent$default(LightBoxSessionManager lightBoxSessionManager, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerLoginDataEvent(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerLoginDataEvent(String swid, Throwable throwable) {
        ProfileManager.LoginDataEvent loginDataEvent = new ProfileManager.LoginDataEvent();
        updateEvent(loginDataEvent, swid, throwable);
        postEvent(loginDataEvent);
    }

    static /* synthetic */ void triggerLogoutDataEvent$default(LightBoxSessionManager lightBoxSessionManager, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerLogoutDataEvent(th);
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

    static /* synthetic */ void triggerOneIdCreateAccountEvent$default(LightBoxSessionManager lightBoxSessionManager, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerOneIdCreateAccountEvent(str, th);
    }

    private final void triggerOneIdCreateAccountEvent(String swid, Throwable throwable) {
        ProfileManager.OneIdCreateAccountEvent oneIdCreateAccountEvent = new ProfileManager.OneIdCreateAccountEvent();
        updateEvent(oneIdCreateAccountEvent, swid, throwable);
        postEvent(oneIdCreateAccountEvent);
    }

    static /* synthetic */ void triggerCreateAccountEvent$default(LightBoxSessionManager lightBoxSessionManager, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerCreateAccountEvent(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerCreateAccountEvent(String swid, Throwable throwable) {
        ProfileManager.CreateAccountDataEvent createAccountDataEvent = new ProfileManager.CreateAccountDataEvent();
        updateEvent(createAccountDataEvent, swid, throwable);
        postEvent(createAccountDataEvent);
    }

    private final void updateEvent(ResponseEvent<String> event, String swid, Throwable throwable) {
        if (swid != null) {
            event.setResult(swid);
            if (throwable != null) {
                event.setException(throwable);
                return;
            }
            return;
        }
        event.setException(throwable);
    }

    private final void postEvent(final ResponseEvent<?> event) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LightBoxSessionManager.postEvent$lambda$29(event, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postEvent$lambda$29(ResponseEvent event, LightBoxSessionManager this$0) {
        Intrinsics.checkNotNullParameter(event, "$event");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DLog.d("Triggering " + event.getClass().getSimpleName() + "(success: " + event.isSuccess() + ") with StickyListenerIds: " + this$0.stickyEventListenerIds, new Object[0]);
        this$0.bus.postSticky(event, this$0.stickyEventListenerIds);
        Throwable throwable = event.getThrowable();
        if (StringsKt.equals$default(throwable != null ? throwable.getMessage() : null, "ERROR_NO_INTERNET", false, 2, null)) {
            DLog.d("Triggering NetworkReachabilityEvent with StickyListenerIds: " + this$0.stickyEventListenerIds, new Object[0]);
            this$0.bus.postSticky(new ReachabilityMonitor.NetworkReachabilityEvent(false, null), this$0.stickyEventListenerIds);
        }
    }
}
