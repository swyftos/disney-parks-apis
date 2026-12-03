package jp.tokyodisneyresort.portalapp.ui;

import Ka.l;
import android.bluetooth.le.AdvertiseCallback;
import androidx.lifecycle.u;
import d2.d;
import d2.e;
import d2.n;
import d2.q;
import d2.v;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p079za.G;
import p079za.InterfaceC1967g;

/* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a;", "", "Landroidx/appcompat/app/c;", "activity", "<init>", "(Landroidx/appcompat/app/c;)V", "", "", "bleIds", "Lza/G;", "i", "(Ljava/util/List;)V", "k", "()V", "a", "Landroidx/appcompat/app/c;", "getActivity", "()Landroidx/appcompat/app/c;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a {
    private static boolean c;
    private static boolean d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final androidx.appcompat.app.c activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static b e = new b();
    private static String f = "";
    private static List<String> g = C1321q.k();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a$a;", "", "<init>", "()V", "", "value", "isAdvertising", "Z", "d", "()Z", "isEnabledOptInPreference", "e", "g", "(Z)V", "Ljp/tokyodisneyresort/portalapp/ui/a$b;", "advertiseCallback", "Ljp/tokyodisneyresort/portalapp/ui/a$b;", "a", "()Ljp/tokyodisneyresort/portalapp/ui/a$b;", "", "advertisingBleId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "", "advertisingBleIdTable", "Ljava/util/List;", "c", "()Ljava/util/List;", "WORK_NAME", "", "ADVERTISING_REPEAT_INTERVAL", "J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final b a() {
            return a.e;
        }

        public final String b() {
            return a.f;
        }

        public final List<String> c() {
            return a.g;
        }

        public final boolean d() {
            return a.c;
        }

        public final boolean e() {
            return a.d;
        }

        public final void f(String str) {
            C1346t.f(str, "<set-?>");
            a.f = str;
        }

        public final void g(boolean z) {
            a.d = z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a$b;", "Landroid/bluetooth/le/AdvertiseCallback;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends AdvertiseCallback {
    }

    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        c(l function) {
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
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public a(androidx.appcompat.app.c activity) {
        C1346t.f(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    public static final G j(List list, v vVar, a aVar, d2.u uVar) {
        if ((uVar != null ? uVar.a() : null) != d2.u.a.c) {
            if ((uVar != null ? uVar.a() : null) != d2.u.a.a) {
                if ((uVar != null ? uVar.a() : null) == d2.u.a.d) {
                    vVar.a("RadioNode");
                    aVar.k();
                } else {
                    if ((uVar != null ? uVar.a() : null) == d2.u.a.f) {
                        vVar.a("RadioNode");
                        aVar.k();
                    }
                }
            } else if (f.length() > 0) {
                c = true;
                g = list;
            } else {
                vVar.a("RadioNode");
                aVar.k();
            }
        } else if (f.length() > 0) {
            c = true;
            g = list;
        } else {
            vVar.a("RadioNode");
            aVar.k();
        }
        return G.a;
    }

    public final void i(final List<String> bleIds) {
        C1346t.f(bleIds, "bleIds");
        if (bleIds == null || !bleIds.isEmpty()) {
            Iterator<T> it = bleIds.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    return;
                }
            }
        }
        q.a aVar = new q.a(RadioNodeAdvertisingWorker.class, 15L, TimeUnit.MINUTES);
        androidx.work.b.a aVar2 = new androidx.work.b.a();
        aVar2.d("key_advertise_action", 0);
        aVar2.e("key_advertise_ble_ids", (String[]) bleIds.toArray(new String[0]));
        androidx.work.b bVarA = aVar2.a();
        C1346t.e(bVarA, "build(...)");
        aVar.g(bVarA);
        q qVarB = aVar.b();
        C1346t.e(qVarB, "build(...)");
        q qVar = qVarB;
        final v vVarG = v.g(this.activity.getBaseContext());
        C1346t.e(vVarG, "getInstance(...)");
        vVarG.h(qVar.a()).i(this.activity, new c(new l() { // from class: G8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return jp.tokyodisneyresort.portalapp.ui.a.j(bleIds, vVarG, this, (d2.u) obj);
            }
        }));
        vVarG.d("RadioNode", d.a, qVar);
    }

    public final void k() {
        c = false;
        f = "";
        n.a aVar = new n.a(RadioNodeAdvertisingWorker.class);
        androidx.work.b.a aVar2 = new androidx.work.b.a();
        aVar2.d("key_advertise_action", 1);
        androidx.work.b bVarA = aVar2.a();
        C1346t.e(bVarA, "build(...)");
        aVar.g(bVarA);
        n nVarB = aVar.b();
        C1346t.e(nVarB, "build(...)");
        v vVarG = v.g(this.activity.getBaseContext());
        C1346t.e(vVarG, "getInstance(...)");
        vVarG.e("RadioNode", e.a, nVarB);
    }
}
