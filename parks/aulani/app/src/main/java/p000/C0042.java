package p000;

import android.content.Context;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BluetoothMode;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.util.ScreenOnOffReceiver;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.hce.NfcSupportHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράράρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0042 implements InterfaceC0167, C0338.InterfaceC0339, ScreenOnOffReceiver.ScreenOnOffListener {

    /* JADX INFO: renamed from: Х042504250425ХХХ, reason: contains not printable characters */
    private C0043 f275042504250425;

    /* JADX INFO: renamed from: Х04250425Х0425ХХ, reason: contains not printable characters */
    private final C0597 f276042504250425;

    /* JADX INFO: renamed from: Х0425Х0425ХХХ, reason: contains not printable characters */
    private C0006 f27704250425;

    /* JADX INFO: renamed from: Х0425ХХ0425ХХ, reason: contains not printable characters */
    private final Context f27804250425;

    /* JADX INFO: renamed from: ХХ04250425ХХХ, reason: contains not printable characters */
    private C0019 f27904250425;

    /* JADX INFO: renamed from: ХХ0425Х0425ХХ, reason: contains not printable characters */
    private final ScanConfiguration f28004250425;

    /* JADX INFO: renamed from: ХХХ04250425ХХ, reason: contains not printable characters */
    private final MobileKeys f28104250425;

    /* JADX INFO: renamed from: ХХХХ0425ХХ, reason: contains not printable characters */
    private ScreenOnOffReceiver f2820425;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράράρρ$άάρράρρ, reason: contains not printable characters */
    public static final class C0043 {

        /* JADX INFO: renamed from: Х0425Х04250425ХХ, reason: contains not printable characters */
        private C0250 f283042504250425;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0043() {
            C0250 c0250 = null;
            this(c0250, 1, c0250);
        }

        public C0043(C0250 c0250) {
            this.f283042504250425 = c0250;
        }

        public /* synthetic */ C0043(C0250 c0250, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : c0250);
        }

        /* JADX INFO: renamed from: єєєєєє0454, reason: contains not printable characters */
        public static /* synthetic */ C0043 m4090454(C0043 c0043, C0250 c0250, int i, Object obj) {
            if ((i & 1) != 0) {
                c0250 = c0043.f283042504250425;
            }
            return c0043.m41204540454(c0250);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof C0043) && Intrinsics.areEqual(this.f283042504250425, ((C0043) obj).f283042504250425);
            }
            return true;
        }

        public int hashCode() {
            C0250 c0250 = this.f283042504250425;
            if (c0250 != null) {
                return c0250.hashCode();
            }
            return 0;
        }

        public String toString() {
            return GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("[m~\u007fy\u0001\\}oiwqwVllA\u0006\u000b\t\u0007\u0011\u000f\u0011N", (char) (C0418.m1516046D046D046D() ^ 1672317501), (char) (C0420.m1522046D046D() ^ 831682817))).append(this.f283042504250425).append(C0441.m1559040F040F040F(";", (char) (C0419.m1520046D046D046D() ^ 402053549), (char) (C0418.m1516046D046D046D() ^ 1672317500))).toString();
        }

        /* JADX INFO: renamed from: є04540454045404540454є, reason: contains not printable characters */
        public final C0250 m41004540454045404540454() {
            return this.f283042504250425;
        }

        /* JADX INFO: renamed from: є04540454єєє0454, reason: contains not printable characters */
        public final void m411045404540454(C0250 c0250) {
            this.f283042504250425 = c0250;
        }

        /* JADX INFO: renamed from: є0454єєєє0454, reason: contains not printable characters */
        public final C0043 m41204540454(C0250 c0250) {
            return new C0043(c0250);
        }

        /* JADX INFO: renamed from: єє0454єєє0454, reason: contains not printable characters */
        public final C0250 m41304540454() {
            return this.f283042504250425;
        }
    }

    public C0042(Context context, ScanConfiguration scanConfiguration, C0597 c0597, MobileKeys mobileKeys) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("ITRWGYT", (char) (C0420.m1522046D046D() ^ 831682956), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1559040F040F040F(".\u001f\u001e,\u0002//(,+:8(<299", (char) (C0420.m1522046D046D() ^ 831682920), (char) (C0420.m1522046D046D() ^ 831682825)));
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F("\u0007\u007f\u0004}g|\b{x|", (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1557040F040F040F040F("\u0011\u0014\b\u0010\u0014\u000et\u0010% ", (char) (C0418.m1516046D046D046D() ^ 1672317463), (char) (C0421.m1523046D046D046D046D() ^ (-2116079707)), (char) (C0420.m1522046D046D() ^ 831682823)));
        this.f27804250425 = context;
        this.f28004250425 = scanConfiguration;
        this.f276042504250425 = c0597;
        this.f28104250425 = mobileKeys;
        C0250 c0250 = null;
        this.f275042504250425 = new C0043(c0250, 1, c0250);
    }

    /* JADX INFO: renamed from: є0454045404540454є0454, reason: contains not printable characters */
    private final boolean m38504540454045404540454() {
        return m3990454045404540454().attemptNfcWithScreenOff();
    }

    /* JADX INFO: renamed from: є045404540454є04540454, reason: contains not printable characters */
    public static /* synthetic */ void m38604540454045404540454(C0042 c0042, BluetoothMode bluetoothMode, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            bluetoothMode = c0042.m395045404540454();
            Intrinsics.checkExpressionValueIsNotNull(bluetoothMode, C0441.m1557040F040F040F040F("\u0012\u0005\u0005\u000eG\u0006\u0007zz", (char) (C0420.m1522046D046D() ^ 831682937), (char) (C0419.m1520046D046D046D() ^ 402053453), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        }
        if ((i & 2) != 0) {
            z = true;
        }
        c0042.m4020454045404540454(bluetoothMode, z);
    }

    /* JADX INFO: renamed from: є045404540454єє0454, reason: contains not printable characters */
    public static final /* synthetic */ C0006 m3870454045404540454(C0042 c0042) {
        C0006 c0006 = c0042.f27704250425;
        if (c0006 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("(sH\u0007U\u0011U*_BfB\u0017Q\u001b_4", (char) (C0421.m1523046D046D046D046D() ^ (-2116079646)), (char) (C0419.m1520046D046D046D() ^ 402053612), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        }
        return c0006;
    }

    /* JADX INFO: renamed from: є0454є0454єє0454, reason: contains not printable characters */
    public static final /* synthetic */ C0019 m389045404540454(C0042 c0042) {
        C0019 c0019 = c0042.f27904250425;
        if (c0019 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("iAn\u0002s\u0002_>\u007fJJBX\u0012", (char) (C0421.m1523046D046D046D046D() ^ (-2116079783)), (char) (C0418.m1516046D046D046D() ^ 1672317669), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        return c0019;
    }

    /* JADX INFO: renamed from: єє045404540454є0454, reason: contains not printable characters */
    private final boolean m3910454045404540454() {
        return m3990454045404540454().attemptNfcPredicate().attemptNfc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: єє0454є045404540454, reason: contains not printable characters */
    public static /* synthetic */ void m3930454045404540454(C0042 c0042, BluetoothMode bluetoothMode, boolean z, Function0 function0, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            bluetoothMode = c0042.m395045404540454();
            Intrinsics.checkExpressionValueIsNotNull(bluetoothMode, C0441.m1559040F040F040F("_RR[\u0015STHH", (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        c0042.m39804540454045404540454(bluetoothMode, z, function0);
    }

    /* JADX INFO: renamed from: єє0454єє04540454, reason: contains not printable characters */
    private final BluetoothMode m395045404540454() {
        return this.f28004250425.bluetoothMode();
    }

    public void onScreenOff() {
        C0006 c0006;
        if (m395045404540454() != BluetoothMode.DUAL || (c0006 = this.f27704250425) == null || this.f27904250425 == null) {
            return;
        }
        if (c0006 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("yKdy'Q(\u0014SdEyWN6\\0", (char) (C0420.m1522046D046D() ^ 831682825), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        if (c0006.m85046404640464() || !NfcSupportHelper.isNfcHceEnabled(this.f27804250425) || !m3910454045404540454() || m38504540454045404540454()) {
            return;
        }
        C0019 c0019 = this.f27904250425;
        if (c0019 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("PK\u000f7\u001d\u001fP'=R(\u001e\u00198", (char) (C0419.m1520046D046D046D() ^ 402053559), (char) (C0418.m1516046D046D046D() ^ 1672317565), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        }
        if (c0019.m213045404540454()) {
            C0006 c0007 = this.f27704250425;
            if (c0007 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("f\u0010\tm2\u0006\u00157oP)\u0005BCAa%", (char) (C0419.m1520046D046D046D() ^ 402053550), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            }
            if (!c0007.m770464046404640464()) {
                C0006 c0008 = this.f27704250425;
                if (c0008 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F(",x^-\r]2\u0018_B{gM\u0019vM3", (char) (C0420.m1522046D046D() ^ 831682875), (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0420.m1522046D046D() ^ 831682823)));
                }
                c0008.m760464046404640464(this.f27804250425, this.f28004250425);
            }
            C0006 c0009 = this.f27704250425;
            if (c0009 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("cf\t\u000eI^r\u0014\u0019\u007f!\u000e\tj\u0014'Q", (char) (C0418.m1516046D046D046D() ^ 1672317637), (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0420.m1522046D046D() ^ 831682819)));
            }
            if (c0009.m790464046404640464()) {
                return;
            }
            C0006 c00010 = this.f27704250425;
            if (c00010 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("'\u001b'\u001d#\u001a\u0016\"\u0010\u001ay\r\u0019\u000b\u0010\r\u0019", (char) (C0420.m1522046D046D() ^ 831682999), (char) (C0419.m1520046D046D046D() ^ 402053451), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
            }
            c00010.m69041D();
        }
    }

    public void onScreenOn() {
        if (m395045404540454() == BluetoothMode.DUAL && this.f27704250425 != null && NfcSupportHelper.isNfcHceEnabled(this.f27804250425) && m3910454045404540454()) {
            C0006 c0006 = this.f27704250425;
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("#\u0019#\u001b' \u001a(\u001c(\u0006\u001b-!$#\u0015", (char) (C0421.m1523046D046D046D046D() ^ (-2116079768)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
            }
            C0006.m23041D041D(c0006, null, 1, null);
        }
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є045404540454є0454є */
    public void mo2120454045404540454() {
    }

    /* JADX INFO: renamed from: є04540454є045404540454, reason: contains not printable characters */
    public final void m39804540454045404540454(BluetoothMode bluetoothMode, boolean z, Function0<Unit> function0) throws InterruptedException {
        Intrinsics.checkParameterIsNotNull(bluetoothMode, C0441.m1559040F040F040F("?B46", (char) (C0419.m1520046D046D046D() ^ 402053494), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        ScreenOnOffReceiver screenOnOffReceiver = this.f2820425;
        if (screenOnOffReceiver != null) {
            screenOnOffReceiver.unRegister();
        }
        if (z) {
            this.f28004250425.m1288041D041D041D();
        }
        int i = 0;
        List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(bluetoothMode.peripheral), Boolean.valueOf(bluetoothMode.central)});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Semaphore semaphore = new Semaphore(i);
        if (bluetoothMode.central && this.f27904250425 != null) {
            semaphore.acquire();
            C0019 c0019 = this.f27904250425;
            if (c0019 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u000e\u000f\u0017\u001c\u0019\u0007\u0011p\u0004\u0010\u0002\u0007\u0004\u0010", (char) (C0419.m1520046D046D046D() ^ 402053538), (char) (C0420.m1522046D046D() ^ 831682852), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            }
            c0019.m2170454045404540454(new C0340(semaphore));
        }
        if (bluetoothMode.peripheral && this.f27704250425 != null) {
            semaphore.acquire();
            C0006 c0006 = this.f27704250425;
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("&\u001a&\u001c\"\u0019\u0015!\u000f\u0019x\f\u0018\n\u000f\f\u0018", (char) (C0418.m1516046D046D046D() ^ 1672317567), (char) (C0420.m1522046D046D() ^ 831683071), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            }
            c0006.m67041D041D(new C0253(semaphore));
        }
        if (function0 != null) {
            C0112.m724042A042A042A(new C0288(this, semaphore, i, function0));
        }
    }

    /* JADX INFO: renamed from: є04540454єє04540454, reason: contains not printable characters */
    public final NfcParameters m3990454045404540454() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("=0sM!j\u001f\np;YW!6B\u0011NsiA\u0013N,qFY+", (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0420.m1522046D046D() ^ 831682865), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionController, C0441.m1559040F040F040F("\u0017:.6:4\u001b6KF\u0015E?\u0005?>N$JPR@NDↅHEIKY+XXYQPbX__5bbihfde_m", (char) (C0419.m1520046D046D046D() ^ 402053558), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        NfcParameters nfcParameters = readerConnectionController.getNfcParameters();
        Intrinsics.checkExpressionValueIsNotNull(nfcParameters, C0441.m1559040F040F040F("]/P\u007f#P\u0012%_\u001em7Z%r\u000bVA\u000f,I\fl_츏(\\V5+\u0007_F\u001e0x$B?L72ve\u0001\u000fV\u0015uP", (char) (C0419.m1520046D046D046D() ^ 402053421), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        return nfcParameters;
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є04540454єєєє */
    public void mo21604540454() {
        C0006 c0006;
        if (m395045404540454() != BluetoothMode.DUAL || (c0006 = this.f27704250425) == null) {
            return;
        }
        if (c0006 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("y4tA{9\nL\u000f_s[\u001eT0aD", (char) (C0419.m1520046D046D046D() ^ 402053549), (char) (C0418.m1516046D046D046D() ^ 1672317682), (char) (C0420.m1522046D046D() ^ 831682822)));
        }
        if (c0006.m85046404640464()) {
            return;
        }
        if (NfcSupportHelper.isNfcHceEnabled(this.f27804250425) && m3910454045404540454() && (m38504540454045404540454() || C0076.m592047C047C047C(this.f27804250425))) {
            return;
        }
        C0006 c0007 = this.f27704250425;
        if (c0007 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("L@LBH?;G5?\u001f2>052>", (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)), (char) (C0418.m1516046D046D046D() ^ 1672317525), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        }
        if (!c0007.m770464046404640464()) {
            C0006 c0008 = this.f27704250425;
            if (c0008 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("i_memfdrbnPesgnm{", (char) (C0418.m1516046D046D046D() ^ 1672317662), (char) (C0419.m1520046D046D046D() ^ 402053590), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            }
            c0008.m760464046404640464(this.f27804250425, this.f28004250425);
        }
        C0006 c0009 = this.f27704250425;
        if (c0009 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("D8D:@73?-7\u0017*6(-*6", (char) (C0421.m1523046D046D046D046D() ^ (-2116079821)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        }
        if (c0009.m790464046404640464()) {
            return;
        }
        C0006 c00010 = this.f27704250425;
        if (c00010 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("mamci`\\hV`@S_QVS_", (char) (C0419.m1520046D046D046D() ^ 402053403), (char) (1672317495 ^ C0418.m1516046D046D046D())));
        }
        c00010.m69041D();
    }

    /* JADX INFO: renamed from: є0454є04540454є0454, reason: contains not printable characters */
    public final void m4000454045404540454(BluetoothMode bluetoothMode) {
        C0006 c0006;
        C0019 c0019;
        Intrinsics.checkParameterIsNotNull(bluetoothMode, C0441.m1559040F040F040F("jmce", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (bluetoothMode.central && (c0019 = this.f27904250425) != null) {
            if (c0019 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("(XZlS\u000fj|Ry1\u00018^", (char) (C0420.m1522046D046D() ^ 831682909), (char) (C0420.m1522046D046D() ^ 831682840), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
            }
            c0019.m233047E047E047E047E047E(this.f27804250425, this.f28004250425);
        }
        if (bluetoothMode.peripheral && bluetoothMode == BluetoothMode.PERIPHERAL && (c0006 = this.f27704250425) != null) {
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("ocsikbbnXbFYaS\\Ya", (char) (C0421.m1523046D046D046D046D() ^ (-2116079656)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            }
            c0006.m760464046404640464(this.f27804250425, this.f28004250425);
        }
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є0454є04540454єє */
    public void mo218045404540454() {
        C0006 c0006;
        if (m395045404540454() != BluetoothMode.DUAL || (c0006 = this.f27704250425) == null) {
            return;
        }
        if (c0006 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("c\u001eZ\u0017If3c\u007fR`8r\r^\u0002>", (char) (C0421.m1523046D046D046D046D() ^ (-2116079703)), (char) (C0420.m1522046D046D() ^ 831682890), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        }
        if (c0006.m85046404640464()) {
            C0006 c0007 = this.f27704250425;
            if (c0007 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("sgsiofbn\\fFYeW\\Ye", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0420.m1522046D046D() ^ 831682819)));
            }
            C0006.m23041D041D(c0007, null, 1, null);
        }
    }

    @Override // p000.C0338.InterfaceC0339
    /* JADX INFO: renamed from: є0454є0454є04540454, reason: contains not printable characters */
    public void mo4010454045404540454(BluetoothMode bluetoothMode, BluetoothMode bluetoothMode2) throws InterruptedException {
        Intrinsics.checkParameterIsNotNull(bluetoothMode, C0441.m1559040F040F040F("PNG1TJL", (char) (C0421.m1523046D046D046D046D() ^ (-2116079803)), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(bluetoothMode2, C0441.m1557040F040F040F040F("\u0004lg)\tvh", (char) (C0420.m1522046D046D() ^ 831682869), (char) (C0420.m1522046D046D() ^ 831683003), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        if (bluetoothMode == bluetoothMode2) {
            return;
        }
        if (bluetoothMode == BluetoothMode.CENTRAL && bluetoothMode2 == BluetoothMode.DUAL) {
            m406045404540454(BluetoothMode.PERIPHERAL);
            this.f276042504250425.mo21820457045704570457(new RunnableC0326(this));
        } else {
            if (bluetoothMode == BluetoothMode.DUAL && bluetoothMode2 == BluetoothMode.CENTRAL) {
                m3930454045404540454(this, BluetoothMode.PERIPHERAL, false, null, 4, null);
                return;
            }
            m3930454045404540454(this, bluetoothMode, false, null, 6, null);
            m405045404540454();
            m407045404540454();
        }
    }

    /* JADX INFO: renamed from: є0454єє045404540454, reason: contains not printable characters */
    public final void m4020454045404540454(BluetoothMode bluetoothMode, boolean z) {
        Intrinsics.checkParameterIsNotNull(bluetoothMode, C0441.m1559040F040F040F("\u000b=d\u0002", (char) (C0420.m1522046D046D() ^ 831682972), (char) (C0420.m1522046D046D() ^ 831682821)));
        if (z) {
            this.f28004250425.m1290041D041D(this);
        }
        if (bluetoothMode.central) {
            C0019 c0019 = this.f27904250425;
            if (c0019 != null) {
                if (c0019 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("IJRWTBL,?K=B?K", (char) (C0421.m1523046D046D046D046D() ^ (-2116079809)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
                }
                c0019.m2140454045404540454();
                return;
            }
            return;
        }
        C0006 c0006 = this.f27704250425;
        if (c0006 != null) {
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u0006{\n\u0002\n\u0003\u0001\u000f~\u000bl\u0002\u0010\u0004\u000b\n\u0018", (char) (C0419.m1520046D046D046D() ^ 402053437), (char) (C0419.m1520046D046D046D() ^ 402053386), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
            }
            c0006.m69041D();
        }
    }

    /* JADX INFO: renamed from: є0454єєє04540454, reason: contains not printable characters */
    public final C0006 m403045404540454(C0597 c0597, MobileKeys mobileKeys) {
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F("o\r\u007fZ\u001d~/3no", (char) (C0419.m1520046D046D046D() ^ 402053599), (char) (C0420.m1522046D046D() ^ 831682824)));
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F(",-\u001f%'\u001f\u0004\u001d0)", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        return new C0006(c0597, new C0142(), new C0217(false), new C0538(mobileKeys, EnumC0189.f674045A045A045A045A), this.f275042504250425);
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: єє045404540454єє */
    public void mo223045404540454() {
    }

    @Override // p000.C0338.InterfaceC0339
    /* JADX INFO: renamed from: єє04540454є04540454, reason: contains not printable characters */
    public void mo4040454045404540454() {
        C0019 c0019;
        if (m395045404540454().central && (c0019 = this.f27904250425) != null) {
            if (c0019 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("%e3\u007f>k;b7\u0003:\u0007E\u0011", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0420.m1522046D046D() ^ 831682883), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
            }
            c0019.m23104540454();
        }
        if (!m395045404540454().peripheral || this.f27704250425 == null) {
            return;
        }
        BluetoothMode bluetoothModeM395045404540454 = m395045404540454();
        BluetoothMode bluetoothMode = BluetoothMode.DUAL;
        C0006 c0006 = this.f27704250425;
        if (bluetoothModeM395045404540454 == bluetoothMode) {
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("*L=\u0017\u007f<_~@\u001a\u0013\u000fJ1U<m", (char) (C0421.m1523046D046D046D046D() ^ (-2116079866)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
            }
            C0006.m23041D041D(c0006, null, 1, null);
        } else {
            if (c0006 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("Ap0BY\u001d\u0002N\u001b)\u0010>\u0019\u0006\u007f\u001bo", (char) (C0419.m1520046D046D046D() ^ 402053396), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            }
            c0006.m66041D();
        }
    }

    /* JADX INFO: renamed from: єєє04540454є0454, reason: contains not printable characters */
    public final void m405045404540454() {
        BluetoothMode bluetoothModeM395045404540454 = m395045404540454();
        Intrinsics.checkExpressionValueIsNotNull(bluetoothModeM395045404540454, C0441.m1559040F040F040F("MNBB", (char) (C0419.m1520046D046D046D() ^ 402053627), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        m406045404540454(bluetoothModeM395045404540454);
        BluetoothMode bluetoothModeM395045404540455 = m395045404540454();
        Intrinsics.checkExpressionValueIsNotNull(bluetoothModeM395045404540455, C0441.m1559040F040F040F("\f5X}", (char) (C0421.m1523046D046D046D046D() ^ (-2116079787)), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        m4000454045404540454(bluetoothModeM395045404540455);
    }

    /* JADX INFO: renamed from: єєє0454є04540454, reason: contains not printable characters */
    public final void m406045404540454(BluetoothMode bluetoothMode) {
        Intrinsics.checkParameterIsNotNull(bluetoothMode, C0441.m1559040F040F040F("9D:#B86", (char) (C0420.m1522046D046D() ^ 831682857), (char) (C0420.m1522046D046D() ^ 831682816)));
        if (bluetoothMode.central) {
            this.f27904250425 = m40804540454(this.f276042504250425, this.f28104250425);
        }
        if (bluetoothMode.peripheral) {
            this.f27704250425 = m403045404540454(this.f276042504250425, this.f28104250425);
            if (m395045404540454() == BluetoothMode.DUAL) {
                ScreenOnOffReceiver screenOnOffReceiver = new ScreenOnOffReceiver(this, this.f27804250425);
                screenOnOffReceiver.register();
                this.f2820425 = screenOnOffReceiver;
            }
        }
    }

    /* JADX INFO: renamed from: єєєє045404540454, reason: contains not printable characters */
    public final void m407045404540454() {
        BluetoothMode bluetoothModeM395045404540454 = m395045404540454();
        Intrinsics.checkExpressionValueIsNotNull(bluetoothModeM395045404540454, C0441.m1559040F040F040F("XYMM", (char) (C0421.m1523046D046D046D046D() ^ (-2116079695)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        m4020454045404540454(bluetoothModeM395045404540454, true);
    }

    /* JADX INFO: renamed from: єєєєє04540454, reason: contains not printable characters */
    public final C0019 m40804540454(C0597 c0597, MobileKeys mobileKeys) {
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F("X+}T3j\u001f/\\Q", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0420.m1522046D046D() ^ 831682821)));
        Intrinsics.checkParameterIsNotNull(mobileKeys, C0441.m1559040F040F040F("BE9AE?&AVQ", (char) (C0419.m1520046D046D046D() ^ 402053384), (char) (C0420.m1522046D046D() ^ 831682818)));
        return new C0019(c0597, this, new C0330(), new C0168(), new C0217(false), new C0538(mobileKeys, EnumC0189.f674045A045A045A045A), this.f275042504250425);
    }
}
