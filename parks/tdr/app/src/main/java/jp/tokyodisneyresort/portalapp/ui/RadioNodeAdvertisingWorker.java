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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RadioNodeAdvertisingWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/RadioNodeAdvertisingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lza/G;", "t", "()V", "", "", "bleIds", "Landroidx/work/ListenableWorker$a;", "u", "(Ljava/util/List;)Landroidx/work/ListenableWorker$a;", "Landroid/bluetooth/le/AdvertiseCallback;", "callback", "v", "(Landroid/bluetooth/le/AdvertiseCallback;)V", "bleId", "Landroid/bluetooth/le/AdvertiseData;", "s", "(Ljava/lang/String;)Landroid/bluetooth/le/AdvertiseData;", "Ljava/util/UUID;", "uuid", "", "w", "(Ljava/util/UUID;)[B", "r", "()Landroidx/work/ListenableWorker$a;", "Landroid/bluetooth/BluetoothManager;", "g", "Landroid/bluetooth/BluetoothManager;", "bluetoothManager", "Landroid/bluetooth/le/BluetoothLeAdvertiser;", "h", "Landroid/bluetooth/le/BluetoothLeAdvertiser;", "bluetoothLeAdvertiser", "i", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class RadioNodeAdvertisingWorker extends Worker {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final BluetoothManager bluetoothManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private BluetoothLeAdvertiser bluetoothLeAdvertiser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioNodeAdvertisingWorker(Context context, WorkerParameters params) {
        super(context, params);
        C1346t.f(context, "context");
        C1346t.f(params, "params");
        Object systemService = a().getSystemService("bluetooth");
        C1346t.d(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        this.bluetoothManager = (BluetoothManager) systemService;
    }

    private final AdvertiseData s(String bleId) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(19);
        byteBufferAllocate.put(0, (byte) 15);
        byteBufferAllocate.put(1, (byte) 17);
        byteBufferAllocate.put(2, (byte) 0);
        UUID uuidFromString = UUID.fromString(bleId);
        C1346t.e(uuidFromString, "fromString(...)");
        byte[] bArrW = w(uuidFromString);
        for (int i = 3; i < 19; i++) {
            byteBufferAllocate.put(i, bArrW[i - 3]);
        }
        AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(387, byteBufferAllocate.array()).build();
        C1346t.e(advertiseDataBuild, "build(...)");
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
                if (!C1346t.a((String) obj, a.INSTANCE.b())) {
                    arrayList.add(obj);
                }
            }
            String str = (String) C1321q.L0(arrayList, d.INSTANCE);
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
            C1346t.e(aVarC, "success(...)");
            return aVarC;
        } catch (Exception unused) {
            ListenableWorker.a aVarA = ListenableWorker.a.a();
            C1346t.e(aVarA, "failure(...)");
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
        C1346t.e(bArrArray, "array(...)");
        return bArrArray;
    }

    public ListenableWorker.a r() {
        int iH = g().h("key_advertise_action", 1);
        if (iH == 0) {
            a.Companion companion = a.INSTANCE;
            companion.f("");
            String[] strArrK = g().k("key_advertise_ble_ids");
            if (strArrK != null) {
                if (!(strArrK.length == 0)) {
                    v(companion.a());
                    return u(C1314j.l0(strArrK));
                }
            }
        } else if (iH == 1) {
            v(a.INSTANCE.a());
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            C1346t.e(aVarC, "success(...)");
            return aVarC;
        }
        ListenableWorker.a aVarA = ListenableWorker.a.a();
        C1346t.e(aVarA, "failure(...)");
        return aVarA;
    }
}
