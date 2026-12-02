package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: CreditInfoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/K0;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;", "wrapper", "Lw8/q;", "LD8/c;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/CreditInfoScreenStoreWrapper;)Lw8/q;", "LN7/a;", "creditLogic", "Lx8/w;", "b", "(LN7/a;)Lx8/w;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K0 {
    public final w8.q<D8.c> a(CreditInfoScreenStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.c(), wrapper.a(), new p048q7.a[]{new w8.k()});
    }

    public final x8.w b(N7.a creditLogic) {
        kotlin.jvm.internal.t.f(creditLogic, "creditLogic");
        return new x8.w(creditLogic);
    }

    public final CreditInfoScreenStoreWrapper c() {
        return new CreditInfoScreenStoreWrapper((D8.d) null, 1, (kotlin.jvm.internal.k) null);
    }
}
