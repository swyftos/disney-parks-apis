package j5;

import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.z0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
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

        public a A(g.a aVar) {
            j();
            ((h) this.f7810b).o0(aVar.build());
            return this;
        }

        public a t(boolean z5) {
            j();
            ((h) this.f7810b).h0(z5);
            return this;
        }

        public a u(androidx.datastore.preferences.protobuf.g gVar) {
            j();
            ((h) this.f7810b).i0(gVar);
            return this;
        }

        public a v(double d6) {
            j();
            ((h) this.f7810b).j0(d6);
            return this;
        }

        public a w(float f6) {
            j();
            ((h) this.f7810b).k0(f6);
            return this;
        }

        public a x(int i6) {
            j();
            ((h) this.f7810b).l0(i6);
            return this;
        }

        public a y(long j6) {
            j();
            ((h) this.f7810b).m0(j6);
            return this;
        }

        public a z(String str) {
            j();
            ((h) this.f7810b).n0(str);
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
        x.J(h.class, hVar);
    }

    private h() {
    }

    public static h X() {
        return DEFAULT_INSTANCE;
    }

    public static a g0() {
        return DEFAULT_INSTANCE.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(boolean z5) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(androidx.datastore.preferences.protobuf.g gVar) {
        gVar.getClass();
        this.valueCase_ = 8;
        this.value_ = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(double d6) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(float f6) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(int i6) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(long j6) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(g gVar) {
        gVar.getClass();
        this.value_ = gVar;
        this.valueCase_ = 6;
    }

    public boolean V() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public androidx.datastore.preferences.protobuf.g W() {
        return this.valueCase_ == 8 ? (androidx.datastore.preferences.protobuf.g) this.value_ : androidx.datastore.preferences.protobuf.g.f7628b;
    }

    public double Y() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float Z() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int a0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long b0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String d0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public g e0() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.Q();
    }

    public b f0() {
        return b.forNumber(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    protected final Object s(x.f fVar, Object obj, Object obj2) {
        z0 bVar;
        int i6 = e.f17220a[fVar.ordinal()];
        e eVar = null;
        switch (i6) {
            case 1:
                return new h();
            case 2:
                return new a(eVar);
            case 3:
                return x.F(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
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
