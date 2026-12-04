package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugSettingsScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/O0;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/otherInformation/DebugSettingsActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/DebugSettingsScreenStore;", "Lx8/x;", "a", "()Lx8/x;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O0 {
    public final x8.x a() {
        return new x8.x();
    }

    public final DebugSettingsScreenStore b(DebugSettingsActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(DebugSettingsScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new DebugSettingsScreenStore(dispatcher);
    }
}
