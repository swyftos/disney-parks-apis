package vb0;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import cc0.m;
import java.io.IOException;
import ob0.o;
import zb0.i0;
import zb0.z;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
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

    @Override // ob0.o
    public void a(z zVar) throws IOException {
        if (!this.a.putString(this.b, m.b(zVar.h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // ob0.o
    public void b(i0 i0Var) throws IOException {
        if (!this.a.putString(this.b, m.b(i0Var.h())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
