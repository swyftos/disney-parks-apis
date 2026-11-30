package p000;

import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import kotlin.jvm.functions.Function0;
import org.slf4j.Logger;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκϐϐκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0337 implements Runnable {

    /* JADX INFO: renamed from: Х04250425Х042504250425, reason: contains not printable characters */
    public final /* synthetic */ Function0 f108804250425042504250425;

    /* JADX INFO: renamed from: ХХ0425Х042504250425, reason: contains not printable characters */
    public final /* synthetic */ C0006 f10890425042504250425;

    public RunnableC0337(C0006 c0006, Function0 function0) {
        this.f10890425042504250425 = c0006;
        this.f108804250425042504250425 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0501 c0501 = this.f10890425042504250425.f4504250425;
        if (c0501 != null) {
            c0501.m1916046C046C();
        }
        BluetoothStateChangeReceiver bluetoothStateChangeReceiver = this.f10890425042504250425.f35042504250425;
        if (bluetoothStateChangeReceiver != null) {
            bluetoothStateChangeReceiver.unRegister();
        }
        C0006.C0007 c0007 = this.f10890425042504250425.f290425042504250425;
        if (c0007 != null && this.f10890425042504250425.m51046404640464().m1022041904190419(c0007.m9604640464())) {
            if (this.f10890425042504250425.f34042504250425) {
                Logger unused = this.f10890425042504250425.f39042504250425;
                return;
            }
            Logger unused2 = this.f10890425042504250425.f39042504250425;
            this.f10890425042504250425.f34042504250425 = true;
            this.f10890425042504250425.f40042504250425 = this.f108804250425042504250425;
            return;
        }
        if (this.f10890425042504250425.f32042504250425 != null) {
            C0006.m630464(this.f10890425042504250425).m8410434();
        }
        Logger unused3 = this.f10890425042504250425.f39042504250425;
        AbstractC0121 abstractC0121 = this.f10890425042504250425.f4204250425;
        if (abstractC0121 != null) {
            abstractC0121.m74104260426();
            this.f10890425042504250425.f4204250425 = null;
        }
        Function0 function0 = this.f10890425042504250425.f40042504250425;
        if (function0 != null) {
            function0.invoke();
        } else {
            Function0 function1 = this.f108804250425042504250425;
            if (function1 != null) {
            }
        }
        this.f10890425042504250425.f310425042504250425 = false;
        this.f10890425042504250425.f43042504250425 = false;
    }
}
