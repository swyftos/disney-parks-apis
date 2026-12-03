package S5;

import L5.C0223g;
import L5.E;
import L5.q;
import L5.r;
import L5.s;
import L5.v;
import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0765i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class f implements i {
    private final Context a;
    private final j b;
    private final g c;
    private final q d;
    private final S5.a e;
    private final k f;
    private final r g;
    private final AtomicReference<d> h;
    private final AtomicReference<C0767k<d>> i;

    /* JADX INFO: compiled from: SettingsController.java */
    class a implements InterfaceC0765i<Void, Void> {
        a() {
        }

        @Override // X4.InterfaceC0765i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC0766j<Void> a(Void r9) throws Exception {
            JSONObject jSONObjectA = f.this.f.a(f.this.b, true);
            if (jSONObjectA != null) {
                d dVarB = f.this.c.b(jSONObjectA);
                f.this.e.c(dVarB.c, jSONObjectA);
                f.this.q(jSONObjectA, "Loaded settings: ");
                f fVar = f.this;
                fVar.r(fVar.b.f);
                f.this.h.set(dVarB);
                ((C0767k) f.this.i.get()).e(dVarB);
            }
            return C0769m.f(null);
        }
    }

    f(Context context, j jVar, q qVar, g gVar, S5.a aVar, k kVar, r rVar) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.h = atomicReference;
        this.i = new AtomicReference<>(new C0767k());
        this.a = context;
        this.b = jVar;
        this.d = qVar;
        this.c = gVar;
        this.e = aVar;
        this.f = kVar;
        this.g = rVar;
        atomicReference.set(b.b(qVar));
    }

    public static f l(Context context, String str, v vVar, P5.b bVar, String str2, String str3, Q5.f fVar, r rVar) {
        String strG = vVar.g();
        E e = new E();
        return new f(context, new j(str, vVar.h(), vVar.i(), vVar.j(), vVar, C0223g.h(C0223g.n(context), str, str3, str2), str3, str2, s.a(strG).b()), e, new g(e), new S5.a(fVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), rVar);
    }

    private d m(e eVar) throws Throwable {
        d dVar = null;
        try {
            if (!e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                JSONObject jSONObjectB = this.e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.c.b(jSONObjectB);
                    if (dVarB == null) {
                        I5.f.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.d.a();
                    if (!e.IGNORE_CACHE_EXPIRATION.equals(eVar) && dVarB.a(jA)) {
                        I5.f.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        I5.f.f().i("Returning cached settings.");
                        return dVarB;
                    } catch (Exception e) {
                        e = e;
                        dVar = dVarB;
                        I5.f.f().e("Failed to get cached settings", e);
                        return dVar;
                    }
                }
                I5.f.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private String n() {
        return C0223g.r(this.a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) throws JSONException {
        I5.f.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CommitPrefEdits"})
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = C0223g.r(this.a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // S5.i
    public AbstractC0766j<d> a() {
        return this.i.get().a();
    }

    @Override // S5.i
    public d b() {
        return this.h.get();
    }

    boolean k() {
        return !n().equals(this.b.f);
    }

    public AbstractC0766j<Void> o(e eVar, Executor executor) throws Throwable {
        d dVarM;
        if (!k() && (dVarM = m(eVar)) != null) {
            this.h.set(dVarM);
            this.i.get().e(dVarM);
            return C0769m.f(null);
        }
        d dVarM2 = m(e.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.h.set(dVarM2);
            this.i.get().e(dVarM2);
        }
        return this.g.h(executor).t(executor, new a());
    }

    public AbstractC0766j<Void> p(Executor executor) {
        return o(e.USE_CACHE, executor);
    }
}
