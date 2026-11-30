package com.disney.hkdlprofile.lightbox;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.hkdlprofile.lightbox.BaseEvent;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.manager.HKDLProfileManager;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.t;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import qm0.c;
import qm0.f;
import vm0.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001:B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001cJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b \u0010\u001cJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\u001cJ%\u0010&\u001a\u00020\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b*\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0019\u0010/\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R(\u00104\u001a\b\u0012\u0004\u0012\u00020\"038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "", "Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "lightBoxSession", "Lcom/squareup/otto/StickyEventBus;", "bus", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Ljavax/inject/Provider;", "Lcom/disney/hkdlprofile/hkdlauthentication/HKDLOAuthNotifier;", "hkdlOAuthNotifier", "<init>", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSession;Lcom/squareup/otto/StickyEventBus;Landroid/content/Context;Ljavax/inject/Provider;)V", "Lcom/disney/wdpro/commons/t;", "event", "", "postEvent", "(Lcom/disney/wdpro/commons/t;)V", "", "getIsLoggedIn", "()Z", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "Lqm0/c;", "Lcom/disney/hkdlprofile/lightbox/LoginEvent;", "startLogin", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/hkdlprofile/LightBoxNavigationEntry;)Lqm0/c;", "startWebLogin", "Lcom/disney/hkdlprofile/lightbox/UpdateProfileEvent;", "startUpdateProfile", "startRegistration", "startSecondaryLogin", "", "statusCode", "", "throwable", "triggerLoginDataEvent", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "triggerLogoutDataEvent", "(Ljava/lang/Throwable;)V", "triggerErrorDataEvent", "Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "Lcom/squareup/otto/StickyEventBus;", "Landroid/content/Context;", "Ljavax/inject/Provider;", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "", "stickyEventListenerIds", "Ljava/util/Set;", "getStickyEventListenerIds", "()Ljava/util/Set;", "setStickyEventListenerIds", "(Ljava/util/Set;)V", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LightBoxSessionManager {
    public static final String ERROR_NO_INTERNET = "ERROR_NO_INTERNET";
    private final String TAG;
    private final StickyEventBus bus;
    private final Context context;
    private final Provider<HKDLOAuthNotifier> hkdlOAuthNotifier;
    private final LightBoxSession lightBoxSession;
    private Set<String> stickyEventListenerIds;

    public LightBoxSessionManager(LightBoxSession lightBoxSession, StickyEventBus stickyEventBus, Context context, Provider<HKDLOAuthNotifier> provider) {
        Intrinsics.checkNotNullParameter(lightBoxSession, "lightBoxSession");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(provider, "hkdlOAuthNotifier");
        this.lightBoxSession = lightBoxSession;
        this.bus = stickyEventBus;
        this.context = context;
        this.hkdlOAuthNotifier = provider;
        this.TAG = Reflection.getOrCreateKotlinClass(LightBoxSessionManager.class).getSimpleName();
        this.stickyEventListenerIds = SetsKt.emptySet();
    }

    private final void postEvent(final t<?> event) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: wl.n
            @Override // java.lang.Runnable
            public final void run() {
                LightBoxSessionManager.postEvent$lambda$0(event, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postEvent$lambda$0(t tVar, LightBoxSessionManager lightBoxSessionManager) {
        tVar.getClass();
        Objects.toString(lightBoxSessionManager.stickyEventListenerIds);
        lightBoxSessionManager.bus.postSticky(tVar, lightBoxSessionManager.stickyEventListenerIds);
        Throwable throwable = tVar.getThrowable();
        if (StringsKt.equals$default(throwable != null ? throwable.getMessage() : null, ERROR_NO_INTERNET, false, 2, (Object) null)) {
            Objects.toString(lightBoxSessionManager.stickyEventListenerIds);
            lightBoxSessionManager.bus.postSticky(new v.c(false, null), lightBoxSessionManager.stickyEventListenerIds);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLogin$lambda$0(LightBoxSessionManager lightBoxSessionManager, Throwable th) {
        triggerLoginDataEvent$default(lightBoxSessionManager, null, th, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startLogin$lambda$2(LoginEvent loginEvent, BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "it");
        return loginEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startLogin$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "p0");
        return (LoginEvent) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRegistration$lambda$0(LightBoxSessionManager lightBoxSessionManager, Throwable th) {
        lightBoxSessionManager.triggerErrorDataEvent(th);
        LogInstrumentation.d(lightBoxSessionManager.TAG, "doOnError startRegistration: ");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateProfileEvent startRegistration$lambda$2(BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "it");
        return new UpdateProfileEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateProfileEvent startRegistration$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "p0");
        return (UpdateProfileEvent) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSecondaryLogin$lambda$0(LightBoxSessionManager lightBoxSessionManager, Throwable th) {
        triggerLoginDataEvent$default(lightBoxSessionManager, null, th, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startSecondaryLogin$lambda$2(LoginEvent loginEvent, BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "it");
        return loginEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startSecondaryLogin$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "p0");
        return (LoginEvent) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startUpdateProfile$lambda$0(LightBoxSessionManager lightBoxSessionManager, Throwable th) {
        lightBoxSessionManager.triggerErrorDataEvent(th);
        LogInstrumentation.d(lightBoxSessionManager.TAG, "doOnError startUpdateProfile: ");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateProfileEvent startUpdateProfile$lambda$2(BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "it");
        return new UpdateProfileEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateProfileEvent startUpdateProfile$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "p0");
        return (UpdateProfileEvent) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startWebLogin$lambda$0(LightBoxSessionManager lightBoxSessionManager, Throwable th) {
        triggerLoginDataEvent$default(lightBoxSessionManager, null, th, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startWebLogin$lambda$2(LoginEvent loginEvent, BaseEvent baseEvent) {
        Intrinsics.checkNotNullParameter(baseEvent, "it");
        return loginEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoginEvent startWebLogin$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "p0");
        return (LoginEvent) function1.invoke(obj);
    }

    public static /* synthetic */ void triggerErrorDataEvent$default(LightBoxSessionManager lightBoxSessionManager, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerErrorDataEvent(th);
    }

    public static /* synthetic */ void triggerLoginDataEvent$default(LightBoxSessionManager lightBoxSessionManager, String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerLoginDataEvent(str, th);
    }

    public static /* synthetic */ void triggerLogoutDataEvent$default(LightBoxSessionManager lightBoxSessionManager, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        lightBoxSessionManager.triggerLogoutDataEvent(th);
    }

    public final boolean getIsLoggedIn() {
        LogInstrumentation.d(this.TAG, "isLoggedIn: " + HKDLProfileUtils.isLoggedIn(this.context));
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(this.context);
        Intrinsics.checkNotNullExpressionValue(boolIsLoggedIn, "isLoggedIn(...)");
        return boolIsLoggedIn.booleanValue();
    }

    public final Set<String> getStickyEventListenerIds() {
        return this.stickyEventListenerIds;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setStickyEventListenerIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.stickyEventListenerIds = set;
    }

    public final c<LoginEvent> startLogin(com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        f<BaseEvent> fVarStartLogin = this.lightBoxSession.startLogin(navigator, lightBoxNavigationEntry);
        final Function1 function1 = new Function1() { // from class: wl.v
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$0(this.a, (Throwable) obj);
            }
        };
        c cVarF = fVarStartLogin.d(new vm0.c() { // from class: wl.w
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).f();
        final LoginEvent loginEvent = null;
        final Function1 function2 = new Function1() { // from class: wl.x
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$2(loginEvent, (BaseEvent) obj);
            }
        };
        c<LoginEvent> cVarB = cVarF.b(new d() { // from class: wl.y
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startLogin$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarB, "map(...)");
        return cVarB;
    }

    public final c<UpdateProfileEvent> startRegistration(com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        f<BaseEvent> fVarStartRegistration = this.lightBoxSession.startRegistration(navigator, lightBoxNavigationEntry);
        final Function1 function1 = new Function1() { // from class: wl.z
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$0(this.a, (Throwable) obj);
            }
        };
        c cVarF = fVarStartRegistration.d(new vm0.c() { // from class: wl.a0
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).f();
        final Function1 function2 = new Function1() { // from class: wl.h
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$2((BaseEvent) obj);
            }
        };
        c<UpdateProfileEvent> cVarB = cVarF.b(new d() { // from class: wl.i
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startRegistration$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarB, "map(...)");
        return cVarB;
    }

    public final c<LoginEvent> startSecondaryLogin(com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        f<BaseEvent> fVarStartSecondaryLogin = this.lightBoxSession.startSecondaryLogin(navigator, lightBoxNavigationEntry);
        final Function1 function1 = new Function1() { // from class: wl.g
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startSecondaryLogin$lambda$0(this.a, (Throwable) obj);
            }
        };
        c cVarF = fVarStartSecondaryLogin.d(new vm0.c() { // from class: wl.r
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).f();
        final LoginEvent loginEvent = null;
        final Function1 function2 = new Function1() { // from class: wl.t
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startSecondaryLogin$lambda$2(loginEvent, (BaseEvent) obj);
            }
        };
        c<LoginEvent> cVarB = cVarF.b(new d() { // from class: wl.u
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startSecondaryLogin$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarB, "map(...)");
        return cVarB;
    }

    public final c<UpdateProfileEvent> startUpdateProfile(com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        f<BaseEvent> fVarStartProfile = this.lightBoxSession.startProfile(navigator, lightBoxNavigationEntry);
        final Function1 function1 = new Function1() { // from class: wl.j
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$0(this.a, (Throwable) obj);
            }
        };
        c cVarF = fVarStartProfile.d(new vm0.c() { // from class: wl.k
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).f();
        final Function1 function2 = new Function1() { // from class: wl.l
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$2((BaseEvent) obj);
            }
        };
        c<UpdateProfileEvent> cVarB = cVarF.b(new d() { // from class: wl.m
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startUpdateProfile$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarB, "map(...)");
        return cVarB;
    }

    public final c<LoginEvent> startWebLogin(com.disney.wdpro.aligator.c navigator, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        f<BaseEvent> fVarStartWebLogin = this.lightBoxSession.startWebLogin(navigator, lightBoxNavigationEntry);
        final Function1 function1 = new Function1() { // from class: wl.o
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startWebLogin$lambda$0(this.a, (Throwable) obj);
            }
        };
        c cVarF = fVarStartWebLogin.d(new vm0.c() { // from class: wl.p
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        }).f();
        final LoginEvent loginEvent = null;
        final Function1 function2 = new Function1() { // from class: wl.q
            public final Object invoke(Object obj) {
                return LightBoxSessionManager.startWebLogin$lambda$2(loginEvent, (BaseEvent) obj);
            }
        };
        c<LoginEvent> cVarB = cVarF.b(new d() { // from class: wl.s
            public final Object apply(Object obj) {
                return LightBoxSessionManager.startWebLogin$lambda$3(function2, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarB, "map(...)");
        return cVarB;
    }

    public final void triggerErrorDataEvent(Throwable throwable) {
        LogInstrumentation.d(this.TAG, "triggerLogoutDataEvent: ");
        HKDLProfileManager.ErrorDataEvent errorDataEvent = new HKDLProfileManager.ErrorDataEvent();
        if (throwable == null) {
            errorDataEvent.setResult(true);
        } else {
            errorDataEvent.setException(throwable);
        }
        postEvent(errorDataEvent);
    }

    public final void triggerLoginDataEvent(String statusCode, Throwable throwable) {
        ((HKDLOAuthNotifier) this.hkdlOAuthNotifier.get()).notifySubscribersLogIn();
        LogInstrumentation.d(this.TAG, "triggerLoginDataEvent: ");
        HKDLProfileManager.LoginDataEvent loginDataEvent = new HKDLProfileManager.LoginDataEvent();
        if (statusCode != null) {
            loginDataEvent.setResult(statusCode);
            loginDataEvent.setStatusCode(statusCode);
        } else {
            loginDataEvent.setException(throwable);
        }
        postEvent(loginDataEvent);
    }

    public final void triggerLogoutDataEvent(Throwable throwable) {
        ((HKDLOAuthNotifier) this.hkdlOAuthNotifier.get()).notifySubscribersLogOut();
        LogInstrumentation.d(this.TAG, "triggerLogoutDataEvent: ");
        HKDLProfileManager.LogoutDataEvent logoutDataEvent = new HKDLProfileManager.LogoutDataEvent();
        if (throwable == null) {
            logoutDataEvent.setResult(true);
        } else {
            logoutDataEvent.setException(throwable);
        }
        postEvent(logoutDataEvent);
    }
}
