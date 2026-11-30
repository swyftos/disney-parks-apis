package org.chromium.net.httpflags;

import com.google.protobuf.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class c {
    private final Map<String, b> a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FlagValue.ConstrainedValue.b.values().length];
            a = iArr;
            try {
                iArr[FlagValue.ConstrainedValue.b.BOOL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FlagValue.ConstrainedValue.b.INT_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FlagValue.ConstrainedValue.b.FLOAT_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FlagValue.ConstrainedValue.b.STRING_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[FlagValue.ConstrainedValue.b.BYTES_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FlagValue.ConstrainedValue.b.VALUE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public c(Map<String, b> map) {
        this.a = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] c(String str) {
        try {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Version string is empty");
            }
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            int iCountTokens = stringTokenizer.countTokens();
            int[] iArr = new int[iCountTokens];
            for (int i = 0; i < iCountTokens; i++) {
                iArr[i] = Integer.parseInt(stringTokenizer.nextToken());
            }
            return iArr;
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Unable to parse HTTP flags version string: `" + str + "`", e);
        }
    }

    public static c d(Flags flags, String str, String str2, boolean z) {
        jo0.c cVarB = jo0.c.b("Cronet ResolvedFlags#resolve");
        try {
            int[] iArrC = c(str2);
            HashMap map = new HashMap();
            for (Map.Entry<String, FlagValue> entry : flags.b().entrySet()) {
                try {
                    b bVarK = b.k(entry.getValue(), str, iArrC, z);
                    if (bVarK != null) {
                        map.put(entry.getKey(), bVarK);
                    }
                } catch (RuntimeException e) {
                    throw new IllegalArgumentException("Unable to resolve HTTP flag `" + entry.getKey() + "`", e);
                }
            }
            c cVar = new c(map);
            if (cVarB != null) {
                cVarB.close();
            }
            return cVar;
        } catch (Throwable th) {
            if (cVarB != null) {
                try {
                    cVarB.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public Map<String, b> b() {
        return Collections.unmodifiableMap(this.a);
    }

    public static final class b {
        private final Object a;

        public enum a {
            BOOL,
            INT,
            FLOAT,
            STRING,
            BYTES
        }

        public b(boolean z) {
            this.a = Boolean.valueOf(z);
        }

        private void b(a aVar) {
            a aVarI = i();
            if (aVar == aVarI) {
                return;
            }
            throw new IllegalStateException("Attempted to access flag value as " + String.valueOf(aVar) + ", but actual type is " + String.valueOf(aVarI));
        }

        private static b c(FlagValue.ConstrainedValue constrainedValue) {
            FlagValue.ConstrainedValue.b bVarI = constrainedValue.i();
            switch (a.a[bVarI.ordinal()]) {
                case 1:
                    return new b(constrainedValue.c());
                case 2:
                    return new b(constrainedValue.f());
                case 3:
                    return new b(constrainedValue.e());
                case 4:
                    return new b(constrainedValue.h());
                case 5:
                    return new b(constrainedValue.d());
                case 6:
                    return null;
                default:
                    throw new IllegalArgumentException("Flag value uses unknown value type " + String.valueOf(bVarI));
            }
        }

        private static boolean j(int[] iArr, int[] iArr2) {
            int i = 0;
            while (i < Math.max(iArr.length, iArr2.length)) {
                int i2 = i < iArr.length ? iArr[i] : 0;
                int i3 = i < iArr2.length ? iArr2[i] : 0;
                if (i2 > i3) {
                    return true;
                }
                if (i2 < i3) {
                    return false;
                }
                i++;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b k(FlagValue flagValue, String str, int[] iArr, boolean z) {
            for (FlagValue.ConstrainedValue constrainedValue : flagValue.b()) {
                if (z || constrainedValue.b()) {
                    if (!constrainedValue.j() || constrainedValue.getAppId().equals(str)) {
                        if (!constrainedValue.k() || j(iArr, c.c(constrainedValue.g()))) {
                            return c(constrainedValue);
                        }
                    }
                }
            }
            return null;
        }

        public boolean d() {
            b(a.BOOL);
            return ((Boolean) this.a).booleanValue();
        }

        public j e() {
            b(a.BYTES);
            return (j) this.a;
        }

        public float f() {
            b(a.FLOAT);
            return ((Float) this.a).floatValue();
        }

        public long g() {
            b(a.INT);
            return ((Long) this.a).longValue();
        }

        public String h() {
            b(a.STRING);
            return (String) this.a;
        }

        public a i() {
            Object obj = this.a;
            if (obj instanceof Boolean) {
                return a.BOOL;
            }
            if (obj instanceof Long) {
                return a.INT;
            }
            if (obj instanceof Float) {
                return a.FLOAT;
            }
            if (obj instanceof String) {
                return a.STRING;
            }
            if (obj instanceof j) {
                return a.BYTES;
            }
            throw new IllegalStateException("Unexpected flag value type: " + this.a.getClass().getName());
        }

        public String toString() {
            return this.a.toString();
        }

        public b(long j) {
            this.a = Long.valueOf(j);
        }

        public b(float f) {
            this.a = Float.valueOf(f);
        }

        public b(String str) {
            this.a = str;
        }

        public b(j jVar) {
            this.a = jVar;
        }
    }
}
