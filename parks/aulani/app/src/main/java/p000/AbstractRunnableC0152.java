package p000;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰΰαΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractRunnableC0152 implements Runnable {

    /* JADX INFO: renamed from: м043C043Cмм043Cм, reason: contains not printable characters */
    private final InterfaceC0140 f554043C043C043C;

    /* JADX INFO: renamed from: ммм043Cм043Cм, reason: contains not printable characters */
    private final BluetoothGatt f555043C043C;

    public AbstractRunnableC0152(BluetoothGatt bluetoothGatt, InterfaceC0140 interfaceC0140) {
        this.f554043C043C043C = interfaceC0140;
        this.f555043C043C = bluetoothGatt;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo821043404340434(this.f555043C043C);
        } catch (C0192 e) {
            this.f554043C043C043C.mo777043404340434(this.f555043C043C, e);
        }
    }

    /* JADX INFO: renamed from: д0434д0434д0434д, reason: contains not printable characters */
    public abstract void mo821043404340434(BluetoothGatt bluetoothGatt) throws C0192;
}
