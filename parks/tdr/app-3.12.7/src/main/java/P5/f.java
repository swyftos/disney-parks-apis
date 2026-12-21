package P5;

import I5.C0879g;
import I5.E;
import I5.q;
import I5.r;
import I5.s;
import I5.v;
import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC2001i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f9802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f9803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f9804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final P5.a f9805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final r f9807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicReference<d> f9808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference<C2003k<d>> f9809i;

    /* JADX INFO: compiled from: SettingsController.java */
    class a implements InterfaceC2001i<Void, Void> {
        a() {
        }

        @Override // W4.InterfaceC2001i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2002j<Void> a(Void r10) throws Exception {
            JSONObject jSONObjectA = f.this.f9806f.a(f.this.f9802b, true);
            if (jSONObjectA != null) {
                d dVarB = f.this.f9803c.b(jSONObjectA);
                f.this.f9805e.c(dVarB.f9787c, jSONObjectA);
                f.this.q(jSONObjectA, "Loaded settings: ");
                f fVar = f.this;
                fVar.r(fVar.f9802b.f9817f);
                f.this.f9808h.set(dVarB);
                ((C2003k) f.this.f9809i.get()).e(dVarB);
            }
            return C2005m.f(null);
        }
    }

    f(Context context, j jVar, q qVar, g gVar, P5.a aVar, k kVar, r rVar) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f9808h = atomicReference;
        this.f9809i = new AtomicReference<>(new C2003k());
        this.f9801a = context;
        this.f9802b = jVar;
        this.f9804d = qVar;
        this.f9803c = gVar;
        this.f9805e = aVar;
        this.f9806f = kVar;
        this.f9807g = rVar;
        atomicReference.set(b.b(qVar));
    }

    public static f l(Context context, String str, v vVar, M5.b bVar, String str2, String str3, N5.f fVar, r rVar) {
        String strG = vVar.g();
        E e10 = new E();
        return new f(context, new j(str, vVar.h(), vVar.i(), vVar.j(), vVar, C0879g.h(C0879g.n(context), str, str3, str2), str3, str2, s.a(strG).b()), e10, new g(e10), new P5.a(fVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), rVar);
    }

    private d m(e eVar) throws Throwable {
        d dVar = null;
        try {
            if (!e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                JSONObject jSONObjectB = this.f9805e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.f9803c.b(jSONObjectB);
                    if (dVarB == null) {
                        F5.f.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.f9804d.a();
                    if (!e.IGNORE_CACHE_EXPIRATION.equals(eVar) && dVarB.a(jA)) {
                        F5.f.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        F5.f.f().i("Returning cached settings.");
                        return dVarB;
                    } catch (Exception e10) {
                        e = e10;
                        dVar = dVarB;
                        F5.f.f().e("Failed to get cached settings", e);
                        return dVar;
                    }
                }
                F5.f.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    private String n() {
        return C0879g.r(this.f9801a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) throws JSONException {
        F5.f.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CommitPrefEdits"})
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = C0879g.r(this.f9801a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // P5.i
    public AbstractC2002j<d> a() {
        return this.f9809i.get().a();
    }

    @Override // P5.i
    public d b() {
        return this.f9808h.get();
    }

    boolean k() {
        return !n().equals(this.f9802b.f9817f);
    }

    public AbstractC2002j<Void> o(e eVar, Executor executor) throws Throwable {
        d dVarM;
        if (!k() && (dVarM = m(eVar)) != null) {
            this.f9808h.set(dVarM);
            this.f9809i.get().e(dVarM);
            return C2005m.f(null);
        }
        d dVarM2 = m(e.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.f9808h.set(dVarM2);
            this.f9809i.get().e(dVarM2);
        }
        return this.f9807g.h(executor).t(executor, new a());
    }

    public AbstractC2002j<Void> p(Executor executor) {
        return o(e.USE_CACHE, executor);
    }
}
