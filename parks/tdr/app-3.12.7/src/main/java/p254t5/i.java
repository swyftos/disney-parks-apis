package p254t5;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f51854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0498b f51855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0498b f51856c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f51857d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f51858e;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a extends C0498b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: t5.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        static class C0498b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f51859a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f51860b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0498b f51861c;

            C0498b() {
            }
        }

        private C0498b c() {
            C0498b c0498b = new C0498b();
            this.f51856c.f51861c = c0498b;
            this.f51856c = c0498b;
            return c0498b;
        }

        private b d(Object obj) {
            c().f51860b = obj;
            return this;
        }

        private b e(String str, Object obj) {
            C0498b c0498bC = c();
            c0498bC.f51860b = obj;
            c0498bC.f51859a = (String) m.j(str);
            return this;
        }

        private a f() {
            a aVar = new a();
            this.f51856c.f51861c = aVar;
            this.f51856c = aVar;
            return aVar;
        }

        private b g(String str, Object obj) {
            a aVarF = f();
            aVarF.f51860b = obj;
            aVarF.f51859a = (String) m.j(str);
            return this;
        }

        private static boolean i(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof l) {
                return !((l) obj).a();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b a(String str, int i10) {
            return g(str, String.valueOf(i10));
        }

        public b b(String str, Object obj) {
            return e(str, obj);
        }

        public b h(Object obj) {
            return d(obj);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0030  */
        /* JADX WARN: Code duplicated, block: B:14:0x0037  */
        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        /* JADX WARN: Code duplicated, block: B:19:0x005d  */
        public String toString() {
            String str;
            boolean z10 = this.f51857d;
            boolean z11 = this.f51858e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f51854a);
            sb2.append('{');
            String str2 = "";
            for (C0498b c0498b = this.f51855b.f51861c; c0498b != null; c0498b = c0498b.f51861c) {
                Object obj = c0498b.f51860b;
                if (c0498b instanceof a) {
                    sb2.append(str2);
                    str = c0498b.f51859a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = c0498b.f51859a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null) {
                            sb2.append(obj);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !i(obj)) {
                    sb2.append(str2);
                    str = c0498b.f51859a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private b(String str) {
            C0498b c0498b = new C0498b();
            this.f51855b = c0498b;
            this.f51856c = c0498b;
            this.f51857d = false;
            this.f51858e = false;
            this.f51854a = (String) m.j(str);
        }
    }

    public static <T> T a(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
