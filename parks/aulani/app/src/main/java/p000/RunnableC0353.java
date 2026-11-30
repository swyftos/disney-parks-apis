package p000;

import android.content.Context;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐϐϐϐκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0353 implements Runnable {

    /* JADX INFO: renamed from: Х0425Х0425042504250425, reason: contains not printable characters */
    public final /* synthetic */ Context f110204250425042504250425;

    /* JADX INFO: renamed from: ХХ04250425042504250425, reason: contains not printable characters */
    public final /* synthetic */ ScanConfiguration f110304250425042504250425;

    /* JADX INFO: renamed from: ХХХ0425042504250425, reason: contains not printable characters */
    public final /* synthetic */ C0006 f11040425042504250425;

    public RunnableC0353(C0006 c0006, Context context, ScanConfiguration scanConfiguration) {
        this.f11040425042504250425 = c0006;
        this.f110204250425042504250425 = context;
        this.f110304250425042504250425 = scanConfiguration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Logger unused = this.f11040425042504250425.f39042504250425;
        C0006 c0006 = this.f11040425042504250425;
        c0006.f460425 = this.f110204250425042504250425;
        this.f11040425042504250425.f34042504250425 = false;
        c0006.f41042504250425 = this.f110304250425042504250425;
        C0006 c0007 = this.f11040425042504250425;
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("BeYae_Favq@pj0jiyOu{}kyor68", (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0420.m1522046D046D() ^ 831683055), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionController, C0441.m1559040F040F040F("G\u0017mV;y\u00061\u0019`F]\u0006>\u0016{0\u0019g\u0007Kqfa퀙5T1>~uIZ}V\fH[zm@\u0006L^0C8\u0006\u000f=", (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        c0007.f300425042504250425 = new C0059(CollectionsKt.toList(readerConnectionController.getScanConfiguration().lockServiceCodeUuids().keySet()));
        C0006 c0008 = this.f11040425042504250425;
        c0008.f32042504250425 = C0130.f5110439043904390439.m7600434(this.f110204250425042504250425, c0008.f330425042504250425, C0006.m46046404640464(this.f11040425042504250425), this.f110304250425042504250425, c0006);
        C0006 c0009 = this.f11040425042504250425;
        InterfaceC0180 interfaceC0180M350464046404640464 = c0009.m350464046404640464();
        if (interfaceC0180M350464046404640464 == null) {
            Intrinsics.throwNpe();
        }
        InterfaceC0305 interfaceC0305Mo90804190419 = interfaceC0180M350464046404640464.mo90804190419();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0305Mo90804190419, C0441.m1559040F040F040F("CSAIN&9E7<9E\u001823C=?Erriht+;)16\u000e!-\u001f$!-aa", (char) (C0418.m1516046D046D046D() ^ 1672317477), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        c0009.f4404250425 = new C0060(interfaceC0305Mo90804190419);
        C0006 c00010 = this.f11040425042504250425;
        AbstractC0121 abstractC0121M780042604260426 = c00010.f380425042504250425.m780042604260426(this.f11040425042504250425.f330425042504250425, this.f110204250425042504250425, c0006, C0006.m46046404640464(this.f11040425042504250425));
        abstractC0121M780042604260426.m74304260426();
        c00010.f4204250425 = abstractC0121M780042604260426;
        C0006 c00011 = this.f11040425042504250425;
        C0501 c0501 = new C0501(this.f110204250425042504250425, c00011);
        c0501.m1915046C046C();
        c00011.f4504250425 = c0501;
        C0006 c00012 = this.f11040425042504250425;
        BluetoothStateChangeReceiver bluetoothStateChangeReceiver = new BluetoothStateChangeReceiver(c00012, this.f110204250425042504250425);
        bluetoothStateChangeReceiver.register();
        c00012.f35042504250425 = bluetoothStateChangeReceiver;
    }
}
