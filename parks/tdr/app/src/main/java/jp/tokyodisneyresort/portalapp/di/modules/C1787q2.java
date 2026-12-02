package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/q2;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/user/JoinGroupIdActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/user/JoinGroupIdActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/JoinGroupIdStore;", "LS7/b;", "experienceShareLogic", "Lx8/I0;", "a", "(LS7/b;)Lx8/I0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1787q2 {
    public final x8.I0 a(S7.b experienceShareLogic) {
        kotlin.jvm.internal.t.f(experienceShareLogic, "experienceShareLogic");
        return new x8.I0(experienceShareLogic);
    }

    public final JoinGroupIdStore b(JoinGroupIdActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(JoinGroupIdStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new JoinGroupIdStore(dispatcher);
    }
}
