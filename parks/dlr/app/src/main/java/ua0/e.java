package ua0;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import bb0.m;
import java.io.IOException;
import na0.o;
import ya0.i0;
import ya0.z;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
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

    @Override // na0.o
    public void a(z zVar) throws IOException {
        if (!this.a.putString(this.b, m.b(zVar.g())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // na0.o
    public void b(i0 i0Var) throws IOException {
        if (!this.a.putString(this.b, m.b(i0Var.g())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
