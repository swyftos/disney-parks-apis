package co.ujet.android.smartaction.ui.cobrowse;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.CobrowseCreateRequest;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.data.model.Communication;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/ui/cobrowse/CoBrowseHandler;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CoBrowseHandler {
    public final CoBrowseUI a;
    public final LocalRepository b;
    public final ApiManager c;
    public final Cobrowse.SessionStateListener d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lco/ujet/android/smartaction/ui/cobrowse/CoBrowseHandler$Companion;", "", "", "CO_BROWSE_FAILED", "Ljava/lang/String;", "CO_BROWSE_REQUESTED_FROM_USER", "CURRENT_DEVICE_NAME", "DEVICE_ID", "DEVICE_NAME", AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, "NONCE", "SESSION_INITIATED_BY_AGENT", "SESSION_INITIATED_BY_END_USER", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CommunicationType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[Cobrowse.State.values().length];
            try {
                iArr2[Cobrowse.State.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Cobrowse.State.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Cobrowse.State.ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    public CoBrowseHandler(CoBrowseUI coBrowseUI, LocalRepository localRepository, ApiManager apiManager) {
        Intrinsics.checkNotNullParameter(coBrowseUI, "view");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.a = coBrowseUI;
        this.b = localRepository;
        this.c = apiManager;
        this.d = new Cobrowse.SessionStateListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$$ExternalSyntheticLambda0
            @Override // co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse.SessionStateListener
            public final void onSessionStateUpdated(Cobrowse.State state) {
                CoBrowseHandler.a(this.f$0, state);
            }
        };
    }

    public static final void a(final CoBrowseHandler coBrowseHandler, final Communication communication, String str, String str2, String str3, String str4) {
        coBrowseHandler.getClass();
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter(str, "sessionCode");
        Intrinsics.checkNotNullParameter(str4, "deviceId");
        SmartActionListener smartActionListener = SmartActionManager.e;
        if (smartActionListener != null) {
            smartActionListener.a(str, str4);
        }
        ApiManager apiManager = coBrowseHandler.c;
        String a = communication.getA();
        int id = communication.getId();
        CobrowseCreateRequest cobrowseCreateRequest = new CobrowseCreateRequest(str2, str, str3);
        ApiCallback<String> apiCallback = new ApiCallback<String>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$coBrowseSessionCreated$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to create coBrowse session for " + CoBrowseHandler.a(this.a, communication) + " on the backend: " + th.getMessage(), new Object[0]);
                CoBrowseHandler.a(this.a);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.getA() != 200) {
                    Logger.f("Failed to create coBrowse session for " + CoBrowseHandler.a(this.a, communication) + " on the backend: " + apiResponse.getA() + ", " + apiResponse.getB(), new Object[0]);
                    CoBrowseHandler.a(this.a);
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(a, "communicationType");
        Intrinsics.checkNotNullParameter(cobrowseCreateRequest, "cobrowseCreateRequest");
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "{communicationType}/{communicationId}/cobrowse", HttpMethod.Post).a("communicationType", (Object) a).a("communicationId", Integer.valueOf(id));
        builderA.g = apiManager.b.serialize(cobrowseCreateRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builderA.a(), String.class, apiCallback);
    }

    public static final void b(CoBrowseHandler coBrowseHandler) {
        coBrowseHandler.a.c();
    }

    public static final void c(CoBrowseHandler coBrowseHandler) {
        coBrowseHandler.a.d();
    }

    public static final void d(CoBrowseHandler coBrowseHandler) {
        coBrowseHandler.a.e();
    }

    public static final void a(CoBrowseHandler coBrowseHandler) {
        coBrowseHandler.getClass();
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter("cobrowseFailed", "message");
        SmartActionListener smartActionListener = SmartActionManager.e;
        if (smartActionListener != null) {
            smartActionListener.a("cobrowseFailed");
        }
        Cobrowse.INSTANCE.stopSession(new Function1<Error, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$coBrowseSessionCreationFailed$1
            public static void a(Error error) {
                Logger.d("CoBrowse session stopped due to session creation failure (stop error: " + (error != null ? error.getMessage() : null) + ")", new Object[0]);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Error) obj);
                return Unit.INSTANCE;
            }
        });
    }

    public static final /* synthetic */ String a(CoBrowseHandler coBrowseHandler, Communication communication) {
        coBrowseHandler.getClass();
        return a(communication);
    }

    public static final void a(CoBrowseHandler coBrowseHandler, Cobrowse.State state) {
        Intrinsics.checkNotNullParameter(coBrowseHandler, "this$0");
        Intrinsics.checkNotNullParameter(state, "state");
        coBrowseHandler.a(state);
    }

    public final Communication a(CommunicationType communicationType) {
        int i = communicationType == null ? -1 : WhenMappings.a[communicationType.ordinal()];
        LocalRepository localRepository = this.b;
        if (i == 1) {
            Chat chat = localRepository.getChat();
            if (chat != null) {
                return chat;
            }
            Logger.f("Can't start user initiated coBrowse: current chat is not set", new Object[0]);
            return null;
        }
        Call call = localRepository.getCall();
        if (call != null) {
            return call;
        }
        Logger.f("Can't start user initiated coBrowse: current voip call is not set", new Object[0]);
        return null;
    }

    public static String a(Communication communication) {
        return communication.getB() + " " + communication.getId();
    }

    public final void a(Activity activity, final Communication communication, final String str) {
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        final String strB = Injection.c(applicationContext).b();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("device_id", strB), TuplesKt.to("device_name", "Mobile - Android"), TuplesKt.to(communication.getB() + "Id", communication.getB() + "_" + communication.getId()), TuplesKt.to("nonce", string)});
        Cobrowse.Companion companion = Cobrowse.INSTANCE;
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "activity.application");
        companion.createSession(application, mapMapOf, this.d, new Function0<Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$startCoBrowse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Logger.d("CoBrowse session activation request for " + CoBrowseHandler.a(this.a, communication), new Object[0]);
                CoBrowseHandler.b(this.a);
            }

            public final /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$startCoBrowse$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Logger.d("CoBrowse session remote control request  for " + CoBrowseHandler.a(this.a, communication), new Object[0]);
                CoBrowseHandler.d(this.a);
            }

            public final /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.INSTANCE;
            }
        }, new Function1<String, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$startCoBrowse$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(String str2) {
                Intrinsics.checkNotNullParameter(str2, "sessionCode");
                Logger.d("CoBrowse session created for " + CoBrowseHandler.a(this.a, communication), new Object[0]);
                CoBrowseHandler.a(this.a, communication, str2, str, string, strB);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((String) obj);
                return Unit.INSTANCE;
            }
        }, new Function1<Error, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$startCoBrowse$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void a(Error error) {
                Intrinsics.checkNotNullParameter(error, "it");
                Logger.b(error, "Failed to start a coBrowse session for " + CoBrowseHandler.a(this.a, communication) + ": " + error.getMessage(), new Object[0]);
                CoBrowseHandler.a(this.a);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Error) obj);
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$startCoBrowse$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                Logger.d("CoBrowse session remote control request  for " + CoBrowseHandler.a(this.a, communication), new Object[0]);
                CoBrowseHandler.c(this.a);
            }

            public final /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.INSTANCE;
            }
        });
    }

    public final void a() {
        Cobrowse.INSTANCE.stopSession(new Function1<Error, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler$stopCoBrowse$1
            public static void a(Error error) {
                Logger.d("Cobrowse session stopped by the user (stop error: " + (error != null ? error.getMessage() : null) + ")", new Object[0]);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Error) obj);
                return Unit.INSTANCE;
            }
        });
        this.a.a(false);
    }

    public final void a(Cobrowse.State state) {
        CommunicationType communicationTypeF = SmartActionManager.f();
        if (communicationTypeF == null) {
            return;
        }
        Communication communicationA = a(communicationTypeF);
        Logger.d("CoBrowse session changed to " + state + ". Communication id: " + (communicationA != null ? Integer.valueOf(communicationA.getId()) : null), new Object[0]);
        View viewD = SmartActionManager.d();
        int i = WhenMappings.b[state.ordinal()];
        if (i == 1) {
            this.a.b(communicationTypeF, viewD, false);
            return;
        }
        if (i == 2) {
            this.a.getClass();
            CoBrowseUI.a(communicationTypeF, viewD);
        } else {
            if (i != 3) {
                return;
            }
            this.a.b(communicationTypeF, viewD, true);
        }
    }
}
