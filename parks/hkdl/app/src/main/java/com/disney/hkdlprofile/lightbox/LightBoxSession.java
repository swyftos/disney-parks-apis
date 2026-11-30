package com.disney.hkdlprofile.lightbox;

import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.lightbox.LightBoxSession;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.monitor.v;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qm0.f;
import qm0.g;
import qm0.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0012J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u001f\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/hkdlprofile/lightbox/LightBoxSession;", "", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lkotlin/Function0;", "", "function", "Lqm0/f;", "Lcom/disney/hkdlprofile/lightbox/BaseEvent;", "executeIfConnected", "(Lkotlin/jvm/functions/Function0;)Lqm0/f;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "lightBoxNavigationEntry", "startLogin", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/hkdlprofile/LightBoxNavigationEntry;)Lqm0/f;", "startWebLogin", "startRegistration", "startProfile", "startSecondaryLogin", "Lcom/disney/wdpro/commons/monitor/v;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LightBoxSession {
    private final String TAG;
    private final v reachabilityMonitor;

    public LightBoxSession(v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        this.reachabilityMonitor = vVar;
        this.TAG = LightBoxSession.class.getSimpleName();
        vVar.z();
    }

    private final f<BaseEvent> executeIfConnected(final Function0<Unit> function) {
        f<BaseEvent> fVarB = f.b(new h() { // from class: wl.b
            public final void a(qm0.g gVar) {
                LightBoxSession.executeIfConnected$lambda$0(this.a, function, gVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(fVarB, "create(...)");
        return fVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeIfConnected$lambda$0(LightBoxSession lightBoxSession, Function0 function0, g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "emitter");
        if (lightBoxSession.reachabilityMonitor.r().b()) {
            LogInstrumentation.d(lightBoxSession.TAG, "startLogin: reachabilityMonitor.lastNetworkChangedEvent.hasConnection()");
            function0.invoke();
        } else {
            LogInstrumentation.d(lightBoxSession.TAG, "startLogin: !reachabilityMonitor.lastNetworkChangedEvent.hasConnection()");
            gVar.onError(new Throwable(LightBoxSessionManager.ERROR_NO_INTERNET));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLogin$lambda$0(c cVar, LightBoxNavigationEntry lightBoxNavigationEntry) {
        cVar.o(SignInActivity.INSTANCE.createNavigationEntry(cVar.h(), lightBoxNavigationEntry));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProfile$lambda$0(c cVar, LightBoxNavigationEntry lightBoxNavigationEntry) {
        cVar.o(HKDLProfileWebServices.INSTANCE.createNavigationEntry(cVar.h(), "PROFILE", lightBoxNavigationEntry));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startRegistration$lambda$0(c cVar, LightBoxNavigationEntry lightBoxNavigationEntry) {
        cVar.o(HKDLProfileWebServices.INSTANCE.createNavigationEntry(cVar.h(), "REGISTRATION", lightBoxNavigationEntry));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit startSecondaryLogin$lambda$0(c cVar, LightBoxNavigationEntry lightBoxNavigationEntry) throws NoWhenBranchMatchedException {
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(cVar.h());
        if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.TRUE)) {
            if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            cVar.o(SignInActivity.INSTANCE.createNavigationEntry(cVar.h(), lightBoxNavigationEntry));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startWebLogin$lambda$0(c cVar, LightBoxNavigationEntry lightBoxNavigationEntry) {
        cVar.o(WebLoginActivity.Companion.createNavigationEntry$default(WebLoginActivity.INSTANCE, cVar.h(), lightBoxNavigationEntry, null, null, 12, null));
        return Unit.INSTANCE;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final f<BaseEvent> startLogin(final c navigator, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return executeIfConnected(new Function0() { // from class: wl.f
            public final Object invoke() {
                return LightBoxSession.startLogin$lambda$0(navigator, lightBoxNavigationEntry);
            }
        });
    }

    public final f<BaseEvent> startProfile(final c navigator, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return executeIfConnected(new Function0() { // from class: wl.a
            public final Object invoke() {
                return LightBoxSession.startProfile$lambda$0(navigator, lightBoxNavigationEntry);
            }
        });
    }

    public final f<BaseEvent> startRegistration(final c navigator, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return executeIfConnected(new Function0() { // from class: wl.e
            public final Object invoke() {
                return LightBoxSession.startRegistration$lambda$0(navigator, lightBoxNavigationEntry);
            }
        });
    }

    public final f<BaseEvent> startSecondaryLogin(final c navigator, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return executeIfConnected(new Function0() { // from class: wl.d
            public final Object invoke() {
                return LightBoxSession.startSecondaryLogin$lambda$0(navigator, lightBoxNavigationEntry);
            }
        });
    }

    public final f<BaseEvent> startWebLogin(final c navigator, final LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return executeIfConnected(new Function0() { // from class: wl.c
            public final Object invoke() {
                return LightBoxSession.startWebLogin$lambda$0(navigator, lightBoxNavigationEntry);
            }
        });
    }
}
