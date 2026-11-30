package j5;

import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.z;
import androidx.datastore.preferences.protobuf.z0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class g extends x<g, a> implements s0 {
    private static final g DEFAULT_INSTANCE;
    private static volatile z0<g> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private z.f<String> strings_ = x.t();

    public static final class a extends x.a<g, a> implements s0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a t(Iterable<String> iterable) {
            j();
            ((g) this.f7810b).O(iterable);
            return this;
        }

        private a() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        x.J(g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(Iterable<String> iterable) {
        P();
        androidx.datastore.preferences.protobuf.a.b(iterable, this.strings_);
    }

    private void P() {
        z.f<String> fVar = this.strings_;
        if (fVar.isModifiable()) {
            return;
        }
        this.strings_ = x.D(fVar);
    }

    public static g Q() {
        return DEFAULT_INSTANCE;
    }

    public static a S() {
        return DEFAULT_INSTANCE.p();
    }

    public List<String> R() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.x
    protected final Object s(x.f fVar, Object obj, Object obj2) {
        z0 bVar;
        int i6 = e.f17220a[fVar.ordinal()];
        e eVar = null;
        switch (i6) {
            case 1:
                return new g();
            case 2:
                return new a(eVar);
            case 3:
                return x.F(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0<g> z0Var = PARSER;
                if (z0Var != null) {
                    return z0Var;
                }
                synchronized (g.class) {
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
