package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes31.dex */
public abstract class mz3 {
    public static final mr a;
    public static final mr b;
    public static final mr c;
    public static final mr d;
    public static final mr e;
    public static final mr f;
    public static final mr g;
    public static final mr h;
    public static final jg1 i;

    static {
        xg xgVar = jg1.d;
        BitSet bitSet = hm0.d;
        a = new mr("X-Snap-Client-Timezone", xgVar);
        b = new mr("SC-LCA-1", xgVar);
        c = new mr("Accept-Language", xgVar);
        d = new mr("X-Snap-Route-Tag", xgVar);
        e = new mr(Constants.AUTHORIZATION, xgVar);
        f = new mr("x-snap-evh", xgVar);
        g = new mr("X-Request-ID", xgVar);
        h = new mr("Cache-Control", xgVar);
        i = new jg1();
    }

    public static final n10 b(String str, i42 i42Var, gi4 gi4Var) {
        vc0.j(str, "acceptLanguageHeaderValue");
        vc0.j(i42Var, "applicationInfo");
        return new n10(i42Var, str, gi4Var, new et4(ob0.b));
    }

    public static final w51 c(ev3 ev3Var) {
        return new w51(ev3Var);
    }

    public static nk1 d(TimeUnit timeUnit, Set set, Set set2, Set set3, hc hcVar, f64 f64Var) {
        ec6 ec6Var = ec6.a;
        a aVar = a.a;
        d30 d30Var = d30.a;
        Set setD = bu5.d(c, e);
        vc0.j(timeUnit, "defaultResponseTtlTimeUnit");
        vc0.j(set3, "invalidatedRequestKeys");
        vc0.j(hcVar, "networkTransportProvider");
        return new nk1(new wf1(ec6Var), new zp1(aVar), 6L, timeUnit, d30Var, set, set2, set3, setD, new ba2(hcVar), f64Var);
    }

    public static final ju2 e(TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return new ju2(new i43(timeUnit));
    }

    public static final fp3 f(Set set) {
        return new fp3(set);
    }

    public static final m35 g(a7 a7Var, ThreadPoolExecutor threadPoolExecutor, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, SSLSocketFactory sSLSocketFactory) {
        zm3 zm3Var;
        vc0.j(a7Var, Constants.userAgentKey);
        vc0.j(threadPoolExecutor, "transportExecutor");
        vc0.j(scheduledThreadPoolExecutor, "computationExecutor");
        vc0.j(sSLSocketFactory, "sslSocketFactory");
        String str = a7Var.b.f;
        if (str == null) {
            str = "camera-kit-api.snapar.com:443";
        }
        synchronized (zm3.class) {
            if (zm3.d == null) {
                ArrayList arrayList = new ArrayList();
                try {
                    arrayList.add(tg0.class);
                } catch (ClassNotFoundException e2) {
                    zm3.c.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e2);
                }
                try {
                    arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
                } catch (ClassNotFoundException e3) {
                    zm3.c.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e3);
                }
                try {
                    arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
                } catch (ClassNotFoundException e4) {
                    zm3.c.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e4);
                }
                List<tg0> listA = v34.a(tg0.class, Collections.unmodifiableList(arrayList), tg0.class.getClassLoader(), new ac3());
                zm3.d = new zm3();
                for (tg0 tg0Var : listA) {
                    zm3.c.fine("Service loader found " + tg0Var);
                    zm3.d.b(tg0Var);
                }
                zm3.d.c();
            }
            zm3Var = zm3.d;
        }
        if (zm3Var.a() == null) {
            throw new gs2();
        }
        w60 w60Var = new w60(str);
        r90 r90Var = fu0.a;
        r90Var.a("RemoteServices", "Client metadata: \n└-" + a7Var.b + ", \n└-" + a7Var.a, new Object[0]);
        String string = a7Var.toString();
        r90Var.a("RemoteServices", "User-Agent: [" + string + ']', new Object[0]);
        String str2 = a7Var.b.g;
        if (str2 != null) {
            ux1 ux1Var = w60Var.a;
            ux1Var.getClass();
            gt0.e(str2, "Userinfo must not be present on authority: '%s'", hi2.d(str2).getAuthority().indexOf(64) == -1);
            ux1Var.h = str2;
        }
        w60Var.c = new bq4(threadPoolExecutor);
        w60Var.d = new bq4(scheduledThreadPoolExecutor);
        w60Var.e = sSLSocketFactory;
        c56 c56Var = c56.TLS;
        w60Var.g = c56Var;
        ux1 ux1Var2 = w60Var.a;
        ux1Var2.g = string;
        if (a7Var.b.n) {
            w60Var.g = c56.PLAINTEXT;
        } else {
            w60Var.g = c56Var;
        }
        ux1Var2.b(TimeUnit.SECONDS);
        ux1 ux1Var3 = w60Var.a;
        wc0 wc0Var = wc0.INSTANCE;
        if (wc0Var != null) {
            ux1Var3.getClass();
            ux1Var3.a = new bq4(wc0Var);
        } else {
            ux1Var3.a = ux1.D;
        }
        ux1 ux1Var4 = w60Var.a;
        ux1Var4.q = true;
        return ux1Var4.a();
    }

    public static final Object h(rp3 rp3Var, File file) {
        vc0.j(rp3Var, "<this>");
        vc0.j(file, "file");
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            vc0.i(channel, "raf.channel");
            FileLock fileLockA = vi3.a(channel);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    Object objA = rp3Var.e.a((InputStream) fileInputStream);
                    wd0.a(fileInputStream, null);
                    sx.a(fileLockA, null);
                    wd0.a(randomAccessFile, null);
                    return objA;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wd0.a(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    sx.a(fileLockA, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                wd0.a(randomAccessFile, th5);
                throw th6;
            }
        }
    }

    public static final void i(rp3 rp3Var, File file, Object obj, hc hcVar) {
        vc0.j(rp3Var, "<this>");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            vc0.i(channel, "raf.channel");
            FileLock fileLockA = vi3.a(channel);
            if (obj != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        o41.a(rp3Var.e.a(obj), fileOutputStream);
                        wd0.a(fileOutputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            wd0.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        sx.a(fileLockA, th3);
                        throw th4;
                    }
                }
            }
            Long l = (Long) hcVar.a();
            if (l != null) {
                file.setLastModified(l.longValue());
            }
            androidx.activity.l0.a(fileLockA);
            wd0.a(randomAccessFile, null);
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                wd0.a(randomAccessFile, th5);
                throw th6;
            }
        }
    }
}
