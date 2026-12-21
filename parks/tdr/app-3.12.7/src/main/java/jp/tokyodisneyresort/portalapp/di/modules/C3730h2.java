package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/h2;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/futuremulti/FutureMultiAssignActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/FutureMultiAssignScreenStore;", "LT7/b;", "futureMultiAssignLogic", "Lw8/K0;", "a", "(LT7/b;)Lw8/K0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3730h2 {
    public final p296w8.K0 a(T7.b futureMultiAssignLogic) {
        C4448t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        return new p296w8.K0(futureMultiAssignLogic);
    }

    public final FutureMultiAssignScreenStore b(FutureMultiAssignActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (FutureMultiAssignScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(FutureMultiAssignScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new FutureMultiAssignScreenStore(dispatcher);
    }
}
