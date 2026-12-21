package jp.tokyodisneyresort.portalapp.ui;

import Ka.l;
import android.bluetooth.le.AdvertiseCallback;
import androidx.p013lifecycle.u;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p030c2.d;
import p030c2.e;
import p030c2.n;
import p030c2.q;
import p030c2.v;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a;", "", "Landroidx/appcompat/app/c;", "activity", "<init>", "(Landroidx/appcompat/app/c;)V", "", "", "bleIds", "Lza/G;", "i", "(Ljava/util/List;)V", "k", "()V", "a", "Landroidx/appcompat/app/c;", "getActivity", "()Landroidx/appcompat/app/c;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f43171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f43172d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final androidx.appcompat.app.c activity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f43173e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f43174f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static List<String> f43175g = C4423q.k();

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a$a;", "", "<init>", "()V", "", "value", "isAdvertising", "Z", "d", "()Z", "isEnabledOptInPreference", "e", "g", "(Z)V", "Ljp/tokyodisneyresort/portalapp/ui/a$b;", "advertiseCallback", "Ljp/tokyodisneyresort/portalapp/ui/a$b;", "a", "()Ljp/tokyodisneyresort/portalapp/ui/a$b;", "", "advertisingBleId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "", "advertisingBleIdTable", "Ljava/util/List;", "c", "()Ljava/util/List;", "WORK_NAME", "", "ADVERTISING_REPEAT_INTERVAL", "J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final b a() {
            return a.f43173e;
        }

        public final String b() {
            return a.f43174f;
        }

        public final List<String> c() {
            return a.f43175g;
        }

        public final boolean d() {
            return a.f43171c;
        }

        public final boolean e() {
            return a.f43172d;
        }

        public final void f(String str) {
            C4448t.f(str, "<set-?>");
            a.f43174f = str;
        }

        public final void g(boolean z10) {
            a.f43172d = z10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/a$b;", "Landroid/bluetooth/le/AdvertiseCallback;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AdvertiseCallback {
    }

    /* JADX INFO: compiled from: RadioNodeAdvertiseManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f43177a;

        c(l function) {
            C4448t.f(function, "function");
            this.f43177a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f43177a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f43177a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public a(androidx.appcompat.app.c activity) {
        C4448t.f(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    public static final G j(List list, v vVar, a aVar, p030c2.u uVar) throws Throwable {
        if ((uVar != null ? uVar.a() : null) != c2.u.a.SUCCEEDED) {
            if ((uVar != null ? uVar.a() : null) != c2.u.a.ENQUEUED) {
                if ((uVar != null ? uVar.a() : null) == c2.u.a.FAILED) {
                    vVar.a("RadioNode");
                    aVar.k();
                } else {
                    if ((uVar != null ? uVar.a() : null) == c2.u.a.CANCELLED) {
                        vVar.a("RadioNode");
                        aVar.k();
                    }
                }
            } else if (f43174f.length() > 0) {
                f43171c = true;
                f43175g = list;
            } else {
                vVar.a("RadioNode");
                aVar.k();
            }
        } else if (f43174f.length() > 0) {
            f43171c = true;
            f43175g = list;
        } else {
            vVar.a("RadioNode");
            aVar.k();
        }
        return G.f62060a;
    }

    public final void i(final List<String> bleIds) throws Throwable {
        C4448t.f(bleIds, "bleIds");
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
        C4448t.e(bVarA, "build(...)");
        aVar.g(bVarA);
        q qVarB = aVar.b();
        C4448t.e(qVarB, "build(...)");
        q qVar = qVarB;
        final v vVarG = v.g(this.activity.getBaseContext());
        C4448t.e(vVarG, "getInstance(...)");
        vVarG.h(qVar.a()).i(this.activity, new c(new l() { // from class: F8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return jp.tokyodisneyresort.portalapp.ui.a.j(bleIds, vVarG, this, (p030c2.u) obj);
            }
        }));
        vVarG.d("RadioNode", d.REPLACE, qVar);
    }

    public final void k() throws Throwable {
        f43171c = false;
        f43174f = "";
        n.a aVar = new n.a(RadioNodeAdvertisingWorker.class);
        androidx.work.b.a aVar2 = new androidx.work.b.a();
        aVar2.d("key_advertise_action", 1);
        androidx.work.b bVarA = aVar2.a();
        C4448t.e(bVarA, "build(...)");
        aVar.g(bVarA);
        n nVarB = aVar.b();
        C4448t.e(nVarB, "build(...)");
        v vVarG = v.g(this.activity.getBaseContext());
        C4448t.e(vVarG, "getInstance(...)");
        vVarG.e("RadioNode", e.REPLACE, nVarB);
    }
}
