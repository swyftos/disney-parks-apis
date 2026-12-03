package p123z0;

import androidx.datastore.preferences.protobuf.AbstractC0825w;
import androidx.datastore.preferences.protobuf.I;
import androidx.datastore.preferences.protobuf.J;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.Y;
import androidx.datastore.preferences.protobuf.q0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends AbstractC0825w<c, a> implements Q {
    private static final c DEFAULT_INSTANCE;
    private static volatile Y<c> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private J<String, e> preferences_ = J.f();

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends AbstractC0825w.a<c, a> implements Q {
        /* synthetic */ a(p123z0.b bVar) {
            this();
        }

        public a x(String str, e eVar) {
            str.getClass();
            eVar.getClass();
            p();
            ((c) this.f8988b).R().put(str, eVar);
            return this;
        }

        private a() {
            super(c.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final I<String, e> f21777a = I.d(q0.b.f8883k, "", q0.b.f8885m, e.a0());
    }

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        AbstractC0825w.L(c.class, cVar);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, e> R() {
        return T();
    }

    private J<String, e> T() {
        if (!this.preferences_.n()) {
            this.preferences_ = this.preferences_.q();
        }
        return this.preferences_;
    }

    private J<String, e> U() {
        return this.preferences_;
    }

    public static a V() {
        return DEFAULT_INSTANCE.q();
    }

    public static c W(InputStream inputStream) throws IOException {
        return (c) AbstractC0825w.J(DEFAULT_INSTANCE, inputStream);
    }

    public Map<String, e> S() {
        return Collections.unmodifiableMap(U());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0825w
    protected final Object t(AbstractC0825w.f fVar, Object obj, Object obj2) {
        Y bVar;
        int i5 = p123z0.b.f21776a[fVar.ordinal()];
        p123z0.b bVar2 = null;
        switch (i5) {
            case 1:
                return new c();
            case 2:
                return new a(bVar2);
            case 3:
                return AbstractC0825w.H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f21777a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<c> y4 = PARSER;
                if (y4 != null) {
                    return y4;
                }
                synchronized (c.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC0825w.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
