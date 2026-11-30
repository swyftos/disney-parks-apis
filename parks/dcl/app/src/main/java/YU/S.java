package YU;

import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.ConnectionResult;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class S {
    public static int Zuz = 6583;
    public static int lqf = 3786;
    private static final S ASkEYG = new S();
    private static ExecutorService wlhBLF = Executors.newFixedThreadPool(2);
    private boolean AWdFNY = false;
    private boolean hTWIOk = false;
    private boolean inlwkE = false;
    private boolean qlYWTQ = false;
    private final int vEKjSM = gUOYs();

    /* JADX INFO: Incorrect field signature: Lshort; */
    private final int qLRqxP = UUlhsO();

    /* JADX INFO: Incorrect field signature: LRaS/MQw/GuO; */
    private final int hueRMh = xJpUnL();
    private final String AqqFqX = CircleProgressBar.zw("(7(!\u001d\u0007\u001c\u0005\u0013");

    class FK implements Runnable {
        static String AJSKwb;
        static String xvKkCS;

        static {
            UQG(false);
        }

        FK() {
        }

        public static /* synthetic */ void UQG(boolean z) {
            if (z) {
                UQG(false);
            }
            xvKkCS = CircleProgressBar.zw("~`k\u007f_F\\\u000bQXS1sW@\rIVVQGZ");
            AJSKwb = CircleProgressBar.zw("~`k\u007f_F\\\u000bQXS1sW@\rYMYCK");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (S.this.wehDWb(AJSKwb)) {
                    S.this.AWdFNY = true;
                } else {
                    S s = S.this;
                    s.AWdFNY = s.wehDWb(xvKkCS);
                }
                S s2 = S.this;
                s2.checkAppiumPort(s2.vEKjSM);
                S s3 = S.this;
                s3.checkAppiumPort(s3.qLRqxP);
                S s4 = S.this;
                s4.checkAppiumPort(s4.hueRMh);
                S.this.Ankqqc();
            } catch (Exception unused) {
            }
        }
    }

    class c implements Runnable {
        static String AJNHOE;

        /* JADX INFO: Incorrect field signature: LOhw/LIl; */
        final /* synthetic */ int pbbbl;

        static {
            ASG(false);
        }

        c(int i) {
            this.pbbbl = i;
        }

        public static /* synthetic */ void ASG(boolean z) {
            if (z) {
                ASG(false);
            }
            AJNHOE = CircleProgressBar.zw("(7(!\u001d\u0007\u001c\u0005\u0013");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (S.this.isPortOpen(AJNHOE, this.pbbbl)) {
                    if (this.pbbbl == S.this.vEKjSM) {
                        S.this.hTWIOk = true;
                    } else if (this.pbbbl == S.this.qLRqxP) {
                        S.this.inlwkE = true;
                    } else {
                        S.this.qlYWTQ = true;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    class d implements Callable {
        final /* synthetic */ Process vlSWHA;

        d(Process process) {
            this.vlSWHA = process;
        }

        @Override // java.util.concurrent.Callable
        public Integer call() {
            try {
                return Integer.valueOf(this.vlSWHA.waitFor());
            } catch (InterruptedException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ankqqc() {
        try {
            wlhBLF.shutdown();
            try {
                if (!wlhBLF.awaitTermination(5L, TimeUnit.SECONDS)) {
                    wlhBLF.shutdownNow();
                }
            } catch (InterruptedException unused) {
                wlhBLF.shutdownNow();
            }
        } catch (Exception unused2) {
        }
    }

    private int UUlhsO() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 40) + ((random.nextInt(50) + 1) * 25) + 5500;
        return iNextInt + (7810 - iNextInt);
    }

    private void VbBtQg() {
        try {
            if (wlhBLF.isShutdown() || wlhBLF.isTerminated()) {
                wlhBLF = Executors.newFixedThreadPool(2);
            }
        } catch (Exception unused) {
        }
    }

    private int gUOYs() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 30) + ((random.nextInt(50) + 1) * 20) + 5000;
        return iNextInt + (6790 - iNextInt);
    }

    public static S getInstance() {
        return ASkEYG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 3, insns: 0 */
    public boolean wehDWb(String str) {
        int i;
        int i2;
        Process process = null;
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            if (((Integer) Executors.newSingleThreadExecutor().submit(new d(processExec)).get(2L, TimeUnit.SECONDS)).intValue() != 0) {
                processExec.destroy();
                processExec.destroy();
                return false;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            try {
                String line = bufferedReader.readLine();
                boolean z = line != null && line.contains(CircleProgressBar.zw("xa}"));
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
            if (0 != 0) {
                process.destroy();
                if ((Zuz ^ 6583) != 0) {
                    do {
                        i = Zuz;
                        i2 = i + 117;
                        if (i2 != 38) {
                            if (i2 == 236) {
                                while (true) {
                                    Zuz *= 2356;
                                }
                            }
                        }
                        Zuz *= 5472;
                    } while (i2 != 259);
                    Zuz = ((i + i) % 84) ^ 4962;
                    Zuz *= 5472;
                }
            }
            return false;
        } catch (Throwable th3) {
            if (0 != 0) {
                process.destroy();
            }
            throw th3;
        }
    }

    private int xJpUnL() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 35) + ((random.nextInt(50) + 1) * 20) + 5700;
        return iNextInt + (8200 - iNextInt);
    }

    public void checkAppiumPort(int i) {
        try {
            wlhBLF.submit(new c(i));
        } catch (Exception unused) {
        }
    }

    public String getSensorData() {
        int i;
        Random random = new Random();
        int iNextInt = random.nextInt(1000) + 1;
        int iNextInt2 = random.nextInt(6) + 1;
        int iNextInt3 = random.nextInt(7) + 1;
        int iNextInt4 = random.nextInt(8) + 1;
        int iNextInt5 = random.nextInt(4) + 1;
        int i2 = iNextInt * 7;
        if (!this.AWdFNY) {
            iNextInt2 = 0;
        }
        int i3 = i2 + iNextInt2;
        int i4 = iNextInt * 8;
        if (!this.hTWIOk) {
            iNextInt3 = 0;
        }
        int i5 = i4 + iNextInt3;
        int i6 = iNextInt * 9;
        if (!this.inlwkE) {
            iNextInt4 = 0;
        } else if (lqf <= 3785) {
            while (true) {
                i = lqf;
                int i7 = i + 78;
                if (i7 == 24) {
                    break;
                }
                if (i7 == 195) {
                    lqf = (i ^ 1733) % 122;
                }
            }
            lqf = ((i >> 30) ^ 2751) * 36;
        }
        int i8 = i6 + iNextInt4;
        int i9 = iNextInt * 5;
        if (!this.qlYWTQ) {
            iNextInt5 = 0;
        }
        int i10 = i9 + iNextInt5;
        int i11 = i5 ^ i3;
        int i12 = i8 ^ i11;
        return i3 + AnalyticsConstants.ANALYTICS_DELIMITER + i11 + AnalyticsConstants.ANALYTICS_DELIMITER + i12 + AnalyticsConstants.ANALYTICS_DELIMITER + (i10 ^ i12);
    }

    public boolean isPortOpen(String str, int i) {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i), ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                socket.setSoTimeout(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                OutputStream outputStream = socket.getOutputStream();
                outputStream.write(("GET /status HTTP/1.1\r\nHost: " + str + ":" + i + "\r\nConnection: close\r\n\r\n").getBytes());
                outputStream.flush();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                boolean z = false;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        outputStream.close();
                        socket.close();
                        return z;
                    }
                    if (!line.isEmpty()) {
                        z = true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                try {
                    socket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public void startDataCapture() {
        VbBtQg();
        try {
            wlhBLF.submit(new FK());
        } catch (Exception unused) {
        }
    }
}
