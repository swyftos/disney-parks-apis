package f5;

import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class h extends x<h, a> implements s0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile z0<h> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    public static final class a extends x.a<h, a> implements s0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a C(String str) {
            l();
            ((h) this.f7892b).o0(str);
            return this;
        }

        public a D(g.a aVar) {
            l();
            ((h) this.f7892b).p0(aVar.build());
            return this;
        }

        public a u(boolean z6) {
            l();
            ((h) this.f7892b).i0(z6);
            return this;
        }

        public a v(androidx.datastore.preferences.protobuf.g gVar) {
            l();
            ((h) this.f7892b).j0(gVar);
            return this;
        }

        public a w(double d7) {
            l();
            ((h) this.f7892b).k0(d7);
            return this;
        }

        public a x(float f6) {
            l();
            ((h) this.f7892b).l0(f6);
            return this;
        }

        public a y(int i6) {
            l();
            ((h) this.f7892b).m0(i6);
            return this;
        }

        public a z(long j6) {
            l();
            ((h) this.f7892b).n0(j6);
            return this;
        }

        private a() {
            super(h.DEFAULT_INSTANCE);
        }
    }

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

        private final int value;

        b(int i6) {
            this.value = i6;
        }

        public static b forNumber(int i6) {
            switch (i6) {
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
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static b valueOf(int i6) {
            return forNumber(i6);
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        x.K(h.class, hVar);
    }

    private h() {
    }

    public static h Y() {
        return DEFAULT_INSTANCE;
    }

    public static a h0() {
        return DEFAULT_INSTANCE.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(boolean z6) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(androidx.datastore.preferences.protobuf.g gVar) {
        gVar.getClass();
        this.valueCase_ = 8;
        this.value_ = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(double d7) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(float f6) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(int i6) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(long j6) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(g gVar) {
        gVar.getClass();
        this.value_ = gVar;
        this.valueCase_ = 6;
    }

    public boolean W() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public androidx.datastore.preferences.protobuf.g X() {
        return this.valueCase_ == 8 ? (androidx.datastore.preferences.protobuf.g) this.value_ : androidx.datastore.preferences.protobuf.g.f7710b;
    }

    public double Z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public g f0() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.R();
    }

    public b g0() {
        return b.forNumber(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    protected final Object t(x.f fVar, Object obj, Object obj2) {
        z0 bVar;
        int i6 = e.f12532a[fVar.ordinal()];
        e eVar = null;
        switch (i6) {
            case 1:
                return new h();
            case 2:
                return new a(eVar);
            case 3:
                return x.G(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0<h> z0Var = PARSER;
                if (z0Var != null) {
                    return z0Var;
                }
                synchronized (h.class) {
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
