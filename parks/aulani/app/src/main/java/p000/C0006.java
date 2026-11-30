package p000;

import android.content.Context;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.hce.NfcSupportHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάάρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0006 implements InterfaceC0206, ReaderConnectionListener, InterfaceC0157, InterfaceC0166, C0501.InterfaceC0502, BluetoothStateChangeReceiver.BluetoothStateChangedListener {

    /* JADX INFO: renamed from: Х04250425042504250425Х, reason: contains not printable characters */
    private final C0217 f2804250425042504250425;

    /* JADX INFO: renamed from: Х0425042504250425ХХ, reason: contains not printable characters */
    private C0007 f290425042504250425;

    /* JADX INFO: renamed from: Х042504250425Х0425Х, reason: contains not printable characters */
    private C0059 f300425042504250425;

    /* JADX INFO: renamed from: Х04250425Х04250425Х, reason: contains not printable characters */
    private boolean f310425042504250425;

    /* JADX INFO: renamed from: Х04250425ХХ0425Х, reason: contains not printable characters */
    private AbstractC0153 f32042504250425;

    /* JADX INFO: renamed from: Х0425Х042504250425Х, reason: contains not printable characters */
    private final C0597 f330425042504250425;

    /* JADX INFO: renamed from: Х0425Х0425Х0425Х, reason: contains not printable characters */
    private boolean f34042504250425;

    /* JADX INFO: renamed from: Х0425ХХ04250425Х, reason: contains not printable characters */
    private BluetoothStateChangeReceiver f35042504250425;

    /* JADX INFO: renamed from: Х0425ХХХ0425Х, reason: contains not printable characters */
    private long f3604250425;

    /* JADX INFO: renamed from: Х0425ХХХХ0425, reason: contains not printable characters */
    private final C0042.C0043 f3704250425;

    /* JADX INFO: renamed from: ХХ0425042504250425Х, reason: contains not printable characters */
    private final C0142 f380425042504250425;

    /* JADX INFO: renamed from: ХХ042504250425ХХ, reason: contains not printable characters */
    private final Logger f39042504250425;

    /* JADX INFO: renamed from: ХХ04250425Х0425Х, reason: contains not printable characters */
    private Function0<Unit> f40042504250425;

    /* JADX INFO: renamed from: ХХ0425Х04250425Х, reason: contains not printable characters */
    private ScanConfiguration f41042504250425;

    /* JADX INFO: renamed from: ХХ0425ХХ0425Х, reason: contains not printable characters */
    private AbstractC0121 f4204250425;

    /* JADX INFO: renamed from: ХХХ042504250425Х, reason: contains not printable characters */
    private boolean f43042504250425;

    /* JADX INFO: renamed from: ХХХ0425Х0425Х, reason: contains not printable characters */
    private C0060 f4404250425;

    /* JADX INFO: renamed from: ХХХХ04250425Х, reason: contains not printable characters */
    private C0501 f4504250425;

    /* JADX INFO: renamed from: ХХХХХ0425Х, reason: contains not printable characters */
    private Context f460425;

    /* JADX INFO: renamed from: ХХХХХХ0425, reason: contains not printable characters */
    private final InterfaceC0225 f470425;

    /* JADX INFO: Access modifiers changed from: public */
    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάάρρρ$άράάρρρ, reason: contains not printable characters */
    static final class C0007 {

        /* JADX INFO: renamed from: Х04250425ХХХ0425, reason: contains not printable characters */
        private final OpeningTriggerAction f48042504250425;

        /* JADX INFO: renamed from: ХХ0425ХХХ0425, reason: contains not printable characters */
        private final Device f4904250425;

        /* JADX INFO: renamed from: ХХХ0425ХХ0425, reason: contains not printable characters */
        private final BleSessionReport f5004250425;

        public C0007(Device device, OpeningTriggerAction openingTriggerAction, BleSessionReport bleSessionReport) {
            Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("IPgKo@", (char) (C0420.m1522046D046D() ^ 831683043), (char) (C0421.m1523046D046D046D046D() ^ (-2116079626)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
            Intrinsics.checkParameterIsNotNull(openingTriggerAction, C0441.m1559040F040F040F("vhsverr", (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0420.m1522046D046D() ^ 831682819)));
            Intrinsics.checkParameterIsNotNull(bleSessionReport, C0441.m1559040F040F040F("\u0003v\u0003\u0003\u0007\n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079620)), (char) (C0419.m1520046D046D046D() ^ 402053586)));
            this.f4904250425 = device;
            this.f48042504250425 = openingTriggerAction;
            this.f5004250425 = bleSessionReport;
        }

        /* JADX INFO: renamed from: Ѥ0464ѤѤѤѤѤ, reason: contains not printable characters */
        public static /* synthetic */ C0007 m920464(C0007 c0007, Device device, OpeningTriggerAction openingTriggerAction, BleSessionReport bleSessionReport, int i, Object obj) {
            if ((i & 1) != 0) {
                device = c0007.f4904250425;
            }
            if ((i & 2) != 0) {
                openingTriggerAction = c0007.f48042504250425;
            }
            if ((i & 4) != 0) {
                bleSessionReport = c0007.f5004250425;
            }
            return c0007.m980464(device, openingTriggerAction, bleSessionReport);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0007)) {
                return false;
            }
            C0007 c0007 = (C0007) obj;
            return Intrinsics.areEqual(this.f4904250425, c0007.f4904250425) && Intrinsics.areEqual(this.f48042504250425, c0007.f48042504250425) && Intrinsics.areEqual(this.f5004250425, c0007.f5004250425);
        }

        public int hashCode() {
            Device device = this.f4904250425;
            int iHashCode = (device != null ? device.hashCode() : 0) * 31;
            OpeningTriggerAction openingTriggerAction = this.f48042504250425;
            int iHashCode2 = (iHashCode + (openingTriggerAction != null ? openingTriggerAction.hashCode() : 0)) * 31;
            BleSessionReport bleSessionReport = this.f5004250425;
            return iHashCode2 + (bleSessionReport != null ? bleSessionReport.hashCode() : 0);
        }

        public String toString() {
            return GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("T\u007f}|ro\u007fsxvZkxwlqo(ccse^_6", (char) (C0421.m1523046D046D046D046D() ^ (-2116079766)), (char) (C0418.m1516046D046D046D() ^ 1672317488))).append(this.f4904250425).append(C0441.m1557040F040F040F040F("YL\u001e\u0010\u001b\u001e\r\u001a\u001aa", (char) (C0421.m1523046D046D046D046D() ^ (-2116079742)), (char) (C0419.m1520046D046D046D() ^ 402053617), (char) (C0420.m1522046D046D() ^ 831682818))).append(this.f48042504250425).append(C0441.m1559040F040F040F("XK\u001d\u000f\u0019\u0017\u0019\u001aa", (char) (C0421.m1523046D046D046D046D() ^ (-2116079796)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)))).append(this.f5004250425).append(C0441.m1559040F040F040F("o", (char) (C0420.m1522046D046D() ^ 831682873), (char) (C0418.m1516046D046D046D() ^ 1672317492))).toString();
        }

        /* JADX INFO: renamed from: є0454є0454045404540454, reason: contains not printable characters */
        public final OpeningTriggerAction m9304540454045404540454() {
            return this.f48042504250425;
        }

        /* JADX INFO: renamed from: єє04540454045404540454, reason: contains not printable characters */
        public final BleSessionReport m9404540454045404540454() {
            return this.f5004250425;
        }

        /* JADX INFO: renamed from: єєє0454045404540454, reason: contains not printable characters */
        public final Device m950454045404540454() {
            return this.f4904250425;
        }

        /* JADX INFO: renamed from: Ѥ04640464ѤѤѤѤ, reason: contains not printable characters */
        public final Device m9604640464() {
            return this.f4904250425;
        }

        /* JADX INFO: renamed from: Ѥ0464Ѥ0464ѤѤѤ, reason: contains not printable characters */
        public final OpeningTriggerAction m9704640464() {
            return this.f48042504250425;
        }

        /* JADX INFO: renamed from: ѤѤ0464ѤѤѤѤ, reason: contains not printable characters */
        public final C0007 m980464(Device device, OpeningTriggerAction openingTriggerAction, BleSessionReport bleSessionReport) {
            Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("~~\u000f\u0001yz", (char) (C0418.m1516046D046D046D() ^ 1672317695), (char) (C0420.m1522046D046D() ^ 831682820)));
            Intrinsics.checkParameterIsNotNull(openingTriggerAction, C0441.m1557040F040F040F040F("/\u001bb5Dy\f", (char) (C0419.m1520046D046D046D() ^ 402053562), (char) (C0421.m1523046D046D046D046D() ^ (-2116079631)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
            Intrinsics.checkParameterIsNotNull(bleSessionReport, C0441.m1557040F040F040F040F("=\u0004e2Gm", (char) (C0421.m1523046D046D046D046D() ^ (-2116079745)), (char) (C0418.m1516046D046D046D() ^ 1672317548), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            return new C0007(device, openingTriggerAction, bleSessionReport);
        }

        /* JADX INFO: renamed from: ѤѤѤ0464ѤѤѤ, reason: contains not printable characters */
        public final BleSessionReport m990464() {
            return this.f5004250425;
        }
    }

    public C0006(C0597 c0597, C0142 c0142, C0217 c0217, InterfaceC0225 interfaceC0225, C0042.C0043 c0043) {
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F(",K<\u001e^?mp+3", (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        Intrinsics.checkParameterIsNotNull(c0142, C0441.m1559040F040F040F("\u0016\u000f%$}\u000f\u001f\"\f\u0018n\t\u0006\u0016\u0014\u00168", (char) (C0419.m1520046D046D046D() ^ 402053494), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(c0217, C0441.m1557040F040F040F040F("]`^d`Ub`;WZlhlt", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0420.m1522046D046D() ^ 831682955), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(interfaceC0225, C0441.m1559040F040F040F("\u0014Ue\n\u0010jAyWy\u0001&w\u0001", (char) (C0420.m1522046D046D() ^ 831682927), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        Intrinsics.checkParameterIsNotNull(c0043, C0441.m1557040F040F040F040F("3\u001ei%X\t!vsp'`yA\u001f\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079771)), (char) (C0418.m1516046D046D046D() ^ 1672317456), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        this.f330425042504250425 = c0597;
        this.f380425042504250425 = c0142;
        this.f2804250425042504250425 = c0217;
        this.f470425 = interfaceC0225;
        this.f3704250425 = c0043;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0006.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f39042504250425 = logger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Н041DН041DННН, reason: contains not printable characters */
    public static /* synthetic */ void m23041D041D(C0006 c0006, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        c0006.m67041D041D(function0);
    }

    /* JADX INFO: renamed from: Ѥ0464046404640464Ѥ0464, reason: contains not printable characters */
    private final boolean m2504640464046404640464() {
        return m41046404640464().attemptNfcPredicate().attemptNfc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ѥ0464Ѥ04640464Ѥ0464, reason: contains not printable characters */
    public final InterfaceC0180 m350464046404640464() {
        MobileKeys mobileKeysM6204640464 = m6204640464();
        if (!(mobileKeysM6204640464 instanceof InterfaceC0180)) {
            mobileKeysM6204640464 = null;
        }
        return (InterfaceC0180) mobileKeysM6204640464;
    }

    /* JADX INFO: renamed from: Ѥ0464ѤѤѤ04640464, reason: contains not printable characters */
    private final NfcParameters m41046404640464() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("\u0004}N\u001fR}-HtxmC5l\u0010L^NTEP\u001auMC\u0012H", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317587), (char) (C0420.m1522046D046D() ^ 831682819)));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionController, C0441.m1559040F040F040F("\u000e\u007f4 r@>xO*m\u0007N\u0015>#\u0007Q/P\u00149 \u0019콡mL\bvV~\u0012pW\u000fS~\u00143$xM\u0013\u0017wl~.U\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079750)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        NfcParameters nfcParameters = readerConnectionController.getNfcParameters();
        Intrinsics.checkExpressionValueIsNotNull(nfcParameters, C0441.m1557040F040F040F040F("\"C5;=5\u001a3F?\f:2u.+9\r155!-!\u2062*})',)%! \u0018$^\u001e\u0015\u0011|\r\u001d\u000b\u0016\r\u001b\u000b\u0017\u0017", (char) (C0420.m1522046D046D() ^ 831682930), (char) (C0420.m1522046D046D() ^ 831683014), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        return nfcParameters;
    }

    /* JADX INFO: renamed from: ѤѤ046404640464Ѥ0464, reason: contains not printable characters */
    private final boolean m450464046404640464() {
        List<Reader> listM794041A041A;
        C0250 c0250M41304540454 = this.f3704250425.m41304540454();
        if (c0250M41304540454 == null || (listM794041A041A = c0250M41304540454.m794041A041A()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM794041A041A) {
            if (((Reader) obj).isEnhancedTapSupported()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((Reader) it.next()).isNfcTapPreferred()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ѤѤ046404640464ѤѤ, reason: contains not printable characters */
    public static final /* synthetic */ C0059 m46046404640464(C0006 c0006) {
        C0059 c0059 = c0006.f300425042504250425;
        if (c0059 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("}m}kvm{kww", (char) (C0419.m1520046D046D046D() ^ 402053488), (char) (C0419.m1520046D046D046D() ^ 402053602), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        }
        return c0059;
    }

    /* JADX INFO: renamed from: ѤѤ04640464Ѥ0464Ѥ, reason: contains not printable characters */
    public static final /* synthetic */ C0060 m47046404640464(C0006 c0006) {
        C0060 c0060 = c0006.f4404250425;
        if (c0060 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("xrqujsN\u0001pz\u0002`t\u0001\u0001\u0005\by\b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079643)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        }
        return c0060;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ѤѤ0464Ѥ0464Ѥ0464, reason: contains not printable characters */
    public final C0209 m51046404640464() throws TypeCastException {
        MobileKeys mobileKeysM6204640464 = m6204640464();
        if (mobileKeysM6204640464 == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("qyqr'kjxy{\u0002.qu1ut\b\n6\f\b9\t\u000b\u000bJ\r\u0015\r\u000eB\u0018\u001e\u0016\fG\f\u0019\u0018Y\u000e!\"\u0011\u0012\u0014\u001f#.c$'\u001b#'!(#83n#3-r/5<.<9-9{\u001c?3;?9 ;PK\"GKH", (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        }
        C0209 c0209M9070419041904190419 = ((C0172) mobileKeysM6204640464).m9070419041904190419();
        Intrinsics.checkExpressionValueIsNotNull(c0209M9070419041904190419, C0441.m1559040F040F040F("\u0011WZNVZT;Vkf5e_\u0017Yl\u001aHk_gke₦n,2huuvnm\u007fu||b\u0006\u0002w\u0006\u000b~\n\u0007\u000bAC", (char) (C0421.m1523046D046D046D046D() ^ (-2116079855)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        return c0209M9070419041904190419;
    }

    /* JADX INFO: renamed from: ѤѤѤѤѤ04640464, reason: contains not printable characters */
    private final MobileKeys m6204640464() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("[*IzJm\u007fF%KC\u001fdS9a=>\u000e?\u000b$]|K8e", (char) (C0420.m1522046D046D() ^ 831682929), (char) (C0419.m1520046D046D046D() ^ 402053615), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeys, C0441.m1559040F040F040F("!D8@D>%@UP\u001fOI\u000fIHX.TZ\\JXNQ\u0015\u0017\u001d]`T\\`ZA\\ql", (char) (C0419.m1520046D046D046D() ^ 402053533), (char) (C0420.m1522046D046D() ^ 831682825)));
        return mobileKeys;
    }

    /* JADX INFO: renamed from: ѤѤѤѤѤ0464Ѥ, reason: contains not printable characters */
    public static final /* synthetic */ AbstractC0153 m630464(C0006 c0006) {
        AbstractC0153 abstractC0153 = c0006.f32042504250425;
        if (abstractC0153 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("|p|rxokweoObn`ebn", (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        }
        return abstractC0153;
    }

    public void onBluetoothDisabled() {
    }

    public void onBluetoothDisabling() {
        ScanConfiguration scanConfiguration = this.f41042504250425;
        if ((scanConfiguration != null ? scanConfiguration.bluetoothMode() : null) == BluetoothMode.DUAL) {
            m23041D041D(this, null, 1, null);
            return;
        }
        ScanConfiguration scanConfiguration2 = this.f41042504250425;
        if ((scanConfiguration2 != null ? scanConfiguration2.bluetoothMode() : null) == BluetoothMode.PERIPHERAL) {
            AbstractC0121 abstractC0121 = this.f4204250425;
            if (abstractC0121 != null) {
                abstractC0121.m74104260426();
            }
            AbstractC0153 abstractC0153 = this.f32042504250425;
            if (abstractC0153 != null) {
                if (abstractC0153 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("Bd\">g\u0015kr\tU:f\u001f\u001a2K\u0016", (char) (C0420.m1522046D046D() ^ 831682966), (char) (C0419.m1520046D046D046D() ^ 402053587)));
                }
                abstractC0153.m8410434();
            }
        }
    }

    public void onBluetoothEnabled() {
        ScanConfiguration scanConfiguration = this.f41042504250425;
        if ((scanConfiguration != null ? scanConfiguration.bluetoothMode() : null) == BluetoothMode.PERIPHERAL) {
            AbstractC0121 abstractC0121 = this.f4204250425;
            if (abstractC0121 != null) {
                abstractC0121.m74304260426();
            }
            AbstractC0153 abstractC0153 = this.f32042504250425;
            if (abstractC0153 != null) {
                if (abstractC0153 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("<2@8@97E5A#8F:A@N", (char) (C0418.m1516046D046D046D() ^ 1672317567), (char) (C0420.m1522046D046D() ^ 831682818)));
                }
                abstractC0153.m826041A041A041A041A041A();
            }
        }
    }

    public void onReaderConnectionClosed(Reader reader, OpeningResult openingResult) {
        Intrinsics.checkParameterIsNotNull(openingResult, C0441.m1559040F040F040F("Y[Q[W]WCWfiaj", (char) (C0420.m1522046D046D() ^ 831682932), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        C0591.m2270040A040A(this.f460425).m2272040A040A040A(C0324.m1246041D041D041D041D(reader, openingResult));
    }

    public void onReaderConnectionFailed(Reader reader, OpeningType openingType, OpeningStatus openingStatus) {
        Intrinsics.checkParameterIsNotNull(openingStatus, C0441.m1559040F040F040F("npfplrlY{i}\u007f~", (char) (C0421.m1523046D046D046D046D() ^ (-2116079732)), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        C0591.m2270040A040A(this.f460425).m2272040A040A040A(C0324.m1245041D041D041D041D041D(reader, openingType, openingStatus));
    }

    public void onReaderConnectionOpened(Reader reader, OpeningType openingType) {
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1557040F040F040F040F("\u001fE-dQ\u0012", (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0418.m1516046D046D046D() ^ 1672317638), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1559040F040F040F("88,4.2*\u0016:0$", (char) (C0421.m1523046D046D046D046D() ^ (-2116079746)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        C0591.m2270040A040A(this.f460425).m2272040A040A040A(C0324.m1247041D041D041D(reader, openingType));
    }

    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: Н041D041DНННН, reason: contains not printable characters */
    public void mo65041D041D() {
    }

    /* JADX INFO: renamed from: Н041DННННН, reason: contains not printable characters */
    public final void m66041D() {
        AbstractC0121 abstractC0121 = this.f4204250425;
        if (abstractC0121 != null) {
            abstractC0121.m74004260426();
        }
        AbstractC0153 abstractC0153 = this.f32042504250425;
        if (abstractC0153 != null) {
            if (abstractC0153 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("i]i_e\\XdR\\<O[MRO[", (char) (C0419.m1520046D046D046D() ^ 402053528), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            }
            abstractC0153.m834041A041A041A041A();
        }
    }

    /* JADX INFO: renamed from: НН041D041DННН, reason: contains not printable characters */
    public final void m67041D041D(Function0<Unit> function0) {
        this.f330425042504250425.mo21820457045704570457(new RunnableC0337(this, function0));
    }

    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: НН041DНННН, reason: contains not printable characters */
    public void mo68041D() {
    }

    /* JADX INFO: renamed from: ННН041DННН, reason: contains not printable characters */
    public final void m69041D() {
        if (!this.f330425042504250425.mo21800457045704570457()) {
            this.f43042504250425 = true;
        }
        this.f330425042504250425.mo21820457045704570457(new RunnableC0280(this));
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: є0454045404540454єє, reason: contains not printable characters */
    public void mo700454045404540454(byte[] bArr) {
        BleSessionReport bleSessionReportM990464;
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("/!$-(8", (char) (C0421.m1523046D046D046D046D() ^ (-2116079720)), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        C0007 c0007 = this.f290425042504250425;
        if (c0007 == null || (bleSessionReportM990464 = c0007.m990464()) == null) {
            return;
        }
        bleSessionReportM990464.fragmentReceived(bArr);
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: є0454єєєєє, reason: contains not printable characters */
    public void mo710454(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("\u0010mE\u0012\u00067gf9\u000b[e+2", (char) (C0421.m1523046D046D046D046D() ^ (-2116079729)), (char) (C0420.m1522046D046D() ^ 831682821)));
        C0007 c0007 = this.f290425042504250425;
        if (c0007 != null) {
            C0345 c0345 = new C0345(bArr);
            c0007.m990464().onEotReceived(c0345);
            if (c0345.m1296041D041D041D041D041D() == OpeningStatus.SUCCESS) {
                onReaderConnectionClosed(c0007.m9704640464().reader(), new OpeningResult(c0345.m1296041D041D041D041D041D(), c0345.m1298045B(), c0007.m9704640464().openingType()));
            } else {
                Reader erVar = c0007.m9704640464().reader();
                OpeningType openingType = c0007.m9704640464().openingType();
                OpeningStatus openingStatusM1296041D041D041D041D041D = c0345.m1296041D041D041D041D041D();
                Intrinsics.checkExpressionValueIsNotNull(openingStatusM1296041D041D041D041D041D, C0441.m1559040F040F040F("AL@@\bHH<D>B:%E1CC@", (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0420.m1522046D046D() ^ 831682823)));
                onReaderConnectionFailed(erVar, openingType, openingStatusM1296041D041D041D041D041D);
            }
            C0060 c0060 = this.f4404250425;
            if (c0060 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("VNKM@G P>FK(:DBDE5A", (char) (C0421.m1523046D046D046D046D() ^ (-2116079766)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            }
            c0060.m548042A042A042A(c0007.m990464(), this.f3604250425);
        }
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: єє0454045404540454є, reason: contains not printable characters */
    public void mo720454045404540454(EnumC0200 enumC0200, long j) {
        OpeningTriggerAction openingTriggerActionM9704640464;
        OpeningTriggerAction openingTriggerActionM9704640465;
        BleSessionReport bleSessionReportM990464;
        Intrinsics.checkParameterIsNotNull(enumC0200, C0441.m1557040F040F040F040F("Z^TH", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0419.m1520046D046D046D() ^ 402053389), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        AbstractC0121 abstractC0121 = this.f4204250425;
        if (abstractC0121 != null) {
            abstractC0121.mo74804340434043404340434(false);
        }
        C0007 c0007 = this.f290425042504250425;
        if (c0007 != null && (bleSessionReportM990464 = c0007.m990464()) != null) {
            bleSessionReportM990464.onTimeout(enumC0200);
        }
        C0007 c0008 = this.f290425042504250425;
        OpeningType openingType = null;
        Reader erVar = (c0008 == null || (openingTriggerActionM9704640465 = c0008.m9704640464()) == null) ? null : openingTriggerActionM9704640465.reader();
        C0007 c0009 = this.f290425042504250425;
        if (c0009 != null && (openingTriggerActionM9704640464 = c0009.m9704640464()) != null) {
            openingType = openingTriggerActionM9704640464.openingType();
        }
        onReaderConnectionFailed(erVar, openingType, OpeningStatus.TIMED_OUT);
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: єєєєє0454є, reason: contains not printable characters */
    public void mo730454(byte[] bArr) {
        BleSessionReport bleSessionReportM990464;
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("\u0007\u001fO{\u000ei", (char) (C0421.m1523046D046D046D046D() ^ (-2116079791)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        C0007 c0007 = this.f290425042504250425;
        if (c0007 == null || (bleSessionReportM990464 = c0007.m990464()) == null) {
            return;
        }
        bleSessionReportM990464.sendingFragment(bArr);
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: Ѥ046404640464Ѥ04640464, reason: contains not printable characters */
    public void mo7404640464046404640464() {
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: Ѥ04640464Ѥ046404640464, reason: contains not printable characters */
    public void mo7504640464046404640464() {
    }

    /* JADX INFO: renamed from: Ѥ04640464Ѥ0464Ѥ0464, reason: contains not printable characters */
    public final void m760464046404640464(Context context, ScanConfiguration scanConfiguration) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("\u001a(j?;qv", (char) (C0418.m1516046D046D046D() ^ 1672317442), (char) (C0418.m1516046D046D046D() ^ 1672317466), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1559040F040F040F("'\u0016\u0013\u001fr\u001e\u001c\u0013\u0015\u0012\u001f\u001b\t\u001b\u000f\u0014\u0012", (char) (C0419.m1520046D046D046D() ^ 402053430), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        if (!this.f330425042504250425.mo21800457045704570457()) {
            this.f310425042504250425 = true;
        }
        this.f330425042504250425.mo21820457045704570457(new RunnableC0353(this, context, scanConfiguration));
    }

    /* JADX INFO: renamed from: Ѥ04640464ѤѤ04640464, reason: contains not printable characters */
    public final boolean m770464046404640464() {
        return this.f310425042504250425;
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: Ѥ0464Ѥ0464046404640464, reason: contains not printable characters */
    public void mo7804640464046404640464() {
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ0464Ѥ04640464, reason: contains not printable characters */
    public final boolean m790464046404640464() {
        return this.f43042504250425;
    }

    @Override // p000.C0501.InterfaceC0502
    /* JADX INFO: renamed from: Ѥ0464ѤѤ046404640464, reason: contains not printable characters */
    public void mo800464046404640464() {
        ScanConfiguration scanConfiguration = this.f41042504250425;
        if ((scanConfiguration != null ? scanConfiguration.bluetoothMode() : null) == BluetoothMode.DUAL && NfcSupportHelper.isNfcHceEnabled(this.f460425) && m2504640464046404640464() && m450464046404640464()) {
            m23041D041D(this, null, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0068  */
    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: Ѥ0464ѤѤ0464Ѥ0464, reason: contains not printable characters */
    public InterfaceC0173 mo81046404640464(C0141 c0141) {
        Reader c0354;
        C0059 c0059;
        Intrinsics.checkParameterIsNotNull(c0141, C0441.m1559040F040F040F("y/l\u000e\u0006b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079824)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        if (!m51046404640464().m102404190419(c0141)) {
            return null;
        }
        C0250 c0250M41304540454 = this.f3704250425.m41304540454();
        if (c0250M41304540454 != null) {
            String strAddress = c0141.address();
            Intrinsics.checkExpressionValueIsNotNull(strAddress, C0441.m1559040F040F040F("_asgbe/cghwkz{13", (char) (C0419.m1520046D046D046D() ^ 402053606), (char) (C0420.m1522046D046D() ^ 831682822)));
            c0354 = c0250M41304540454.m790041A041A041A(strAddress);
            if (c0354 == null) {
                String strAddress2 = c0141.address();
                String name = c0141.getName();
                c0059 = this.f300425042504250425;
                if (c0059 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("K ~X#k`\f4N", (char) (C0419.m1520046D046D046D() ^ 402053386), (char) (C0421.m1523046D046D046D046D() ^ (-2116079658)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
                }
                c0354 = new C0354(strAddress2, name, c0059.m5240414041404140414());
            }
        } else {
            String strAddress3 = c0141.address();
            String name2 = c0141.getName();
            c0059 = this.f300425042504250425;
            if (c0059 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("K ~X#k`\f4N", (char) (C0419.m1520046D046D046D() ^ 402053386), (char) (C0421.m1523046D046D046D046D() ^ (-2116079658)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
            }
            c0354 = new C0354(strAddress3, name2, c0059.m5240414041404140414());
        }
        OpeningTriggerAction openingTriggerActionOpenReader = OpeningTriggerAction.openReader(c0354, OpeningType.PROXIMITY_ENHANCED);
        Intrinsics.checkExpressionValueIsNotNull(openingTriggerActionOpenReader, C0441.m1557040F040F040F040F("OCPUFUW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079793)), (char) (C0418.m1516046D046D046D() ^ 1672317498), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        this.f290425042504250425 = new C0007(c0141, openingTriggerActionOpenReader, new BleSessionReport(openingTriggerActionOpenReader));
        C0060 c0060 = this.f4404250425;
        if (c0060 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\u0007<f\b\u0012\\  OntrVUF\u0012JK~", (char) (C0420.m1522046D046D() ^ 831682833), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        c0060.m551042A042A();
        c0141.address();
        Reader erVar = openingTriggerActionOpenReader.reader();
        Intrinsics.checkExpressionValueIsNotNull(erVar, C0441.m1557040F040F040F040F("\u0001r}\u0001o||5xjeggs((", (char) (C0418.m1516046D046D046D() ^ 1672317494), (char) (C0421.m1523046D046D046D046D() ^ (-2116079819)), (char) (C0420.m1522046D046D() ^ 831682817)));
        OpeningType openingType = openingTriggerActionOpenReader.openingType();
        Intrinsics.checkExpressionValueIsNotNull(openingType, C0441.m1559040F040F040F("e\u0013\rl4\u0006/wzOF-yt]U14O\u001c]", (char) (C0419.m1520046D046D046D() ^ 402053418), (char) (1672317489 ^ C0418.m1516046D046D046D())));
        onReaderConnectionOpened(erVar, openingType);
        C0217 c0217 = this.f2804250425042504250425;
        C0059 c00510 = this.f300425042504250425;
        if (c00510 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("VHZJWP`R`b", (char) (C0420.m1522046D046D() ^ 831682930), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        }
        return c0217.m1049042604260426(c00510, this, this.f330425042504250425, this.f470425);
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: ѤѤ04640464046404640464, reason: contains not printable characters */
    public void mo8204640464046404640464() {
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: ѤѤ04640464Ѥ04640464, reason: contains not printable characters */
    public void mo830464046404640464() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: ѤѤ0464Ѥ046404640464, reason: contains not printable characters */
    public void mo840464046404640464(SessionState sessionState) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1559040F040F040F("ddPbR", (char) (C0420.m1522046D046D() ^ 831682948), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        C0007 c0007 = this.f290425042504250425;
        if (c0007 != null) {
            if (sessionState == SessionState.CLOSED) {
                c0007.m990464().onClose();
                return;
            }
            String strName = sessionState.name();
            char upperCase = Character.toUpperCase(strName.charAt(0));
            String strDrop = StringsKt.drop(strName, 1);
            if (strDrop == null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("!\u000biLEkQ$\u000bo;Hq8\\\u0003H=$2N/FX@!'K<u]s\u000evT/0^<\u0013e\u0015\u001dti$QZB&\u0004l+", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0419.m1520046D046D046D() ^ 402053630), (char) ((-2116079838) ^ C0421.m1523046D046D046D046D())));
            }
            String lowerCase = strDrop.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, C0441.m1559040F040F040F("\"m``i\u0015Uf\u0012[QeO\u001bXLXP\u0016:ZWMQI\n\u000eSM)KR?K\u001b8I:{{", (char) (C0419.m1520046D046D046D() ^ 402053597), (char) ((-2116079838) ^ C0421.m1523046D046D046D046D())));
            c0007.m990464().logEvent(C0441.m1559040F040F040F("g\nw\f}9\u0010\f\u0001~\u0013\u0005\u0005[B", (char) (C0421.m1523046D046D046D046D() ^ (-2116079825)), (char) (C0420.m1522046D046D() ^ 831682822)) + (String.valueOf(upperCase) + StringsKt.replace$default(lowerCase, '_', ' ', false, 4, (Object) null)));
        }
    }

    /* JADX INFO: renamed from: ѤѤ0464ѤѤ04640464, reason: contains not printable characters */
    public final boolean m85046404640464() {
        AbstractC0153 abstractC0153 = this.f32042504250425;
        if (abstractC0153 == null) {
            return false;
        }
        if (abstractC0153 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\u001akD\u001a\u00071Hs3\u0005eY7.\u0016|P", (char) (C0419.m1520046D046D046D() ^ 402053618), (char) (C0420.m1522046D046D() ^ 831682821)));
        }
        return abstractC0153.m830041A041A041A041A();
    }

    @Override // p000.InterfaceC0157
    /* JADX INFO: renamed from: ѤѤѤ0464046404640464, reason: contains not printable characters */
    public void mo860464046404640464() {
    }

    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: ѤѤѤ04640464Ѥ0464, reason: contains not printable characters */
    public void mo87046404640464(C0141 c0141, SessionState sessionState) {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1559040F040F040F("<\r\bBc", (char) (C0418.m1516046D046D046D() ^ 1672317678), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        C0025.m275041D041D041D(c0141);
        C0007 c0007 = this.f290425042504250425;
        if (c0007 != null) {
            c0007.m990464().onDisconnect(sessionState);
            if (c0141 == c0007.m9604640464()) {
                C0209.m1019041904190419(m51046404640464(), c0141, 0L, 2, null);
                if (this.f34042504250425) {
                    m23041D041D(this, null, 1, null);
                }
            }
        }
    }

    @Override // p000.InterfaceC0166
    /* JADX INFO: renamed from: ѤѤѤ0464Ѥ04640464, reason: contains not printable characters */
    public boolean mo88046404640464(String str) {
        Reader readerM790041A041A041A;
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("4fT\u000eu1!", (char) (C0418.m1516046D046D046D() ^ 1672317592), (char) (C0420.m1522046D046D() ^ 831683025), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        ScanConfiguration scanConfiguration = this.f41042504250425;
        if ((scanConfiguration != null ? scanConfiguration.bluetoothMode() : null) != BluetoothMode.DUAL) {
            return true;
        }
        C0250 c0250M41304540454 = this.f3704250425.m41304540454();
        if (c0250M41304540454 == null || (readerM790041A041A041A = c0250M41304540454.m790041A041A041A(str)) == null) {
            return false;
        }
        return readerM790041A041A041A.isEnhancedTapSupported();
    }

    @Override // p000.C0501.InterfaceC0502
    /* JADX INFO: renamed from: ѤѤѤѤ046404640464, reason: contains not printable characters */
    public void mo89046404640464() {
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: Ѿ047EѾ047EѾ047E047E, reason: contains not printable characters */
    public void mo90047E047E047E047E(int i) {
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: ѾѾ047E047EѾ047E047E, reason: contains not printable characters */
    public void mo91047E047E047E047E() {
    }
}
