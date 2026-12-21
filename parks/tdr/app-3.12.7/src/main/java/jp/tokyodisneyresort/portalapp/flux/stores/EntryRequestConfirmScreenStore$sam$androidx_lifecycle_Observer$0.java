package jp.tokyodisneyresort.portalapp.flux.stores;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: EntryRequestConfirmScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0 implements androidx.p013lifecycle.u, InterfaceC4443n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Ka.l f40341a;

    EntryRequestConfirmScreenStore$sam$androidx_lifecycle_Observer$0(Ka.l function) {
        C4448t.f(function, "function");
        this.f40341a = function;
    }

    @Override // p144kotlin.jvm.internal.InterfaceC4443n
    public final InterfaceC5828g<?> a() {
        return this.f40341a;
    }

    @Override // androidx.p013lifecycle.u
    public final /* synthetic */ void b(Object obj) {
        this.f40341a.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.p013lifecycle.u) && (obj instanceof InterfaceC4443n)) {
            return C4448t.a(a(), ((InterfaceC4443n) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
