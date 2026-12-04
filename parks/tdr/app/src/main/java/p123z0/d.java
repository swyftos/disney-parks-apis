package p123z0;

import androidx.datastore.preferences.protobuf.AbstractC0804a;
import androidx.datastore.preferences.protobuf.AbstractC0825w;
import androidx.datastore.preferences.protobuf.C0827y;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.Y;
import java.util.List;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends AbstractC0825w<d, a> implements Q {
    private static final d DEFAULT_INSTANCE;
    private static volatile Y<d> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C0827y.i<String> strings_ = AbstractC0825w.u();

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends AbstractC0825w.a<d, a> implements Q {
        /* synthetic */ a(b bVar) {
            this();
        }

        public a x(Iterable<String> iterable) {
            p();
            ((d) this.f8988b).R(iterable);
            return this;
        }

        private a() {
            super(d.DEFAULT_INSTANCE);
        }
    }

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        AbstractC0825w.L(d.class, dVar);
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Iterable<String> iterable) {
        S();
        AbstractC0804a.c(iterable, this.strings_);
    }

    private void S() {
        C0827y.i<String> iVar = this.strings_;
        if (iVar.B()) {
            return;
        }
        this.strings_ = AbstractC0825w.E(iVar);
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

    @Override // androidx.datastore.preferences.protobuf.AbstractC0825w
    protected final Object t(AbstractC0825w.f fVar, Object obj, Object obj2) {
        Y bVar;
        int i5 = b.f21776a[fVar.ordinal()];
        b bVar2 = null;
        switch (i5) {
            case 1:
                return new d();
            case 2:
                return new a(bVar2);
            case 3:
                return AbstractC0825w.H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<d> y4 = PARSER;
                if (y4 != null) {
                    return y4;
                }
                synchronized (d.class) {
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
