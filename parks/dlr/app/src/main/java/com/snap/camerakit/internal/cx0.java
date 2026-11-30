package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx0 extends t30 {
    public static final Logger s = Logger.getLogger(cx0.class.getName());
    public static final Set t = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
    public static final boolean u;
    public static final boolean v;
    public static final boolean w;
    public static String x;
    public final eo1 a;
    public final Random b = new Random();
    public volatile yr c = yr.INSTANCE;
    public final AtomicReference d = new AtomicReference();
    public final String e;
    public final String f;
    public final int g;
    public final ju0 h;
    public final long i;
    public final hj4 j;
    public final si4 k;
    public boolean l;
    public boolean m;
    public Executor n;
    public final boolean o;
    public final hr3 p;
    public boolean q;
    public si r;

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        u = Boolean.parseBoolean(property);
        v = Boolean.parseBoolean(property2);
        w = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    Class.forName("com.snap.camerakit.internal.rx0", true, cx0.class.getClassLoader()).asSubclass(vm0.class).getConstructor(null).newInstance(null).getClass();
                    throw new ClassCastException();
                } catch (Exception e) {
                    s.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                s.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            s.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            s.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    public cx0(String str, wb6 wb6Var, ju0 ju0Var, si4 si4Var, boolean z) {
        gt0.a(wb6Var, "args");
        this.h = ju0Var;
        URI uriCreate = URI.create("//".concat((String) gt0.a(str, "name")));
        gt0.e(str, "Invalid DNS name: %s", uriCreate.getHost() != null);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            throw new NullPointerException(yv3.a("nameUri (%s) doesn't have an authority", uriCreate));
        }
        this.e = authority;
        this.f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.g = wb6Var.a;
        } else {
            this.g = uriCreate.getPort();
        }
        this.a = (eo1) gt0.a(wb6Var.b, "proxyDetector");
        long nanos = 0;
        if (!z) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j = 30;
            if (property != null) {
                try {
                    j = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
        }
        this.i = nanos;
        this.k = si4Var;
        this.j = (hj4) gt0.a(wb6Var.c, "syncContext");
        r72 r72Var = wb6Var.g;
        this.n = r72Var;
        this.o = r72Var == null;
        this.p = (hr3) gt0.a(wb6Var.d, "serviceConfigParser");
    }

    public static ArrayList e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.startsWith("grpc_config=")) {
                String strSubstring = str.substring(12);
                Logger logger = m14.a;
                yx4 yx4Var = new yx4(new StringReader(strSubstring));
                try {
                    Object objA = m14.a(yx4Var);
                    try {
                        yx4Var.close();
                    } catch (IOException e) {
                        m14.a.log(Level.WARNING, "Failed to close", (Throwable) e);
                    }
                    if (!(objA instanceof List)) {
                        throw new ClassCastException("wrong type " + objA);
                    }
                    List list2 = (List) objA;
                    boolean z = l30.b;
                    for (int i = 0; i < list2.size(); i++) {
                        if (!(list2.get(i) instanceof Map)) {
                            throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list2.get(i), Integer.valueOf(i), list2));
                        }
                    }
                    arrayList.addAll(list2);
                } catch (Throwable th) {
                    try {
                        yx4Var.close();
                    } catch (IOException e2) {
                        m14.a.log(Level.WARNING, "Failed to close", (Throwable) e2);
                    }
                    throw th;
                }
            } else {
                s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    public static Map f(Map map, Random random, String str) {
        for (Map.Entry entry : map.entrySet()) {
            vq5.a(entry, "Bad key: %s", t.contains(entry.getKey()));
        }
        List listC = l30.c("clientLanguage", map);
        if (listC == null) {
            listC = null;
        } else {
            for (int i = 0; i < listC.size(); i++) {
                if (!(listC.get(i) instanceof String)) {
                    throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listC.get(i), Integer.valueOf(i), listC));
                }
            }
        }
        if (listC != null && !listC.isEmpty()) {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase((String) it.next())) {
                }
            }
            return null;
        }
        Double d = l30.d("percentage", map);
        if (d != null) {
            int iIntValue = d.intValue();
            vq5.a(d, "Bad percentage: %s", iIntValue >= 0 && iIntValue <= 100);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List listC2 = l30.c("clientHostname", map);
        if (listC2 == null) {
            listC2 = null;
        } else {
            for (int i2 = 0; i2 < listC2.size(); i2++) {
                if (!(listC2.get(i2) instanceof String)) {
                    throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listC2.get(i2), Integer.valueOf(i2), listC2));
                }
            }
        }
        if (listC2 != null && !listC2.isEmpty()) {
            Iterator it2 = listC2.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(str)) {
                }
            }
            return null;
        }
        Map mapF = l30.f("serviceConfig", map);
        if (mapF != null) {
            return mapF;
        }
        throw new hh(String.format("key '%s' missing in '%s'", map, "serviceConfig"));
    }

    @Override // com.snap.camerakit.internal.t30
    public final String a() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.t30
    public final void b(si siVar) {
        gt0.f("already started", this.r == null);
        if (this.o) {
            this.n = (Executor) aa1.a(this.h);
        }
        this.r = siVar;
        h();
    }

    @Override // com.snap.camerakit.internal.t30
    public final void c() {
        gt0.f("not started", this.r != null);
        h();
    }

    @Override // com.snap.camerakit.internal.t30
    public final void d() {
        if (this.m) {
            return;
        }
        this.m = true;
        Executor executor = this.n;
        if (executor == null || !this.o) {
            return;
        }
        aa1.b(this.h, executor);
        this.n = null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public final kh g() {
        o8 o8Var;
        o8 o8Var2;
        List listB;
        o8 o8Var3;
        kh khVar = new kh();
        try {
            khVar.b = i();
            if (!w) {
                return khVar;
            }
            List list = Collections.EMPTY_LIST;
            boolean z = u;
            boolean z2 = v;
            String str = this.f;
            if (!z) {
                z2 = false;
            } else if (!"localhost".equalsIgnoreCase(str)) {
                if (str.contains(":")) {
                    z2 = false;
                } else {
                    boolean z3 = true;
                    for (int i = 0; i < str.length(); i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '.') {
                            z3 &= cCharAt >= '0' && cCharAt <= '9';
                        }
                    }
                    z2 = !z3;
                }
            }
            if (z2 && this.d.get() != null) {
                throw new ClassCastException();
            }
            o8 o8Var4 = null;
            Object obj = null;
            o8Var4 = null;
            if (list.isEmpty()) {
                s.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.f});
            } else {
                Random random = this.b;
                if (x == null) {
                    try {
                        x = InetAddress.getLocalHost().getHostName();
                    } catch (UnknownHostException e) {
                        throw new RuntimeException(e);
                    }
                }
                String str2 = x;
                try {
                    Iterator it = e(list).iterator();
                    Map mapF = null;
                    while (it.hasNext()) {
                        try {
                            mapF = f((Map) it.next(), random, str2);
                            if (mapF != null) {
                                break;
                            }
                        } catch (RuntimeException e2) {
                            o8Var = new o8(lg2.g.e("failed to pick service config choice").b(e2));
                        }
                    }
                    o8Var = mapF == null ? null : new o8(mapF);
                } catch (IOException | RuntimeException e3) {
                    o8Var = new o8(lg2.g.e("failed to parse TXT records").b(e3));
                }
                if (o8Var != null) {
                    lg2 lg2Var = o8Var.a;
                    if (lg2Var != null) {
                        o8Var4 = new o8(lg2Var);
                    } else {
                        Map map = (Map) o8Var.b;
                        hr3 hr3Var = this.p;
                        hr3Var.getClass();
                        try {
                            pm1 pm1Var = hr3Var.d;
                            pm1Var.getClass();
                            if (map != null) {
                                try {
                                    listB = x73.b(x73.c(map));
                                } catch (RuntimeException e4) {
                                    o8Var3 = new o8(lg2.g.e("can't parse load balancer configuration").b(e4));
                                }
                            } else {
                                listB = null;
                            }
                            o8Var3 = (listB == null || listB.isEmpty()) ? null : x73.a(listB, pm1Var.a);
                            if (o8Var3 != null) {
                                lg2 lg2Var2 = o8Var3.a;
                                if (lg2Var2 != null) {
                                    o8Var4 = new o8(lg2Var2);
                                } else {
                                    obj = o8Var3.b;
                                }
                            }
                            o8Var2 = new o8(dk4.b(map, hr3Var.a, hr3Var.b, hr3Var.c, obj));
                        } catch (RuntimeException e5) {
                            o8Var2 = new o8(lg2.g.e("failed to parse service config").b(e5));
                        }
                        o8Var4 = o8Var2;
                    }
                }
            }
            khVar.c = o8Var4;
            return khVar;
        } catch (Exception e6) {
            khVar.a = lg2.o.e("Unable to resolve host " + this.f).b(e6);
            return khVar;
        }
    }

    public final void h() {
        if (this.q || this.m) {
            return;
        }
        if (this.l) {
            long j = this.i;
            if (j != 0) {
                if (j <= 0) {
                    return;
                }
                si4 si4Var = this.k;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (timeUnit.convert(si4Var.a(), timeUnit) <= this.i) {
                    return;
                }
            }
        }
        this.q = true;
        this.n.execute(new nc0(this, this.r));
    }

    public final List i() {
        try {
            try {
                yr yrVar = this.c;
                String str = this.f;
                yrVar.getClass();
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
                ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new q12(new InetSocketAddress((InetAddress) it.next(), this.g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e) {
                yo.b(e);
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                s.log(Level.FINE, "Address resolution failure", (Throwable) null);
            }
            throw th;
        }
    }
}
