package p314y0;

import androidx.datastore.preferences.protobuf.AbstractC2298w;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends AbstractC2298w<c, a> implements Q {
    private static final c DEFAULT_INSTANCE;
    private static volatile Y<c> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private J<String, e> preferences_ = J.f();

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends AbstractC2298w.a<c, a> implements Q {
        /* synthetic */ a(p314y0.b bVar) {
            this();
        }

        public a x(String str, e eVar) {
            str.getClass();
            eVar.getClass();
            p();
            ((c) this.f18340b).R().put(str, eVar);
            return this;
        }

        private a() {
            super(c.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final I<String, e> f60796a = I.d(q0.b.f18235k, "", q0.b.f18237m, e.a0());
    }

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        AbstractC2298w.M(c.class, cVar);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, e> R() {
        return T();
    }

    private J<String, e> T() {
        if (!this.preferences_.m()) {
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
        return (c) AbstractC2298w.K(DEFAULT_INSTANCE, inputStream);
    }

    public Map<String, e> S() {
        return Collections.unmodifiableMap(U());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2298w
    protected final Object t(AbstractC2298w.f fVar, Object obj, Object obj2) {
        Y bVar;
        int i10 = p314y0.b.f60795a[fVar.ordinal()];
        p314y0.b bVar2 = null;
        switch (i10) {
            case 1:
                return new c();
            case 2:
                return new a(bVar2);
            case 3:
                return AbstractC2298w.G(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f60796a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<c> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (c.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2298w.b(DEFAULT_INSTANCE);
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
