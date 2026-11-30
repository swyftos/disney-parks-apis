package vb0;

import android.content.Context;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import ob0.f;
import ob0.j;
import ob0.l;
import ob0.m;
import ob0.o;
import ob0.r;
import ob0.x;
import zb0.g0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    private static final Object d = new Object();
    private static final String e = "a";
    private final o a;
    private final ob0.a b;
    private m c;

    @Instrumented
    public static final class b {
        private Context a = null;
        private String b = null;
        private String c = null;
        private String d = null;
        private ob0.a e = null;
        private boolean f = true;
        private j g = null;
        private g0 h = null;
        private m i;

        private m g() throws GeneralSecurityException, IOException {
            j jVar = this.g;
            if (jVar == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            l lVarM = l.m(jVar);
            a.g(lVarM, new e(this.a, this.b, this.c), this.e);
            return m.b(lVarM);
        }

        private static byte[] h(Context context, String str, String str2) throws IOException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return cc0.m.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        private m i(byte[] bArr) throws GeneralSecurityException, IOException {
            return m.b(r.b(ob0.b.b(bArr), f.a()));
        }

        private m j(byte[] bArr) throws GeneralSecurityException, IOException {
            try {
                this.e = new d().b(this.d);
                try {
                    return m.b(r.a(ob0.b.b(bArr), this.e, new byte[0]));
                } catch (IOException | GeneralSecurityException e) {
                    try {
                        return i(bArr);
                    } catch (IOException unused) {
                        throw e;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e2) {
                try {
                    m mVarI = i(bArr);
                    LogInstrumentation.w(a.e, "cannot use Android Keystore, it'll be disabled", e2);
                    return mVarI;
                } catch (IOException unused2) {
                    throw e2;
                }
            }
        }

        private ob0.a k() throws GeneralSecurityException {
            if (!a.f()) {
                LogInstrumentation.w(a.e, "Android Keystore requires at least Android M");
                return null;
            }
            d dVar = new d();
            try {
                boolean zD = d.d(this.d);
                try {
                    return dVar.b(this.d);
                } catch (GeneralSecurityException | ProviderException e) {
                    if (!zD) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.d), e);
                    }
                    LogInstrumentation.w(a.e, "cannot use Android Keystore, it'll be disabled", e);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e2) {
                LogInstrumentation.w(a.e, "cannot use Android Keystore, it'll be disabled", e2);
                return null;
            }
        }

        public synchronized a f() throws GeneralSecurityException, IOException {
            a aVar;
            try {
                if (this.b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                g0 g0Var = this.h;
                if (g0Var != null && this.g == null) {
                    this.g = j.a(x.a(g0Var.h()));
                }
                synchronized (a.d) {
                    try {
                        byte[] bArrH = h(this.a, this.b, this.c);
                        if (bArrH == null) {
                            if (this.d != null) {
                                this.e = k();
                            }
                            this.i = g();
                        } else if (this.d == null || !a.f()) {
                            this.i = i(bArrH);
                        } else {
                            this.i = j(bArrH);
                        }
                        aVar = new a(this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return aVar;
        }

        public b l(j jVar) {
            this.g = jVar;
            return this;
        }

        public b m(g0 g0Var) {
            this.h = g0Var;
            return this;
        }

        public b n(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.d = str;
            return this;
        }

        public b o(Context context, String str, String str2) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.a = context;
            this.b = str;
            this.c = str2;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(l lVar, o oVar, ob0.a aVar) throws GeneralSecurityException {
        try {
            if (aVar != null) {
                r.c(lVar, oVar, aVar, new byte[0]);
            } else {
                r.d(lVar, oVar, f.a());
            }
        } catch (IOException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    public synchronized l e() throws GeneralSecurityException {
        return this.c.a();
    }

    private a(b bVar) {
        this.a = new e(bVar.a, bVar.b, bVar.c);
        this.b = bVar.e;
        this.c = bVar.i;
    }
}
