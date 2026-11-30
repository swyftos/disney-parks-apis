package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDValueTypeAdapter.class)
public abstract class LDValue implements com.launchdarkly.sdk.json.c {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.values().length];
            a = iArr;
            try {
                iArr[i.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[i.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[i.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[i.ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[i.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static abstract class b {
        public static final c<Boolean> a = new a();
        public static final c<Integer> b = new C0053b();
        public static final c<Long> c = new c();
        public static final c<Float> d = new d();
        public static final c<Double> e = new e();
        public static final c<String> f = new f();

        static class a extends c<Boolean> {
            a() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean a(LDValue lDValue) {
                return Boolean.valueOf(lDValue.a());
            }
        }

        /* JADX INFO: renamed from: com.launchdarkly.sdk.LDValue$b$b, reason: collision with other inner class name */
        static class C0053b extends c<Integer> {
            C0053b() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer a(LDValue lDValue) {
                return Integer.valueOf(lDValue.i());
            }
        }

        static class c extends c<Long> {
            c() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Long a(LDValue lDValue) {
                return Long.valueOf(lDValue.o());
            }
        }

        static class d extends c<Float> {
            d() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Float a(LDValue lDValue) {
                return Float.valueOf(lDValue.e());
            }
        }

        static class e extends c<Double> {
            e() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Double a(LDValue lDValue) {
                return Double.valueOf(lDValue.d());
            }
        }

        static class f extends c<String> {
            f() {
            }

            @Override // com.launchdarkly.sdk.LDValue.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String a(LDValue lDValue) {
                return lDValue.x();
            }
        }
    }

    public static abstract class c<T> {
        public abstract T a(LDValue lDValue);
    }

    public static com.launchdarkly.sdk.a b() {
        return new com.launchdarkly.sdk.a();
    }

    public static j c() {
        return new j();
    }

    static boolean j(double d) {
        return d == ((double) ((int) d));
    }

    public static LDValue p(LDValue lDValue) {
        return lDValue == null ? v() : lDValue;
    }

    public static LDValue q(double d) {
        return LDValueNumber.B(d);
    }

    public static LDValue r(int i) {
        return LDValueNumber.B(i);
    }

    public static LDValue s(long j) {
        return LDValueNumber.B(j);
    }

    public static LDValue t(String str) {
        return str == null ? v() : LDValueString.B(str);
    }

    public static LDValue u(boolean z) {
        return LDValueBool.B(z);
    }

    public static LDValue v() {
        return LDValueNull.INSTANCE;
    }

    abstract void A(JsonWriter jsonWriter) throws IOException;

    public boolean a() {
        return false;
    }

    public double d() {
        return 0.0d;
    }

    public float e() {
        return 0.0f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LDValue) {
            if (obj == this) {
                return true;
            }
            LDValue lDValue = (LDValue) obj;
            if (h() == lDValue.h()) {
                int i = a.a[h().ordinal()];
                if (i == 1) {
                    return lDValue.k();
                }
                if (i == 2) {
                    return d() == lDValue.d();
                }
                if (i == 4) {
                    return x().equals(lDValue.x());
                }
                if (i == 5) {
                    if (w() != lDValue.w()) {
                        return false;
                    }
                    for (int i2 = 0; i2 < w(); i2++) {
                        if (!f(i2).equals(lDValue.f(i2))) {
                            return false;
                        }
                    }
                    return true;
                }
                if (i != 6 || w() != lDValue.w()) {
                    return false;
                }
                for (String str : n()) {
                    if (!g(str).equals(lDValue.g(str))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public LDValue f(int i) {
        return v();
    }

    public LDValue g(String str) {
        return v();
    }

    public abstract i h();

    public int hashCode() {
        int i = a.a[h().ordinal()];
        if (i == 2) {
            return i();
        }
        if (i == 3) {
            return a() ? 1 : 0;
        }
        if (i == 4) {
            return x().hashCode();
        }
        int iHashCode = 0;
        if (i == 5) {
            Iterator<LDValue> it = z().iterator();
            while (it.hasNext()) {
                iHashCode = (iHashCode * 31) + it.next().hashCode();
            }
            return iHashCode;
        }
        if (i != 6) {
            return 0;
        }
        for (String str : n()) {
            iHashCode = (((iHashCode * 31) + str.hashCode()) * 31) + g(str).hashCode();
        }
        return iHashCode;
    }

    public int i() {
        return 0;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public Iterable<String> n() {
        return Collections.EMPTY_LIST;
    }

    public long o() {
        return 0L;
    }

    public String toString() {
        return y();
    }

    public int w() {
        return 0;
    }

    public String x() {
        return null;
    }

    public String y() {
        return com.launchdarkly.sdk.json.d.b(this);
    }

    public Iterable<LDValue> z() {
        return Collections.EMPTY_LIST;
    }
}
