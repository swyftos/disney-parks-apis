package com.baidu.location.b;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f11373a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f11374b = "0";
    private Handler F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11375c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f11376d = 0.699999988079071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11377e = "3G|4G";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11378f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11379g = 307200;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11380h = 15;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11381i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f11382j = 3.5d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f11383k = 3.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f11384l = 0.5d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11385m = 300;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11386n = 60;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11387o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11388p = 60;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11389q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f11390r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f11391s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11392t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11393u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11394v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f11395w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f11396x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f11397y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11398z = 500;
    long A = 0;
    Location B = null;
    Location C = null;
    StringBuilder D = null;
    long E = 0;
    private byte[] G = new byte[4];
    private byte[] H = null;
    private int I = 0;
    private List<Byte> J = null;
    private boolean K = false;
    int L = 0;
    double M = 116.22345545d;
    double N = 40.245667323d;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Location f11399a;

        a(Location location) {
            this.f11399a = location;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.b(this.f11399a);
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            k.this.a(new File(com.baidu.location.e.i.h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
        }
    }

    private static class c implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f11402a;

        public c(URL url) {
            this.f11402a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f11402a.getHost().equals(str);
        }
    }

    @Instrumented
    class d extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f11403o = null;

        public d() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            ((com.baidu.location.e.g) this).c = com.baidu.location.e.e.k;
            String strEncode = Jni.encode(this.f11403o);
            this.f11403o = null;
            ((com.baidu.location.e.g) this).g.put("q", strEncode);
        }

        public void a(String str) {
            this.f11403o = str;
            b(com.baidu.location.e.e.k);
        }

        public void a(boolean z6) {
            String str;
            if (z6 && (str = ((com.baidu.location.e.g) this).e) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("prod", com.baidu.location.e.c.a);
                    jSONObject.put("uptime", System.currentTimeMillis());
                    k.this.e(JSONObjectInstrumentation.toString(jSONObject));
                } catch (Exception unused) {
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
        }
    }

    private k() {
        this.F = null;
        this.F = new Handler();
    }

    public static k a() {
        if (f11373a == null) {
            f11373a = new k();
        }
        return f11373a;
    }

    private String b(String str) {
        Calendar calendar = Calendar.getInstance();
        return String.format(str, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    private void c() {
        if (this.K) {
            return;
        }
        this.K = true;
        d(com.baidu.location.e.c.a);
        j();
        d();
    }

    private void d() {
        String[] strArrSplit = "9.6.6.3".split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.G;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i6 = 0; i6 < length; i6++) {
            try {
                this.G[i6] = (byte) (Integer.valueOf(strArrSplit[i6]).intValue() & 255);
            } catch (Exception unused) {
            }
        }
        this.H = a(com.baidu.location.e.c.a + ":" + com.baidu.location.e.c.a().h);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0116 A[PHI: r3
  0x0116: PHI (r3v17 byte) = (r3v14 byte), (r3v25 byte) binds: [B:35:0x0114, B:30:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    private void e(Location location) {
        byte bearing;
        List<Byte> list;
        byte bValueOf;
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.B.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.B.getLatitude()) * 1000000.0d);
        int i6 = !location.hasBearing() ? 1 : 0;
        int i7 = !location.hasSpeed() ? 1 : 0;
        char c7 = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c8 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.I > 1) {
            this.C = this.B;
        }
        this.B = location;
        if (this.C != null && location.getTime() > this.C.getTime() && this.B.getTime() - this.C.getTime() < 5000) {
            long time = this.B.getTime() - this.C.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.B.getAltitude(), this.B.getLongitude(), this.C.getLatitude(), this.C.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.C.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.f11396x) {
                this.f11396x = (float) speed;
            }
        }
        this.J.add(Byte.valueOf((byte) (iAbs & 255)));
        this.J.add(Byte.valueOf((byte) ((iAbs & 65280) >> 8)));
        this.J.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.J.add(Byte.valueOf((byte) ((iAbs2 & 65280) >> 8)));
        if (i6 > 0) {
            bearing = c8 > 0 ? (byte) 96 : (byte) 32;
            if (c7 > 0) {
                bearing = (byte) (bearing | (-128));
            }
        } else {
            bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & 31);
            if (c8 > 0) {
                bearing = (byte) (bearing | 64);
            }
            if (c7 > 0) {
                bearing = (byte) (bearing | (-128));
            }
        }
        this.J.add(Byte.valueOf(bearing));
        if (i7 > 0) {
            list = this.J;
            bValueOf = (byte) -128;
        } else {
            byte speed2 = (byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127);
            list = this.J;
            bValueOf = Byte.valueOf(speed2);
        }
        list.add(bValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c A[RETURN] */
    private boolean f() {
        if (!this.f11392t) {
            if (this.f11395w >= this.f11382j || this.f11396x >= this.f11383k) {
                this.f11392t = true;
                return true;
            }
            if (this.f11387o != 1 || System.currentTimeMillis() - this.f11397y <= this.f11388p * 1000) {
                return false;
            }
            return true;
        }
        if (this.f11393u) {
            if (this.f11395w >= this.f11384l) {
                this.f11394v = 0;
                this.f11393u = false;
                return true;
            }
            int i6 = this.f11394v + this.f11380h;
            this.f11394v = i6;
            if (i6 > this.f11385m && System.currentTimeMillis() - this.f11397y <= this.f11386n * 1000) {
                return false;
            }
        } else if (this.f11395w < this.f11384l) {
            this.f11393u = true;
            this.f11394v = this.f11380h;
        }
        return true;
    }

    private void g() {
        this.J = null;
        this.E = 0L;
        this.I = 0;
        this.B = null;
        this.C = null;
        this.f11395w = 0.0f;
        this.f11396x = 0.0f;
    }

    private void h() {
        if (this.E == 0 || System.currentTimeMillis() - this.E < this.f11380h * 1000) {
            return;
        }
        if (com.baidu.location.f.getServiceContext().getSharedPreferences("loc_navi_mode", 4).getBoolean("is_navi_on", false)) {
            g();
            return;
        }
        if (this.f11378f == 1 && !f()) {
            g();
            return;
        }
        if (com.baidu.location.e.c.a.equals("com.ubercab.driver")) {
            if (e()) {
                g();
                return;
            }
        } else if (!a(com.baidu.location.e.c.a, com.baidu.location.f.getServiceContext())) {
            g();
            return;
        }
        List<Byte> list = this.J;
        if (list != null) {
            try {
                int size = list.size();
                this.J.set(0, Byte.valueOf((byte) (size & 255)));
                this.J.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
                this.J.set(3, Byte.valueOf((byte) (this.I & 255)));
                byte[] bArr = new byte[size];
                for (int i6 = 0; i6 < size; i6++) {
                    bArr[i6] = this.J.get(i6).byteValue();
                }
                File file = new File(com.baidu.location.e.i.h(), "baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (file.exists()) {
                    File file2 = new File(file, "intime.dat");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        new b().start();
                    } catch (Exception unused) {
                    }
                }
                g();
                this.f11397y = System.currentTimeMillis();
            } catch (Exception unused2) {
            }
        }
    }

    private void i() {
        List<Byte> list;
        byte b7;
        this.J.add((byte) 0);
        this.J.add((byte) 0);
        if (f11374b.equals("0")) {
            list = this.J;
            b7 = -82;
        } else {
            list = this.J;
            b7 = -66;
        }
        list.add(Byte.valueOf(b7));
        this.J.add((byte) 0);
        this.J.add(Byte.valueOf(this.G[0]));
        this.J.add(Byte.valueOf(this.G[1]));
        this.J.add(Byte.valueOf(this.G[2]));
        this.J.add(Byte.valueOf(this.G[3]));
        int length = this.H.length;
        this.J.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i6 = 0; i6 < length; i6++) {
            this.J.add(Byte.valueOf(this.H[i6]));
        }
    }

    private void j() {
        if (System.currentTimeMillis() - this.f11390r > 86400000) {
            if (this.f11391s == null) {
                this.f11391s = new d();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(com.baidu.location.e.c.a().a(false));
            stringBuffer.append(com.baidu.location.b.d.a().c());
            stringBuffer.append("&cnloc=");
            stringBuffer.append(n.a().b());
            this.f11391s.a(stringBuffer.toString());
        }
        k();
    }

    private void k() {
    }

    private void c(int i6) {
        if (i6 == 0) {
            return;
        }
        try {
            File file = new File(com.baidu.location.e.h.a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(com.baidu.location.e.h.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(8L);
            byte[] bytes2 = (b("%d_%02d_%02d") + ":" + i6).getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void d(Location location) {
        this.E = System.currentTimeMillis();
        b((int) (location.getTime() / 1000));
        b((int) (location.getLongitude() * 1000000.0d));
        b((int) (location.getLatitude() * 1000000.0d));
        int i6 = !location.hasBearing() ? 1 : 0;
        int i7 = !location.hasSpeed() ? 1 : 0;
        if (i6 > 0) {
            this.J.add((byte) 32);
        } else {
            this.J.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & (-33))));
        }
        if (i7 > 0) {
            this.J.add((byte) -128);
        } else {
            this.J.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127)));
        }
        this.B = location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        try {
            File file = new File(com.baidu.location.e.h.a + "/grtcf.dat");
            if (!file.exists()) {
                File file2 = new File(com.baidu.location.e.h.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(2L);
            int i6 = randomAccessFile2.readInt();
            int i7 = 1;
            while (i7 <= i6) {
                randomAccessFile2.seek(i7 * 2048);
                int i8 = randomAccessFile2.readInt();
                byte[] bArr = new byte[i8];
                randomAccessFile2.read(bArr, 0, i8);
                if (new String(bArr).contains(com.baidu.location.e.c.a)) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 >= i6) {
                randomAccessFile2.seek(2L);
                randomAccessFile2.writeInt(i7);
            }
            randomAccessFile2.seek(i7 * 2048);
            byte[] bytes2 = str.getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    public void b() {
        if (this.K) {
            this.K = false;
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(File file, String str) {
        String string = UUID.randomUUID().toString();
        try {
            try {
                URL url = new URL(str);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setSSLSocketFactory(com.baidu.location.e.i.k());
                httpsURLConnection.setHostnameVerifier(com.baidu.location.e.i.l());
                httpsURLConnection.setReadTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpsURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setRequestProperty("Charset", "utf-8");
                httpsURLConnection.setHostnameVerifier(new c(url));
                httpsURLConnection.setRequestProperty("connection", "close");
                httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
                if (file == null || !file.exists()) {
                    return "0";
                }
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("--");
                stringBuffer.append(string);
                stringBuffer.append("\r\n");
                stringBuffer.append("Content-Disposition: form-data; name=\"location_dat\"; filename=\"" + file.getName() + "\"\r\n");
                StringBuilder sb = new StringBuilder();
                sb.append("Content-Type: application/octet-stream; charset=utf-8");
                sb.append("\r\n");
                stringBuffer.append(sb.toString());
                stringBuffer.append("\r\n");
                dataOutputStream.write(stringBuffer.toString().getBytes());
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i6 = fileInputStream.read(bArr);
                    if (i6 == -1) {
                        break;
                    }
                    dataOutputStream.write(bArr, 0, i6);
                }
                fileInputStream.close();
                dataOutputStream.write("\r\n".getBytes());
                dataOutputStream.write(("--" + string + "--\r\n").getBytes());
                dataOutputStream.flush();
                dataOutputStream.close();
                int responseCode = httpsURLConnection.getResponseCode();
                outputStream.close();
                httpsURLConnection.disconnect();
                int i7 = this.f11389q + 400;
                this.f11389q = i7;
                c(i7);
                return responseCode == 200 ? "1" : "0";
            } catch (Exception e7) {
                e7.printStackTrace();
                return "0";
            }
        } catch (MalformedURLException | IOException unused) {
            return "0";
        }
    }

    private void b(int i6) {
        byte[] bArrA = a(i6);
        for (int i7 = 0; i7 < 4; i7++) {
            this.J.add(Byte.valueOf(bArrA[i7]));
        }
    }

    private void c(Location location) {
        if (System.currentTimeMillis() - this.A < this.f11398z || location == null) {
            return;
        }
        if (location.hasSpeed() && location.getSpeed() > this.f11395w) {
            this.f11395w = location.getSpeed();
        }
        try {
            if (this.J == null) {
                this.J = new ArrayList();
                i();
                d(location);
            } else {
                e(location);
            }
        } catch (Exception unused) {
        }
        this.I++;
    }

    private void d(String str) {
        try {
            File file = new File(com.baidu.location.e.h.a + "/grtcf.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                int i6 = randomAccessFile.readInt();
                randomAccessFile.seek(8L);
                int i7 = randomAccessFile.readInt();
                if (i7 < 4096) {
                    byte[] bArr = new byte[i7];
                    randomAccessFile.read(bArr, 0, i7);
                    String str2 = new String(bArr);
                    if (str2.contains(b("%d_%02d_%02d")) && str2.contains(":")) {
                        try {
                            String[] strArrSplit = str2.split(":");
                            if (strArrSplit.length > 1) {
                                this.f11389q = Integer.valueOf(strArrSplit[1]).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                for (int i8 = 1; i8 <= i6; i8++) {
                    randomAccessFile.seek(i8 * 2048);
                    int i9 = randomAccessFile.readInt();
                    if (i9 <= 4096) {
                        byte[] bArr2 = new byte[i9];
                        randomAccessFile.read(bArr2, 0, i9);
                        String str3 = new String(bArr2);
                        if (str != null && str3.contains(str)) {
                            c(str3);
                            break;
                        }
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused2) {
        }
    }

    private boolean e() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel;
        Throwable th;
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        RandomAccessFile randomAccessFile2 = null;
        boolean z6 = false;
        try {
            File file = new File(com.baidu.location.e.i.f() + File.separator + "gflk.dat");
            if (!file.exists()) {
                file.createNewFile();
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (Exception unused) {
                    z6 = true;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (Exception unused2) {
                            throw th;
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th;
                    }
                    randomAccessFile.close();
                    throw th;
                }
                if (fileLockTryLock != null) {
                    try {
                        fileLockTryLock.release();
                    } catch (Exception unused3) {
                    }
                }
                if (channel != null) {
                    channel.close();
                }
            } catch (Exception unused4) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    randomAccessFile = randomAccessFile2;
                }
                return z6;
            } catch (Throwable th3) {
                channel = null;
                th = th3;
            }
        } catch (Exception unused5) {
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
        randomAccessFile.close();
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Location location) {
        c(location);
        h();
    }

    private void c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("on")) {
                    this.f11375c = jSONObject.getInt("on");
                }
                if (jSONObject.has("bash")) {
                    this.f11376d = jSONObject.getDouble("bash");
                }
                if (jSONObject.has("net")) {
                    this.f11377e = jSONObject.getString("net");
                }
                if (jSONObject.has("tcon")) {
                    this.f11378f = jSONObject.getInt("tcon");
                }
                if (jSONObject.has("tcsh")) {
                    this.f11379g = jSONObject.getInt("tcsh");
                }
                if (jSONObject.has("per")) {
                    this.f11380h = jSONObject.getInt("per");
                }
                if (jSONObject.has("chdron")) {
                    this.f11381i = jSONObject.getInt("chdron");
                }
                if (jSONObject.has("spsh")) {
                    this.f11382j = jSONObject.getDouble("spsh");
                }
                if (jSONObject.has("acsh")) {
                    this.f11383k = jSONObject.getDouble("acsh");
                }
                if (jSONObject.has("stspsh")) {
                    this.f11384l = jSONObject.getDouble("stspsh");
                }
                if (jSONObject.has("drstsh")) {
                    this.f11385m = jSONObject.getInt("drstsh");
                }
                if (jSONObject.has("stper")) {
                    this.f11386n = jSONObject.getInt("stper");
                }
                if (jSONObject.has("nondron")) {
                    this.f11387o = jSONObject.getInt("nondron");
                }
                if (jSONObject.has("nondrper")) {
                    this.f11388p = jSONObject.getInt("nondrper");
                }
                if (jSONObject.has("uptime")) {
                    this.f11390r = jSONObject.getLong("uptime");
                }
                k();
            } catch (JSONException unused) {
            }
        }
    }

    public void a(Location location) {
        if (!this.K) {
            c();
        }
        if (this.f11375c == 1 && this.f11377e.contains(com.baidu.location.c.d.a(com.baidu.location.c.h.a().g()))) {
            if (this.f11378f != 1 || this.f11389q <= this.f11379g) {
                this.F.post(new a(location));
            }
        }
    }

    private boolean a(String str, Context context) {
        return true;
    }

    private byte[] a(int i6) {
        return new byte[]{(byte) (i6 & 255), (byte) ((65280 & i6) >> 8), (byte) ((16711680 & i6) >> 16), (byte) ((i6 & (-16777216)) >> 24)};
    }

    private byte[] a(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new SecureRandom().nextInt(255);
        byte bNextInt2 = (byte) new SecureRandom().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            bArr[i7] = (byte) (bytes[i6] ^ bNextInt);
            i6++;
            i7++;
        }
        bArr[i7] = bNextInt;
        bArr[i7 + 1] = bNextInt2;
        return bArr;
    }
}
