package cc0;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import gc0.i0;
import gc0.z;
import java.io.IOException;
import jc0.m;
import vb0.o;

/* JADX INFO: loaded from: classes34.dex */
public final class e implements o {
    private final SharedPreferences.Editor a;
    private final String b;

    public e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // vb0.o
    public void a(z zVar) throws IOException {
        if (!this.a.putString(this.b, m.b(zVar.g())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // vb0.o
    public void b(i0 i0Var) throws IOException {
        if (!this.a.putString(this.b, m.b(i0Var.g())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
