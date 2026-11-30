package kq0;

import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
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
    */
    public boolean a(String str) {
        int i2;
        int i3;
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(str);
            if (((Integer) Executors.newSingleThreadExecutor().submit(new c(processExec)).get(2L, TimeUnit.SECONDS)).intValue() != 0) {
                processExec.destroy();
                processExec.destroy();
                return false;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            try {
                String line = bufferedReader.readLine();
                boolean z = line != null && line.contains(s0.b("@yz"));
                bufferedReader.close();
                processExec.destroy();
                return z;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            if (processExec != null) {
                processExec.destroy();
                if (i <= 2257) {
                    do {
                        i2 = i;
                        i3 = i2 + 117;
                        if (i3 == 26) {
                            while (true) {
                                i = (i ^ 1296) % 19;
                            }
                        }
                    } while (i3 != 92);
                    i = (i2 + i2) % 4;
                }
            }
            return false;
        } catch (Throwable th3) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th3;
        }
    }

    private int b() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 30) + ((random.nextInt(50) + 1) * 20) + 5000;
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
        int iNextInt = random.nextInt(OppErrorCodes.MOO_FIELD_VALIDATION_ERRORS) + 1;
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
        int i11 = i9 + iNextInt5;
        int i12 = i6 ^ i4;
        int i13 = i8 ^ i12;
        return i4 + "," + i12 + "," + i13 + "," + (i11 ^ i13);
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
                    outputStream.write(("GET /status HTTP/1.1\r\nHost: " + str + ":" + i2 + "\r\nConnection: close\r\n\r\n").getBytes());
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
