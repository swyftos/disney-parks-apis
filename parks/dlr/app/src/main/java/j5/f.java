package j5;

import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.l0;
import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.s1;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class f extends x<f, a> implements s0 {
    private static final f DEFAULT_INSTANCE;
    private static volatile z0<f> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private l0<String, h> preferences_ = l0.e();

    public static final class a extends x.a<f, a> implements s0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a t(String str, h hVar) {
            str.getClass();
            hVar.getClass();
            j();
            ((f) this.f7810b).O().put(str, hVar);
            return this;
        }

        private a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k0<String, h> f17221a = k0.d(s1.b.STRING, "", s1.b.MESSAGE, h.X());
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        x.J(f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, h> O() {
        return Q();
    }

    private l0<String, h> Q() {
        if (!this.preferences_.k()) {
            this.preferences_ = this.preferences_.o();
        }
        return this.preferences_;
    }

    private l0<String, h> R() {
        return this.preferences_;
    }

    public static a S() {
        return DEFAULT_INSTANCE.p();
    }

    public static f T(InputStream inputStream) throws IOException {
        return (f) x.H(DEFAULT_INSTANCE, inputStream);
    }

    public Map<String, h> P() {
        return Collections.unmodifiableMap(R());
    }

    @Override // androidx.datastore.preferences.protobuf.x
    protected final Object s(x.f fVar, Object obj, Object obj2) {
        z0 bVar;
        int i6 = e.f17220a[fVar.ordinal()];
        e eVar = null;
        switch (i6) {
            case 1:
                return new f();
            case 2:
                return new a(eVar);
            case 3:
                return x.F(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f17221a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0<f> z0Var = PARSER;
                if (z0Var != null) {
                    return z0Var;
                }
                synchronized (f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new x.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
