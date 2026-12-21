package D6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C5.c<?> f1594b = C5.c.e(n.class).b(C5.q.l(C0769i.class)).b(C5.q.l(Context.class)).f(new C5.g() { // from class: D6.F
        @Override // C5.g
        public final Object a(C5.d dVar) {
            return new n((Context) dVar.a(Context.class));
        }
    }).d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f1595a;

    public n(Context context) {
        this.f1595a = context;
    }

    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    protected final SharedPreferences b() {
        return this.f1595a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
