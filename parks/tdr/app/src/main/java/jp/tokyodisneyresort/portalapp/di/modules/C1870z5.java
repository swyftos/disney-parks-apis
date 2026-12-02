package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/z5;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;", "fragment", "LE8/b;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;LE8/b;)Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "Lw8/d;", "dispatcher", "a", "(Lw8/d;)LE8/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1870z5 {
    public final E8.b a(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new E8.b(dispatcher);
    }

    public final ContentTimeSelectScreenStore b(PremierAccessTimeSelectFragment fragment, E8.b factory) {
        kotlin.jvm.internal.t.f(fragment, "fragment");
        kotlin.jvm.internal.t.f(factory, "factory");
        return new androidx.lifecycle.K(fragment, factory).a(ContentTimeSelectScreenStore.class);
    }
}
