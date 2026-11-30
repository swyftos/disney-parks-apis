package p000;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααΰααΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0165 extends C0132 {

    /* JADX INFO: renamed from: й0439й04390439й0439, reason: contains not printable characters */
    private final WeakReference<InterfaceC0599> f6010439043904390439;

    /* JADX INFO: renamed from: йй043904390439й0439, reason: contains not printable characters */
    private final AbstractC0160 f6020439043904390439;

    public C0165(InterfaceC0599 interfaceC0599, AbstractC0160 abstractC0160) {
        this.f6010439043904390439 = new WeakReference<>(interfaceC0599);
        this.f6020439043904390439 = abstractC0160;
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        final byte[] value = bluetoothGattCharacteristic.getValue();
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.5
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m870043404340434(bluetoothGatt2, value);
            }
        });
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.3
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m8640434043404340434(bluetoothGatt2);
            }
        });
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, final int i, final int i2) {
        super.onConnectionStateChange(bluetoothGatt, i, i2);
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.1
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m86004340434043404340434(bluetoothGatt2, i, i2);
            }
        });
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.6
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m8640434043404340434(bluetoothGatt2);
            }
        });
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, final int i, final int i2) {
        super.onMtuChanged(bluetoothGatt, i, i2);
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.4
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m87304340434(bluetoothGatt2, i, i2);
            }
        });
    }

    @Override // p000.C0132, android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, final int i) {
        super.onServicesDiscovered(bluetoothGatt, i);
        this.f6010439043904390439.get().mo21820457045704570457(new AbstractRunnableC0152(bluetoothGatt, this.f6020439043904390439) { // from class: νεββρλνλοϕγώγθθ.αααΰααΰ.2
            @Override // p000.AbstractRunnableC0152
            /* JADX INFO: renamed from: д0434д0434д0434д */
            public void mo821043404340434(BluetoothGatt bluetoothGatt2) {
                C0165.this.f6020439043904390439.m867043404340434(bluetoothGatt2, i);
            }
        });
    }
}
