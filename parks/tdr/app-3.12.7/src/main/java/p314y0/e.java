package p314y0;

import androidx.datastore.preferences.protobuf.AbstractC2283g;
import androidx.datastore.preferences.protobuf.AbstractC2298w;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.Y;

/* JADX INFO: compiled from: PreferencesProto.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends AbstractC2298w<e, a> implements Q {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final e DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile Y<e> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: compiled from: PreferencesProto.java */
    public static final class a extends AbstractC2298w.a<e, a> implements Q {
        /* synthetic */ a(p314y0.b bVar) {
            this();
        }

        public a A(float f10) {
            p();
            ((e) this.f18340b).m0(f10);
            return this;
        }

        public a B(int i10) {
            p();
            ((e) this.f18340b).n0(i10);
            return this;
        }

        public a C(long j10) {
            p();
            ((e) this.f18340b).o0(j10);
            return this;
        }

        public a E(String str) {
            p();
            ((e) this.f18340b).p0(str);
            return this;
        }

        public a F(d.a aVar) {
            p();
            ((e) this.f18340b).q0(aVar.build());
            return this;
        }

        public a x(boolean z10) {
            p();
            ((e) this.f18340b).j0(z10);
            return this;
        }

        public a y(AbstractC2283g abstractC2283g) {
            p();
            ((e) this.f18340b).k0(abstractC2283g);
            return this;
        }

        public a z(double d10) {
            p();
            ((e) this.f18340b).l0(d10);
            return this;
        }

        private a() {
            super(e.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: PreferencesProto.java */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60807a;

        b(int i10) {
            this.f60807a = i10;
        }

        public static b b(int i10) {
            switch (i10) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    return STRING_SET;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    return DOUBLE;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC2298w.M(e.class, eVar);
    }

    private e() {
    }

    public static e a0() {
        return DEFAULT_INSTANCE;
    }

    public static a i0() {
        return DEFAULT_INSTANCE.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(boolean z10) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(AbstractC2283g abstractC2283g) {
        abstractC2283g.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC2283g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(double d10) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(float f10) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(int i10) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(long j10) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(d dVar) {
        dVar.getClass();
        this.value_ = dVar;
        this.valueCase_ = 6;
    }

    public boolean Y() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public AbstractC2283g Z() {
        return this.valueCase_ == 8 ? (AbstractC2283g) this.value_ : AbstractC2283g.f18110b;
    }

    public double b0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float c0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int d0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long e0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String f0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public d g0() {
        return this.valueCase_ == 6 ? (d) this.value_ : d.T();
    }

    public b h0() {
        return b.b(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2298w
    protected final Object t(AbstractC2298w.f fVar, Object obj, Object obj2) {
        Y bVar;
        int i10 = p314y0.b.f60795a[fVar.ordinal()];
        p314y0.b bVar2 = null;
        switch (i10) {
            case 1:
                return new e();
            case 2:
                return new a(bVar2);
            case 3:
                return AbstractC2298w.G(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", d.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<e> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (e.class) {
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
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
