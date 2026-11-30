package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class m {

    public static final class b {
        private final String a;
        private final C0008b b;
        private C0008b c;
        private boolean d;
        private boolean e;

        private static final class a extends C0008b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.m$b$b, reason: collision with other inner class name */
        static class C0008b {
            String a;
            Object b;
            C0008b c;

            C0008b() {
            }
        }

        private C0008b f() {
            C0008b c0008b = new C0008b();
            this.c.c = c0008b;
            this.c = c0008b;
            return c0008b;
        }

        private b g(Object obj) {
            f().b = obj;
            return this;
        }

        private b h(String str, Object obj) {
            C0008b c0008bF = f();
            c0008bF.b = obj;
            c0008bF.a = (String) s.s(str);
            return this;
        }

        private a i() {
            a aVar = new a();
            this.c.c = aVar;
            this.c = aVar;
            return aVar;
        }

        private b j(String str, Object obj) {
            a aVarI = i();
            aVarI.b = obj;
            aVarI.a = (String) s.s(str);
            return this;
        }

        private static boolean l(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof p) {
                return !((p) obj).d();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b a(String str, double d) {
            return j(str, String.valueOf(d));
        }

        public b b(String str, int i) {
            return j(str, String.valueOf(i));
        }

        public b c(String str, long j) {
            return j(str, String.valueOf(j));
        }

        public b d(String str, Object obj) {
            return h(str, obj);
        }

        public b e(String str, boolean z) {
            return j(str, String.valueOf(z));
        }

        public b k(Object obj) {
            return g(obj);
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
            for (C0008b c0008b = this.b.c; c0008b != null; c0008b = c0008b.c) {
                Object obj = c0008b.b;
                if (c0008b instanceof a) {
                    sb.append(str2);
                    str = c0008b.a;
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
                        str = c0008b.a;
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
                } else if (!z2 || !l(obj)) {
                    sb.append(str2);
                    str = c0008b.a;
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
            C0008b c0008b = new C0008b();
            this.b = c0008b;
            this.c = c0008b;
            this.d = false;
            this.e = false;
            this.a = (String) s.s(str);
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

    public static b b(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    public static b c(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
