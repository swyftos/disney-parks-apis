package co.ujet.android.app.call.incall;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.app.call.CallListener;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandler2;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.Channels;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.CallDeflectionType;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.Escalation;
import co.ujet.android.data.model.UjetAgent;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/app/call/incall/InCallPresenter;", "Lco/ujet/android/app/call/incall/InCallContract$Presenter;", "Lco/ujet/android/app/call/CallListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInCallPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InCallPresenter.kt\nco/ujet/android/app/call/incall/InCallPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,702:1\n2632#2,3:703\n2632#2,3:706\n1#3:709\n*S KotlinDebug\n*F\n+ 1 InCallPresenter.kt\nco/ujet/android/app/call/incall/InCallPresenter\n*L\n388#1:703,3\n439#1:706,3\n*E\n"})
public final class InCallPresenter implements InCallContract.Presenter, CallListener {
    public final UjetContext a;
    public final BiometricsVerification b;
    public final LocalRepository c;
    public final InCallContract.View d;
    public final ApiManager e;
    public final CallServiceInteractor f;
    public final UseCaseHandler g;
    public final GetCompany h;
    public final GetMenuPath i;
    public final GetMenus j;
    public final GetSelectedMenu k;
    public InCallState l;
    public Timer m;
    public int n;
    public CallDeflectionType o;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public VirtualAgentSettings u;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CallDeflectionType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public InCallPresenter(UjetContext ujetContext, BiometricsVerification biometricsVerification, LocalRepository localRepository, InCallContract.View view, ApiManager apiManager, CallServiceInteractor callServiceInteractor, UseCaseHandler useCaseHandler, GetCompany getCompany, GetMenuPath getMenuPath, GetMenus getMenus, GetSelectedMenu getSelectedMenu) {
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(callServiceInteractor, "callServiceInteractor");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(getMenuPath, "getMenuPath");
        Intrinsics.checkNotNullParameter(getMenus, "getMenus");
        Intrinsics.checkNotNullParameter(getSelectedMenu, "getSelectedMenu");
        this.a = ujetContext;
        this.b = biometricsVerification;
        this.c = localRepository;
        this.d = view;
        this.e = apiManager;
        this.f = callServiceInteractor;
        this.g = useCaseHandler;
        this.h = getCompany;
        this.i = getMenuPath;
        this.j = getMenus;
        this.k = getSelectedMenu;
    }

    public static final boolean a(InCallPresenter inCallPresenter, Menu menu) {
        inCallPresenter.getClass();
        if (menu == null) {
            return false;
        }
        Channels channels = menu.getChannels();
        Intrinsics.checkNotNullExpressionValue(channels, "menu.channels");
        return channels.a(null).size() == 1 && !Configuration.Companion.a().m;
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        if (this.d.isActive()) {
            this.d.g(str);
            this.d.v1();
            a();
            this.d.finish();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final FragmentManager c() {
        return this.d.c();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final CoBrowseUI d() {
        return this.d.d();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void e(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        a();
        if (this.d.isActive()) {
            this.d.s1();
            this.d.U();
            this.d.A1();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final View f() {
        return this.d.f();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void g() {
        this.d.a(this.b);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void h() {
        if (this.d.isActive()) {
            this.d.l();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void i(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        m(call);
        if (!this.r) {
            this.g.b(this.k, new GetSelectedMenu.RequestValues(this.a.c), new InCallPresenter$showConnectingMessage$1(this));
        }
        if (this.d.isActive()) {
            this.d.f(false);
            this.d.p(true);
            this.d.s1();
            InCallContract.View view = this.d;
            InCallState inCallState = this.l;
            view.i(inCallState != null ? inCallState.e() : false);
            InCallContract.View view2 = this.d;
            InCallState inCallState2 = this.l;
            view2.K(inCallState2 != null ? inCallState2.f() : false);
            this.d.R0();
            this.d.A1();
        }
        p(call);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void j() {
        a();
        e();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void k() {
        this.d.finish();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void l(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.d.isActive()) {
            this.d.v1();
            this.f.d();
        }
    }

    public final void m(Call call) {
        final int id = call.getId();
        ApiManager apiManager = this.e;
        ApiCallback<Escalation[]> apiCallback = new ApiCallback<Escalation[]>() { // from class: co.ujet.android.app.call.incall.InCallPresenter$checkCallEscalationStatus$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to get call escalation status for call %d", Integer.valueOf(id));
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Escalation escalation;
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                Escalation[] escalationArr = (Escalation[]) apiResponse.c;
                if (Intrinsics.areEqual((escalationArr == null || (escalation = (Escalation) ArraysKt.lastOrNull(escalationArr)) == null) ? null : escalation.getStatus(), "deflected")) {
                    this.a.a();
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/{call_id}/escalations", HttpMethod.Get).a("call_id", Integer.valueOf(id)).a(), Escalation[].class, apiCallback);
        if (!call.x()) {
            a();
            return;
        }
        int announcementInterval = call.getAnnouncementInterval();
        if (announcementInterval <= 0) {
            announcementInterval = 120;
        }
        int id2 = call.getId();
        int iG = call.g();
        if (this.m == null) {
            InCallState inCallState = this.l;
            if (inCallState == null || !inCallState.c()) {
                Timer timer = new Timer();
                this.m = timer;
                timer.schedule(new InCallPresenter$startDeflectionTimer$1(this, id2, iG), announcementInterval * 1000, 1000L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    public final void n(Call call) {
        String displayName;
        VirtualAgent virtualAgent;
        VirtualAgent virtualAgent2;
        Agent agent;
        String avatarUrl;
        Agent agent2;
        VirtualAgent virtualAgent3;
        InCallState inCallState = this.l;
        String str = null;
        List<Agent> listB = inCallState != null ? inCallState.b() : null;
        if (listB == null) {
            listB = new ArrayList();
        }
        if (listB.size() == 0) {
            if ((call != null ? call.getVirtualAgent() : null) == null) {
                this.d.k0();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Agent agent3 : listB) {
            if (agent3 != null) {
                arrayList.add(new Pair(agent3.getDisplayName(), agent3.getAvatarUrl()));
            }
        }
        if (call != null && (virtualAgent3 = call.getVirtualAgent()) != null) {
            arrayList.add(new Pair(virtualAgent3.getDisplayName(), virtualAgent3.getAvatarUrl()));
        }
        if (call == null || (agent2 = call.getAgent()) == null || (displayName = agent2.getDisplayName()) == null) {
            displayName = (call == null || (virtualAgent = call.getVirtualAgent()) == null) ? null : virtualAgent.getDisplayName();
            if (displayName == null) {
                Pair pair = (Pair) CollectionsKt.getOrNull(arrayList, 0);
                displayName = pair != null ? (String) pair.getFirst() : null;
            }
        }
        if (call == null || (agent = call.getAgent()) == null || (avatarUrl = agent.getAvatarUrl()) == null) {
            String avatarUrl2 = (call == null || (virtualAgent2 = call.getVirtualAgent()) == null) ? null : virtualAgent2.getAvatarUrl();
            if (avatarUrl2 == null) {
                Pair pair2 = (Pair) CollectionsKt.getOrNull(arrayList, 0);
                if (pair2 != null) {
                    str = (String) pair2.getSecond();
                }
            } else {
                str = avatarUrl2;
            }
        } else {
            str = avatarUrl;
        }
        int size = arrayList.size();
        if (size == 0) {
            this.d.k0();
        } else if (size == 1) {
            if (displayName != null) {
                this.d.e(displayName);
            }
            if (str != null) {
                this.d.a(str);
            }
        } else if (size == 2) {
            this.d.e(((Pair) arrayList.get(0)).getFirst() + " & " + ((Pair) arrayList.get(1)).getFirst());
            if (str != null) {
                this.d.a(str);
            }
        } else if (displayName != null) {
            this.d.e(displayName);
        }
        this.d.R0();
    }

    public final void o(Call call) {
        InCallState inCallState;
        InCallContract.View view = this.d;
        VirtualAgentSettings virtualAgentSettings = this.u;
        boolean z = false;
        view.z(virtualAgentSettings != null && virtualAgentSettings.getAllowSkipVirtualAgent() && (CallStatus.VaConnected == call.u() || ((inCallState = this.l) != null && inCallState.d())));
        InCallContract.View view2 = this.d;
        InCallState inCallState2 = this.l;
        if (inCallState2 != null && inCallState2.d()) {
            z = true;
        }
        view2.w(!z);
    }

    public final void p(Call call) {
        o(call);
        this.d.d(call.j() && call.u() == CallStatus.Connected);
        this.d.R0();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void b(boolean z) {
        this.d.i(z);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void c(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.d.isActive()) {
            this.d.v1();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void d(Call call) {
        Intrinsics.checkNotNullParameter(call, "voicemail");
        this.d.A1();
        this.d.u0();
        if (this.d.isActive()) {
            InCallState inCallState = this.l;
            this.d.b(Math.min(inCallState != null ? inCallState.a() : 0L, SystemClock.elapsedRealtime()));
        }
        this.d.R0();
    }

    public final void e() {
        if (this.d.isActive()) {
            if (this.c.getRateRepository().a.getBoolean("co.ujet.android.rate.possible", false) && this.o == null) {
                Communication communicationC = this.c.getRateRepository().c();
                if (communicationC != null ? Intrinsics.areEqual(communicationC.getSurveyEnabled(), Boolean.TRUE) : false) {
                    this.c.getRateRepository().c(false);
                    this.c.getRateRepository().d();
                    this.d.b();
                    return;
                } else if (this.c.getRateRepository().b()) {
                    this.d.z();
                    return;
                } else if (this.d.a1()) {
                    return;
                }
            } else {
                CallDeflectionType callDeflectionType = this.o;
                if (callDeflectionType == CallDeflectionType.SCHEDULED_CALL) {
                    this.d.T();
                    this.o = null;
                    return;
                }
                if (callDeflectionType == CallDeflectionType.VOICEMAIL) {
                    InCallContract.View view = this.d;
                    int i = this.n;
                    String str = this.p;
                    if (str == null) {
                        return;
                    }
                    view.c(i, str);
                    this.o = null;
                    return;
                }
                if (callDeflectionType == CallDeflectionType.PHONE) {
                    InCallContract.View view2 = this.d;
                    String str2 = this.p;
                    if (str2 == null) {
                        return;
                    }
                    view2.G(str2);
                    return;
                }
                if (callDeflectionType == CallDeflectionType.EMAIL) {
                    b();
                    this.o = null;
                    return;
                } else if (this.d.a1()) {
                    return;
                }
            }
            this.d.finish();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void f(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        m(call);
        this.d.y1();
        this.d.w(false);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void g(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        a();
        if (this.d.isActive()) {
            this.d.s1();
            this.d.U();
            this.d.A1();
        }
        p(call);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void h(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.d.isActive()) {
            this.d.s1();
            this.d.U();
            this.d.A1();
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void j(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        n(call);
        List<UjetAgent> participants = call.getParticipants();
        if (participants != null) {
            if (!participants.isEmpty()) {
                for (UjetAgent ujetAgent : participants) {
                    if (ujetAgent.f() && !Intrinsics.areEqual(ujetAgent.getStatus(), "finished")) {
                        return;
                    }
                }
            }
            m(call);
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void k(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.d.isActive()) {
            this.d.v1();
        }
    }

    public final void l() {
        UjetEventListener ujetEventListener;
        boolean z = false;
        Logger.b("Start call presenter", new Object[0]);
        UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
        Intrinsics.checkNotNullParameter("call", "type");
        ujetEventNotificationManagerC.b = true;
        ujetEventNotificationManagerC.d = "call";
        if (ujetEventNotificationManagerC.a && (ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener()) != null) {
            UjetEventType ujetEventType = UjetEventType.SessionResumed;
            ujetEventListener.onEvent(ujetEventType, EventNotificationDataHelper.b(ujetEventType, "call"));
        }
        this.g.b(this.h, new GetCompany.RequestValues(true, 0), new EmptyUseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.app.call.incall.InCallPresenter$getEmailEnhancementFeatureAvailability$1
            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                this.a.t = responseValue.a.j();
            }

            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                Logger.f("Couldn't get email enchantment feature availability", new Object[0]);
            }
        });
        this.g.a(this.j, new GetMenus.RequestValues(false, this.a.c, true), new EmptyUseCaseCallback<GetMenus.ResponseValue>() { // from class: co.ujet.android.app.call.incall.InCallPresenter$getCachedRootMenus$1
            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetMenus.ResponseValue responseValue = (GetMenus.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                InCallPresenter inCallPresenter = this.a;
                boolean z2 = false;
                if (responseValue.b) {
                    Menu[] menuArr = responseValue.a;
                    Intrinsics.checkNotNullExpressionValue(menuArr, "response.menus");
                    if (!(menuArr.length == 0) && responseValue.a[0].isLeafMenu()) {
                        z2 = true;
                    }
                }
                inCallPresenter.q = z2;
            }

            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                Logger.f("Couldn't get cached root menu data", new Object[0]);
            }
        });
        InCallState inCallState = this.l;
        if (!(inCallState != null ? inCallState.g() : false)) {
            InCallState inCallState2 = this.l;
            if (inCallState2 != null && inCallState2.d()) {
                z = true;
            }
            if (!z) {
                this.g.b(this.k, new GetSelectedMenu.RequestValues(this.a.c), new InCallPresenter$showConnectingMessage$1(this));
                return;
            }
        }
        n(null);
        if (this.r) {
            return;
        }
        this.g.a(this.k, new GetSelectedMenu.RequestValues(this.a.c), new EmptyUseCaseCallback<GetSelectedMenu.ResponseValue>() { // from class: co.ujet.android.app.call.incall.InCallPresenter$getCachedSelectedMenu$1
            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSelectedMenu.ResponseValue responseValue = (GetSelectedMenu.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                InCallPresenter inCallPresenter = this.a;
                inCallPresenter.r = true;
                inCallPresenter.s = InCallPresenter.a(inCallPresenter, responseValue.a);
                if (this.a.d.isActive()) {
                    this.a.d.f(false);
                    this.a.d.p(true);
                }
            }

            @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                Logger.f("Couldn't get cached selected menu data", new Object[0]);
                if (this.a.d.isActive()) {
                    this.a.d.f(true);
                    this.a.d.p(false);
                }
            }
        });
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void b(Call call, Agent agent) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(agent, "agent");
        n(call);
        a();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void b(Call call) {
        Intrinsics.checkNotNullParameter(call, "voicemail");
        this.d.A1();
    }

    public final void b() {
        if (this.t) {
            this.d.c1();
            return;
        }
        new UseCaseHandler2(this.g).a(this.h, new GetCompany.RequestValues(false), this.i, new GetMenuPath.RequestValues(this.n, this.a.c), new UseCaseHandler2.UseCaseCallback2() { // from class: co.ujet.android.app.call.incall.InCallPresenter$$ExternalSyntheticLambda0
            @Override // co.ujet.android.clean.domain.UseCaseHandler2.UseCaseCallback2
            public final void a(Object obj, boolean z, Object obj2, boolean z2) {
                InCallPresenter.a(this.f$0, (GetCompany.ResponseValue) obj, z, (GetMenuPath.ResponseValue) obj2, z2);
            }
        });
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void i() {
        if (this.d.isActive()) {
            this.d.g();
        }
    }

    public final synchronized void a() {
        try {
            Timer timer = this.m;
            if (timer != null) {
                timer.cancel();
            }
            this.m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(int i, CallDeflectionType callDeflectionType, String str) {
        Intrinsics.checkNotNullParameter(callDeflectionType, "type");
        Logger.d("Long wait deflection is selected: %s", callDeflectionType.name());
        this.n = i;
        int iOrdinal = callDeflectionType.ordinal();
        if (iOrdinal == 0) {
            this.o = callDeflectionType;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            this.o = callDeflectionType;
            this.p = str;
        } else {
            if (iOrdinal != 3) {
                return;
            }
            this.o = callDeflectionType;
        }
        CallServiceInteractor callServiceInteractor = this.f;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("deflection to %s", Arrays.copyOf(new Object[]{callDeflectionType.name()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        callServiceInteractor.a(str2);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void b(int i) {
        this.d.a(i, (String) null);
        this.d.m();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "failureReason");
        if (this.d.isActive()) {
            Logger.f("Call failure. Reason: %s", str);
            if (i == 409 && str2 != null && str2.length() != 0) {
                this.d.n(str2);
                return;
            }
            this.d.i();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f.a(str);
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(Call call, Agent agent) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(agent, "agent");
        List participants = call.getParticipants();
        if (participants == null) {
            a();
        } else {
            if (!participants.isEmpty()) {
                Iterator it = participants.iterator();
                while (true) {
                    if (it.hasNext()) {
                        UjetAgent ujetAgent = (UjetAgent) it.next();
                        if (ujetAgent.f() && !Intrinsics.areEqual(ujetAgent.getStatus(), "finished")) {
                            a();
                        }
                    }
                }
            }
            m(call);
        }
        if (this.d.isActive()) {
            InCallState inCallState = this.l;
            this.d.b(Math.min(inCallState != null ? inCallState.a() : 0L, SystemClock.elapsedRealtime()));
        }
        n(call);
        if (this.d.isActive()) {
            this.d.E(false);
            this.d.U();
            this.d.A1();
        }
        p(call);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(String str) {
        if (str == null || str.length() == 0 || !this.d.isActive()) {
            return;
        }
        this.d.g(str);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(boolean z) {
        this.d.K(z);
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(VirtualAgentSettings virtualAgentSettings, Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.u = virtualAgentSettings;
        o(call);
        this.d.R0();
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(Call call) {
        Intrinsics.checkNotNullParameter(call, "voicemail");
        this.d.finish();
    }

    public static final void a(InCallPresenter inCallPresenter, GetCompany.ResponseValue responseValue, boolean z, GetMenuPath.ResponseValue responseValue2, boolean z2) {
        Intrinsics.checkNotNullParameter(inCallPresenter, "this$0");
        inCallPresenter.f.a("deflection to email");
        Company company = responseValue.a;
        String str = responseValue2.a;
        if (inCallPresenter.d.isActive()) {
            InCallContract.View view = inCallPresenter.d;
            String strH = company.h();
            Intrinsics.checkNotNullExpressionValue(str, "menuPath");
            view.e(strH, str);
        }
    }

    @Override // co.ujet.android.app.call.CallListener
    public final void a(int i) {
        this.d.a(i);
    }
}
