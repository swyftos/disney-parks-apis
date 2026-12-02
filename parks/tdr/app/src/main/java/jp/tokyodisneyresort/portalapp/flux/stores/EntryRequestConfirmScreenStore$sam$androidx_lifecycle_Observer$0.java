package jp.tokyodisneyresort.portalapp.flux.stores;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p079za.InterfaceC1967g;

/* JADX INFO: compiled from: EntryRequestConfirmScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.u, InterfaceC1341n {
    private final /* synthetic */ Ka.l a;

    EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0(Ka.l function) {
        C1346t.f(function, "function");
        this.a = function;
    }

    @Override // p032kotlin.jvm.internal.InterfaceC1341n
    public final InterfaceC1967g<?> a() {
        return this.a;
    }

    public final /* synthetic */ void b(Object obj) {
        this.a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
            return C1346t.a(a(), ((InterfaceC1341n) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
