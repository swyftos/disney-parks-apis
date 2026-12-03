package p059u5;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {
        private final String a;
        private final C0107b b;
        private C0107b c;
        private boolean d;
        private boolean e;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a extends C0107b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: u5.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreObjects.java */
        static class C0107b {
            String a;
            Object b;
            C0107b c;

            C0107b() {
            }
        }

        private C0107b c() {
            C0107b c0107b = new C0107b();
            this.c.c = c0107b;
            this.c = c0107b;
            return c0107b;
        }

        private b d(Object obj) {
            c().b = obj;
            return this;
        }

        private b e(String str, Object obj) {
            C0107b c0107bC = c();
            c0107bC.b = obj;
            c0107bC.a = (String) m.j(str);
            return this;
        }

        private a f() {
            a aVar = new a();
            this.c.c = aVar;
            this.c = aVar;
            return aVar;
        }

        private b g(String str, Object obj) {
            a aVarF = f();
            aVarF.b = obj;
            aVarF.a = (String) m.j(str);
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

        public b a(String str, int i) {
            return g(str, String.valueOf(i));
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
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.a);
            sb.append('{');
            String str2 = "";
            for (C0107b c0107b = this.b.c; c0107b != null; c0107b = c0107b.c) {
                Object obj = c0107b.b;
                if (c0107b instanceof a) {
                    sb.append(str2);
                    str = c0107b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                } else if (obj == null) {
                    if (!z) {
                        sb.append(str2);
                        str = c0107b.a;
                        if (str != null) {
                            sb.append(str);
                            sb.append('=');
                        }
                        if (obj == null) {
                            sb.append(obj);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z2 || !i(obj)) {
                    sb.append(str2);
                    str = c0107b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            C0107b c0107b = new C0107b();
            this.b = c0107b;
            this.c = c0107b;
            this.d = false;
            this.e = false;
            this.a = (String) m.j(str);
        }
    }

    public static <T> T a(T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
