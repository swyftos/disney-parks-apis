package com.miwa.alv2core.ble;

import X6.f;
import X6.i;
import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.miwa.alv2lib.R$string;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class Alv2Service extends com.miwa.alv2core.ble.c {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private static DateFormat f32354D0 = new SimpleDateFormat("yy/MM/dd HH:mm");

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private W6.b f32355A0 = new a();

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private W6.b f32356B0 = new b();

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private W6.b f32357C0 = new c();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private com.miwa.alv2core.ble.d f32358o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private W6.b f32359p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private byte[] f32360q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private byte[] f32361r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private i f32362s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f32363t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f32364u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f32365v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f32366w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private byte f32367x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f32368y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f32369z0;

    class a extends W6.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f32370a;

        a() {
        }

        @Override // W6.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED MAC=" + strT);
            Alv2Service alv2Service = Alv2Service.this;
            alv2Service.f32433y = null;
            if (strT != null && alv2Service.f32363t0) {
                alv2Service.f32433y = alv2Service.V(strT);
            }
            Alv2Service alv2Service2 = Alv2Service.this;
            X6.a aVar = alv2Service2.f32433y;
            if (aVar != null) {
                this.f32370a = d.KEY_LOAD_REQ;
                alv2Service2.j0(aVar.c());
            } else {
                this.f32370a = d.KEY_EX_REQ;
                if (alv2Service2.i0()) {
                    return;
                }
                Alv2Service.this.N();
            }
        }

        @Override // W6.b
        public void b(byte[] bArr, int i10) {
            boolean zH0 = Alv2Service.this.H0(bArr);
            this.f32370a = d.AUDIT_RES;
            Alv2Service.this.K0(zH0);
        }

        @Override // W6.b
        public void c() {
            Alv2Service.this.G("onTxEnd");
            int iOrdinal = this.f32370a.ordinal();
            if (iOrdinal == 2) {
                this.f32370a = d.KEY_DATA;
                Alv2Service.this.O0();
            } else {
                if (iOrdinal != 5) {
                    return;
                }
                i();
            }
        }

        @Override // W6.b
        public void d(byte[] bArr, int i10) {
            if (i10 >= 3) {
                byte b10 = bArr[2];
                if (b10 == 0) {
                    Alv2Service.this.G("onAuthRes: Success:00");
                    i iVar = Alv2Service.this.f32362s0;
                    iVar.n(iVar.m() + 1);
                    com.miwa.alv2core.ble.c.f32395m0 = Alv2Service.this.f32414f.f32439c;
                    com.miwa.alv2core.ble.c.f32396n0 = new Date();
                    if (X6.b.a.a(Alv2Service.this.f32414f.f32438b) == 2) {
                        Alv2Service alv2Service = Alv2Service.this;
                        if (alv2Service.f32363t0 && alv2Service.f32433y == null) {
                            alv2Service.f32364u0 = bArr[2];
                            this.f32370a = d.KEY_SAVE;
                            alv2Service.k0(alv2Service.f32358o0.h());
                            return;
                        }
                    }
                    Alv2Service alv2Service2 = Alv2Service.this;
                    alv2Service2.f32364u0 = bArr[2];
                    alv2Service2.N();
                    return;
                }
                if (b10 == 1 && 20 <= i10) {
                    Alv2Service.this.G(String.format("onAuthRes: res=%02x", Byte.valueOf(bArr[4])));
                    i iVar2 = Alv2Service.this.f32362s0;
                    iVar2.n(iVar2.m() + 1);
                    Alv2Service alv2Service3 = Alv2Service.this;
                    alv2Service3.f32364u0 = bArr[4];
                    alv2Service3.J0(bArr);
                    Alv2Service.this.N();
                    return;
                }
            }
            Alv2Service.this.G("onAuthRes:lengthError");
            Alv2Service.this.N();
        }

        @Override // W6.b
        public void f(byte[] bArr, int i10) {
            if (!Alv2Service.this.W(bArr, i10)) {
                Alv2Service.this.G("鍵交換失敗");
                Alv2Service.this.N();
            } else if (X6.b.a.a(Alv2Service.this.f32414f.f32438b) == 250) {
                this.f32370a = d.KEY_ATT_DATA;
                Alv2Service.this.N0();
            } else {
                this.f32370a = d.KEY_DATA;
                Alv2Service.this.O0();
            }
        }

        @Override // W6.b
        public void g(byte[] bArr, int i10) {
            if (!Alv2Service.this.X(bArr, i10)) {
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.f32433y = null;
                this.f32370a = d.KEY_EX_REQ;
                alv2Service.i0();
                return;
            }
            if (X6.b.a.a(Alv2Service.this.f32414f.f32438b) == 250) {
                this.f32370a = d.KEY_ATT_DATA;
                Alv2Service.this.N0();
            } else {
                this.f32370a = d.KEY_DATA;
                Alv2Service.this.O0();
            }
        }

        protected void i() {
            Alv2Service alv2Service = Alv2Service.this;
            X6.a aVar = alv2Service.f32433y;
            if (aVar != null) {
                alv2Service.e0(aVar);
            }
            Alv2Service.this.N();
        }
    }

    class b extends W6.b {
        b() {
        }

        @Override // W6.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED-PC:" + strT);
            Alv2Service.this.i0();
        }

        @Override // W6.b
        public void d(byte[] bArr, int i10) {
            Alv2Service alv2Service = Alv2Service.this;
            if (alv2Service.f32360q0 == null || alv2Service.f32361r0 == null) {
                alv2Service.G("onAuthRes 不正な順序でコマンドを受診");
                Alv2Service.this.N();
                return;
            }
            if (i10 < 3) {
                alv2Service.G("onAuthRes 不正なコマンドを受診");
                Alv2Service.this.N();
                return;
            }
            byte b10 = bArr[2];
            if (b10 != 0) {
                alv2Service.G(String.format("onAuthRes ERROR:res=%02x", Byte.valueOf(b10)));
                return;
            }
            alv2Service.G("onAuthRes Success:00");
            Alv2Service alv2Service2 = Alv2Service.this;
            alv2Service2.f32365v0 = alv2Service2.I0(alv2Service2.f32362s0.o(), Alv2Service.this.f32361r0);
            Alv2Service alv2Service3 = Alv2Service.this;
            alv2Service3.f32364u0 = 0;
            alv2Service3.l0(111, 0);
            Alv2Service.this.P(500);
        }

        @Override // W6.b
        public void e(byte[] bArr, int i10) {
            byte[] bArr2;
            if (120 <= i10 - 2) {
                byte[] bArr3 = new byte[120];
                Alv2Service.this.f32361r0 = bArr3;
                System.arraycopy(bArr, 2, bArr3, 0, 120);
            }
            Alv2Service alv2Service = Alv2Service.this;
            byte[] bArr4 = alv2Service.f32360q0;
            if (bArr4 == null || (bArr2 = alv2Service.f32361r0) == null) {
                alv2Service.G("不正な順序でコマンドを受信");
                Alv2Service.this.N();
            } else if (alv2Service.B0(bArr4, bArr2)) {
                Alv2Service.this.P0();
            } else {
                Alv2Service.this.m0((short) 5, null);
                Alv2Service.this.N();
            }
        }

        @Override // W6.b
        public void f(byte[] bArr, int i10) {
            if (Alv2Service.this.W(bArr, i10)) {
                return;
            }
            Alv2Service.this.G("鍵交換失敗");
            Alv2Service.this.N();
        }

        @Override // W6.b
        public void h(byte[] bArr, int i10) {
            if (220 <= i10 - 2) {
                byte[] bArr2 = new byte[220];
                Alv2Service.this.f32360q0 = bArr2;
                System.arraycopy(bArr, 2, bArr2, 0, 220);
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.f32362s0.f(alv2Service.f32360q0);
                Alv2Service alv2Service2 = Alv2Service.this;
                alv2Service2.f32362s0.l(alv2Service2);
            }
        }
    }

    class c extends W6.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f32373a;

        c() {
        }

        @Override // W6.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED-PC:" + strT);
            this.f32373a = e.KEY_EX_REQ;
            Alv2Service.this.i0();
        }

        @Override // W6.b
        public void c() {
            if (this.f32373a.ordinal() != 1) {
                return;
            }
            i();
        }

        @Override // W6.b
        public void f(byte[] bArr, int i10) {
            if (!Alv2Service.this.W(bArr, i10)) {
                Alv2Service.this.G("鍵交換失敗");
                Alv2Service.this.N();
            } else {
                this.f32373a = e.SET_RSSI;
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.Q0(alv2Service.f32367x0);
            }
        }

        protected void i() {
            Alv2Service alv2Service = Alv2Service.this;
            alv2Service.f32364u0 = 0;
            alv2Service.G("RSSI設定完了");
            Alv2Service.this.N();
        }
    }

    private enum d {
        KEY_LOAD_REQ,
        KEY_EX_REQ,
        KEY_ATT_DATA,
        KEY_DATA,
        AUDIT_RES,
        KEY_SAVE
    }

    private enum e {
        KEY_EX_REQ,
        SET_RSSI
    }

    private void L0(String str, int i10, int i11, long j10, int i12) {
        G(String.format("sendBroadcast res=%02x", Integer.valueOf(i11)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", i10);
        intent.putExtra("ext_result", i11);
        intent.putExtra("ext_unlock_room", j10);
        intent.putExtra("ext_unlock_room_type", i12);
        intent.putExtra("ext_bt_max", str);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    private void M0(int i10, long j10) {
        G(String.format("sendBroadcastRecvKeyId res=%02x", Integer.valueOf(i10)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", 101);
        intent.putExtra("ext_result", i10);
        intent.putExtra("ext_key_id", j10);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    private void R0() {
        Intent intent = new Intent(this, (Class<?>) Alv2Service.class);
        intent.setAction("action_scan_stop");
        PendingIntent service = PendingIntent.getService(this, 100, intent, Build.VERSION.SDK_INT >= 31 ? 1140850688 : 1073741824);
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.ic_menu_search);
        builder.setContentTitle(D0());
        builder.setContentText(C0());
        builder.setContentIntent(service);
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("default", D0(), 2));
        builder.setChannelId("default");
        startForeground(1000, builder.build(), 16);
    }

    public boolean B0(byte[] bArr, byte[] bArr2) {
        if (new X6.b(bArr, bArr2).k() == this.f32366w0) {
            return true;
        }
        this.f32364u0 = 254;
        return false;
    }

    protected String C0() {
        return getString(R$string.ble_notify_message);
    }

    protected String D0() {
        return getString(R$string.ble_notify_title);
    }

    public X6.b E0(long j10) {
        X6.c cVar = new X6.c(this);
        try {
            return com.miwa.alv2core.ble.d.y(cVar.getReadableDatabase(), j10);
        } finally {
            cVar.close();
        }
    }

    protected void F0(byte[] bArr, int i10) {
        if (bArr.length < 2) {
            G("データ異常");
            N();
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10);
        switch (byteBufferWrap.getShort()) {
            case 513:
                G("受信:キー情報通知");
                this.f32359p0.h(bArr, i10);
                break;
            case 514:
                G("受信:キー付属情報通知");
                this.f32359p0.e(bArr, i10);
                break;
            case 515:
                G("受信:オーディット書込み要求");
                this.f32359p0.b(bArr, i10);
                break;
            case 516:
            default:
                G("受信:未対応のコマンド:");
                break;
            case 517:
                G("受信:有効判定結果通知:" + ((int) byteBufferWrap.get()));
                this.f32359p0.d(bArr, i10);
                break;
        }
    }

    protected void G0(byte[] bArr, int i10) {
        byte b10 = bArr[0];
        if (b10 == 2) {
            this.f32359p0.f(bArr, i10);
        } else {
            if (b10 != 5) {
                return;
            }
            this.f32359p0.g(bArr, i10);
        }
    }

    public boolean H0(byte[] bArr) {
        X6.e eVar = new X6.e(this);
        try {
            eVar.c();
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 4, bArr2, 0, 8);
            X6.d dVar = new X6.d(bArr2);
            G(String.format(Locale.US, "date=%s roomType=%d, room=%d, batt=%d", f32354D0.format(dVar.b()), Integer.valueOf(dVar.d()), Long.valueOf(dVar.c()), Byte.valueOf(dVar.a())));
            dVar.e(eVar.a());
            return true;
        } catch (Exception e10) {
            G(Log.getStackTraceString(e10));
            return false;
        } finally {
            eVar.close();
        }
    }

    public long I0(byte[] bArr, byte[] bArr2) {
        X6.b bVar = new X6.b(bArr, bArr2);
        X6.c cVar = new X6.c(this);
        try {
            SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
            if (bVar.k() != 0) {
                Iterator<X6.b> it = X6.b.p(writableDatabase).iterator();
                while (it.hasNext()) {
                    if (it.next().k() == 0) {
                        return -1L;
                    }
                }
                return bVar.o(writableDatabase);
            }
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
            calendar.clear();
            calendar.set(2099, 11, 31, 23, 59);
            bVar.s(calendar.getTime());
            X6.b.c(writableDatabase);
            return bVar.o(writableDatabase);
        } finally {
            cVar.close();
        }
    }

    public void J0(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 4, bArr2, 0, 16);
        f fVarA = f.a(this);
        fVarA.j(bArr2);
        fVarA.i(this);
        G(String.format(Locale.US, "error:%02x roomType=%d spNo=%d batt=%d date=%s, room=%d", Integer.valueOf(fVarA.d()), Integer.valueOf(fVarA.f()), Integer.valueOf(fVarA.g()), Integer.valueOf(fVarA.b()), f32354D0.format(fVarA.c()), Long.valueOf(fVarA.e())));
    }

    public void K0(boolean z10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
        byteBufferAllocate.putShort((short) 516);
        byteBufferAllocate.put((byte) (!z10 ? 1 : 0));
        G("送信:オーディット応答");
        h0(byteBufferAllocate.array(), (byte) 3, 200);
    }

    public void N0() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(138);
        byteBufferAllocate.putShort((short) 514);
        byteBufferAllocate.put(this.f32358o0.j());
        byteBufferAllocate.putInt((int) this.f32358o0.k());
        long time = 0;
        byteBufferAllocate.putInt((int) ((this.f32358o0.l() == null || this.f32358o0.l().size() < 1) ? 0L : this.f32358o0.l().get(0).longValue()));
        byteBufferAllocate.putInt((int) ((this.f32358o0.l() == null || this.f32358o0.l().size() < 2) ? 0L : this.f32358o0.l().get(1).longValue()));
        byteBufferAllocate.putInt((int) ((this.f32358o0.l() == null || this.f32358o0.l().size() < 3) ? 0L : this.f32358o0.l().get(2).longValue()));
        byteBufferAllocate.putInt((int) ((this.f32358o0.l() == null || this.f32358o0.l().size() < 4) ? 0L : this.f32358o0.l().get(3).longValue()));
        byteBufferAllocate.putInt((int) ((this.f32358o0.l() == null || this.f32358o0.l().size() < 5) ? 0L : this.f32358o0.l().get(4).longValue()));
        byteBufferAllocate.putLong(this.f32358o0.g().getTime());
        byteBufferAllocate.putLong(this.f32358o0.h().getTime());
        byteBufferAllocate.putShort((short) this.f32358o0.m());
        byte[] bytes = this.f32358o0.i().getBytes(Charset.forName("UTF-8"));
        if (bytes.length >= 30) {
            byteBufferAllocate.put(bytes, 0, 30);
        } else {
            byteBufferAllocate.put(bytes);
            byteBufferAllocate.put(new byte[30 - bytes.length]);
        }
        f fVarA = f.a(this);
        if (fVarA == null || fVarA.d() == 0) {
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.put((byte) 0);
            byteBufferAllocate.put((byte) 0);
            byteBufferAllocate.put((byte) 0);
            byteBufferAllocate.put((byte) 0);
        } else {
            byteBufferAllocate.putInt((int) fVarA.e());
            byteBufferAllocate.put((byte) fVarA.d());
            byteBufferAllocate.put((byte) fVarA.f());
            byteBufferAllocate.put((byte) fVarA.g());
            byteBufferAllocate.put((byte) fVarA.b());
            time = fVarA.c().getTime();
        }
        byteBufferAllocate.putLong(time);
        G("送信:ATTデータ");
        h0(byteBufferAllocate.array(), (byte) 3, 2000);
    }

    public void O0() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(222);
        byteBufferAllocate.putShort((short) 513);
        byteBufferAllocate.put(this.f32358o0.z());
        byteBufferAllocate.put(this.f32358o0.A());
        byteBufferAllocate.put(this.f32358o0.B());
        byteBufferAllocate.put(this.f32358o0.C());
        G("送信:カードデータ");
        h0(byteBufferAllocate.array(), (byte) 3, 1500);
    }

    public void P0() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(222);
        byteBufferAllocate.putShort((short) 513);
        byteBufferAllocate.put(this.f32362s0.o());
        G("送信:カードデータVERIFY");
        h0(byteBufferAllocate.array(), (byte) 3, 2000);
    }

    public boolean Q0(byte b10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
        byteBufferAllocate.putShort((short) 769);
        byteBufferAllocate.put(b10);
        G("送信:RSSI閾値");
        h0(byteBufferAllocate.array(), (byte) 3, 200);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (r6.f32358o0.k() == r7.f32439c) goto L53;
     */
    @Override // com.miwa.alv2core.ble.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected com.miwa.alv2core.ble.c.C0312c S(byte[] bArr, int i10) {
        int i11;
        com.miwa.alv2core.ble.c.C0312c c0312cS = super.S(bArr, i10);
        if (c0312cS == null) {
            return null;
        }
        G(String.format(Locale.ROOT, "ADV:roomType=%d, room=%d, rssi_offset=%d, recvRssi=%d", Integer.valueOf(c0312cS.f32438b), Long.valueOf(c0312cS.f32439c), Byte.valueOf(c0312cS.f32440d), Integer.valueOf(i10)));
        G(String.format(Locale.US, "rssiTh:%d, commonRssiTh:%d", Integer.valueOf(this.f32368y0), Integer.valueOf(this.f32369z0)));
        W6.b bVar = this.f32359p0;
        if (bVar == this.f32356B0) {
            if (this.f32368y0 + c0312cS.f32440d > i10 || X6.b.a.a(c0312cS.f32438b) != 255 || c0312cS.f32439c != this.f32366w0) {
                return null;
            }
        } else {
            if (bVar != this.f32357C0) {
                if (X6.b.a.a(c0312cS.f32438b) != 2 && (i11 = c0312cS.f32438b) != 250) {
                    if (i11 == 255) {
                        return null;
                    }
                    if ((i11 == 0 ? this.f32369z0 : this.f32368y0) + c0312cS.f32440d > i10) {
                        return null;
                    }
                    this.f32400D = 2;
                    return c0312cS;
                }
                if (this.f32368y0 + c0312cS.f32440d > i10) {
                    return null;
                }
                if (c0312cS.f32438b == 250) {
                    if (this.f32358o0.k() != 0) {
                    }
                    this.f32400D = 1;
                    return null;
                }
                if (this.f32358o0.k() != 0 && this.f32358o0.k() != c0312cS.f32439c) {
                    Iterator<Long> it = this.f32358o0.l().iterator();
                    while (it.hasNext()) {
                        if (it.next().longValue() == c0312cS.f32439c) {
                        }
                    }
                    this.f32400D = 1;
                    return null;
                }
                this.f32400D = 2;
                return c0312cS;
            }
            if (this.f32368y0 + c0312cS.f32440d > i10 || X6.b.a.a(c0312cS.f32438b) == 255) {
                return null;
            }
        }
        return c0312cS;
    }

    @Override // com.miwa.alv2core.ble.c
    protected void Z(byte b10, byte[] bArr, int i10) {
        G(String.format("受信:%02x:%s", Byte.valueOf(b10), W6.a.b(bArr, 0, i10)));
        if (b10 == 0) {
            a0(bArr, i10);
        } else if (b10 == 1) {
            G0(bArr, i10);
        } else {
            if (b10 != 2) {
                return;
            }
            F0(bArr, i10);
        }
    }

    @Override // com.miwa.alv2core.ble.c
    protected void b0() {
        this.f32359p0.a();
    }

    @Override // com.miwa.alv2core.ble.c
    protected void c0() {
        W6.b bVar = this.f32359p0;
        if (bVar == this.f32356B0) {
            if (this.f32364u0 == 254 && this.f32414f == null) {
                this.f32364u0 = 249;
            }
            M0(this.f32364u0, this.f32365v0);
            return;
        }
        if (bVar == this.f32357C0) {
            if (this.f32364u0 == 254) {
                this.f32364u0 = 249;
            }
            g0(102, this.f32364u0);
            return;
        }
        com.miwa.alv2core.ble.c.C0312c c0312c = this.f32414f;
        if (c0312c != null) {
            L0(c0312c.f32437a, 100, this.f32364u0, c0312c.f32439c, c0312c.f32438b);
            return;
        }
        if (this.f32364u0 == 254) {
            int i10 = this.f32400D;
            if (i10 == 0) {
                this.f32364u0 = 249;
            } else if (i10 == 1) {
                this.f32364u0 = 250;
            }
        }
        L0("", 100, this.f32364u0, 0L, 0);
    }

    @Override // com.miwa.alv2core.ble.c
    protected void d0() {
        this.f32359p0.c();
    }

    @Override // com.miwa.alv2core.ble.c, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f32362s0 = i.b(this);
        this.f32364u0 = 254;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        int intExtra;
        String str;
        if (intent == null) {
            N();
            return 2;
        }
        if (!com.miwa.alv2core.ble.b.a(intent.getStringExtra("ext_serial"))) {
            N();
            return 2;
        }
        if ("action_scan_stop".equals(intent.getAction())) {
            com.miwa.alv2core.ble.c.d dVar = this.f32413e;
            if (dVar != com.miwa.alv2core.ble.c.d.WAIT_DISC && dVar != com.miwa.alv2core.ble.c.d.WAIT_STOP) {
                p0();
                this.f32364u0 = 252;
                N();
            }
            return 2;
        }
        R0();
        if (!"action_auth".equals(intent.getAction())) {
            if ("action_recv".equals(intent.getAction())) {
                if (this.f32413e == com.miwa.alv2core.ble.c.d.DISC) {
                    this.f32359p0 = this.f32356B0;
                    this.f32368y0 = intent.getIntExtra("ext_rssi_th", -70);
                    intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
                    long longExtra = intent.getLongExtra("ext_recv_room", -1L);
                    this.f32366w0 = longExtra;
                    this.f32424p = 60;
                    str = String.format(Locale.US, "scan_recv room=%d", Long.valueOf(longExtra));
                    G(str);
                }
            } else if ("action_set_rssi".equals(intent.getAction()) && this.f32413e == com.miwa.alv2core.ble.c.d.DISC) {
                this.f32359p0 = this.f32357C0;
                this.f32368y0 = intent.getIntExtra("ext_rssi_th", -70);
                this.f32369z0 = intent.getIntExtra("ext_common_rssi_th", -65);
                intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
                this.f32367x0 = intent.getByteExtra("ext_set_rssi", (byte) 0);
            }
            intExtra = 1000;
        } else if (this.f32413e == com.miwa.alv2core.ble.c.d.DISC) {
            com.miwa.alv2core.ble.d dVar2 = (com.miwa.alv2core.ble.d) E0(intent.getLongExtra("ext_key_id", -1L));
            this.f32358o0 = dVar2;
            if (dVar2 == null) {
                G("鍵データがありません");
                this.f32364u0 = 251;
                N();
                return 2;
            }
            this.f32359p0 = this.f32355A0;
            this.f32368y0 = intent.getIntExtra("ext_rssi_th", -70);
            this.f32369z0 = intent.getIntExtra("ext_common_rssi_th", -65);
            intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
            this.f32363t0 = intent.getBooleanExtra("ext_key_cache", true);
            this.f32410b = intent.getStringArrayExtra("ext_filter_mac");
            this.f32424p = 0;
            str = String.format(Locale.US, "scan_auth room=%d", Long.valueOf(this.f32358o0.k()));
            G(str);
        } else {
            intExtra = 1000;
        }
        if (this.f32413e == com.miwa.alv2core.ble.c.d.DISC) {
            if (!U()) {
                this.f32364u0 = 253;
            } else if (!f0(intExtra)) {
                G("スキャンの開始に失敗しました");
            }
            N();
        }
        return 2;
    }
}
