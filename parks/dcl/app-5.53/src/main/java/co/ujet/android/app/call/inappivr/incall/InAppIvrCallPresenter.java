package co.ujet.android.app.call.inappivr.incall;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt;
import co.ujet.android.clean.domain.inappivrcall.usecase.GetInAppIvrCallArgs;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.UjetAgent;
import co.ujet.android.data.repository.RateRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetBinder;
import co.ujet.android.service.UjetCommunicationService;
import co.ujet.android.service.UjetInAppIvrCallService;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallPresenter;", "Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallContract$Presenter;", "Landroid/content/ServiceConnection;", "Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallStateListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInAppIvrCallPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InAppIvrCallPresenter.kt\nco/ujet/android/app/call/inappivr/incall/InAppIvrCallPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1872#2,3:172\n*S KotlinDebug\n*F\n+ 1 InAppIvrCallPresenter.kt\nco/ujet/android/app/call/inappivr/incall/InAppIvrCallPresenter\n*L\n155#1:172,3\n*E\n"})
public final class InAppIvrCallPresenter implements InAppIvrCallContract.Presenter, ServiceConnection, InAppIvrCallStateListener {
    public final Context a;
    public final BiometricsVerification b;
    public final LocalRepository c;
    public final InAppIvrCallContract.View d;
    public final UseCaseHandler e;
    public final GetInAppIvrCallArgs f;
    public UjetInAppIvrCallService g;
    public boolean h;

    public InAppIvrCallPresenter(FragmentActivity fragmentActivity, BiometricsVerification biometricsVerification, LocalRepository localRepository, InAppIvrCallContract.View view, UseCaseHandler useCaseHandler, GetInAppIvrCallArgs getInAppIvrCallArgs) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getInAppIvrCallArgs, "getInAppIvrCallArgs");
        this.a = fragmentActivity;
        this.b = biometricsVerification;
        this.c = localRepository;
        this.d = view;
        this.e = useCaseHandler;
        this.f = getInAppIvrCallArgs;
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void a() {
        Call call = this.c.getCall();
        if (call != null) {
            Logger.b("Ivr call is ready: %d", Integer.valueOf(call.getId()));
            a(call);
        } else {
            Logger.f("Call not exists", new Object[0]);
            Logger.b("stopService", new Object[0]);
            this.a.stopService(new Intent(this.a, (Class<?>) UjetInAppIvrCallService.class));
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void b() {
        j();
        RateRepository rateRepository = this.c.getRateRepository();
        if (rateRepository.b()) {
            this.d.z();
        } else {
            rateRepository.a();
        }
        this.d.a();
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final FragmentManager c() {
        return this.d.c();
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final CoBrowseUI d() {
        return this.d.d();
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void e() {
        List participants;
        Call call = this.c.getCall();
        if (call == null || (participants = call.getParticipants()) == null) {
            return;
        }
        participants.size();
        int i = 0;
        for (Object obj : participants) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Agent agent = ((UjetAgent) obj).getAgent();
            if (agent != null) {
                agent.getDisplayName();
            }
            i = i2;
        }
    }

    public final void f() {
        if (!ServiceUtil.a(this.a, UjetInAppIvrCallService.class)) {
            int i = UjetInAppIvrCallService.s;
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            ContextCompat.startForegroundService(context, new Intent(context, (Class<?>) UjetInAppIvrCallService.class));
        }
        this.a.bindService(new Intent(this.a, (Class<?>) UjetInAppIvrCallService.class), this, 0);
        UseCaseHandlerKtxKt.a(this.e, this.f, new GetInAppIvrCallArgs.RequestValues(), new Function1<GetInAppIvrCallArgs.ResponseValue, Unit>() { // from class: co.ujet.android.app.call.inappivr.incall.InAppIvrCallPresenter$start$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                InAppIvrCallArgs inAppIvrCallArgs = ((GetInAppIvrCallArgs.ResponseValue) obj).a;
                Call call = this.a.c.getCall();
                if (inAppIvrCallArgs != null && call != null && call.getId() == inAppIvrCallArgs.a()) {
                    this.a.a(call);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void g() {
        this.d.a(this.b);
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void h() {
        this.d.l();
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener
    public final void i() {
        this.d.g();
    }

    public final void j() {
        Logger.b("Unbind service", new Object[0]);
        UjetInAppIvrCallService ujetInAppIvrCallService = this.g;
        if (ujetInAppIvrCallService != null) {
            Intrinsics.checkNotNullParameter(this, "inAppIvrCallStateListener");
            if (ujetInAppIvrCallService.i == this) {
                ujetInAppIvrCallService.i = null;
            }
        }
        try {
            if (this.h) {
                try {
                    this.a.unbindService(this);
                } catch (RuntimeException unused) {
                    Logger.b("Skip unbind service", new Object[0]);
                }
            }
        } finally {
            this.h = false;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intrinsics.checkNotNullParameter(componentName, "name");
        Intrinsics.checkNotNullParameter(iBinder, "service");
        this.h = true;
        UjetBinder ujetBinder = iBinder instanceof UjetBinder ? (UjetBinder) iBinder : null;
        UjetInAppIvrCallService ujetInAppIvrCallService = ujetBinder != null ? (UjetInAppIvrCallService) ((UjetCommunicationService) ujetBinder.a.get()) : null;
        this.g = ujetInAppIvrCallService;
        if (ujetInAppIvrCallService != null) {
            Intrinsics.checkNotNullParameter(this, "inAppIvrCallStateListener");
            ujetInAppIvrCallService.i = this;
        }
        this.d.a(this.b);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "name");
        j();
        this.g = null;
        this.d.a();
    }

    public final void a(Call call) {
        boolean z;
        String avatarUrl;
        Agent agent = call.getAgent();
        String displayName = agent != null ? agent.getDisplayName() : null;
        boolean z2 = true;
        if (displayName == null || displayName.length() == 0) {
            z = false;
        } else {
            InAppIvrCallContract.View view = this.d;
            Agent agent2 = call.getAgent();
            view.v(agent2 != null ? agent2.getDisplayName() : null);
            z = true;
        }
        Agent agent3 = call.getAgent();
        if (agent3 == null || (avatarUrl = agent3.getAvatarUrl()) == null || avatarUrl.length() <= 0) {
            z2 = z;
        } else {
            InAppIvrCallContract.View view2 = this.d;
            Agent agent4 = call.getAgent();
            view2.a(agent4 != null ? agent4.getAvatarUrl() : null);
        }
        this.d.o(z2);
        this.d.u(call.i());
    }
}
