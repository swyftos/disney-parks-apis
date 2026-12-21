package p314y0;

import androidx.datastore.preferences.protobuf.AbstractC2277a;
import androidx.datastore.preferences.protobuf.AbstractC2298w;
import androidx.datastore.preferences.protobuf.C2300y;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.Y;
import java.util.List;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends AbstractC2298w<d, a> implements Q {
    private static final d DEFAULT_INSTANCE;
    private static volatile Y<d> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C2300y.i<String> strings_ = AbstractC2298w.u();

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends AbstractC2298w.a<d, a> implements Q {
        /* synthetic */ a(b bVar) {
            this();
        }

        public a x(Iterable<String> iterable) {
            p();
            ((d) this.f18340b).R(iterable);
            return this;
        }

        private a() {
            super(d.DEFAULT_INSTANCE);
        }
    }

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        AbstractC2298w.M(d.class, dVar);
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Iterable<String> iterable) {
        S();
        AbstractC2277a.c(iterable, this.strings_);
    }

    private void S() {
        C2300y.i<String> iVar = this.strings_;
        if (iVar.A()) {
            return;
        }
        this.strings_ = AbstractC2298w.E(iVar);
    }

    public static d T() {
        return DEFAULT_INSTANCE;
    }

    public static a V() {
        return DEFAULT_INSTANCE.q();
    }

    public List<String> U() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2298w
    protected final Object t(AbstractC2298w.f fVar, Object obj, Object obj2) {
        Y bVar;
        int i10 = b.f60795a[fVar.ordinal()];
        b bVar2 = null;
        switch (i10) {
            case 1:
                return new d();
            case 2:
                return new a(bVar2);
            case 3:
                return AbstractC2298w.G(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<d> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (d.class) {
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
