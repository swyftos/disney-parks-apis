package H6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class n {
    public static final F5.c<?> b = F5.c.e(n.class).b(F5.q.l(C0189i.class)).b(F5.q.l(Context.class)).f(new F5.g() { // from class: H6.F
        @Override // F5.g
        public final Object a(F5.d dVar) {
            return new n((Context) dVar.a(Context.class));
        }
    }).d();
    protected final Context a;

    public n(Context context) {
        this.a = context;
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
        return this.a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
