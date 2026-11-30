package p001qc;

import androidx.lifecycle.r1;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.assurance.internal.d;
import com.adobe.marketing.mobile.assurance.internal.d0;
import com.adobe.marketing.mobile.assurance.internal.f;
import com.adobe.marketing.mobile.assurance.internal.g;
import com.adobe.marketing.mobile.assurance.internal.m0;
import com.adobe.marketing.mobile.assurance.internal.t0;
import com.adobe.marketing.mobile.assurance.internal.v0;
import com.adobe.marketing.mobile.assurance.internal.w0;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import jc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0012\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bB/\b\u0011\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000eB'\b\u0011\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lqc/k;", "Landroidx/lifecycle/r1;", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "assuranceStateManager", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/d0;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "Ln1/b2;", "Ljc/c;", "state", "(Ln1/b2;Lcom/adobe/marketing/mobile/assurance/internal/d0;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "Lqc/b;", "assuranceStatusListenerWrapper", "(Ln1/b2;Lqc/b;Lcom/adobe/marketing/mobile/assurance/internal/d0;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "Lcom/adobe/marketing/mobile/assurance/internal/t0;", "quickConnectManager", "(Ln1/b2;Lcom/adobe/marketing/mobile/assurance/internal/t0;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "Lqc/g;", "quickConnectScreenAction", "", "s", "(Lqc/g;)V", "a", "Lcom/adobe/marketing/mobile/assurance/internal/t0;", "b", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "c", "Ln1/b2;", "_state", "Ln1/v4;", "r", "()Ln1/v4;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class k extends r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final t0 quickConnectManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final g environment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2<c> _state;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"qc/k$a", "Lcom/adobe/marketing/mobile/assurance/internal/m0;", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/f;)V", "", "sessionUUID", NotificationUtils.KEY_TOKEN, "onSuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements m0 {
        final /* synthetic */ b2<c> a;
        final /* synthetic */ g b;
        final /* synthetic */ b c;

        a(b2<c> b2Var, g gVar, b bVar) {
            this.a = b2Var;
            this.b = gVar;
            this.c = bVar;
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.m0
        public void a(@NotNull f error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.a.setValue(new c.Disconnected(error));
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.m0
        public void onSuccess(@NotNull String sessionUUID, @NotNull String token) {
            Intrinsics.checkNotNullParameter(sessionUUID, "sessionUUID");
            Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
            w0 w0VarB = d.a.b();
            if (w0VarB != null) {
                w0VarB.b(sessionUUID, token, this.b, this.c, v0.QUICK_CONNECT);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(@NotNull d0 d0Var, @NotNull g gVar) {
        this((b2<c>) j4.i(new c.Disconnected(null), (i4) null, 2, (Object) null), d0Var, gVar);
        Intrinsics.checkNotNullParameter(d0Var, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(gVar, "environment");
    }

    @NotNull
    public final v4<c> r() {
        return this._state;
    }

    public final void s(@NotNull g quickConnectScreenAction) {
        Intrinsics.checkNotNullParameter(quickConnectScreenAction, "quickConnectScreenAction");
        if (quickConnectScreenAction instanceof g.a) {
            this._state.setValue(new c.Disconnected(null));
            this.quickConnectManager.c();
            w0 w0VarB = d.a.b();
            if (w0VarB != null) {
                w0VarB.a();
                return;
            }
            return;
        }
        if (quickConnectScreenAction instanceof g.c) {
            this._state.setValue(c.b.a);
            this.quickConnectManager.i();
        } else if (quickConnectScreenAction instanceof g.b) {
            this._state.setValue(c.b.a);
            this.quickConnectManager.i();
        }
    }

    private k(b2<c> b2Var, d0 d0Var, g gVar) {
        this(b2Var, new b(b2Var), d0Var, gVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(@NotNull b2<c> b2Var, @NotNull b bVar, @NotNull d0 d0Var, @NotNull g gVar) {
        Intrinsics.checkNotNullParameter(b2Var, "state");
        Intrinsics.checkNotNullParameter(bVar, "assuranceStatusListenerWrapper");
        Intrinsics.checkNotNullParameter(d0Var, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this(b2Var, new t0(d0Var, scheduledExecutorServiceNewSingleThreadScheduledExecutor, new a(b2Var, gVar, bVar)), g.PROD);
    }

    public k(@NotNull b2<c> b2Var, @NotNull t0 t0Var, @NotNull g gVar) {
        Intrinsics.checkNotNullParameter(b2Var, "state");
        Intrinsics.checkNotNullParameter(t0Var, "quickConnectManager");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        this._state = b2Var;
        this.quickConnectManager = t0Var;
        this.environment = gVar;
    }
}
