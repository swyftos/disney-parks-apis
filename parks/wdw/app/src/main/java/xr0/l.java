package xr0;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.disney.wdpro.my_plans_ui.util.RecyclerViewConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class l {
    public static int i = 2258;
    public static int j = 9300;
    private static final l k = new l();
    private static ExecutorService l = Executors.newFixedThreadPool(2);
    private volatile boolean a = false;

    /* JADX INFO: Incorrect field signature: LGIk; */
    private volatile boolean b = false;
    private volatile boolean c = false;
    private volatile boolean d = false;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private final int e = b();
    private final int f = c();
    private final int g = d();
    private final String h = s0.b("\u0010//!\u0005,\u0011\r\u001b");

    class a implements Runnable {
        static String c;
        final /* synthetic */ int a;

        static {
            a(false);
        }

        a(int i) {
            this.a = i;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            c = s0.b("\u0010//!\u0005,\u0011\r\u001b");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (l.this.s(c, this.a)) {
                    if (this.a == l.this.e) {
                        l.this.b = true;
                    } else if (this.a == l.this.f) {
                        l.this.c = true;
                    } else {
                        l.this.d = true;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    class b implements Runnable {
        static String b;
        static String c;

        static {
            a(false);
        }

        b() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("Fxl\u007fGmQ\u0003YP[\t[^N\u0005pDO|e");
            c = s0.b("Fxl\u007fGmQ\u0003YP[\t[^N\u0005`_@niW");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (l.this.a(b)) {
                    l.this.a = true;
                } else {
                    l lVar = l.this;
                    lVar.a = lVar.a(c);
                }
                l lVar2 = l.this;
                lVar2.p(lVar2.e);
                l lVar3 = l.this;
                lVar3.p(lVar3.f);
                l lVar4 = l.this;
                lVar4.p(lVar4.g);
            } catch (Exception unused) {
            } finally {
                l.this.f();
            }
        }
    }

    class c implements Callable {

        /* JADX INFO: Incorrect field signature: Ldouble; */
        final /* synthetic */ Process a;

        c(Process process) {
            this.a = process;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() {
            try {
                return Integer.valueOf(this.a.waitFor());
            } catch (InterruptedException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 3, insns: 0 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0049 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.Process r1 = r2.exec(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.ExecutorService r5 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            xr0.l$c r2 = new xr0.l$c     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.Future r4 = r5.submit(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r2 = 2
            java.lang.Object r4 = r4.get(r2, r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            if (r4 != 0) goto L5e
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.io.InputStream r2 = r1.getInputStream()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.String r5 = r4.readLine()     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L4b
            java.lang.String r2 = "@yz"
            java.lang.String r2 = xr0.s0.b(r2)     // Catch: java.lang.Throwable -> L49
            boolean r5 = r5.contains(r2)     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L4b
            r5 = 1
            goto L4c
        L49:
            r5 = move-exception
            goto L55
        L4b:
            r5 = r0
        L4c:
            r4.close()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r1.destroy()
            return r5
        L53:
            r4 = move-exception
            goto L65
        L55:
            r4.close()     // Catch: java.lang.Throwable -> L59
            goto L5d
        L59:
            r4 = move-exception
            r5.addSuppressed(r4)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
        L5d:
            throw r5     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
        L5e:
            r1.destroy()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r1.destroy()
            return r0
        L65:
            if (r1 == 0) goto L6a
            r1.destroy()
        L6a:
            throw r4
        L6b:
            if (r1 == 0) goto L92
            r1.destroy()
            int r4 = xr0.l.i
            r5 = 2257(0x8d1, float:3.163E-42)
            if (r4 > r5) goto L92
        L76:
            int r4 = xr0.l.i
            int r5 = r4 + 117
            r1 = 26
            if (r5 == r1) goto L89
            r1 = 92
            if (r5 == r1) goto L83
            goto L76
        L83:
            int r4 = r4 + r4
            int r4 = r4 % 4
            xr0.l.i = r4
            goto L92
        L89:
            int r4 = xr0.l.i
            r4 = r4 ^ 1296(0x510, float:1.816E-42)
            int r4 = r4 % 19
            xr0.l.i = r4
            goto L89
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.l.a(java.lang.String):boolean");
    }

    private int b() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 30) + ((random.nextInt(50) + 1) * 20) + RecyclerViewConstants.ITINERARY_VIEW_TYPE;
        return iNextInt + (6790 - iNextInt);
    }

    private int c() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 40) + ((random.nextInt(50) + 1) * 25) + 5500;
        return iNextInt + (7810 - iNextInt);
    }

    private int d() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 35) + ((random.nextInt(50) + 1) * 20) + 5700;
        return iNextInt + (8200 - iNextInt);
    }

    private void e() {
        try {
            if (l.isShutdown() || l.isTerminated()) {
                l = Executors.newFixedThreadPool(2);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            l.shutdown();
            try {
                if (!l.awaitTermination(5L, TimeUnit.SECONDS)) {
                    l.shutdownNow();
                }
            } catch (InterruptedException unused) {
                l.shutdownNow();
            }
        } catch (Exception unused2) {
        }
    }

    public static l q() {
        return k;
    }

    public void p(int i2) {
        try {
            l.submit(new a(i2));
        } catch (Exception unused) {
        }
    }

    public String r() {
        int i2;
        Random random = new Random();
        int iNextInt = random.nextInt(1000) + 1;
        int iNextInt2 = random.nextInt(6) + 1;
        int iNextInt3 = random.nextInt(7) + 1;
        int iNextInt4 = random.nextInt(8) + 1;
        int iNextInt5 = random.nextInt(4) + 1;
        int i3 = iNextInt * 7;
        if (!this.a) {
            iNextInt2 = 0;
        } else if ((j ^ 9300) != 0) {
            do {
                i2 = j;
            } while (i2 + 26 != 98);
            while (true) {
                j = (j + i2) % 72;
            }
        }
        int i4 = i3 + iNextInt2;
        int i5 = iNextInt * 8;
        if (!this.b) {
            iNextInt3 = 0;
        }
        int i6 = i5 + iNextInt3;
        int i7 = iNextInt * 9;
        if (!this.c) {
            iNextInt4 = 0;
        }
        int i8 = i7 + iNextInt4;
        int i9 = iNextInt * 5;
        if (!this.d) {
            iNextInt5 = 0;
        }
        int i10 = i9 + iNextInt5;
        int i11 = i6 ^ i4;
        int i12 = i8 ^ i11;
        return i4 + MyPlansAnalytics.COMMA_SEPARATOR + i11 + MyPlansAnalytics.COMMA_SEPARATOR + i12 + MyPlansAnalytics.COMMA_SEPARATOR + (i10 ^ i12);
    }

    public boolean s(String str, int i2) throws Throwable {
        Socket socket;
        OutputStream outputStream;
        BufferedReader bufferedReader = null;
        try {
            socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i2), 1500);
                socket.setSoTimeout(1500);
                outputStream = socket.getOutputStream();
                try {
                    outputStream.write(("GET /status HTTP/1.1\r\nHost: " + str + MyPlansAnalytics.COLON_SEPARATOR + i2 + "\r\nConnection: close\r\n\r\n").getBytes());
                    outputStream.flush();
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    boolean z = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            } else if (!line.isEmpty()) {
                                z = true;
                            }
                        } catch (Exception unused2) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused4) {
                                }
                            }
                            if (socket != null) {
                                try {
                                    if (!socket.isClosed()) {
                                        socket.close();
                                    }
                                } catch (IOException unused5) {
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused6) {
                                }
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused7) {
                                }
                            }
                            if (socket == null) {
                                throw th;
                            }
                            try {
                                if (socket.isClosed()) {
                                    throw th;
                                }
                                socket.close();
                                throw th;
                            } catch (IOException unused8) {
                                throw th;
                            }
                        }
                    }
                    bufferedReader2.close();
                    try {
                        outputStream.close();
                    } catch (IOException unused9) {
                    }
                    try {
                        if (!socket.isClosed()) {
                            socket.close();
                        }
                    } catch (IOException unused10) {
                    }
                    return z;
                } catch (Exception unused11) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused12) {
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        } catch (Exception unused13) {
            socket = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            socket = null;
            outputStream = null;
        }
    }

    public void t() {
        e();
        try {
            l.submit(new b());
        } catch (Exception unused) {
        }
    }
}
