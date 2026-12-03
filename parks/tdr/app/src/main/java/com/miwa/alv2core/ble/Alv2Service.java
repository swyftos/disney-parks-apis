package com.miwa.alv2core.ble;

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
import p004b7.f;
import p004b7.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class Alv2Service extends com.miwa.alv2core.ble.c {
    private static DateFormat D0 = new SimpleDateFormat("yy/MM/dd HH:mm");
    private a7.b A0 = new a();
    private a7.b B0 = new b();
    private a7.b C0 = new c();
    private com.miwa.alv2core.ble.d o0;
    private a7.b p0;
    private byte[] q0;
    private byte[] r0;
    private i s0;
    private boolean t0;
    private int u0;
    private long v0;
    private long w0;
    private byte x0;
    private int y0;
    private int z0;

    class a extends a7.b {
        private d a;

        a() {
        }

        @Override // a7.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED MAC=" + strT);
            Alv2Service alv2Service = Alv2Service.this;
            alv2Service.y = null;
            if (strT != null && alv2Service.t0) {
                alv2Service.y = alv2Service.V(strT);
            }
            Alv2Service alv2Service2 = Alv2Service.this;
            p004b7.a aVar = alv2Service2.y;
            if (aVar != null) {
                this.a = d.KEY_LOAD_REQ;
                alv2Service2.j0(aVar.c());
            } else {
                this.a = d.KEY_EX_REQ;
                if (alv2Service2.i0()) {
                    return;
                }
                Alv2Service.this.N();
            }
        }

        @Override // a7.b
        public void b(byte[] bArr, int i) {
            boolean zH0 = Alv2Service.this.H0(bArr);
            this.a = d.AUDIT_RES;
            Alv2Service.this.K0(zH0);
        }

        @Override // a7.b
        public void c() {
            Alv2Service.this.G("onTxEnd");
            int iOrdinal = this.a.ordinal();
            if (iOrdinal == 2) {
                this.a = d.KEY_DATA;
                Alv2Service.this.O0();
            } else {
                if (iOrdinal != 5) {
                    return;
                }
                i();
            }
        }

        @Override // a7.b
        public void d(byte[] bArr, int i) {
            if (i >= 3) {
                byte b = bArr[2];
                if (b == 0) {
                    Alv2Service.this.G("onAuthRes: Success:00");
                    i iVar = Alv2Service.this.s0;
                    iVar.n(iVar.m() + 1);
                    com.miwa.alv2core.ble.c.m0 = Alv2Service.this.f.c;
                    com.miwa.alv2core.ble.c.n0 = new Date();
                    if (b7.b.a.a(Alv2Service.this.f.b) == 2) {
                        Alv2Service alv2Service = Alv2Service.this;
                        if (alv2Service.t0 && alv2Service.y == null) {
                            alv2Service.u0 = bArr[2];
                            this.a = d.KEY_SAVE;
                            alv2Service.k0(alv2Service.o0.h());
                            return;
                        }
                    }
                    Alv2Service alv2Service2 = Alv2Service.this;
                    alv2Service2.u0 = bArr[2];
                    alv2Service2.N();
                    return;
                }
                if (b == 1 && 20 <= i) {
                    Alv2Service.this.G(String.format("onAuthRes: res=%02x", Byte.valueOf(bArr[4])));
                    i iVar2 = Alv2Service.this.s0;
                    iVar2.n(iVar2.m() + 1);
                    Alv2Service alv2Service3 = Alv2Service.this;
                    alv2Service3.u0 = bArr[4];
                    alv2Service3.J0(bArr);
                    Alv2Service.this.N();
                    return;
                }
            }
            Alv2Service.this.G("onAuthRes:lengthError");
            Alv2Service.this.N();
        }

        @Override // a7.b
        public void f(byte[] bArr, int i) {
            if (!Alv2Service.this.W(bArr, i)) {
                Alv2Service.this.G("鍵交換失敗");
                Alv2Service.this.N();
            } else if (b7.b.a.a(Alv2Service.this.f.b) == 250) {
                this.a = d.KEY_ATT_DATA;
                Alv2Service.this.N0();
            } else {
                this.a = d.KEY_DATA;
                Alv2Service.this.O0();
            }
        }

        @Override // a7.b
        public void g(byte[] bArr, int i) {
            if (!Alv2Service.this.X(bArr, i)) {
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.y = null;
                this.a = d.KEY_EX_REQ;
                alv2Service.i0();
                return;
            }
            if (b7.b.a.a(Alv2Service.this.f.b) == 250) {
                this.a = d.KEY_ATT_DATA;
                Alv2Service.this.N0();
            } else {
                this.a = d.KEY_DATA;
                Alv2Service.this.O0();
            }
        }

        protected void i() {
            Alv2Service alv2Service = Alv2Service.this;
            p004b7.a aVar = alv2Service.y;
            if (aVar != null) {
                alv2Service.e0(aVar);
            }
            Alv2Service.this.N();
        }
    }

    class b extends a7.b {
        b() {
        }

        @Override // a7.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED-PC:" + strT);
            Alv2Service.this.i0();
        }

        @Override // a7.b
        public void d(byte[] bArr, int i) {
            Alv2Service alv2Service = Alv2Service.this;
            if (alv2Service.q0 == null || alv2Service.r0 == null) {
                alv2Service.G("onAuthRes 不正な順序でコマンドを受診");
                Alv2Service.this.N();
                return;
            }
            if (i < 3) {
                alv2Service.G("onAuthRes 不正なコマンドを受診");
                Alv2Service.this.N();
                return;
            }
            byte b = bArr[2];
            if (b != 0) {
                alv2Service.G(String.format("onAuthRes ERROR:res=%02x", Byte.valueOf(b)));
                return;
            }
            alv2Service.G("onAuthRes Success:00");
            Alv2Service alv2Service2 = Alv2Service.this;
            alv2Service2.v0 = alv2Service2.I0(alv2Service2.s0.o(), Alv2Service.this.r0);
            Alv2Service alv2Service3 = Alv2Service.this;
            alv2Service3.u0 = 0;
            alv2Service3.l0(111, 0);
            Alv2Service.this.P(500);
        }

        @Override // a7.b
        public void e(byte[] bArr, int i) {
            byte[] bArr2;
            if (120 <= i - 2) {
                byte[] bArr3 = new byte[120];
                Alv2Service.this.r0 = bArr3;
                System.arraycopy(bArr, 2, bArr3, 0, 120);
            }
            Alv2Service alv2Service = Alv2Service.this;
            byte[] bArr4 = alv2Service.q0;
            if (bArr4 == null || (bArr2 = alv2Service.r0) == null) {
                alv2Service.G("不正な順序でコマンドを受信");
                Alv2Service.this.N();
            } else if (alv2Service.B0(bArr4, bArr2)) {
                Alv2Service.this.P0();
            } else {
                Alv2Service.this.m0((short) 5, null);
                Alv2Service.this.N();
            }
        }

        @Override // a7.b
        public void f(byte[] bArr, int i) {
            if (Alv2Service.this.W(bArr, i)) {
                return;
            }
            Alv2Service.this.G("鍵交換失敗");
            Alv2Service.this.N();
        }

        @Override // a7.b
        public void h(byte[] bArr, int i) {
            if (220 <= i - 2) {
                byte[] bArr2 = new byte[220];
                Alv2Service.this.q0 = bArr2;
                System.arraycopy(bArr, 2, bArr2, 0, 220);
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.s0.f(alv2Service.q0);
                Alv2Service alv2Service2 = Alv2Service.this;
                alv2Service2.s0.l(alv2Service2);
            }
        }
    }

    class c extends a7.b {
        private e a;

        c() {
        }

        @Override // a7.b
        public void a() {
            String strT = Alv2Service.this.T();
            Alv2Service.this.G("CONNECTED-PC:" + strT);
            this.a = e.KEY_EX_REQ;
            Alv2Service.this.i0();
        }

        @Override // a7.b
        public void c() {
            if (this.a.ordinal() != 1) {
                return;
            }
            i();
        }

        @Override // a7.b
        public void f(byte[] bArr, int i) {
            if (!Alv2Service.this.W(bArr, i)) {
                Alv2Service.this.G("鍵交換失敗");
                Alv2Service.this.N();
            } else {
                this.a = e.SET_RSSI;
                Alv2Service alv2Service = Alv2Service.this;
                alv2Service.Q0(alv2Service.x0);
            }
        }

        protected void i() {
            Alv2Service alv2Service = Alv2Service.this;
            alv2Service.u0 = 0;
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

    private void L0(String str, int i, int i2, long j, int i3) {
        G(String.format("sendBroadcast res=%02x", Integer.valueOf(i2)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", i);
        intent.putExtra("ext_result", i2);
        intent.putExtra("ext_unlock_room", j);
        intent.putExtra("ext_unlock_room_type", i3);
        intent.putExtra("ext_bt_max", str);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    private void M0(int i, long j) {
        G(String.format("sendBroadcastRecvKeyId res=%02x", Integer.valueOf(i)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", 101);
        intent.putExtra("ext_result", i);
        intent.putExtra("ext_key_id", j);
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
        if (new p004b7.b(bArr, bArr2).k() == this.w0) {
            return true;
        }
        this.u0 = 254;
        return false;
    }

    protected String C0() {
        return getString(R$string.ble_notify_message);
    }

    protected String D0() {
        return getString(R$string.ble_notify_title);
    }

    public p004b7.b E0(long j) {
        p004b7.c cVar = new p004b7.c(this);
        try {
            return com.miwa.alv2core.ble.d.y(cVar.getReadableDatabase(), j);
        } finally {
            cVar.close();
        }
    }

    protected void F0(byte[] bArr, int i) {
        if (bArr.length < 2) {
            G("データ異常");
            N();
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i);
        switch (byteBufferWrap.getShort()) {
            case 513:
                G("受信:キー情報通知");
                this.p0.h(bArr, i);
                break;
            case 514:
                G("受信:キー付属情報通知");
                this.p0.e(bArr, i);
                break;
            case 515:
                G("受信:オーディット書込み要求");
                this.p0.b(bArr, i);
                break;
            case 516:
            default:
                G("受信:未対応のコマンド:");
                break;
            case 517:
                G("受信:有効判定結果通知:" + ((int) byteBufferWrap.get()));
                this.p0.d(bArr, i);
                break;
        }
    }

    protected void G0(byte[] bArr, int i) {
        byte b2 = bArr[0];
        if (b2 == 2) {
            this.p0.f(bArr, i);
        } else {
            if (b2 != 5) {
                return;
            }
            this.p0.g(bArr, i);
        }
    }

    public boolean H0(byte[] bArr) {
        p004b7.e eVar = new p004b7.e(this);
        try {
            eVar.c();
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 4, bArr2, 0, 8);
            p004b7.d dVar = new p004b7.d(bArr2);
            G(String.format(Locale.US, "date=%s roomType=%d, room=%d, batt=%d", D0.format(dVar.b()), Integer.valueOf(dVar.d()), Long.valueOf(dVar.c()), Byte.valueOf(dVar.a())));
            dVar.e(eVar.a());
            return true;
        } catch (Exception e2) {
            G(Log.getStackTraceString(e2));
            return false;
        } finally {
            eVar.close();
        }
    }

    public long I0(byte[] bArr, byte[] bArr2) {
        p004b7.b bVar = new p004b7.b(bArr, bArr2);
        p004b7.c cVar = new p004b7.c(this);
        try {
            SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
            if (bVar.k() != 0) {
                Iterator<p004b7.b> it = p004b7.b.p(writableDatabase).iterator();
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
            p004b7.b.c(writableDatabase);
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
        G(String.format(Locale.US, "error:%02x roomType=%d spNo=%d batt=%d date=%s, room=%d", Integer.valueOf(fVarA.d()), Integer.valueOf(fVarA.f()), Integer.valueOf(fVarA.g()), Integer.valueOf(fVarA.b()), D0.format(fVarA.c()), Long.valueOf(fVarA.e())));
    }

    public void K0(boolean z) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
        byteBufferAllocate.putShort((short) 516);
        byteBufferAllocate.put((byte) (!z ? 1 : 0));
        G("送信:オーディット応答");
        h0(byteBufferAllocate.array(), (byte) 3, 200);
    }

    public void N0() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(138);
        byteBufferAllocate.putShort((short) 514);
        byteBufferAllocate.put(this.o0.j());
        byteBufferAllocate.putInt((int) this.o0.k());
        long time = 0;
        byteBufferAllocate.putInt((int) ((this.o0.l() == null || this.o0.l().size() < 1) ? 0L : this.o0.l().get(0).longValue()));
        byteBufferAllocate.putInt((int) ((this.o0.l() == null || this.o0.l().size() < 2) ? 0L : this.o0.l().get(1).longValue()));
        byteBufferAllocate.putInt((int) ((this.o0.l() == null || this.o0.l().size() < 3) ? 0L : this.o0.l().get(2).longValue()));
        byteBufferAllocate.putInt((int) ((this.o0.l() == null || this.o0.l().size() < 4) ? 0L : this.o0.l().get(3).longValue()));
        byteBufferAllocate.putInt((int) ((this.o0.l() == null || this.o0.l().size() < 5) ? 0L : this.o0.l().get(4).longValue()));
        byteBufferAllocate.putLong(this.o0.g().getTime());
        byteBufferAllocate.putLong(this.o0.h().getTime());
        byteBufferAllocate.putShort((short) this.o0.m());
        byte[] bytes = this.o0.i().getBytes(Charset.forName("UTF-8"));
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
        byteBufferAllocate.put(this.o0.z());
        byteBufferAllocate.put(this.o0.A());
        byteBufferAllocate.put(this.o0.B());
        byteBufferAllocate.put(this.o0.C());
        G("送信:カードデータ");
        h0(byteBufferAllocate.array(), (byte) 3, 1500);
    }

    public void P0() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(222);
        byteBufferAllocate.putShort((short) 513);
        byteBufferAllocate.put(this.s0.o());
        G("送信:カードデータVERIFY");
        h0(byteBufferAllocate.array(), (byte) 3, 2000);
    }

    public boolean Q0(byte b2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
        byteBufferAllocate.putShort((short) 769);
        byteBufferAllocate.put(b2);
        G("送信:RSSI閾値");
        h0(byteBufferAllocate.array(), (byte) 3, 200);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (r6.o0.k() == r7.c) goto L53;
     */
    @Override // com.miwa.alv2core.ble.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected com.miwa.alv2core.ble.c.C0078c S(byte[] bArr, int i) {
        int i2;
        com.miwa.alv2core.ble.c.C0078c c0078cS = super.S(bArr, i);
        if (c0078cS == null) {
            return null;
        }
        G(String.format(Locale.ROOT, "ADV:roomType=%d, room=%d, rssi_offset=%d, recvRssi=%d", Integer.valueOf(c0078cS.b), Long.valueOf(c0078cS.c), Byte.valueOf(c0078cS.d), Integer.valueOf(i)));
        G(String.format(Locale.US, "rssiTh:%d, commonRssiTh:%d", Integer.valueOf(this.y0), Integer.valueOf(this.z0)));
        a7.b bVar = this.p0;
        if (bVar == this.B0) {
            if (this.y0 + c0078cS.d > i || b7.b.a.a(c0078cS.b) != 255 || c0078cS.c != this.w0) {
                return null;
            }
        } else {
            if (bVar != this.C0) {
                if (b7.b.a.a(c0078cS.b) != 2 && (i2 = c0078cS.b) != 250) {
                    if (i2 == 255) {
                        return null;
                    }
                    if ((i2 == 0 ? this.z0 : this.y0) + c0078cS.d > i) {
                        return null;
                    }
                    this.D = 2;
                    return c0078cS;
                }
                if (this.y0 + c0078cS.d > i) {
                    return null;
                }
                if (c0078cS.b == 250) {
                    if (this.o0.k() != 0) {
                    }
                    this.D = 1;
                    return null;
                }
                if (this.o0.k() != 0 && this.o0.k() != c0078cS.c) {
                    Iterator<Long> it = this.o0.l().iterator();
                    while (it.hasNext()) {
                        if (it.next().longValue() == c0078cS.c) {
                        }
                    }
                    this.D = 1;
                    return null;
                }
                this.D = 2;
                return c0078cS;
            }
            if (this.y0 + c0078cS.d > i || b7.b.a.a(c0078cS.b) == 255) {
                return null;
            }
        }
        return c0078cS;
    }

    @Override // com.miwa.alv2core.ble.c
    protected void Z(byte b2, byte[] bArr, int i) {
        G(String.format("受信:%02x:%s", Byte.valueOf(b2), a7.a.b(bArr, 0, i)));
        if (b2 == 0) {
            a0(bArr, i);
        } else if (b2 == 1) {
            G0(bArr, i);
        } else {
            if (b2 != 2) {
                return;
            }
            F0(bArr, i);
        }
    }

    @Override // com.miwa.alv2core.ble.c
    protected void b0() {
        this.p0.a();
    }

    @Override // com.miwa.alv2core.ble.c
    protected void c0() {
        a7.b bVar = this.p0;
        if (bVar == this.B0) {
            if (this.u0 == 254 && this.f == null) {
                this.u0 = 249;
            }
            M0(this.u0, this.v0);
            return;
        }
        if (bVar == this.C0) {
            if (this.u0 == 254) {
                this.u0 = 249;
            }
            g0(102, this.u0);
            return;
        }
        com.miwa.alv2core.ble.c.C0078c c0078c = this.f;
        if (c0078c != null) {
            L0(c0078c.a, 100, this.u0, c0078c.c, c0078c.b);
            return;
        }
        if (this.u0 == 254) {
            int i = this.D;
            if (i == 0) {
                this.u0 = 249;
            } else if (i == 1) {
                this.u0 = 250;
            }
        }
        L0("", 100, this.u0, 0L, 0);
    }

    @Override // com.miwa.alv2core.ble.c
    protected void d0() {
        this.p0.c();
    }

    @Override // com.miwa.alv2core.ble.c, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.s0 = i.b(this);
        this.u0 = 254;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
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
            com.miwa.alv2core.ble.c.d dVar = this.e;
            if (dVar != com.miwa.alv2core.ble.c.d.WAIT_DISC && dVar != com.miwa.alv2core.ble.c.d.WAIT_STOP) {
                p0();
                this.u0 = 252;
                N();
            }
            return 2;
        }
        R0();
        if (!"action_auth".equals(intent.getAction())) {
            if ("action_recv".equals(intent.getAction())) {
                if (this.e == com.miwa.alv2core.ble.c.d.DISC) {
                    this.p0 = this.B0;
                    this.y0 = intent.getIntExtra("ext_rssi_th", -70);
                    intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
                    long longExtra = intent.getLongExtra("ext_recv_room", -1L);
                    this.w0 = longExtra;
                    this.p = 60;
                    str = String.format(Locale.US, "scan_recv room=%d", Long.valueOf(longExtra));
                    G(str);
                }
            } else if ("action_set_rssi".equals(intent.getAction()) && this.e == com.miwa.alv2core.ble.c.d.DISC) {
                this.p0 = this.C0;
                this.y0 = intent.getIntExtra("ext_rssi_th", -70);
                this.z0 = intent.getIntExtra("ext_common_rssi_th", -65);
                intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
                this.x0 = intent.getByteExtra("ext_set_rssi", (byte) 0);
            }
            intExtra = 1000;
        } else if (this.e == com.miwa.alv2core.ble.c.d.DISC) {
            com.miwa.alv2core.ble.d dVar2 = (com.miwa.alv2core.ble.d) E0(intent.getLongExtra("ext_key_id", -1L));
            this.o0 = dVar2;
            if (dVar2 == null) {
                G("鍵データがありません");
                this.u0 = 251;
                N();
                return 2;
            }
            this.p0 = this.A0;
            this.y0 = intent.getIntExtra("ext_rssi_th", -70);
            this.z0 = intent.getIntExtra("ext_common_rssi_th", -65);
            intExtra = intent.getIntExtra("ext_scan_timeout", ModuleDescriptor.MODULE_VERSION);
            this.t0 = intent.getBooleanExtra("ext_key_cache", true);
            this.b = intent.getStringArrayExtra("ext_filter_mac");
            this.p = 0;
            str = String.format(Locale.US, "scan_auth room=%d", Long.valueOf(this.o0.k()));
            G(str);
        } else {
            intExtra = 1000;
        }
        if (this.e == com.miwa.alv2core.ble.c.d.DISC) {
            if (!U()) {
                this.u0 = 253;
            } else if (!f0(intExtra)) {
                G("スキャンの開始に失敗しました");
            }
            N();
        }
        return 2;
    }
}
