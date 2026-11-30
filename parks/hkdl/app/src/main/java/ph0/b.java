package ph0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
class b {
    b() {
    }

    private SharedPreferences c(Context context) {
        return context.getSharedPreferences("com.salesforce.android.encryption", 0);
    }

    private boolean d() {
        return true;
    }

    private boolean e() {
        return true;
    }

    c a(d dVar) {
        return new a(dVar);
    }

    @SuppressLint({"NewApi"})
    d b(Context context, h hVar) {
        e eVar = new e(context, c(context), hVar);
        if (e()) {
            return new g(hVar, eVar);
        }
        return d() ? new f(hVar, eVar) : eVar;
    }
}
