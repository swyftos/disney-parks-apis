package com.miwa.alv2core.ble;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.location.LocationManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import com.uecc.UEccUtility;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p004b7.g;
import p004b7.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class c extends Service implements BluetoothAdapter.LeScanCallback {
    private static final UUID X = UUID.fromString("36B40000-42AB-4add-B2DC-E178C20D7DEB");
    private static final UUID Y = UUID.fromString("36B40100-42AB-4add-B2DC-E178C20D7DEB");
    private static final UUID Z = UUID.fromString("36B40200-42AB-4add-B2DC-E178C20D7DEB");
    private static final UUID i0 = UUID.fromString("37B40000-42AB-4ADD-B2DC-E178C20D7DEB");
    private static final UUID j0 = UUID.fromString("37B40100-42AB-4ADD-B2DC-E178C20D7DEB");
    private static final UUID k0 = UUID.fromString("37B40200-42AB-4ADD-B2DC-E178C20D7DEB");
    private static final UUID l0 = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    protected static long m0 = -1;
    protected static Date n0 = new Date(0);
    protected Date A;
    protected int B;
    private int C;
    protected int D;
    private BluetoothAdapter E;
    private BluetoothManager F;
    private BluetoothGatt G;
    private BluetoothGattCharacteristic H;
    private BluetoothGattCharacteristic I;
    private BluetoothGattDescriptor J;
    protected ArrayList<g> V;
    protected i W;
    private int a;
    protected String[] b;
    private Timer c;
    protected Handler d;
    protected d e;
    protected C0078c f;
    private byte[] g;
    private byte h;
    private int i;
    private int j;
    private byte[] k;
    private byte l;
    private int m;
    private boolean n;
    private int o;
    protected int p;
    protected boolean q;
    private int r;
    protected UEccUtility s = new UEccUtility();
    private final SecureRandom t = new SecureRandom();
    private Cipher u;
    private byte[] v;
    protected byte[] w;
    protected boolean x;
    protected p004b7.a y;
    protected Date z;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Date date = new Date();
            switch (c.this.e.ordinal()) {
                case 1:
                    if (c.this.a < date.getTime() - c.this.z.getTime()) {
                        c.this.G("scan timeout");
                        c.this.p0();
                        c.this.N();
                    }
                    break;
                case 2:
                    if (7000 < date.getTime() - c.this.z.getTime()) {
                        c.this.G("connect timeout");
                        c.this.N();
                    }
                    break;
                case 3:
                    if (2500 < date.getTime() - c.this.z.getTime()) {
                        c cVar = c.this;
                        int i = cVar.B;
                        cVar.B = 1 + i;
                        if (i >= 10) {
                            cVar.G("discover retry over");
                            c.this.N();
                        } else {
                            cVar.G("DISCOVER RETRY:" + c.this.B);
                            c.this.z = new Date();
                            c.this.G.discoverServices();
                        }
                    }
                    break;
                case 4:
                    if (2000 < date.getTime() - c.this.z.getTime()) {
                        c.this.G("update cccd failed");
                        c.this.N();
                    }
                    break;
                case 5:
                case 8:
                default:
                    if (4000 < date.getTime() - c.this.z.getTime()) {
                        c.this.G("sv timeout");
                        c.this.N();
                    }
                    break;
                case 6:
                    int i2 = c.this.p;
                    if (i2 != 0 && i2 < date.getTime() - c.this.z.getTime()) {
                        c cVar2 = c.this;
                        if (!cVar2.n) {
                            if ((cVar2.f.e ? ((cVar2.m - 1) * 18) + 14 : ((cVar2.m - 1) * 19) + 16) < cVar2.k.length) {
                                cVar2.C();
                            }
                        }
                        break;
                    }
                    break;
                case 7:
                    if (300 < date.getTime() - c.this.z.getTime()) {
                        c.this.z = new Date();
                        c cVar3 = c.this;
                        int i3 = cVar3.B;
                        cVar3.B = i3 + 1;
                        if (i3 >= 10) {
                            cVar3.G("rx retry over");
                            c.this.N();
                        } else {
                            cVar3.G("RX timeout RETRY:" + c.this.B);
                            c cVar4 = c.this;
                            cVar4.m0((short) 21, new byte[]{2, (byte) (cVar4.j + 1)});
                        }
                    }
                    break;
                case 9:
                    if (c.this.o < date.getTime() - c.this.z.getTime()) {
                        c cVar5 = c.this;
                        int i4 = cVar5.B;
                        cVar5.B = 1 + i4;
                        if (i4 >= 10) {
                            cVar5.G("ack timeout");
                            c.this.N();
                        } else {
                            cVar5.G("TX RETRY:" + c.this.B);
                            c.this.z = new Date();
                            c cVar6 = c.this;
                            cVar6.m = 0;
                            cVar6.o0(d.TX);
                            c.this.C();
                        }
                    }
                    break;
                case 10:
                    if (80 < date.getTime() - c.this.A.getTime()) {
                        c cVar7 = c.this;
                        cVar7.m = 0;
                        cVar7.z = new Date();
                        c.this.o0(d.TX);
                        c.this.C();
                    }
                    break;
                case 11:
                    if (4000 < date.getTime() - c.this.z.getTime()) {
                        c.this.G("disconnect timeout");
                        c.this.c.cancel();
                        c.this.stopSelf();
                    }
                    break;
                case 12:
                    if (c.this.C < date.getTime() - c.this.z.getTime()) {
                        c.this.G("wait disc timeout");
                        c.this.O();
                    }
                    break;
            }
        }
    }

    class b extends BluetoothGattCallback {
        b() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            c.this.G("notify:" + a7.a.a(bluetoothGattCharacteristic.getValue()));
            c.this.Y(bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            c.this.A = new Date();
            int iOrdinal = c.this.e.ordinal();
            if (iOrdinal == 6) {
                if (i != 0) {
                    c.this.G("データ送信失敗：RETRY");
                    c.this.m--;
                }
                c cVar = c.this;
                if ((cVar.f.e ? ((cVar.m - 1) * 18) + 14 : ((cVar.m - 1) * 19) + 16) >= cVar.k.length) {
                    cVar.n = false;
                    cVar.z = new Date();
                    c.this.o0(d.TX_END);
                    return;
                } else {
                    cVar.z = new Date();
                    c cVar2 = c.this;
                    cVar2.n = false;
                    if (cVar2.p == 0) {
                        cVar2.C();
                        return;
                    }
                    return;
                }
            }
            if (iOrdinal != 8) {
                return;
            }
            if (i != 0) {
                c.this.G("ACK送信失敗：(NoResponse)");
                return;
            }
            c.this.z = new Date();
            c.this.o0(d.IDLE);
            c cVar3 = c.this;
            byte b = cVar3.h;
            if (b != 3) {
                cVar3.Z(b, cVar3.g, cVar3.i);
                return;
            }
            int i2 = cVar3.i;
            if (i2 - 32 < 0 || i2 % 16 != 0) {
                cVar3.G("暗号文:受信データ異常");
                return;
            }
            byte[] bArr = new byte[16];
            int i3 = i2 - 16;
            byte[] bArr2 = new byte[i3];
            System.arraycopy(cVar3.g, 0, bArr, 0, 16);
            System.arraycopy(c.this.g, 16, bArr2, 0, i3);
            c cVar4 = c.this;
            cVar4.G(String.format("暗号文受信:%s", a7.a.b(cVar4.g, 0, cVar4.i)));
            c cVar5 = c.this;
            byte[] bArrL = cVar5.L(false, cVar5.w, bArr, bArr2);
            c cVar6 = c.this;
            if (bArrL != null) {
                cVar6.Z((byte) 2, bArrL, bArrL.length);
            } else {
                cVar6.G("暗号文:復号化失敗");
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onConnectionStateChange(bluetoothGatt, i, i2);
            c.this.G(String.format("getBtGattCallback: status=%02x, newStatus=%02x", Integer.valueOf(i), Integer.valueOf(i2)));
            try {
                if (i2 != 2) {
                    if (i2 == 0) {
                        c.this.G("BLE切断");
                        c.this.o0(d.DISC);
                        BluetoothGattCharacteristic bluetoothGattCharacteristic = c.this.H;
                        if (bluetoothGattCharacteristic != null) {
                            bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false);
                        }
                        bluetoothGatt.close();
                        c cVar = c.this;
                        cVar.G = null;
                        cVar.stopSelf();
                        return;
                    }
                    return;
                }
                c.this.G("BLE接続");
                i iVar = c.this.W;
                iVar.c(iVar.a() + 1);
                c cVar2 = c.this;
                if (cVar2.e != d.WAIT_CONNECT) {
                    cVar2.stopSelf();
                    return;
                }
                cVar2.B = 0;
                cVar2.z = new Date();
                c cVar3 = c.this;
                cVar3.G = bluetoothGatt;
                cVar3.o0(d.INIT_GATT);
                c.this.G("Discover SV");
                c.this.l0(2, 0);
                bluetoothGatt.discoverServices();
            } catch (Exception e) {
                c.this.G(Log.getStackTraceString(e));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            c cVar = c.this;
            if (cVar.e == d.WAIT_UPDATE_CCCD) {
                if (i == 0) {
                    cVar.o0(d.IDLE);
                    c.this.b0();
                    return;
                }
                int i2 = cVar.B;
                cVar.B = i2 + 1;
                if (i2 < 10) {
                    cVar.E(bluetoothGatt);
                    c.this.q0();
                } else {
                    cVar.G("update cccd retry over");
                    c.this.N();
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            if (i != 0) {
                c.this.G("discover失敗");
                return;
            }
            UUID uuid = c.X;
            UUID uuid2 = c.Y;
            UUID uuid3 = c.Z;
            if (c.this.f.e) {
                uuid = c.i0;
                uuid2 = c.j0;
                uuid3 = c.k0;
            }
            BluetoothGattService service = bluetoothGatt.getService(uuid);
            if (service == null) {
                c.this.G("MIWAサービスなし");
                c.this.E(bluetoothGatt);
                c.this.N();
                return;
            }
            c.this.G("サービス検索完了");
            c.this.H = service.getCharacteristic(uuid2);
            c.this.I = service.getCharacteristic(uuid3);
            c cVar = c.this;
            if (cVar.H != null && cVar.I != null) {
                cVar.M();
                return;
            }
            cVar.G("TX-RX Characteristics無し");
            c.this.E(bluetoothGatt);
            c.this.N();
        }
    }

    /* JADX INFO: renamed from: com.miwa.alv2core.ble.c$c, reason: collision with other inner class name */
    public static class C0078c {
        public String a;
        public int b;
        public long c;
        public byte d;
        public boolean e = false;
    }

    enum d {
        DISC,
        SCAN,
        WAIT_CONNECT,
        INIT_GATT,
        WAIT_UPDATE_CCCD,
        IDLE,
        TX,
        RX,
        RX_END,
        TX_END,
        WAIT_TX,
        WAIT_STOP,
        WAIT_DISC
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.G == null) {
            return;
        }
        try {
            if (this.f.e) {
                R();
            } else {
                Q();
            }
        } catch (Exception e) {
            G(Log.getStackTraceString(e));
        }
    }

    private void D(int i) {
        Intent intent = new Intent("com.miwa.miwasppservice.action_mnt_notify");
        intent.putExtra("ext_notify_type", 1);
        intent.putExtra("ext_rssi", i);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(BluetoothGatt bluetoothGatt) {
        try {
            Method method = bluetoothGatt.getClass().getMethod("refresh", null);
            if (method == null) {
                return false;
            }
            boolean zBooleanValue = ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue();
            G("refresh GATT DB:" + zBooleanValue);
            return zBooleanValue;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean F(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return false;
        }
        return this.f.e ? K(bArr) : I(bArr);
    }

    private BluetoothGattCallback H() {
        return new b();
    }

    private boolean I(byte[] bArr) {
        byte b2 = bArr[0];
        if ((b2 == 0 && bArr.length < 4) || bArr.length < 2) {
            G("invalid frame");
            return false;
        }
        if (b2 == 0) {
            byte b3 = bArr[1];
            int iE = a7.a.e(bArr, 2, 2);
            if (282 < iE) {
                G("data too large");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b3 == 3 && iE < 32) {
                G("enc data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (iE == 0) {
                G("data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b3 == 0 && bArr.length - 4 < iE) {
                G("frame length error");
                return false;
            }
        } else if (282 < ((b2 - 1) * 19) + 16 + (bArr.length - 1)) {
            G("recv buffer over");
            m0((short) 21, new byte[]{5});
            return false;
        }
        return true;
    }

    private int J() {
        double length;
        double d2;
        boolean z = this.f.e;
        byte[] bArr = this.k;
        if (z) {
            if (bArr.length <= 14) {
                return 0;
            }
            length = bArr.length - 14;
            d2 = 18.0d;
        } else {
            if (bArr.length <= 16) {
                return 0;
            }
            length = bArr.length - 16;
            d2 = 19.0d;
        }
        return (int) Math.ceil(length / d2);
    }

    private boolean K(byte[] bArr) {
        byte b2 = bArr[1];
        if ((b2 == 0 && bArr.length < 6) || bArr.length < 3) {
            G("[ALV3]invalid frame");
            return false;
        }
        if (b2 == 0) {
            byte b3 = bArr[2];
            int iE = a7.a.e(bArr, 4, 2);
            if (256 < iE) {
                G("[ALV3]data too large");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b3 == 3 && iE < 32) {
                G("[ALV3]enc data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (iE == 0) {
                G("[ALV3]data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b3 == 0 && bArr.length - 6 < iE) {
                G("[ALV3]frame length error");
                return false;
            }
        } else if (256 < ((b2 - 1) * 18) + 14 + (bArr.length - 2)) {
            G("[ALV3]recv buffer over");
            m0((short) 21, new byte[]{5});
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        this.g = new byte[256];
        this.k = new byte[256];
        BluetoothGattDescriptor descriptor = this.H.getDescriptor(l0);
        this.J = descriptor;
        this.q = false;
        if (descriptor != null) {
            this.B = 0;
            this.z = new Date();
            q0();
            return;
        }
        int i = this.B;
        this.B = i + 1;
        if (i >= 10) {
            G("discover retry over");
            N();
        } else if (E(this.G)) {
            this.G.discoverServices();
        } else {
            G("gatt refresh error");
            N();
        }
    }

    private void Q() {
        byte[] bArr;
        byte[] bArr2 = this.k;
        int i = this.m;
        this.m = i + 1;
        if (i == 0) {
            int length = bArr2.length;
            int i2 = 16 >= length ? length : 16;
            bArr = new byte[i2 + 4];
            bArr[0] = 0;
            bArr[1] = this.l;
            a7.a.j(bArr, 2, bArr2.length, 2);
            System.arraycopy(bArr2, 0, bArr, 4, i2);
        } else {
            int i3 = ((i - 1) * 19) + 16;
            int length2 = bArr2.length - i3;
            int i4 = 19 >= length2 ? length2 : 19;
            byte[] bArr3 = new byte[i4 + 1];
            bArr3[0] = (byte) i;
            System.arraycopy(bArr2, i3, bArr3, 1, i4);
            bArr = bArr3;
        }
        G("write:" + i + ":" + a7.a.a(bArr));
        this.n = true;
        this.I.setValue(bArr);
        this.I.setWriteType(1);
        this.G.writeCharacteristic(this.I);
    }

    private void R() {
        byte[] bArr;
        byte[] bArr2 = this.k;
        int i = this.m;
        this.m = i + 1;
        if (i == 0) {
            int length = bArr2.length;
            int i2 = 14 >= length ? length : 14;
            bArr = new byte[i2 + 6];
            bArr[0] = (byte) this.r;
            bArr[1] = 0;
            bArr[2] = this.l;
            bArr[3] = 0;
            a7.a.j(bArr, 4, bArr2.length, 2);
            System.arraycopy(bArr2, 0, bArr, 6, i2);
        } else {
            int i3 = ((i - 1) * 18) + 14;
            int length2 = bArr2.length - i3;
            int i4 = 18 >= length2 ? length2 : 18;
            byte[] bArr3 = new byte[i4 + 2];
            bArr3[0] = (byte) this.r;
            bArr3[1] = (byte) i;
            System.arraycopy(bArr2, i3, bArr3, 2, i4);
            bArr = bArr3;
        }
        G("write:" + i + ":" + a7.a.a(bArr));
        this.n = true;
        this.I.setValue(bArr);
        this.I.setWriteType(1);
        this.G.writeCharacteristic(this.I);
    }

    protected void G(String str) {
        this.V.add(new g(new Date(), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.miwa.alv2core.ble.c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.miwa.alv2core.ble.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [byte[]] */
    public byte[] L(boolean z, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Cipher cipher;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            if (z) {
                this.u.init(1, secretKeySpec, ivParameterSpec);
                cipher = this.u;
            } else {
                this.u.init(2, secretKeySpec, ivParameterSpec);
                cipher = this.u;
            }
            this = cipher.doFinal(bArr3);
            return this;
        } catch (Exception e) {
            this.G(Log.getStackTraceString(e));
            return null;
        }
    }

    public void N() {
        d dVar = this.e;
        if (dVar == d.DISC || dVar == d.SCAN) {
            stopSelf();
        } else {
            O();
        }
    }

    public void O() {
        this.z = new Date();
        o0(d.WAIT_STOP);
        BluetoothGatt bluetoothGatt = this.G;
        if (bluetoothGatt != null) {
            try {
                BluetoothGattCharacteristic bluetoothGattCharacteristic = this.H;
                if (bluetoothGattCharacteristic != null) {
                    bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false);
                    this.H = null;
                }
                this.G.disconnect();
            } catch (Exception unused) {
            }
        }
    }

    public void P(int i) {
        this.z = new Date();
        this.C = i;
        o0(d.WAIT_DISC);
    }

    protected C0078c S(byte[] bArr, int i) {
        int i2;
        C0078c c0078c;
        int i3 = 0;
        boolean z = false;
        boolean zEquals = false;
        C0078c c0078c2 = null;
        while (i3 < bArr.length) {
            int i4 = i3 + 1;
            byte b2 = bArr[i3];
            if (b2 == 0) {
                break;
            }
            byte b3 = bArr[i4];
            boolean z2 = true;
            if (b3 == 7 && b2 == 17 && i4 + b2 <= bArr.length) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.put(bArr, i3 + 2, 16);
                UUID uuid = new UUID(byteBufferAllocate.getLong(8), byteBufferAllocate.getLong(0));
                if (!uuid.equals(X) && !uuid.equals(i0)) {
                    z2 = false;
                }
                z |= z2;
                zEquals |= uuid.equals(i0);
                i3 += 18;
            } else {
                if (b3 == -1 && b2 == 7 && i4 + b2 <= bArr.length) {
                    c0078c = new C0078c();
                    c0078c.b = a7.a.c(bArr[i3 + 2]);
                    c0078c.c = a7.a.e(bArr, i3 + 3, 4);
                    int i9 = i3 + 7;
                    i3 += 8;
                    c0078c.d = bArr[i9];
                } else if (b3 == -1 && b2 == 9 && (i2 = i4 + b2) <= bArr.length && zEquals) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                    byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate2.put(bArr, i3 + 2, 2);
                    if (String.format("%04X", Short.valueOf(byteBufferAllocate2.getShort(0))).equals("0543")) {
                        c0078c = new C0078c();
                        c0078c.b = a7.a.c(bArr[i3 + 4]);
                        c0078c.c = a7.a.e(bArr, i3 + 5, 4);
                        int i10 = i3 + 9;
                        i3 += 10;
                        c0078c.d = bArr[i10];
                        c0078c.e = true;
                    } else {
                        i3 = i2;
                    }
                } else {
                    i3 = i4 + b2;
                }
                c0078c2 = c0078c;
            }
        }
        if (!z || c0078c2 == null) {
            return null;
        }
        D(i);
        return c0078c2;
    }

    protected String T() {
        BluetoothGatt bluetoothGatt = this.G;
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return null;
        }
        return this.G.getDevice().getAddress();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public boolean U() {
        String str;
        BluetoothAdapter adapter;
        if (this.F == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) getSystemService("bluetooth");
            this.F = bluetoothManager;
            if (bluetoothManager == null) {
                str = "Unable to initialize BluetoothManager.";
            } else if (this.E == null) {
                adapter = this.F.getAdapter();
                this.E = adapter;
                if (adapter == null) {
                    str = "Unable to obtain a BluetoothAdapter.";
                } else {
                    if (!this.E.isEnabled()) {
                        LocationManager locationManager = (LocationManager) getSystemService("location");
                        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
                    }
                    str = "bluetooth adapter is off";
                }
            } else {
                if (!this.E.isEnabled()) {
                    LocationManager locationManager2 = (LocationManager) getSystemService("location");
                    if (locationManager2.isProviderEnabled("gps")) {
                        return true;
                    }
                }
                str = "bluetooth adapter is off";
            }
        } else if (this.E == null) {
            adapter = this.F.getAdapter();
            this.E = adapter;
            if (adapter == null) {
                str = "Unable to obtain a BluetoothAdapter.";
            } else {
                if (!this.E.isEnabled()) {
                    LocationManager locationManager3 = (LocationManager) getSystemService("location");
                    if (locationManager3.isProviderEnabled("gps")) {
                        return true;
                    }
                }
                str = "bluetooth adapter is off";
            }
        } else {
            if (!this.E.isEnabled()) {
                LocationManager locationManager4 = (LocationManager) getSystemService("location");
                if (locationManager4.isProviderEnabled("gps")) {
                    return true;
                }
            }
            str = "bluetooth adapter is off";
        }
        G(str);
        return false;
    }

    protected p004b7.a V(String str) {
        p004b7.c cVar = new p004b7.c(this);
        try {
            return p004b7.a.b(cVar.getReadableDatabase(), str);
        } finally {
            cVar.close();
        }
    }

    public boolean W(byte[] bArr, int i) {
        G("受信:鍵交換応答");
        if (41 > i) {
            G("invalid format");
            return false;
        }
        byte[] bArr2 = new byte[40];
        byte[] bArr3 = new byte[20];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 41);
        byteBufferWrap.get();
        byteBufferWrap.get(bArr2);
        if (!this.s.b(bArr2, this.v, bArr3)) {
            G("ecdh failed!");
            this.x = false;
            return false;
        }
        G("ecdh secret:" + a7.a.a(bArr3));
        byte[] bArr4 = new byte[16];
        this.w = bArr4;
        System.arraycopy(bArr3, 0, bArr4, 0, 16);
        this.x = true;
        return true;
    }

    public boolean X(byte[] bArr, int i) {
        String str;
        if (9 <= i) {
            G("受信:鍵ロード応答:" + ((int) bArr[1]));
            if (bArr[1] == 0) {
                long time = this.y.c().getTime() / 1000;
                long jD = a7.a.d(bArr, 2);
                G(String.format(Locale.US, "s/n store:%d-recv:%d", Long.valueOf(time), Long.valueOf(jD)));
                boolean z = jD == time;
                int iC = 0;
                for (byte b2 : this.y.d()) {
                    iC += a7.a.c(b2);
                }
                int iD = a7.a.d(bArr, 6);
                G(String.format(Locale.US, "sum store:%d-recv:%d", Integer.valueOf(iC), Integer.valueOf(iD)));
                if (iC != iD) {
                    z = false;
                }
                if (z) {
                    this.x = true;
                    this.w = this.y.d();
                    return true;
                }
                str = "sum不一致";
            }
            return false;
        }
        str = "invalid format";
        G(str);
        return false;
    }

    public void Y(byte[] bArr) {
        int i;
        int i2;
        if (!F(bArr)) {
            N();
            return;
        }
        byte b2 = bArr[0];
        boolean z = this.f.e;
        if (z) {
            b2 = bArr[1];
            i = 2;
        } else {
            i = 1;
        }
        if (b2 == 0) {
            int i3 = i + 1;
            byte b3 = bArr[i];
            if (z) {
                i3 = i + 2;
            }
            int iE = a7.a.e(bArr, i3, 2);
            i = i3 + 2;
            if (b3 == 0) {
                byte[] bArr2 = new byte[iE];
                System.arraycopy(bArr, i, bArr2, 0, iE);
                Z((byte) 0, bArr2, iE);
                return;
            } else {
                d dVar = this.e;
                if (dVar == d.IDLE || dVar == d.RX) {
                    this.h = b3;
                    this.i = iE;
                }
                i2 = 0;
            }
        } else {
            i2 = z ? ((b2 - 1) * 18) + 14 : ((b2 - 1) * 19) + 16;
        }
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 5) {
            int length = bArr.length - i;
            System.arraycopy(bArr, i, this.g, i2, length);
            if (b2 != 0) {
                G("invalid sequence");
                m0((short) 21, new byte[]{2, 0});
                return;
            } else if (this.i <= length) {
                this.z = new Date();
                o0(d.RX_END);
                m0((short) 6, null);
                return;
            } else {
                this.j = 0;
                this.B = 0;
                this.z = new Date();
                o0(d.RX);
                return;
            }
        }
        if (iOrdinal == 6) {
            G("DATA on TX");
            o0(d.IDLE);
            m0((short) 21, new byte[]{2, 0});
            return;
        }
        if (iOrdinal != 7) {
            if (iOrdinal == 9) {
                G("DATA on TX_END");
                o0(d.IDLE);
                m0((short) 21, new byte[]{2, 0});
                return;
            } else {
                if (iOrdinal != 10) {
                    return;
                }
                G("DATA on WAIT_TX");
                o0(d.IDLE);
                m0((short) 21, new byte[]{2, 0});
                return;
            }
        }
        int length2 = bArr.length - i;
        System.arraycopy(bArr, i, this.g, i2, length2);
        int i4 = this.j;
        if (b2 <= i4) {
            return;
        }
        if (i4 + 1 < b2) {
            G("RX seq error");
            this.z = new Date();
            m0((short) 21, new byte[]{2, (byte) (this.j + 1)});
        } else if (this.i > i2 + length2) {
            this.z = new Date();
            this.j = b2;
        } else {
            this.j = b2;
            this.z = new Date();
            o0(d.RX_END);
            m0((short) 6, null);
        }
    }

    protected abstract void Z(byte b2, byte[] bArr, int i);

    protected void a0(byte[] bArr, int i) {
        if (((short) a7.a.e(bArr, 0, 2)) == 5) {
            G("EOT");
            i iVar = this.W;
            iVar.h(iVar.g() + 1);
            N();
            return;
        }
        int iOrdinal = this.e.ordinal();
        if (iOrdinal != 6) {
            if (iOrdinal != 9) {
                return;
            }
            short sE = (short) a7.a.e(bArr, 0, 2);
            if (sE == 6) {
                this.z = new Date();
                o0(d.IDLE);
                d0();
                if (this.f.e) {
                    int i2 = this.r;
                    if (i2 == 255) {
                        this.r = 0;
                        return;
                    } else {
                        this.r = i2 + 1;
                        return;
                    }
                }
                return;
            }
            if (sE != 21) {
                return;
            }
            i iVar2 = this.W;
            iVar2.k(iVar2.j() + 1);
            G("recv nak");
            if (bArr[2] == 2) {
                if (J() < bArr[3]) {
                    m0((short) 21, new byte[]{5});
                    N();
                    return;
                }
                this.m = bArr[3];
                G("sendSequence->:" + this.m);
                this.z = new Date();
                o0(d.TX);
                C();
                return;
            }
        } else {
            if (((short) a7.a.e(bArr, 0, 2)) != 21) {
                return;
            }
            i iVar3 = this.W;
            iVar3.k(iVar3.j() + 1);
            G("recv nak");
            if (bArr[2] == 2) {
                if (J() < bArr[3]) {
                    m0((short) 21, new byte[]{5});
                    N();
                    return;
                }
                this.m = bArr[3];
                G("sendSequence->:" + this.m);
                return;
            }
        }
        N();
    }

    protected abstract void b0();

    protected abstract void c0();

    protected abstract void d0();

    protected void e0(p004b7.a aVar) {
        p004b7.c cVar = new p004b7.c(this);
        try {
            SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
            if (p004b7.a.b(writableDatabase, aVar.e()) != null) {
                aVar.j(writableDatabase);
            } else {
                aVar.f(writableDatabase);
            }
            G("SAVE:" + aVar.e() + ":" + a7.a.a(aVar.d()));
        } finally {
            cVar.close();
        }
    }

    public boolean f0(int i) {
        d dVar = this.e;
        d dVar2 = d.DISC;
        if (dVar != dVar2) {
            return true;
        }
        G("スキャン開始");
        this.a = i;
        this.D = 0;
        this.z = new Date();
        o0(d.SCAN);
        if (this.E.startLeScan(null, this)) {
            n0();
            return true;
        }
        o0(dVar2);
        G("初期化異常：停止しました");
        return false;
    }

    protected void g0(int i, int i2) {
        G(String.format(Locale.US, "sendBroadcast type=%d res=%02x", Integer.valueOf(i), Integer.valueOf(i2)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", i);
        intent.putExtra("ext_result", i2);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    public void h0(byte[] bArr, byte b2, int i) {
        G(String.format("送信:%s:", a7.a.a(bArr)));
        if (this.e != d.IDLE) {
            return;
        }
        if (b2 == 1) {
            this.l = (byte) 1;
            this.k = bArr;
            this.x = false;
        } else if (b2 != 3) {
            this.l = (byte) 2;
            this.k = bArr;
        } else {
            if (!this.x) {
                G("暗号未交換");
                N();
                return;
            }
            this.l = (byte) 3;
            byte[] bArr2 = new byte[16];
            this.t.nextBytes(bArr2);
            byte[] bArrL = L(true, this.w, bArr2, bArr);
            byte[] bArr3 = new byte[bArrL.length + 16];
            System.arraycopy(bArr2, 0, bArr3, 0, 16);
            System.arraycopy(bArrL, 0, bArr3, 16, bArrL.length);
            this.k = bArr3;
        }
        this.B = 0;
        this.m = 0;
        this.o = i;
        Date date = new Date();
        long time = date.getTime() - this.A.getTime();
        this.z = date;
        if (80 >= time) {
            o0(d.WAIT_TX);
        } else {
            o0(d.TX);
            C();
        }
    }

    public boolean i0() {
        byte[] bArr = new byte[40];
        byte[] bArr2 = new byte[20];
        this.v = bArr2;
        this.x = false;
        if (!this.s.a(bArr, bArr2)) {
            G("make key NG");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(41);
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.put(bArr);
        G("送信:鍵交換要求");
        h0(byteBufferAllocate.array(), (byte) 1, 200);
        return true;
    }

    public void j0(Date date) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((byte) 4);
        long time = date.getTime() / 1000;
        byteBufferAllocate.put(new byte[]{(byte) (time >> 24), (byte) (time >> 16), (byte) (time >> 8), (byte) time});
        G("送信:鍵ロード要求");
        h0(byteBufferAllocate.array(), (byte) 1, 200);
    }

    public void k0(Date date) {
        String strT = T();
        p004b7.a aVar = new p004b7.a();
        this.y = aVar;
        aVar.i(strT);
        this.y.h(this.w);
        this.y.g(date);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((byte) 3);
        long time = this.y.c().getTime() / 1000;
        byteBufferAllocate.put(new byte[]{(byte) (time >> 24), (byte) (time >> 16), (byte) (time >> 8), (byte) time});
        G("送信:鍵セーブ通知");
        h0(byteBufferAllocate.array(), (byte) 1, 200);
    }

    protected void l0(int i, int i2) {
        G(String.format(Locale.US, "sendMentBroadcast type=%d res=%02x", Integer.valueOf(i), Integer.valueOf(i2)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_mnt_notify");
        intent.putExtra("ext_notify_type", i);
        intent.putExtra("ext_result", i2);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    public void m0(short s, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f.e ? length + 8 : length + 6);
        if (this.f.e) {
            byteBufferAllocate.put((byte) this.r);
            byteBufferAllocate.put((byte) 0);
        }
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putShort((short) (length + 2));
        byteBufferAllocate.putShort(s);
        if (bArr != null) {
            byteBufferAllocate.put(bArr);
        }
        this.I.setValue(byteBufferAllocate.array());
        if (this.q) {
            G("writeRes(CMD):" + a7.a.a(byteBufferAllocate.array()));
            this.I.setWriteType(2);
        } else {
            G("write(CMD):" + a7.a.a(byteBufferAllocate.array()));
            this.I.setWriteType(1);
        }
        this.G.writeCharacteristic(this.I);
    }

    public void n0() {
        Timer timer = new Timer();
        this.c = timer;
        timer.schedule(new a(), new Date(), 20L);
    }

    public void o0(d dVar) {
        if (this.e != dVar) {
            G("STATUS:" + this.e + "→" + dVar);
            this.e = dVar;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            this.d = new Handler();
            this.u = Cipher.getInstance("AES/CBC/pkcs7padding");
            this.V = new ArrayList<>();
            i iVarB = i.b(this);
            this.W = iVarB;
            iVarB.e(this.V);
            this.e = d.DISC;
            this.z = new Date();
            this.B = 0;
            this.A = new Date();
            this.p = 0;
        } catch (Exception e) {
            G(Log.getStackTraceString(e));
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        G("onDestroy");
        stopForeground(true);
        p0();
        O();
        c0();
        Timer timer = this.c;
        if (timer != null) {
            try {
                timer.cancel();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public synchronized void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        if (bArr != null) {
            G("ADV:" + a7.a.a(bArr));
            if (this.e == d.SCAN) {
                C0078c c0078cS = S(bArr, i);
                if (c0078cS == null) {
                    return;
                }
                if (new Date().getTime() - n0.getTime() < 10000 && m0 == c0078cS.c) {
                    return;
                }
                c0078cS.a = bluetoothDevice.getAddress();
                String[] strArr = this.b;
                if (strArr != null) {
                    for (String str : strArr) {
                        if (c0078cS.a.equals(str)) {
                            G("filter cancel");
                            return;
                        }
                    }
                }
                this.z = new Date();
                o0(d.WAIT_CONNECT);
                this.E.stopLeScan(this);
                this.f = c0078cS;
                this.W.d(new Date());
                bluetoothDevice.connectGatt(this, false, H());
            }
        }
    }

    public void p0() {
        if (this.e == d.SCAN) {
            o0(d.DISC);
            this.E.stopLeScan(this);
        }
    }

    public void q0() {
        G("updateCccd");
        this.G.setCharacteristicNotification(this.H, true);
        o0(d.WAIT_UPDATE_CCCD);
        this.J.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        this.G.writeDescriptor(this.J);
    }
}
