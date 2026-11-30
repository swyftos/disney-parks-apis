package p000;

import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.hce.NfcSupportHelper;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκκϐκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0326 implements Runnable {

    /* JADX INFO: renamed from: ХХХ0425Х04250425, reason: contains not printable characters */
    public final /* synthetic */ C0042 f1063042504250425;

    public RunnableC0326(C0042 c0042) {
        this.f1063042504250425 = c0042;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (NfcSupportHelper.isNfcHceEnabled(this.f1063042504250425.f27804250425) || !BleSupportHelper.isBleEnabled(this.f1063042504250425.f27804250425) || this.f1063042504250425.f27904250425 == null || !C0042.m389045404540454(this.f1063042504250425).m213045404540454()) {
            return;
        }
        this.f1063042504250425.m4000454045404540454(BluetoothMode.PERIPHERAL);
        this.f1063042504250425.m4020454045404540454(BluetoothMode.PERIPHERAL, false);
    }
}
