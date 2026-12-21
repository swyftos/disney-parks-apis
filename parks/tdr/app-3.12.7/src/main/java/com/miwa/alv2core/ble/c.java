package com.miwa.alv2core.ble;

import X6.g;
import X6.i;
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
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class c extends Service implements BluetoothAdapter.LeScanCallback {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final UUID f32388X = UUID.fromString("36B40000-42AB-4add-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final UUID f32389Y = UUID.fromString("36B40100-42AB-4add-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final UUID f32390Z = UUID.fromString("36B40200-42AB-4add-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final UUID f32391i0 = UUID.fromString("37B40000-42AB-4ADD-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final UUID f32392j0 = UUID.fromString("37B40100-42AB-4ADD-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final UUID f32393k0 = UUID.fromString("37B40200-42AB-4ADD-B2DC-E178C20D7DEB");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final UUID f32394l0 = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected static long f32395m0 = -1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected static Date f32396n0 = new Date(0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected Date f32397A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected int f32398B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f32399C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected int f32400D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private BluetoothAdapter f32401E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private BluetoothManager f32402F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private BluetoothGatt f32403G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private BluetoothGattCharacteristic f32404H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private BluetoothGattCharacteristic f32405I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private BluetoothGattDescriptor f32406J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    protected ArrayList<g> f32407V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected i f32408W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String[] f32410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f32411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Handler f32412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected d f32413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0312c f32414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f32415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f32416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f32419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f32420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f32421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f32423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f32424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f32425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f32426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected UEccUtility f32427s = new UEccUtility();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SecureRandom f32428t = new SecureRandom();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Cipher f32429u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f32430v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected byte[] f32431w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f32432x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected X6.a f32433y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected Date f32434z;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Date date = new Date();
            switch (c.this.f32413e.ordinal()) {
                case 1:
                    if (c.this.f32409a < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.G("scan timeout");
                        c.this.p0();
                        c.this.N();
                    }
                    break;
                case 2:
                    if (7000 < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.G("connect timeout");
                        c.this.N();
                    }
                    break;
                case 3:
                    if (2500 < date.getTime() - c.this.f32434z.getTime()) {
                        c cVar = c.this;
                        int i10 = cVar.f32398B;
                        cVar.f32398B = 1 + i10;
                        if (i10 >= 10) {
                            cVar.G("discover retry over");
                            c.this.N();
                        } else {
                            cVar.G("DISCOVER RETRY:" + c.this.f32398B);
                            c.this.f32434z = new Date();
                            c.this.f32403G.discoverServices();
                        }
                    }
                    break;
                case 4:
                    if (2000 < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.G("update cccd failed");
                        c.this.N();
                    }
                    break;
                case 5:
                case e.BYTES_FIELD_NUMBER /* 8 */:
                default:
                    if (4000 < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.G("sv timeout");
                        c.this.N();
                    }
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    int i11 = c.this.f32424p;
                    if (i11 != 0 && i11 < date.getTime() - c.this.f32434z.getTime()) {
                        c cVar2 = c.this;
                        if (!cVar2.f32422n) {
                            if ((cVar2.f32414f.f32441e ? ((cVar2.f32421m - 1) * 18) + 14 : ((cVar2.f32421m - 1) * 19) + 16) < cVar2.f32419k.length) {
                                cVar2.C();
                            }
                        }
                        break;
                    }
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (300 < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.f32434z = new Date();
                        c cVar3 = c.this;
                        int i12 = cVar3.f32398B;
                        cVar3.f32398B = i12 + 1;
                        if (i12 >= 10) {
                            cVar3.G("rx retry over");
                            c.this.N();
                        } else {
                            cVar3.G("RX timeout RETRY:" + c.this.f32398B);
                            c cVar4 = c.this;
                            cVar4.m0((short) 21, new byte[]{2, (byte) (cVar4.f32418j + 1)});
                        }
                    }
                    break;
                case 9:
                    if (c.this.f32423o < date.getTime() - c.this.f32434z.getTime()) {
                        c cVar5 = c.this;
                        int i13 = cVar5.f32398B;
                        cVar5.f32398B = 1 + i13;
                        if (i13 >= 10) {
                            cVar5.G("ack timeout");
                            c.this.N();
                        } else {
                            cVar5.G("TX RETRY:" + c.this.f32398B);
                            c.this.f32434z = new Date();
                            c cVar6 = c.this;
                            cVar6.f32421m = 0;
                            cVar6.o0(d.TX);
                            c.this.C();
                        }
                    }
                    break;
                case 10:
                    if (80 < date.getTime() - c.this.f32397A.getTime()) {
                        c cVar7 = c.this;
                        cVar7.f32421m = 0;
                        cVar7.f32434z = new Date();
                        c.this.o0(d.TX);
                        c.this.C();
                    }
                    break;
                case 11:
                    if (4000 < date.getTime() - c.this.f32434z.getTime()) {
                        c.this.G("disconnect timeout");
                        c.this.f32411c.cancel();
                        c.this.stopSelf();
                    }
                    break;
                case 12:
                    if (c.this.f32399C < date.getTime() - c.this.f32434z.getTime()) {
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
            c.this.G("notify:" + W6.a.a(bluetoothGattCharacteristic.getValue()));
            c.this.Y(bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            c.this.f32397A = new Date();
            int iOrdinal = c.this.f32413e.ordinal();
            if (iOrdinal == 6) {
                if (i10 != 0) {
                    c.this.G("データ送信失敗：RETRY");
                    c.this.f32421m--;
                }
                c cVar = c.this;
                if ((cVar.f32414f.f32441e ? ((cVar.f32421m - 1) * 18) + 14 : ((cVar.f32421m - 1) * 19) + 16) >= cVar.f32419k.length) {
                    cVar.f32422n = false;
                    cVar.f32434z = new Date();
                    c.this.o0(d.TX_END);
                    return;
                } else {
                    cVar.f32434z = new Date();
                    c cVar2 = c.this;
                    cVar2.f32422n = false;
                    if (cVar2.f32424p == 0) {
                        cVar2.C();
                        return;
                    }
                    return;
                }
            }
            if (iOrdinal != 8) {
                return;
            }
            if (i10 != 0) {
                c.this.G("ACK送信失敗：(NoResponse)");
                return;
            }
            c.this.f32434z = new Date();
            c.this.o0(d.IDLE);
            c cVar3 = c.this;
            byte b10 = cVar3.f32416h;
            if (b10 != 3) {
                cVar3.Z(b10, cVar3.f32415g, cVar3.f32417i);
                return;
            }
            int i11 = cVar3.f32417i;
            if (i11 - 32 < 0 || i11 % 16 != 0) {
                cVar3.G("暗号文:受信データ異常");
                return;
            }
            byte[] bArr = new byte[16];
            int i12 = i11 - 16;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(cVar3.f32415g, 0, bArr, 0, 16);
            System.arraycopy(c.this.f32415g, 16, bArr2, 0, i12);
            c cVar4 = c.this;
            cVar4.G(String.format("暗号文受信:%s", W6.a.b(cVar4.f32415g, 0, cVar4.f32417i)));
            c cVar5 = c.this;
            byte[] bArrL = cVar5.L(false, cVar5.f32431w, bArr, bArr2);
            c cVar6 = c.this;
            if (bArrL != null) {
                cVar6.Z((byte) 2, bArrL, bArrL.length);
            } else {
                cVar6.G("暗号文:復号化失敗");
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            super.onConnectionStateChange(bluetoothGatt, i10, i11);
            c.this.G(String.format("getBtGattCallback: status=%02x, newStatus=%02x", Integer.valueOf(i10), Integer.valueOf(i11)));
            try {
                if (i11 != 2) {
                    if (i11 == 0) {
                        c.this.G("BLE切断");
                        c.this.o0(d.DISC);
                        BluetoothGattCharacteristic bluetoothGattCharacteristic = c.this.f32404H;
                        if (bluetoothGattCharacteristic != null) {
                            bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false);
                        }
                        bluetoothGatt.close();
                        c cVar = c.this;
                        cVar.f32403G = null;
                        cVar.stopSelf();
                        return;
                    }
                    return;
                }
                c.this.G("BLE接続");
                i iVar = c.this.f32408W;
                iVar.c(iVar.a() + 1);
                c cVar2 = c.this;
                if (cVar2.f32413e != d.WAIT_CONNECT) {
                    cVar2.stopSelf();
                    return;
                }
                cVar2.f32398B = 0;
                cVar2.f32434z = new Date();
                c cVar3 = c.this;
                cVar3.f32403G = bluetoothGatt;
                cVar3.o0(d.INIT_GATT);
                c.this.G("Discover SV");
                c.this.l0(2, 0);
                bluetoothGatt.discoverServices();
            } catch (Exception e10) {
                c.this.G(Log.getStackTraceString(e10));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            c cVar = c.this;
            if (cVar.f32413e == d.WAIT_UPDATE_CCCD) {
                if (i10 == 0) {
                    cVar.o0(d.IDLE);
                    c.this.b0();
                    return;
                }
                int i11 = cVar.f32398B;
                cVar.f32398B = i11 + 1;
                if (i11 < 10) {
                    cVar.E(bluetoothGatt);
                    c.this.q0();
                } else {
                    cVar.G("update cccd retry over");
                    c.this.N();
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            if (i10 != 0) {
                c.this.G("discover失敗");
                return;
            }
            UUID uuid = c.f32388X;
            UUID uuid2 = c.f32389Y;
            UUID uuid3 = c.f32390Z;
            if (c.this.f32414f.f32441e) {
                uuid = c.f32391i0;
                uuid2 = c.f32392j0;
                uuid3 = c.f32393k0;
            }
            BluetoothGattService service = bluetoothGatt.getService(uuid);
            if (service == null) {
                c.this.G("MIWAサービスなし");
                c.this.E(bluetoothGatt);
                c.this.N();
                return;
            }
            c.this.G("サービス検索完了");
            c.this.f32404H = service.getCharacteristic(uuid2);
            c.this.f32405I = service.getCharacteristic(uuid3);
            c cVar = c.this;
            if (cVar.f32404H != null && cVar.f32405I != null) {
                cVar.M();
                return;
            }
            cVar.G("TX-RX Characteristics無し");
            c.this.E(bluetoothGatt);
            c.this.N();
        }
    }

    /* JADX INFO: renamed from: com.miwa.alv2core.ble.c$c, reason: collision with other inner class name */
    public static class C0312c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f32437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f32439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte f32440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f32441e = false;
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
        if (this.f32403G == null) {
            return;
        }
        try {
            if (this.f32414f.f32441e) {
                R();
            } else {
                Q();
            }
        } catch (Exception e10) {
            G(Log.getStackTraceString(e10));
        }
    }

    private void D(int i10) {
        Intent intent = new Intent("com.miwa.miwasppservice.action_mnt_notify");
        intent.putExtra("ext_notify_type", 1);
        intent.putExtra("ext_rssi", i10);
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
        return this.f32414f.f32441e ? K(bArr) : I(bArr);
    }

    private BluetoothGattCallback H() {
        return new b();
    }

    private boolean I(byte[] bArr) {
        byte b10 = bArr[0];
        if ((b10 == 0 && bArr.length < 4) || bArr.length < 2) {
            G("invalid frame");
            return false;
        }
        if (b10 == 0) {
            byte b11 = bArr[1];
            int iE = W6.a.e(bArr, 2, 2);
            if (282 < iE) {
                G("data too large");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b11 == 3 && iE < 32) {
                G("enc data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (iE == 0) {
                G("data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b11 == 0 && bArr.length - 4 < iE) {
                G("frame length error");
                return false;
            }
        } else if (282 < ((b10 - 1) * 19) + 16 + (bArr.length - 1)) {
            G("recv buffer over");
            m0((short) 21, new byte[]{5});
            return false;
        }
        return true;
    }

    private int J() {
        double length;
        double d10;
        boolean z10 = this.f32414f.f32441e;
        byte[] bArr = this.f32419k;
        if (z10) {
            if (bArr.length <= 14) {
                return 0;
            }
            length = bArr.length - 14;
            d10 = 18.0d;
        } else {
            if (bArr.length <= 16) {
                return 0;
            }
            length = bArr.length - 16;
            d10 = 19.0d;
        }
        return (int) Math.ceil(length / d10);
    }

    private boolean K(byte[] bArr) {
        byte b10 = bArr[1];
        if ((b10 == 0 && bArr.length < 6) || bArr.length < 3) {
            G("[ALV3]invalid frame");
            return false;
        }
        if (b10 == 0) {
            byte b11 = bArr[2];
            int iE = W6.a.e(bArr, 4, 2);
            if (256 < iE) {
                G("[ALV3]data too large");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b11 == 3 && iE < 32) {
                G("[ALV3]enc data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (iE == 0) {
                G("[ALV3]data too short");
                m0((short) 21, new byte[]{5});
                return false;
            }
            if (b11 == 0 && bArr.length - 6 < iE) {
                G("[ALV3]frame length error");
                return false;
            }
        } else if (256 < ((b10 - 1) * 18) + 14 + (bArr.length - 2)) {
            G("[ALV3]recv buffer over");
            m0((short) 21, new byte[]{5});
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        this.f32415g = new byte[256];
        this.f32419k = new byte[256];
        BluetoothGattDescriptor descriptor = this.f32404H.getDescriptor(f32394l0);
        this.f32406J = descriptor;
        this.f32425q = false;
        if (descriptor != null) {
            this.f32398B = 0;
            this.f32434z = new Date();
            q0();
            return;
        }
        int i10 = this.f32398B;
        this.f32398B = i10 + 1;
        if (i10 >= 10) {
            G("discover retry over");
            N();
        } else if (E(this.f32403G)) {
            this.f32403G.discoverServices();
        } else {
            G("gatt refresh error");
            N();
        }
    }

    private void Q() {
        byte[] bArr;
        byte[] bArr2 = this.f32419k;
        int i10 = this.f32421m;
        this.f32421m = i10 + 1;
        if (i10 == 0) {
            int length = bArr2.length;
            int i11 = 16 >= length ? length : 16;
            bArr = new byte[i11 + 4];
            bArr[0] = 0;
            bArr[1] = this.f32420l;
            W6.a.j(bArr, 2, bArr2.length, 2);
            System.arraycopy(bArr2, 0, bArr, 4, i11);
        } else {
            int i12 = ((i10 - 1) * 19) + 16;
            int length2 = bArr2.length - i12;
            int i13 = 19 >= length2 ? length2 : 19;
            byte[] bArr3 = new byte[i13 + 1];
            bArr3[0] = (byte) i10;
            System.arraycopy(bArr2, i12, bArr3, 1, i13);
            bArr = bArr3;
        }
        G("write:" + i10 + ":" + W6.a.a(bArr));
        this.f32422n = true;
        this.f32405I.setValue(bArr);
        this.f32405I.setWriteType(1);
        this.f32403G.writeCharacteristic(this.f32405I);
    }

    private void R() {
        byte[] bArr;
        byte[] bArr2 = this.f32419k;
        int i10 = this.f32421m;
        this.f32421m = i10 + 1;
        if (i10 == 0) {
            int length = bArr2.length;
            int i11 = 14 >= length ? length : 14;
            bArr = new byte[i11 + 6];
            bArr[0] = (byte) this.f32426r;
            bArr[1] = 0;
            bArr[2] = this.f32420l;
            bArr[3] = 0;
            W6.a.j(bArr, 4, bArr2.length, 2);
            System.arraycopy(bArr2, 0, bArr, 6, i11);
        } else {
            int i12 = ((i10 - 1) * 18) + 14;
            int length2 = bArr2.length - i12;
            int i13 = 18 >= length2 ? length2 : 18;
            byte[] bArr3 = new byte[i13 + 2];
            bArr3[0] = (byte) this.f32426r;
            bArr3[1] = (byte) i10;
            System.arraycopy(bArr2, i12, bArr3, 2, i13);
            bArr = bArr3;
        }
        G("write:" + i10 + ":" + W6.a.a(bArr));
        this.f32422n = true;
        this.f32405I.setValue(bArr);
        this.f32405I.setWriteType(1);
        this.f32403G.writeCharacteristic(this.f32405I);
    }

    protected void G(String str) {
        this.f32407V.add(new g(new Date(), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.miwa.alv2core.ble.c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.miwa.alv2core.ble.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [byte[]] */
    public byte[] L(boolean z10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        Cipher cipher;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            if (z10) {
                this.f32429u.init(1, secretKeySpec, ivParameterSpec);
                cipher = this.f32429u;
            } else {
                this.f32429u.init(2, secretKeySpec, ivParameterSpec);
                cipher = this.f32429u;
            }
            this = cipher.doFinal(bArr3);
            return this;
        } catch (Exception e10) {
            this.G(Log.getStackTraceString(e10));
            return null;
        }
    }

    public void N() {
        d dVar = this.f32413e;
        if (dVar == d.DISC || dVar == d.SCAN) {
            stopSelf();
        } else {
            O();
        }
    }

    public void O() {
        this.f32434z = new Date();
        o0(d.WAIT_STOP);
        BluetoothGatt bluetoothGatt = this.f32403G;
        if (bluetoothGatt != null) {
            try {
                BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f32404H;
                if (bluetoothGattCharacteristic != null) {
                    bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false);
                    this.f32404H = null;
                }
                this.f32403G.disconnect();
            } catch (Exception unused) {
            }
        }
    }

    public void P(int i10) {
        this.f32434z = new Date();
        this.f32399C = i10;
        o0(d.WAIT_DISC);
    }

    protected C0312c S(byte[] bArr, int i10) {
        int i11;
        C0312c c0312c;
        int i12 = 0;
        boolean z10 = false;
        boolean zEquals = false;
        C0312c c0312c2 = null;
        while (i12 < bArr.length) {
            int i13 = i12 + 1;
            byte b10 = bArr[i12];
            if (b10 == 0) {
                break;
            }
            byte b11 = bArr[i13];
            boolean z11 = true;
            if (b11 == 7 && b10 == 17 && i13 + b10 <= bArr.length) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.put(bArr, i12 + 2, 16);
                UUID uuid = new UUID(byteBufferAllocate.getLong(8), byteBufferAllocate.getLong(0));
                if (!uuid.equals(f32388X) && !uuid.equals(f32391i0)) {
                    z11 = false;
                }
                z10 |= z11;
                zEquals |= uuid.equals(f32391i0);
                i12 += 18;
            } else {
                if (b11 == -1 && b10 == 7 && i13 + b10 <= bArr.length) {
                    c0312c = new C0312c();
                    c0312c.f32438b = W6.a.c(bArr[i12 + 2]);
                    c0312c.f32439c = W6.a.e(bArr, i12 + 3, 4);
                    int i14 = i12 + 7;
                    i12 += 8;
                    c0312c.f32440d = bArr[i14];
                } else if (b11 == -1 && b10 == 9 && (i11 = i13 + b10) <= bArr.length && zEquals) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                    byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate2.put(bArr, i12 + 2, 2);
                    if (String.format("%04X", Short.valueOf(byteBufferAllocate2.getShort(0))).equals("0543")) {
                        c0312c = new C0312c();
                        c0312c.f32438b = W6.a.c(bArr[i12 + 4]);
                        c0312c.f32439c = W6.a.e(bArr, i12 + 5, 4);
                        int i15 = i12 + 9;
                        i12 += 10;
                        c0312c.f32440d = bArr[i15];
                        c0312c.f32441e = true;
                    } else {
                        i12 = i11;
                    }
                } else {
                    i12 = i13 + b10;
                }
                c0312c2 = c0312c;
            }
        }
        if (!z10 || c0312c2 == null) {
            return null;
        }
        D(i10);
        return c0312c2;
    }

    protected String T() {
        BluetoothGatt bluetoothGatt = this.f32403G;
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return null;
        }
        return this.f32403G.getDevice().getAddress();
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
        if (this.f32402F == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) getSystemService("bluetooth");
            this.f32402F = bluetoothManager;
            if (bluetoothManager == null) {
                str = "Unable to initialize BluetoothManager.";
            } else if (this.f32401E == null) {
                adapter = this.f32402F.getAdapter();
                this.f32401E = adapter;
                if (adapter == null) {
                    str = "Unable to obtain a BluetoothAdapter.";
                } else {
                    if (!this.f32401E.isEnabled()) {
                        LocationManager locationManager = (LocationManager) getSystemService("location");
                        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
                    }
                    str = "bluetooth adapter is off";
                }
            } else {
                if (!this.f32401E.isEnabled()) {
                    LocationManager locationManager2 = (LocationManager) getSystemService("location");
                    if (locationManager2.isProviderEnabled("gps")) {
                        return true;
                    }
                }
                str = "bluetooth adapter is off";
            }
        } else if (this.f32401E == null) {
            adapter = this.f32402F.getAdapter();
            this.f32401E = adapter;
            if (adapter == null) {
                str = "Unable to obtain a BluetoothAdapter.";
            } else {
                if (!this.f32401E.isEnabled()) {
                    LocationManager locationManager3 = (LocationManager) getSystemService("location");
                    if (locationManager3.isProviderEnabled("gps")) {
                        return true;
                    }
                }
                str = "bluetooth adapter is off";
            }
        } else {
            if (!this.f32401E.isEnabled()) {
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

    protected X6.a V(String str) {
        X6.c cVar = new X6.c(this);
        try {
            return X6.a.b(cVar.getReadableDatabase(), str);
        } finally {
            cVar.close();
        }
    }

    public boolean W(byte[] bArr, int i10) {
        G("受信:鍵交換応答");
        if (41 > i10) {
            G("invalid format");
            return false;
        }
        byte[] bArr2 = new byte[40];
        byte[] bArr3 = new byte[20];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 41);
        byteBufferWrap.get();
        byteBufferWrap.get(bArr2);
        if (!this.f32427s.b(bArr2, this.f32430v, bArr3)) {
            G("ecdh failed!");
            this.f32432x = false;
            return false;
        }
        G("ecdh secret:" + W6.a.a(bArr3));
        byte[] bArr4 = new byte[16];
        this.f32431w = bArr4;
        System.arraycopy(bArr3, 0, bArr4, 0, 16);
        this.f32432x = true;
        return true;
    }

    public boolean X(byte[] bArr, int i10) {
        String str;
        if (9 <= i10) {
            G("受信:鍵ロード応答:" + ((int) bArr[1]));
            if (bArr[1] == 0) {
                long time = this.f32433y.c().getTime() / 1000;
                long jD = W6.a.d(bArr, 2);
                G(String.format(Locale.US, "s/n store:%d-recv:%d", Long.valueOf(time), Long.valueOf(jD)));
                boolean z10 = jD == time;
                int iC = 0;
                for (byte b10 : this.f32433y.d()) {
                    iC += W6.a.c(b10);
                }
                int iD = W6.a.d(bArr, 6);
                G(String.format(Locale.US, "sum store:%d-recv:%d", Integer.valueOf(iC), Integer.valueOf(iD)));
                if (iC != iD) {
                    z10 = false;
                }
                if (z10) {
                    this.f32432x = true;
                    this.f32431w = this.f32433y.d();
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
        int i10;
        int i11;
        if (!F(bArr)) {
            N();
            return;
        }
        byte b10 = bArr[0];
        boolean z10 = this.f32414f.f32441e;
        if (z10) {
            b10 = bArr[1];
            i10 = 2;
        } else {
            i10 = 1;
        }
        if (b10 == 0) {
            int i12 = i10 + 1;
            byte b11 = bArr[i10];
            if (z10) {
                i12 = i10 + 2;
            }
            int iE = W6.a.e(bArr, i12, 2);
            i10 = i12 + 2;
            if (b11 == 0) {
                byte[] bArr2 = new byte[iE];
                System.arraycopy(bArr, i10, bArr2, 0, iE);
                Z((byte) 0, bArr2, iE);
                return;
            } else {
                d dVar = this.f32413e;
                if (dVar == d.IDLE || dVar == d.RX) {
                    this.f32416h = b11;
                    this.f32417i = iE;
                }
                i11 = 0;
            }
        } else {
            i11 = z10 ? ((b10 - 1) * 18) + 14 : ((b10 - 1) * 19) + 16;
        }
        int iOrdinal = this.f32413e.ordinal();
        if (iOrdinal == 5) {
            int length = bArr.length - i10;
            System.arraycopy(bArr, i10, this.f32415g, i11, length);
            if (b10 != 0) {
                G("invalid sequence");
                m0((short) 21, new byte[]{2, 0});
                return;
            } else if (this.f32417i <= length) {
                this.f32434z = new Date();
                o0(d.RX_END);
                m0((short) 6, null);
                return;
            } else {
                this.f32418j = 0;
                this.f32398B = 0;
                this.f32434z = new Date();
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
        int length2 = bArr.length - i10;
        System.arraycopy(bArr, i10, this.f32415g, i11, length2);
        int i13 = this.f32418j;
        if (b10 <= i13) {
            return;
        }
        if (i13 + 1 < b10) {
            G("RX seq error");
            this.f32434z = new Date();
            m0((short) 21, new byte[]{2, (byte) (this.f32418j + 1)});
        } else if (this.f32417i > i11 + length2) {
            this.f32434z = new Date();
            this.f32418j = b10;
        } else {
            this.f32418j = b10;
            this.f32434z = new Date();
            o0(d.RX_END);
            m0((short) 6, null);
        }
    }

    protected abstract void Z(byte b10, byte[] bArr, int i10);

    protected void a0(byte[] bArr, int i10) {
        if (((short) W6.a.e(bArr, 0, 2)) == 5) {
            G("EOT");
            i iVar = this.f32408W;
            iVar.h(iVar.g() + 1);
            N();
            return;
        }
        int iOrdinal = this.f32413e.ordinal();
        if (iOrdinal != 6) {
            if (iOrdinal != 9) {
                return;
            }
            short sE = (short) W6.a.e(bArr, 0, 2);
            if (sE == 6) {
                this.f32434z = new Date();
                o0(d.IDLE);
                d0();
                if (this.f32414f.f32441e) {
                    int i11 = this.f32426r;
                    if (i11 == 255) {
                        this.f32426r = 0;
                        return;
                    } else {
                        this.f32426r = i11 + 1;
                        return;
                    }
                }
                return;
            }
            if (sE != 21) {
                return;
            }
            i iVar2 = this.f32408W;
            iVar2.k(iVar2.j() + 1);
            G("recv nak");
            if (bArr[2] == 2) {
                if (J() < bArr[3]) {
                    m0((short) 21, new byte[]{5});
                    N();
                    return;
                }
                this.f32421m = bArr[3];
                G("sendSequence->:" + this.f32421m);
                this.f32434z = new Date();
                o0(d.TX);
                C();
                return;
            }
        } else {
            if (((short) W6.a.e(bArr, 0, 2)) != 21) {
                return;
            }
            i iVar3 = this.f32408W;
            iVar3.k(iVar3.j() + 1);
            G("recv nak");
            if (bArr[2] == 2) {
                if (J() < bArr[3]) {
                    m0((short) 21, new byte[]{5});
                    N();
                    return;
                }
                this.f32421m = bArr[3];
                G("sendSequence->:" + this.f32421m);
                return;
            }
        }
        N();
    }

    protected abstract void b0();

    protected abstract void c0();

    protected abstract void d0();

    protected void e0(X6.a aVar) {
        X6.c cVar = new X6.c(this);
        try {
            SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
            if (X6.a.b(writableDatabase, aVar.e()) != null) {
                aVar.j(writableDatabase);
            } else {
                aVar.f(writableDatabase);
            }
            G("SAVE:" + aVar.e() + ":" + W6.a.a(aVar.d()));
        } finally {
            cVar.close();
        }
    }

    public boolean f0(int i10) {
        d dVar = this.f32413e;
        d dVar2 = d.DISC;
        if (dVar != dVar2) {
            return true;
        }
        G("スキャン開始");
        this.f32409a = i10;
        this.f32400D = 0;
        this.f32434z = new Date();
        o0(d.SCAN);
        if (this.f32401E.startLeScan(null, this)) {
            n0();
            return true;
        }
        o0(dVar2);
        G("初期化異常：停止しました");
        return false;
    }

    protected void g0(int i10, int i11) {
        G(String.format(Locale.US, "sendBroadcast type=%d res=%02x", Integer.valueOf(i10), Integer.valueOf(i11)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_notify");
        intent.putExtra("ext_notify_type", i10);
        intent.putExtra("ext_result", i11);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    public void h0(byte[] bArr, byte b10, int i10) {
        G(String.format("送信:%s:", W6.a.a(bArr)));
        if (this.f32413e != d.IDLE) {
            return;
        }
        if (b10 == 1) {
            this.f32420l = (byte) 1;
            this.f32419k = bArr;
            this.f32432x = false;
        } else if (b10 != 3) {
            this.f32420l = (byte) 2;
            this.f32419k = bArr;
        } else {
            if (!this.f32432x) {
                G("暗号未交換");
                N();
                return;
            }
            this.f32420l = (byte) 3;
            byte[] bArr2 = new byte[16];
            this.f32428t.nextBytes(bArr2);
            byte[] bArrL = L(true, this.f32431w, bArr2, bArr);
            byte[] bArr3 = new byte[bArrL.length + 16];
            System.arraycopy(bArr2, 0, bArr3, 0, 16);
            System.arraycopy(bArrL, 0, bArr3, 16, bArrL.length);
            this.f32419k = bArr3;
        }
        this.f32398B = 0;
        this.f32421m = 0;
        this.f32423o = i10;
        Date date = new Date();
        long time = date.getTime() - this.f32397A.getTime();
        this.f32434z = date;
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
        this.f32430v = bArr2;
        this.f32432x = false;
        if (!this.f32427s.a(bArr, bArr2)) {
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
        X6.a aVar = new X6.a();
        this.f32433y = aVar;
        aVar.i(strT);
        this.f32433y.h(this.f32431w);
        this.f32433y.g(date);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((byte) 3);
        long time = this.f32433y.c().getTime() / 1000;
        byteBufferAllocate.put(new byte[]{(byte) (time >> 24), (byte) (time >> 16), (byte) (time >> 8), (byte) time});
        G("送信:鍵セーブ通知");
        h0(byteBufferAllocate.array(), (byte) 1, 200);
    }

    protected void l0(int i10, int i11) {
        G(String.format(Locale.US, "sendMentBroadcast type=%d res=%02x", Integer.valueOf(i10), Integer.valueOf(i11)));
        Intent intent = new Intent("com.miwa.miwasppservice.action_mnt_notify");
        intent.putExtra("ext_notify_type", i10);
        intent.putExtra("ext_result", i11);
        intent.putExtra("ext_pid", Process.myPid());
        sendBroadcast(intent);
    }

    public void m0(short s10, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f32414f.f32441e ? length + 8 : length + 6);
        if (this.f32414f.f32441e) {
            byteBufferAllocate.put((byte) this.f32426r);
            byteBufferAllocate.put((byte) 0);
        }
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.putShort((short) (length + 2));
        byteBufferAllocate.putShort(s10);
        if (bArr != null) {
            byteBufferAllocate.put(bArr);
        }
        this.f32405I.setValue(byteBufferAllocate.array());
        if (this.f32425q) {
            G("writeRes(CMD):" + W6.a.a(byteBufferAllocate.array()));
            this.f32405I.setWriteType(2);
        } else {
            G("write(CMD):" + W6.a.a(byteBufferAllocate.array()));
            this.f32405I.setWriteType(1);
        }
        this.f32403G.writeCharacteristic(this.f32405I);
    }

    public void n0() {
        Timer timer = new Timer();
        this.f32411c = timer;
        timer.schedule(new a(), new Date(), 20L);
    }

    public void o0(d dVar) {
        if (this.f32413e != dVar) {
            G("STATUS:" + this.f32413e + "→" + dVar);
            this.f32413e = dVar;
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
            this.f32412d = new Handler();
            this.f32429u = Cipher.getInstance("AES/CBC/pkcs7padding");
            this.f32407V = new ArrayList<>();
            i iVarB = i.b(this);
            this.f32408W = iVarB;
            iVarB.e(this.f32407V);
            this.f32413e = d.DISC;
            this.f32434z = new Date();
            this.f32398B = 0;
            this.f32397A = new Date();
            this.f32424p = 0;
        } catch (Exception e10) {
            G(Log.getStackTraceString(e10));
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
        Timer timer = this.f32411c;
        if (timer != null) {
            try {
                timer.cancel();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public synchronized void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        if (bArr != null) {
            G("ADV:" + W6.a.a(bArr));
            if (this.f32413e == d.SCAN) {
                C0312c c0312cS = S(bArr, i10);
                if (c0312cS == null) {
                    return;
                }
                if (new Date().getTime() - f32396n0.getTime() < 10000 && f32395m0 == c0312cS.f32439c) {
                    return;
                }
                c0312cS.f32437a = bluetoothDevice.getAddress();
                String[] strArr = this.f32410b;
                if (strArr != null) {
                    for (String str : strArr) {
                        if (c0312cS.f32437a.equals(str)) {
                            G("filter cancel");
                            return;
                        }
                    }
                }
                this.f32434z = new Date();
                o0(d.WAIT_CONNECT);
                this.f32401E.stopLeScan(this);
                this.f32414f = c0312cS;
                this.f32408W.d(new Date());
                bluetoothDevice.connectGatt(this, false, H());
            }
        }
    }

    public void p0() {
        if (this.f32413e == d.SCAN) {
            o0(d.DISC);
            this.f32401E.stopLeScan(this);
        }
    }

    public void q0() {
        G("updateCccd");
        this.f32403G.setCharacteristicNotification(this.f32404H, true);
        o0(d.WAIT_UPDATE_CCCD);
        this.f32406J.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        this.f32403G.writeDescriptor(this.f32406J);
    }
}
