package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class hi2 {
    public static final Logger a = Logger.getLogger(hi2.class.getName());
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(om1.OK, om1.INVALID_ARGUMENT, om1.NOT_FOUND, om1.ALREADY_EXISTS, om1.FAILED_PRECONDITION, om1.ABORTED, om1.OUT_OF_RANGE, om1.DATA_LOSS));
    public static final mr c;
    public static final mr d;
    public static final sw0 e;
    public static final mr f;
    public static final sw0 g;
    public static final mr h;
    public static final mr i;
    public static final mr j;
    public static final mr k;
    public static final long l;
    public static final ci2 m;
    public static final bv0 n;
    public static final vj0 o;
    public static final ju0 p;
    public static final c41 q;
    public static final de1 r;

    static {
        Charset.forName("US-ASCII");
        c = new mr("grpc-timeout", new j82());
        xg xgVar = jg1.d;
        d = new mr("grpc-encoding", xgVar);
        e = yq1.a("grpc-accept-encoding", new jo1());
        f = new mr("content-encoding", xgVar);
        g = yq1.a("accept-encoding", new jo1());
        h = new mr("content-length", xgVar);
        i = new mr("content-type", xgVar);
        j = new mr("te", xgVar);
        k = new mr("user-agent", xgVar);
        b30.c.getClass();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        m = new ci2();
        n = new bv0("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        o = new vj0();
        p = new ju0();
        q = new c41();
        r = new de1();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    public static lg2 a(int i2) {
        om1 om1Var;
        if ((i2 >= 100 && i2 < 200) || i2 == 400) {
            om1Var = om1.INTERNAL;
        } else if (i2 == 401) {
            om1Var = om1.UNAUTHENTICATED;
        } else if (i2 == 403) {
            om1Var = om1.PERMISSION_DENIED;
        } else if (i2 == 404) {
            om1Var = om1.UNIMPLEMENTED;
        } else if (i2 == 429) {
            om1Var = om1.UNAVAILABLE;
        } else if (i2 != 431) {
            switch (i2) {
                case n36.ARES_SESSION_TERMINATED_FIELD_NUMBER /* 502 */:
                case n36.ARES_PURCHASE_COMPLETE_FIELD_NUMBER /* 503 */:
                case n36.ARES_PRODUCT_VIEW_TIME_FIELD_NUMBER /* 504 */:
                    om1Var = om1.UNAVAILABLE;
                    break;
                default:
                    om1Var = om1.UNKNOWN;
                    break;
            }
        } else {
            om1Var = om1.INTERNAL;
        }
        return om1Var.a().e("HTTP status code " + i2);
    }

    public static lg2 b(lg2 lg2Var) {
        if (lg2Var == null) {
            throw new IllegalArgumentException();
        }
        if (!b.contains(lg2Var.a)) {
            return lg2Var;
        }
        return lg2.n.e("Inappropriate status code from control plane: " + lg2Var.a + Constants.SINGLE_SPACE + lg2Var.b).b(lg2Var.c);
    }

    public static oy4 c(wv3 wv3Var, boolean z) {
        hh5 hh5Var;
        o31 o31Var = wv3Var.a;
        if (o31Var != null) {
            gt0.f("Subchannel is not started", o31Var.g);
            x20 x20Var = o31Var.f;
            hh5Var = x20Var.w;
            if (hh5Var == null) {
                hj4 hj4Var = x20Var.l;
                hj4Var.b.add((Runnable) gt0.a(new i53(x20Var), "runnable is null"));
                hj4Var.a();
                hh5Var = null;
            }
        } else {
            hh5Var = null;
        }
        if (hh5Var != null) {
            return hh5Var;
        }
        if (!wv3Var.b.f()) {
            if (wv3Var.c) {
                return new ij1(b(wv3Var.b), ug3.DROPPED);
            }
            if (!z) {
                return new ij1(b(wv3Var.b), ug3.PROCESSED);
            }
        }
        return null;
    }

    public static URI d(String str) {
        String str2;
        gt0.a(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e2) {
                e = e2;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e3) {
            e = e3;
            str2 = str;
        }
    }

    public static void e(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e2) {
            a.log(Level.WARNING, "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static boolean f(String str, boolean z) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z) {
            return wc1.a(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !wc1.a(strTrim) && Boolean.parseBoolean(strTrim);
    }

    public static d24[] g(v41 v41Var, int i2, boolean z) {
        List list = v41Var.f;
        int size = list.size();
        d24[] d24VarArr = new d24[size + 1];
        v41 v41Var2 = v41.j;
        for (int i3 = 0; i3 < list.size(); i3++) {
            d24VarArr[i3] = ((ei) list.get(i3)).a;
        }
        d24VarArr[size] = o;
        return d24VarArr;
    }

    public static ae5 h(String str) {
        yn5 yn5Var = new yn5();
        yn5Var.b = Boolean.TRUE;
        yn5 yn5VarA = yn5Var.a(str);
        String str2 = yn5VarA.a;
        return new ae5(Executors.defaultThreadFactory(), str2, str2 != null ? new AtomicLong(0L) : null, yn5VarA.b);
    }
}
