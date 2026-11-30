package fp0;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import okhttp3.internal.url._UrlKt;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(21)
public class d {
    private BluetoothAdapter a;
    private BluetoothLeAdvertiser b;
    private Beacon e;
    private org.altbeacon.beacon.b f;
    private AdvertiseCallback g;
    private boolean h;
    private AdvertiseCallback i;
    private int c = 0;
    private int d = 3;
    private boolean j = false;

    class a extends AdvertiseCallback {
        a() {
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i) {
            ip0.e.b("BeaconTransmitter", "Advertisement start failed, code: %s", Integer.valueOf(i));
            if (d.this.g != null) {
                d.this.g.onStartFailure(i);
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            ip0.e.d("BeaconTransmitter", "Advertisement start succeeded.", new Object[0]);
            d.this.h = true;
            if (d.this.g != null) {
                d.this.g.onStartSuccess(advertiseSettings);
            }
        }
    }

    public d(Context context, org.altbeacon.beacon.b bVar) {
        this.f = bVar;
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        if (bluetoothManager == null) {
            ip0.e.b("BeaconTransmitter", "Failed to get BluetoothManager", new Object[0]);
            return;
        }
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        this.a = adapter;
        BluetoothLeAdvertiser bluetoothLeAdvertiser = adapter.getBluetoothLeAdvertiser();
        this.b = bluetoothLeAdvertiser;
        ip0.e.a("BeaconTransmitter", "new BeaconTransmitter constructed.  mbluetoothLeAdvertiser is %s", bluetoothLeAdvertiser);
    }

    private AdvertiseCallback c() {
        if (this.i == null) {
            this.i = new a();
        }
        return this.i;
    }

    private static ParcelUuid e(byte[] bArr) {
        long j;
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");
        if (bArr == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = bArr.length;
        if (length != 2 && length != 4 && length != 16) {
            throw new IllegalArgumentException("uuidBytes length invalid - " + length);
        }
        if (length == 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        if (length == 2) {
            j = ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8));
        } else {
            j = ((long) ((bArr[3] & 255) << 24)) + ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8)) + ((long) ((bArr[2] & 255) << 16));
        }
        return new ParcelUuid(new UUID(parcelUuidFromString.getUuid().getMostSignificantBits() + (j << 32), parcelUuidFromString.getUuid().getLeastSignificantBits()));
    }

    public boolean d() {
        return this.h;
    }

    public void f(int i) {
        this.c = i;
    }

    public void g(int i) {
        this.d = i;
    }

    public void h() {
        Beacon beacon = this.e;
        if (beacon == null) {
            throw new NullPointerException("Beacon cannot be null.  Set beacon before starting advertising");
        }
        int iO = beacon.o();
        int iIntValue = this.f.r() != null ? this.f.r().intValue() : -1;
        org.altbeacon.beacon.b bVar = this.f;
        if (bVar == null) {
            throw new NullPointerException("You must supply a BeaconParser instance to BeaconTransmitter.");
        }
        byte[] bArrI = bVar.i(this.e);
        Object objK = _UrlKt.FRAGMENT_ENCODE_SET;
        String str = _UrlKt.FRAGMENT_ENCODE_SET;
        for (byte b : bArrI) {
            str = (str + String.format("%02X", Byte.valueOf(b))) + " ";
        }
        e eVarI = this.e.i();
        Object objJ = this.e.m().size() > 1 ? this.e.j() : _UrlKt.FRAGMENT_ENCODE_SET;
        if (this.e.m().size() > 2) {
            objK = this.e.k();
        }
        ip0.e.a("BeaconTransmitter", "Starting advertising with ID1: %s ID2: %s ID3: %s and data: %s of size %s", eVarI, objJ, objK, str, Integer.valueOf(bArrI.length));
        try {
            AdvertiseData.Builder builder = new AdvertiseData.Builder();
            if (iIntValue > 0) {
                ParcelUuid parcelUuidE = e(new byte[]{(byte) (iIntValue & 255), (byte) ((iIntValue >> 8) & 255)});
                builder.addServiceData(parcelUuidE, bArrI);
                builder.addServiceUuid(parcelUuidE);
                builder.setIncludeTxPowerLevel(false);
                builder.setIncludeDeviceName(false);
            } else {
                builder.addManufacturerData(iO, bArrI);
            }
            AdvertiseSettings.Builder builder2 = new AdvertiseSettings.Builder();
            builder2.setAdvertiseMode(this.c);
            builder2.setTxPowerLevel(this.d);
            builder2.setConnectable(this.j);
            this.b.startAdvertising(builder2.build(), builder.build(), c());
            ip0.e.a("BeaconTransmitter", "Started advertisement with callback: %s", c());
        } catch (Exception e) {
            ip0.e.c(e, "BeaconTransmitter", "Cannot start advertising due to exception", new Object[0]);
        }
    }

    public void i(Beacon beacon, AdvertiseCallback advertiseCallback) {
        this.e = beacon;
        this.g = advertiseCallback;
        h();
    }

    public void j() {
        if (!this.h) {
            ip0.e.a("BeaconTransmitter", "Skipping stop advertising -- not started", new Object[0]);
            return;
        }
        ip0.e.a("BeaconTransmitter", "Stopping advertising with object %s", this.b);
        this.g = null;
        try {
            this.b.stopAdvertising(c());
        } catch (IllegalStateException unused) {
            ip0.e.h("BeaconTransmitter", "Bluetooth is turned off. Transmitter stop call failed.", new Object[0]);
        }
        this.h = false;
    }
}
