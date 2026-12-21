package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/B5;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;", "fragment", "LD8/b;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;LD8/b;)Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "Lv8/d;", "dispatcher", "a", "(Lv8/d;)LD8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B5 {
    public final D8.b a(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new D8.b(dispatcher);
    }

    public final ContentTimeSelectScreenStore b(PremierAccessTimeSelectFragment fragment, D8.b factory) {
        C4448t.f(fragment, "fragment");
        C4448t.f(factory, "factory");
        return (ContentTimeSelectScreenStore) new androidx.p013lifecycle.K(fragment, factory).a(ContentTimeSelectScreenStore.class);
    }
}
