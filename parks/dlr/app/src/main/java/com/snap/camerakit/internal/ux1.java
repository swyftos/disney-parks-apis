package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ux1 extends kd5 {
    public static final Logger A = Logger.getLogger(ux1.class.getName());
    public static final long B = TimeUnit.MINUTES.toMillis(30);
    public static final long C = TimeUnit.SECONDS.toMillis(1);
    public static final gk1 D = new gk1(hi2.p);
    public static final hw1 E = hw1.d;
    public static final j0 F = j0.b;
    public static final Pattern G = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    public static final Method H;
    public vi1 a;
    public final gk1 b;
    public final ArrayList c;
    public final gy0 d;
    public final ArrayList e;
    public final String f;
    public String g;
    public String h;
    public final String i;
    public final hw1 j;
    public final j0 k;
    public long l;
    public final int m;
    public final int n;
    public final long o;
    public final long p;
    public boolean q;
    public final lh r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final nb y;
    public final w1 z;

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e) {
            A.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            declaredMethod = null;
        } catch (NoSuchMethodException e2) {
            A.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        }
        H = declaredMethod;
    }

    public ux1(String str, nb nbVar, w1 w1Var) {
        gy0 gy0Var;
        gk1 gk1Var = D;
        this.a = gk1Var;
        this.b = gk1Var;
        this.c = new ArrayList();
        synchronized (gy0.class) {
            if (gy0.e == null) {
                ArrayList arrayList = new ArrayList();
                try {
                    boolean z = v61.a;
                    arrayList.add(v61.class);
                } catch (ClassNotFoundException e) {
                    gy0.d.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e);
                }
                List<td0> listA = v34.a(td0.class, Collections.unmodifiableList(arrayList), td0.class.getClassLoader(), new do0());
                if (listA.isEmpty()) {
                    gy0.d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                gy0.e = new gy0();
                for (td0 td0Var : listA) {
                    gy0.d.fine("Service loader found " + td0Var);
                    gy0.e.c(td0Var);
                }
                gy0.e.b();
            }
            gy0Var = gy0.e;
        }
        this.d = gy0Var;
        this.e = new ArrayList();
        this.i = "pick_first";
        this.j = E;
        this.k = F;
        this.l = B;
        this.m = 5;
        this.n = 5;
        this.o = 16777216L;
        this.p = 1048576L;
        this.q = true;
        this.r = lh.e;
        this.s = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = true;
        this.x = true;
        new ArrayList();
        this.f = str;
        this.y = nbVar;
        this.z = w1Var;
        oc0.a();
    }

    public final m35 a() {
        SSLSocketFactory sSLSocketFactory;
        URI uri;
        String str;
        String str2;
        w60 w60Var = this.y.a;
        boolean z = w60Var.h != LongCompanionObject.MAX_VALUE;
        vi1 vi1Var = w60Var.c;
        vi1 vi1Var2 = w60Var.d;
        int i = gv5.b[w60Var.g.ordinal()];
        if (i == 1) {
            sSLSocketFactory = null;
        } else {
            if (i != 2) {
                throw new RuntimeException("Unknown negotiation type: " + w60Var.g);
            }
            try {
                if (w60Var.e == null) {
                    w60Var.e = SSLContext.getInstance("Default", zs0.d.a).getSocketFactory();
                }
                sSLSocketFactory = w60Var.e;
            } catch (GeneralSecurityException e) {
                throw new RuntimeException("TLS Provider failure", e);
            }
        }
        ow owVar = new ow(vi1Var, vi1Var2, sSLSocketFactory, w60Var.f, w60Var.k, z, w60Var.h, w60Var.i, w60Var.j, w60Var.l, w60Var.b);
        String str3 = this.f;
        gy0 gy0Var = this.d;
        Set setSingleton = Collections.singleton(InetSocketAddress.class);
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str3);
        } catch (URISyntaxException e2) {
            sb.append(e2.getMessage());
            uri = null;
        }
        td0 td0VarA = uri != null ? gy0Var.a(uri.getScheme()) : null;
        if (td0VarA == null && !G.matcher(str3).matches()) {
            try {
                synchronized (gy0Var) {
                    str2 = gy0Var.a;
                }
                uri = new URI(str2, Utils.Str.EMPTY_STRING, Constants.SEPARATOR + str3, null);
                td0VarA = gy0Var.a(uri.getScheme());
            } catch (URISyntaxException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        if (td0VarA == null) {
            if (sb.length() > 0) {
                str = " (" + ((Object) sb) + ")";
            } else {
                str = Utils.Str.EMPTY_STRING;
            }
            throw new IllegalArgumentException("Could not find a NameResolverProvider for " + str3 + str);
        }
        if (setSingleton == null || setSingleton.containsAll(Collections.singleton(InetSocketAddress.class))) {
            URI uri2 = (URI) gt0.a(uri, "targetUri");
            rc2 rc2Var = new rc2();
            gk1 gk1Var = new gk1(hi2.p);
            de1 de1Var = hi2.r;
            uri2.toString();
            return new sh2(new wn1(this, owVar, uri2, td0VarA, rc2Var, gk1Var, de1Var, c()));
        }
        throw new IllegalArgumentException("Address types of NameResolver '" + uri.getScheme() + "' for '" + str3 + "' not supported by transport");
    }

    public final kd5 b(TimeUnit timeUnit) {
        if (timeUnit.toDays(120L) >= 30) {
            this.l = -1L;
            return this;
        }
        this.l = Math.max(timeUnit.toMillis(120L), C);
        return this;
    }

    public final ArrayList c() {
        cc4 cc4Var;
        ArrayList arrayList = new ArrayList(this.c);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
        synchronized (bv.a()) {
        }
        cc4 cc4Var2 = null;
        if (this.t) {
            Method method = H;
            if (method != null) {
                try {
                    cc4Var = (cc4) method.invoke(null, Boolean.valueOf(this.u), Boolean.valueOf(this.v), Boolean.FALSE, Boolean.valueOf(this.w));
                } catch (IllegalAccessException e) {
                    A.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
                    cc4Var = null;
                } catch (InvocationTargetException e2) {
                    A.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                    cc4Var = null;
                }
            } else {
                cc4Var = null;
            }
            if (cc4Var != null) {
                arrayList.add(0, cc4Var);
            }
        }
        if (this.x) {
            try {
                cc4Var2 = (cc4) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
            } catch (ClassNotFoundException e3) {
                A.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            } catch (IllegalAccessException e4) {
                A.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            } catch (NoSuchMethodException e5) {
                A.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (InvocationTargetException e6) {
                A.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            }
            if (cc4Var2 != null) {
                arrayList.add(0, cc4Var2);
            }
        }
        return arrayList;
    }
}
