package com.threatmetrix.TrustDefender;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import com.threatmetrix.TrustDefender.xxxxkk.kkxxxk;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mkmmmm implements kxkxkx.kkxxkx {

    /* JADX INFO: renamed from: b041704170417З04170417, reason: contains not printable characters */
    public static int f2159b04170417041704170417 = 1;

    /* JADX INFO: renamed from: b0417ЗЗ041704170417, reason: contains not printable characters */
    public static int f2160b0417041704170417 = 0;

    /* JADX INFO: renamed from: bЗ04170417З04170417, reason: contains not printable characters */
    public static int f2161b0417041704170417 = 83;

    /* JADX INFO: renamed from: bЗЗЗ041704170417, reason: contains not printable characters */
    public static int f2162b041704170417 = 2;

    /* JADX INFO: renamed from: bЗЗЗ0417З0417, reason: contains not printable characters */
    private static final String f2163b04170417;

    /* JADX INFO: renamed from: b04170417З0417З0417, reason: contains not printable characters */
    private kxkxkx.xkxxkx f2165b0417041704170417;

    /* JADX INFO: renamed from: b0417З04170417З0417, reason: contains not printable characters */
    private Context f2167b0417041704170417;

    /* JADX INFO: renamed from: b0417ЗЗ0417З0417, reason: contains not printable characters */
    private gddggg f2169b041704170417;

    /* JADX INFO: renamed from: bЗ0417З0417З0417, reason: contains not printable characters */
    private dddggg f2172b041704170417;

    /* JADX INFO: renamed from: bЗЗ04170417З0417, reason: contains not printable characters */
    private HandlerThread f2174b041704170417 = null;

    /* JADX INFO: renamed from: bЗ041704170417З0417, reason: contains not printable characters */
    private volatile boolean f2171b0417041704170417 = false;

    /* JADX INFO: renamed from: b0417041704170417З0417, reason: contains not printable characters */
    private final int f2164b04170417041704170417 = -1;

    /* JADX INFO: renamed from: bЗЗЗЗ04170417, reason: contains not printable characters */
    private final int f2176b04170417 = 0;

    /* JADX INFO: renamed from: b0417ЗЗЗ04170417, reason: contains not printable characters */
    private final int f2170b041704170417 = 1;

    /* JADX INFO: renamed from: bЗ0417ЗЗ04170417, reason: contains not printable characters */
    private final int f2173b041704170417 = 2;

    /* JADX INFO: renamed from: b04170417ЗЗ04170417, reason: contains not printable characters */
    private final int f2166b0417041704170417 = 3;

    /* JADX INFO: renamed from: bЗЗ0417З04170417, reason: contains not printable characters */
    private final int f2175b041704170417 = 4;

    /* JADX INFO: renamed from: b0417З0417З04170417, reason: contains not printable characters */
    private final AtomicInteger f2168b0417041704170417 = new AtomicInteger(0);

    public private class dggggg implements InvocationHandler {

        /* JADX INFO: renamed from: b04170417З041704170417, reason: contains not printable characters */
        public static int f2177b04170417041704170417 = 0;

        /* JADX INFO: renamed from: b0417З0417041704170417, reason: contains not printable characters */
        public static int f2178b04170417041704170417 = 2;

        /* JADX INFO: renamed from: bЗЗ0417041704170417, reason: contains not printable characters */
        public static int f2179b0417041704170417 = 1;

        private dggggg() {
        }

        /* JADX INFO: renamed from: b042FЯ042F042F042F042F042F, reason: contains not printable characters */
        public static int m1964b042F042F042F042F042F042F() {
            return 24;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Exception {
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u001eڅmrs\u0005ڊڋڌtyz\fڑ", (char) 189, (char) 4);
            Class cls = Character.TYPE;
            try {
                if (!((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "mmLpedxnuuKqkysrr", '~', (char) 1)).equals(method.getName())) {
                    return kxkxkx.m1801b0428042804280428(this, method, objArr);
                }
                if (mkmmmm.m1953b044B(mkmmmm.this) && objArr != null && objArr.length > 0) {
                    Location location = (Location) objArr[0];
                    gddggg gddgggVarM1956b044B = mkmmmm.m1956b044B(mkmmmm.this);
                    if (((m1964b042F042F042F042F042F042F() + f2179b0417041704170417) * m1964b042F042F042F042F042F042F()) % f2178b04170417041704170417 != f2177b04170417041704170417) {
                        f2177b04170417041704170417 = m1964b042F042F042F042F042F042F();
                    }
                    gddgggVarM1956b044B.onLocationChanged(location);
                }
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    public private class gdgggg implements InvocationHandler {

        /* JADX INFO: renamed from: b04120412ВВВВ, reason: contains not printable characters */
        public static int f2181b04120412 = 1;

        /* JADX INFO: renamed from: bВ0412ВВВВ, reason: contains not printable characters */
        public static int f2182b0412 = 99;

        /* JADX INFO: renamed from: bВВ0412ВВВ, reason: contains not printable characters */
        public static int f2183b0412 = 2;

        /* JADX INFO: renamed from: bЗ04170417041704170417, reason: contains not printable characters */
        public final boolean f2185b04170417041704170417;

        public gdgggg(boolean z) {
            this.f2185b04170417041704170417 = z;
        }

        /* JADX INFO: renamed from: bЯ042F042F042F042F042F042F, reason: contains not printable characters */
        public static int m1965b042F042F042F042F042F042F() {
            return 41;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
        
            throw null;
         */
        @Override // java.lang.reflect.InvocationHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object invoke(Object obj, Method method, Object[] objArr) throws Exception {
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("Oйи\u001a\u001d\u001c+гв\u0014\u0017\u0016%Э", (char) 19, (char) 2);
            Class cls = Character.TYPE;
            try {
                if (!((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\f\fp\u0005\u0014\u0017\u000f\u0018", (char) 129, (char) 153, (char) 3)).equals(method.getName())) {
                    return kxkxkx.m1801b0428042804280428(this, method, objArr);
                }
                if (objArr != null && objArr.length > 0) {
                    boolean zM1802b0428042804280428 = kxkxkx.m1802b0428042804280428(objArr[0]);
                    int i = f2182b0412;
                    if ((i * (f2181b04120412 + i)) % f2183b0412 != 0) {
                        f2182b0412 = m1965b042F042F042F042F042F042F();
                        f2181b04120412 = 72;
                    }
                    if (zM1802b0428042804280428) {
                        mkmmmm.m1949b044B044B(mkmmmm.this, this.f2185b04170417041704170417);
                        try {
                            try {
                                throw null;
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            throw null;
                        }
                    } else {
                        mkmmmm.m1957b044B(mkmmmm.this, this.f2185b04170417041704170417);
                    }
                }
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    static {
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(mkmmmm.class);
        int i = f2161b0417041704170417;
        int i2 = f2159b04170417041704170417;
        if (((i + i2) * i) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = m1951b044B044B();
        }
        if ((i * (i2 + i)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = 36;
            f2160b0417041704170417 = 97;
        }
        f2163b04170417 = strM1514b041D041D041D;
    }

    /* JADX INFO: renamed from: b044B044B044B044Bыыы, reason: contains not printable characters */
    private void m1946b044B044B044B044B() throws Exception {
        if (m1954b044B044B044B() && this.f2168b0417041704170417.compareAndSet(3, 4)) {
            int i = f2161b0417041704170417;
            int i2 = f2159b04170417041704170417 + i;
            if (((m1955b044B044B() + i) * i) % f2162b041704170417 != 0) {
                f2161b0417041704170417 = m1951b044B044B();
                f2160b0417041704170417 = m1951b044B044B();
            }
            if ((i2 * i) % f2162b041704170417 != f2160b0417041704170417) {
                f2161b0417041704170417 = m1951b044B044B();
                f2160b0417041704170417 = 63;
            }
            this.f2165b0417041704170417.m1810b0428042804280428(new gdgggg(false));
        }
    }

    /* JADX INFO: renamed from: b044B044B044Bыыыы, reason: contains not printable characters */
    public static int m1947b044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: b044B044Bы044Bыыы, reason: contains not printable characters */
    private void m1948b044B044B044B(boolean z) {
        int i;
        int i2;
        int i3 = f2161b0417041704170417;
        if (((f2159b04170417041704170417 + i3) * i3) % f2162b041704170417 != f2160b0417041704170417) {
            int iM1951b044B044B = m1951b044B044B();
            if ((iM1951b044B044B * (f2159b04170417041704170417 + iM1951b044B044B)) % f2162b041704170417 != 0) {
                f2161b0417041704170417 = 34;
                f2160b0417041704170417 = 56;
            }
            f2161b0417041704170417 = 85;
            f2160b0417041704170417 = m1951b044B044B();
        }
        if (m1954b044B044B044B()) {
            AtomicInteger atomicInteger = this.f2168b0417041704170417;
            if (z) {
                i = 2;
                i2 = 1;
            } else {
                i = 4;
                i2 = 3;
            }
            atomicInteger.compareAndSet(i, i2);
        }
    }

    /* JADX INFO: renamed from: b044B044Bыыыыы, reason: contains not printable characters */
    public static /* synthetic */ void m1949b044B044B(mkmmmm mkmmmmVar, boolean z) throws Exception {
        int i = f2161b0417041704170417;
        int i2 = f2159b04170417041704170417;
        int i3 = f2162b041704170417;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f2160b0417041704170417;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f2161b0417041704170417 = m1951b044B044B();
                f2160b0417041704170417 = m1951b044B044B();
            }
            f2161b0417041704170417 = 45;
            f2160b0417041704170417 = m1951b044B044B();
        }
        mkmmmmVar.m1959b044B(z);
    }

    /* JADX INFO: renamed from: b044Bы044Bыыыы, reason: contains not printable characters */
    private void m1950b044B044B() throws Exception {
        boolean z = this.f2171b0417041704170417;
        int i = f2161b0417041704170417;
        if ((i * (f2159b04170417041704170417 + i)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 81;
        }
        if (!z) {
            m1952b044B044B();
            return;
        }
        m1946b044B044B044B044B();
        int i2 = f2161b0417041704170417;
        if ((i2 * (f2159b04170417041704170417 + i2)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 9;
        }
    }

    /* JADX INFO: renamed from: b044Bыы044Bыыы, reason: contains not printable characters */
    public static int m1951b044B044B() {
        return 90;
    }

    /* JADX INFO: renamed from: b044Bыыы044Bыы, reason: contains not printable characters */
    private void m1952b044B044B() throws Exception {
        if (m1954b044B044B044B()) {
            xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(this.f2167b0417041704170417);
            if (((m1951b044B044B() + f2159b04170417041704170417) * m1951b044B044B()) % f2162b041704170417 != f2160b0417041704170417) {
                f2161b0417041704170417 = 34;
                f2160b0417041704170417 = 12;
            }
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("<Ц\b\u000b\n\u0019СРП\u0001\u0004\u0003\u0012К", (char) 186, (char) 148, (char) 1);
            Class cls = Character.TYPE;
            try {
                boolean zM2143b041E041E = kkxxxkVar.m2143b041E041E((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "NZO\\XQK\u0014UIUOJSRGLJ\t\u001b\u001c\u001b\u001c)(3\u0019\u001b\u001f\u0015.\u001a\u001c\u000f\f\u001e\u0012\u0017\u0015", (char) 218, (char) 3), this.f2167b0417041704170417.getPackageName());
                try {
                    boolean zM2143b041E041E2 = kkxxxkVar.m2143b041E041E((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("m˚9<;J˕˔˓254Cˎ", (char) 220, (char) 150, (char) 2), String.class, cls, cls).invoke(null, "CODQMF@\tJ>JD?HG<A?}\u0010\u0011\u0010\u0011\u001e\u001d(\u000b\u0016\u0007\u0017\u0017\b!\r\u000f\u0002~\u0011\u0005\n\b", (char) 30, (char) 2), this.f2167b0417041704170417.getPackageName());
                    if ((zM2143b041E041E || zM2143b041E041E2) && this.f2168b0417041704170417.compareAndSet(1, 2)) {
                        this.f2165b0417041704170417.m1813b042804280428(new gdgggg(true), this.f2174b041704170417.getLooper());
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            } catch (Exception e4) {
                throw e4;
            }
        }
    }

    /* JADX INFO: renamed from: b044Bыыыыыы, reason: contains not printable characters */
    public static /* synthetic */ boolean m1953b044B(mkmmmm mkmmmmVar) {
        boolean zM1954b044B044B044B = mkmmmmVar.m1954b044B044B044B();
        if (((f2161b0417041704170417 + m1955b044B044B()) * f2161b0417041704170417) % f2162b041704170417 != f2160b0417041704170417) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 49;
        }
        return zM1954b044B044B044B;
    }

    /* JADX INFO: renamed from: bы044B044B044Bыыы, reason: contains not printable characters */
    private boolean m1954b044B044B044B() {
        try {
            throw null;
        } catch (Exception unused) {
            f2161b0417041704170417 = 31;
            if (this.f2165b0417041704170417 != null) {
                if (((f2159b04170417041704170417 + 31) * 31) % m1958b044B() != f2160b0417041704170417) {
                    f2161b0417041704170417 = 27;
                    f2160b0417041704170417 = 34;
                }
                if (this.f2169b041704170417 != null && this.f2172b041704170417 != null) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: bы044B044Bыыыы, reason: contains not printable characters */
    public static int m1955b044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044Bыыыыы, reason: contains not printable characters */
    public static /* synthetic */ gddggg m1956b044B(mkmmmm mkmmmmVar) {
        int i = f2161b0417041704170417;
        if ((i * (f2159b04170417041704170417 + i)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 18;
        }
        return mkmmmmVar.f2169b041704170417;
    }

    /* JADX INFO: renamed from: bыы044Bыыыы, reason: contains not printable characters */
    public static /* synthetic */ void m1957b044B(mkmmmm mkmmmmVar, boolean z) {
        int i = f2161b0417041704170417;
        if (((f2159b04170417041704170417 + i) * i) % f2162b041704170417 != f2160b0417041704170417) {
            f2161b0417041704170417 = 5;
            f2160b0417041704170417 = m1951b044B044B();
        }
        mkmmmmVar.m1948b044B044B044B(z);
        int i2 = f2161b0417041704170417;
        if ((i2 * (f2159b04170417041704170417 + i2)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 19;
        }
    }

    /* JADX INFO: renamed from: bыыы044Bыыы, reason: contains not printable characters */
    public static int m1958b044B() {
        return 2;
    }

    /* JADX INFO: renamed from: bыыыы044Bыы, reason: contains not printable characters */
    private void m1959b044B(boolean z) throws Exception {
        if (m1954b044B044B044B()) {
            int i = 1;
            if (!z) {
                this.f2168b0417041704170417.compareAndSet(4, 1);
            } else if (this.f2168b0417041704170417.compareAndSet(2, 3)) {
                try {
                    throw null;
                } catch (Exception unused) {
                    f2161b0417041704170417 = 61;
                    while (true) {
                        try {
                            i /= 0;
                        } catch (Exception unused2) {
                            f2161b0417041704170417 = 56;
                            int i2 = f2161b0417041704170417;
                            if ((i2 * (f2159b04170417041704170417 + i2)) % f2162b041704170417 != 0) {
                                f2161b0417041704170417 = 91;
                                f2160b0417041704170417 = m1951b044B044B();
                            }
                            while (true) {
                                try {
                                    i /= 0;
                                } catch (Exception unused3) {
                                    f2161b0417041704170417 = 35;
                                    this.f2172b041704170417.m1217b044B044B044B044B044B();
                                }
                            }
                        }
                    }
                }
            }
            m1950b044B044B();
        }
    }

    /* JADX INFO: renamed from: b044Bы044B044Bыыы, reason: contains not printable characters */
    public boolean m1960b044B044B044B() {
        int i = this.f2168b0417041704170417.get();
        int i2 = f2161b0417041704170417;
        if ((i2 * (f2159b04170417041704170417 + i2)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = 27;
            f2160b0417041704170417 = 0;
        }
        return i > 0;
    }

    /* JADX INFO: renamed from: bы044Bы044Bыыы, reason: contains not printable characters */
    public void m1961b044B044B() throws Exception {
        if (this.f2165b0417041704170417 != null) {
            this.f2168b0417041704170417.set(-1);
            if (((m1951b044B044B() + f2159b04170417041704170417) * m1951b044B044B()) % f2162b041704170417 != f2160b0417041704170417) {
                f2161b0417041704170417 = m1951b044B044B();
                f2160b0417041704170417 = m1951b044B044B();
            }
            this.f2165b0417041704170417.m1812b042804280428();
            int i = f2161b0417041704170417;
            if ((i * (m1955b044B044B() + i)) % f2162b041704170417 != 0) {
                f2161b0417041704170417 = 81;
                f2160b0417041704170417 = m1951b044B044B();
            }
            this.f2165b0417041704170417 = null;
        }
    }

    /* JADX INFO: renamed from: bы044Bыы044Bыы, reason: contains not printable characters */
    public void m1962b044B044B(boolean z) throws Exception {
        this.f2171b0417041704170417 = z;
        m1950b044B044B();
        int i = f2161b0417041704170417;
        if ((i * (f2159b04170417041704170417 + i)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = m1951b044B044B();
        }
        int i2 = 3;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                f2161b0417041704170417 = m1951b044B044B();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: bыы044B044Bыыы, reason: contains not printable characters */
    public boolean m1963b044B044B(Context context, long j, long j2, int i, gddggg gddgggVar, dddggg dddgggVar, HandlerThread handlerThread) throws Exception {
        if (context == null) {
            String str = f2163b04170417;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0010ϺϹZ]\\kϴϳTWVeϮ", ')', (char) 5);
            Class cls = Character.TYPE;
            try {
                kkmkkk.wtf(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\"JBCw<IIPBVS", (char) 148, (char) 189, (char) 3));
                return false;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        this.f2172b041704170417 = dddgggVar;
        this.f2169b041704170417 = gddgggVar;
        int i2 = f2161b0417041704170417;
        if ((i2 * (f2159b04170417041704170417 + i2)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2159b04170417041704170417 = 63;
        }
        this.f2174b041704170417 = handlerThread;
        this.f2167b0417041704170417 = context;
        this.f2168b0417041704170417.set(0);
        int i3 = f2161b0417041704170417;
        if ((i3 * (f2159b04170417041704170417 + i3)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = 34;
            f2159b04170417041704170417 = 41;
        }
        kxkxkx.xkxxkx xkxxkxVarM1794b04280428042804280428 = kxkxkx.m1794b04280428042804280428(context, j, j2, i, this, new dggggg(), new dggggg(), new Handler(handlerThread.getLooper()));
        this.f2165b0417041704170417 = xkxxkxVarM1794b04280428042804280428;
        return xkxxkxVarM1794b04280428042804280428 != null;
    }

    @Override // com.threatmetrix.TrustDefender.kxkxkx.kkxxkx
    public void onConnectionFailed() {
        AtomicInteger atomicInteger = this.f2168b0417041704170417;
        int iM1951b044B044B = m1951b044B044B();
        if ((iM1951b044B044B * (f2159b04170417041704170417 + iM1951b044B044B)) % f2162b041704170417 != 0) {
            f2161b0417041704170417 = m1951b044B044B();
            f2160b0417041704170417 = 78;
        }
        atomicInteger.set(-1);
        int i = f2161b0417041704170417;
        if (((f2159b04170417041704170417 + i) * i) % f2162b041704170417 != f2160b0417041704170417) {
            f2161b0417041704170417 = 26;
            f2160b0417041704170417 = m1951b044B044B();
        }
    }

    @Override // com.threatmetrix.TrustDefender.kxkxkx.kkxxkx
    public void onServiceConnected() throws Exception {
        int i = 0;
        while (true) {
            int iM1951b044B044B = m1951b044B044B();
            if ((iM1951b044B044B * (f2159b04170417041704170417 + iM1951b044B044B)) % f2162b041704170417 != 0) {
                f2161b0417041704170417 = m1951b044B044B();
                f2160b0417041704170417 = m1951b044B044B();
            }
            try {
                i /= 0;
            } catch (Exception unused) {
                f2161b0417041704170417 = m1951b044B044B();
                if (this.f2168b0417041704170417.compareAndSet(0, 1)) {
                    m1950b044B044B();
                    return;
                }
                return;
            }
        }
    }
}
