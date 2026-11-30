package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bf3 {
    public static final byte[] a;
    public static final ff b = o86.a(new String[0]);
    public static final xc0 c;
    public static final TimeZone d;
    public static final qy3 e;
    public static final boolean f;
    public static final String g;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        c = new xc0(0, new ox3().W(bArr, 0, 0));
        zz3.a(bArr);
        yn3 yn3Var = yn3.d;
        wv1.b(si2.a("efbbbf"), si2.a("feff"), si2.a("fffe"), si2.a("0000ffff"), si2.a("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        vc0.d(timeZone);
        d = timeZone;
        e = new qy3("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f = false;
        g = rn.w("Client", rn.t(e11.class.getName(), "okhttp3."));
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final int b(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (rn.m(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int c(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return IntCompanionObject.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final int d(String str, char c2, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int e(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final long f(z20 z20Var) {
        String strD = z20Var.f.d("Content-Length");
        if (strD == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strD);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final ff g(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v45 v45Var = (v45) it.next();
            yn3 yn3Var = v45Var.a;
            yn3 yn3Var2 = v45Var.b;
            String strO = yn3Var.o();
            String strO2 = yn3Var2.o();
            arrayList.add(strO);
            arrayList.add(rn.v(strO2).toString());
        }
        return new ff((String[]) arrayList.toArray(new String[0]));
    }

    public static final di5 h(di5 di5Var, z82 z82Var) {
        vc0.j(di5Var, "$this_asFactory");
        vc0.j(z82Var, "it");
        return di5Var;
    }

    public static final yr5 i() {
        final di5 di5Var = di5.a;
        return new yr5() { // from class: com.snap.camerakit.internal.af3
            @Override // com.snap.camerakit.internal.yr5
            public final di5 a(z82 z82Var) {
                return bf3.h(di5Var, z82Var);
            }
        };
    }

    public static final String j(g43 g43Var, boolean z) {
        int i;
        vc0.j(g43Var, "<this>");
        String strA = rn.n(g43Var.d, ":") ? vd5.a(new StringBuilder("["), g43Var.d, ']') : g43Var.d;
        if (!z) {
            int i2 = g43Var.e;
            String str = g43Var.a;
            vc0.j(str, "scheme");
            if (str.equals(Constants.HTTP_SCHEME)) {
                i = 80;
            } else {
                i = str.equals(Constants.HTTPS_SCHEME) ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : -1;
            }
            if (i2 == i) {
                return strA;
            }
        }
        return strA + ':' + g43Var.e;
    }

    public static final String k(String str, Object... objArr) {
        vc0.j(str, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final Thread l(String str, boolean z, Runnable runnable) {
        vc0.j(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    public static final List m(Object... objArr) {
        vc0.j(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(ss5.c(Arrays.copyOf(objArr2, objArr2.length)));
        vc0.i(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final ThreadFactory n(final String str, final boolean z) {
        vc0.j(str, "name");
        return new ThreadFactory() { // from class: com.snap.camerakit.internal.ze3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return bf3.l(str, z, runnable);
            }
        };
    }

    public static final void o(Closeable closeable) {
        vc0.j(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void p(Socket socket) {
        vc0.j(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!vc0.f(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean q(g43 g43Var, g43 g43Var2) {
        vc0.j(g43Var, "<this>");
        vc0.j(g43Var2, "other");
        return vc0.f(g43Var.d, g43Var2.d) && g43Var.e == g43Var2.e && vc0.f(g43Var.a, g43Var2.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d A[PHI: r13
  0x006d: PHI (r13v3 boolean) = (r13v2 boolean), (r13v7 boolean) binds: [B:23:0x006b, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public static final boolean r(f25 f25Var, int i, TimeUnit timeUnit) {
        boolean z;
        vc0.j(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jE = f25Var.a().f() ? f25Var.a().e() - jNanoTime : Long.MAX_VALUE;
        f25Var.a().b(Math.min(jE, timeUnit.toNanos(i)) + jNanoTime);
        try {
            ox3 ox3Var = new ox3();
            while (f25Var.c2(8192L, ox3Var) != -1) {
                ox3Var.v0(ox3Var.b);
            }
            z = true;
            if (jE == LongCompanionObject.MAX_VALUE) {
                f25Var.a().a();
            } else {
                f25Var.a().b(jNanoTime + jE);
            }
        } catch (InterruptedIOException unused) {
            z = false;
            if (jE == LongCompanionObject.MAX_VALUE) {
                f25Var.a().a();
            }
        } catch (Throwable th) {
            if (jE == LongCompanionObject.MAX_VALUE) {
                f25Var.a().a();
            } else {
                f25Var.a().b(jNanoTime + jE);
            }
            throw th;
        }
        return z;
    }

    public static final boolean s(String str) {
        vc0.j(str, "name");
        return str.equalsIgnoreCase(Constants.AUTHORIZATION) || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final boolean t(String[] strArr, String[] strArr2, Comparator comparator) {
        vc0.j(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (i < strArr2.length) {
                    int i2 = i + 1;
                    try {
                        if (comparator.compare(str, strArr2[i]) == 0) {
                            return true;
                        }
                        i = i2;
                    } catch (ArrayIndexOutOfBoundsException e2) {
                        throw new NoSuchElementException(e2.getMessage());
                    }
                }
            }
        }
        return false;
    }

    public static final int u(String str, int i, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] v(String[] strArr, String[] strArr2, Comparator comparator) {
        vc0.j(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
