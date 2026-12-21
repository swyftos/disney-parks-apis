package co.ujet.android.activity.incomingcall;

import android.os.Handler;
import android.os.Looper;
import apptentive.com.android.feedback.enjoyment.EnjoymentDialogViewModel;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.data.constant.IncomingCallState;
import co.ujet.android.data.constant.KVSType;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class IncomingCallPresenter implements IncomingCallContract.Presenter {
    public final UjetContext a;
    public final LocalRepository b;
    public final ApiManager c;
    public final IncomingCallContract.View d;
    public final UseCaseHandler e;
    public final SaveSelectedMenu f;
    public final int g;
    public boolean h;
    public final IncomingCallState i;
    public Handler j;
    public boolean k;
    public boolean l;
    public boolean m;

    public IncomingCallPresenter(UjetContext ujetContext, LocalRepository localRepository, ApiManager apiManager, IncomingCallContract.View view, UseCaseHandler useCaseHandler, SaveSelectedMenu saveSelectedMenu, int i, IncomingCallState incomingCallState) {
        this.a = (UjetContext) Preconditions.checkNotNull(ujetContext);
        this.b = (LocalRepository) Preconditions.checkNotNull(localRepository);
        this.c = (ApiManager) Preconditions.checkNotNull(apiManager);
        this.d = (IncomingCallContract.View) Preconditions.checkNotNull(view);
        this.e = (UseCaseHandler) Preconditions.checkNotNull(useCaseHandler);
        this.f = (SaveSelectedMenu) Preconditions.checkNotNull(saveSelectedMenu);
        this.g = i;
        this.i = incomingCallState;
    }

    public final void a() {
        if (this.d.isActive()) {
            this.d.a();
        }
    }

    public final void b() {
        if (this.l) {
            return;
        }
        this.c.a(this.g, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserRejected, "The incoming scheduled call is canceled by end user"), new AnonymousClass2());
        a();
        this.m = true;
        Logger.d("Canceled the scheduled call %d by timeout", Integer.valueOf(this.g));
    }

    public final void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        Handler handler = new Handler(Looper.getMainLooper());
        this.j = handler;
        handler.postDelayed(new Runnable() { // from class: co.ujet.android.activity.incomingcall.IncomingCallPresenter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        }, 60000L);
    }

    public final void d() {
        IncomingCallState incomingCallState = this.i;
        if (incomingCallState == IncomingCallState.CallAccepted) {
            if (this.d.isActive()) {
                this.d.f2();
                this.d.n(this.g);
                return;
            }
            return;
        }
        if (incomingCallState == IncomingCallState.CallDeclined) {
            if (this.d.isActive()) {
                this.d.A(false);
            }
            this.c.a(this.g, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserRejected, "The incoming scheduled call is canceled by end user"), new AnonymousClass2());
            return;
        }
        if (this.g == 0) {
            a();
            Logger.f("Incoming call id is not set", new Object[0]);
            return;
        }
        Call call = this.b.getCall();
        if (call != null && call.getId() == this.g) {
            a(call);
        }
        ApiManager apiManager = this.c;
        int i = this.g;
        TaskCallback<Call> taskCallback = new TaskCallback<Call>() { // from class: co.ujet.android.activity.incomingcall.IncomingCallPresenter.1
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                IncomingCallPresenter incomingCallPresenter = IncomingCallPresenter.this;
                incomingCallPresenter.b.setCall(null);
                incomingCallPresenter.b.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
                IncomingCallPresenter.this.a();
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(Call call2) {
                Call call3 = call2;
                IncomingCallPresenter incomingCallPresenter = IncomingCallPresenter.this;
                if (incomingCallPresenter.m) {
                    return;
                }
                incomingCallPresenter.b.setCall(call3);
                IncomingCallPresenter.this.a(call3);
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(taskCallback, "callback");
        apiManager.a(i, new TaskCallbackWrapper(taskCallback));
        c();
    }

    public final void a(Call call) {
        if (call.u().b()) {
            this.b.setCall(null);
            this.b.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
            a();
            Logger.d("Call was already finished", new Object[0]);
            return;
        }
        if (this.d.isActive()) {
            this.d.A(true);
            if (call.getAgent() != null) {
                this.d.e(call.getAgent().getDisplayName());
            } else {
                this.d.I0();
            }
            if (!this.h) {
                this.d.b2();
            }
            this.h = true;
        }
    }

    /* JADX INFO: renamed from: co.ujet.android.activity.incomingcall.IncomingCallPresenter$2, reason: invalid class name */
    class AnonymousClass2 implements ApiCallback<Call> {
        public AnonymousClass2() {
        }

        @Override // co.ujet.android.api.lib.ApiCallback
        public final void a(HttpRequest httpRequest, Throwable th) {
            IncomingCallPresenter incomingCallPresenter = IncomingCallPresenter.this;
            incomingCallPresenter.b.setCall(null);
            incomingCallPresenter.b.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
            if (IncomingCallPresenter.this.d.isActive()) {
                IncomingCallPresenter.this.d.J1();
                IncomingCallPresenter.this.d.a();
            }
            Logger.b(th, "Failed to cancel the scheduled call: %d with http code: %d", Integer.valueOf(IncomingCallPresenter.this.g));
        }

        @Override // co.ujet.android.api.lib.ApiCallback
        public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
            int iG;
            IncomingCallPresenter incomingCallPresenter = IncomingCallPresenter.this;
            incomingCallPresenter.b.setCall(null);
            incomingCallPresenter.b.setKVS(KVSType.IncomingCallCanceled, EnjoymentDialogViewModel.CODE_POINT_YES);
            if (apiResponse.a == 200) {
                Logger.d("Succeeded to cancel the scheduled call: %d", Integer.valueOf(IncomingCallPresenter.this.g));
                Call call = (Call) apiResponse.c;
                if (call == null) {
                    IncomingCallPresenter.this.a();
                    return;
                } else if (call.v() == CallType.Scheduled && (iG = call.g()) > 0) {
                    final IncomingCallPresenter incomingCallPresenter2 = IncomingCallPresenter.this;
                    incomingCallPresenter2.e.b(incomingCallPresenter2.f, new SaveSelectedMenu.RequestValues(iG, incomingCallPresenter2.a.c), new UseCase.UseCaseCallback<SaveSelectedMenu.ResponseValue>() { // from class: co.ujet.android.activity.incomingcall.IncomingCallPresenter.3
                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            if (IncomingCallPresenter.this.d.isActive()) {
                                IncomingCallPresenter.this.d.F();
                            }
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                            if (IncomingCallPresenter.this.d.isActive()) {
                                IncomingCallPresenter.this.d.F();
                            }
                        }
                    });
                    return;
                } else {
                    IncomingCallPresenter.this.a();
                    return;
                }
            }
            IncomingCallPresenter.this.a();
            Logger.d("Failed to cancel the scheduled call: %d with http code: %d", Integer.valueOf(IncomingCallPresenter.this.g), Integer.valueOf(apiResponse.a));
        }
    }
}
