package jp.tokyodisneyresort.portalapp.ui;

import Na.d;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RadioNodeAdvertisingWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/RadioNodeAdvertisingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lza/G;", "t", "()V", "", "", "bleIds", "Landroidx/work/ListenableWorker$a;", "u", "(Ljava/util/List;)Landroidx/work/ListenableWorker$a;", "Landroid/bluetooth/le/AdvertiseCallback;", "callback", "v", "(Landroid/bluetooth/le/AdvertiseCallback;)V", "bleId", "Landroid/bluetooth/le/AdvertiseData;", "s", "(Ljava/lang/String;)Landroid/bluetooth/le/AdvertiseData;", "Ljava/util/UUID;", "uuid", "", "w", "(Ljava/util/UUID;)[B", "r", "()Landroidx/work/ListenableWorker$a;", "Landroid/bluetooth/BluetoothManager;", "g", "Landroid/bluetooth/BluetoothManager;", "bluetoothManager", "Landroid/bluetooth/le/BluetoothLeAdvertiser;", "h", "Landroid/bluetooth/le/BluetoothLeAdvertiser;", "bluetoothLeAdvertiser", "i", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioNodeAdvertisingWorker extends Worker {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final BluetoothManager bluetoothManager;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private BluetoothLeAdvertiser bluetoothLeAdvertiser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioNodeAdvertisingWorker(Context context, WorkerParameters params) {
        super(context, params);
        C4448t.f(context, "context");
        C4448t.f(params, "params");
        Object systemService = a().getSystemService("bluetooth");
        C4448t.d(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        this.bluetoothManager = (BluetoothManager) systemService;
    }

    private final AdvertiseData s(String bleId) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(19);
        byteBufferAllocate.put(0, (byte) 15);
        byteBufferAllocate.put(1, (byte) 17);
        byteBufferAllocate.put(2, (byte) 0);
        UUID uuidFromString = UUID.fromString(bleId);
        C4448t.e(uuidFromString, "fromString(...)");
        byte[] bArrW = w(uuidFromString);
        for (int i10 = 3; i10 < 19; i10++) {
            byteBufferAllocate.put(i10, bArrW[i10 - 3]);
        }
        AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(387, byteBufferAllocate.array()).build();
        C4448t.e(advertiseDataBuild, "build(...)");
        return advertiseDataBuild;
    }

    private final void t() {
        BluetoothAdapter adapter;
        if (this.bluetoothLeAdvertiser != null || (adapter = this.bluetoothManager.getAdapter()) == null) {
            return;
        }
        this.bluetoothLeAdvertiser = adapter.getBluetoothLeAdvertiser();
    }

    @SuppressLint({"MissingPermission"})
    private final ListenableWorker.a u(List<String> bleIds) {
        if (this.bluetoothLeAdvertiser == null) {
            t();
        }
        AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(1).setTxPowerLevel(3).setTimeout(0).build();
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : bleIds) {
                if (!C4448t.a((String) obj, a.INSTANCE.b())) {
                    arrayList.add(obj);
                }
            }
            String str = (String) C4423q.L0(arrayList, d.INSTANCE);
            AdvertiseData advertiseDataS = s(str);
            a.Companion companion = a.INSTANCE;
            a.b bVarA = companion.a();
            BluetoothAdapter adapter = this.bluetoothManager.getAdapter();
            if (adapter == null || !adapter.isEnabled()) {
                throw new Exception();
            }
            BluetoothLeAdvertiser bluetoothLeAdvertiser = this.bluetoothLeAdvertiser;
            if (bluetoothLeAdvertiser != null) {
                bluetoothLeAdvertiser.startAdvertising(advertiseSettingsBuild, advertiseDataS, bVarA);
            }
            companion.f(str);
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            C4448t.e(aVarC, "success(...)");
            return aVarC;
        } catch (Exception unused) {
            ListenableWorker.a aVarA = ListenableWorker.a.a();
            C4448t.e(aVarA, "failure(...)");
            return aVarA;
        }
    }

    @SuppressLint({"MissingPermission"})
    private final void v(AdvertiseCallback callback) {
        if (this.bluetoothLeAdvertiser == null) {
            t();
        }
        BluetoothLeAdvertiser bluetoothLeAdvertiser = this.bluetoothLeAdvertiser;
        if (bluetoothLeAdvertiser != null) {
            bluetoothLeAdvertiser.stopAdvertising(callback);
        }
        this.bluetoothLeAdvertiser = null;
    }

    private final byte[] w(UUID uuid) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        C4448t.e(bArrArray, "array(...)");
        return bArrArray;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a r() {
        int iH = g().h("key_advertise_action", 1);
        if (iH == 0) {
            a.Companion companion = a.INSTANCE;
            companion.f("");
            String[] strArrK = g().k("key_advertise_ble_ids");
            if (strArrK != null) {
                if (!(strArrK.length == 0)) {
                    v(companion.a());
                    return u(C4416j.l0(strArrK));
                }
            }
        } else if (iH == 1) {
            v(a.INSTANCE.a());
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            C4448t.e(aVarC, "success(...)");
            return aVarC;
        }
        ListenableWorker.a aVarA = ListenableWorker.a.a();
        C4448t.e(aVarA, "failure(...)");
        return aVarA;
    }
}
