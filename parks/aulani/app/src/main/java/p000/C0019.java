package p000;

import android.content.Context;
import android.net.Uri;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.R;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleScanner;
import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.NetworkTriggerHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerMediator;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ReaderVisibilityEvent;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanStateEvent;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.SignalFilterCreator;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράάρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0019 implements InterfaceC0341, BleScanner, InterfaceC0119, InterfaceC0206, InterfaceC0167, InterfaceC0139, ReaderConnectionListener {

    /* JADX INFO: renamed from: Ш0428042804280428Ш0428, reason: contains not printable characters */
    private Function0<Unit> f12904280428042804280428;

    /* JADX INFO: renamed from: Ш042804280428Ш04280428, reason: contains not printable characters */
    private final C0217 f13004280428042804280428;

    /* JADX INFO: renamed from: Ш04280428ШШ04280428, reason: contains not printable characters */
    private final C0597 f1310428042804280428;

    /* JADX INFO: renamed from: Ш0428Ш04280428Ш0428, reason: contains not printable characters */
    private long f1320428042804280428;

    /* JADX INFO: renamed from: Ш0428Ш0428Ш04280428, reason: contains not printable characters */
    private final C0330 f1330428042804280428;

    /* JADX INFO: renamed from: Ш0428ШШ042804280428, reason: contains not printable characters */
    private C0042.C0043 f1340428042804280428;

    /* JADX INFO: renamed from: Ш0428ШШШ04280428, reason: contains not printable characters */
    private BleSessionReport f135042804280428;

    /* JADX INFO: renamed from: ШШ042804280428Ш0428, reason: contains not printable characters */
    private OpeningTriggerAction f1360428042804280428;

    /* JADX INFO: renamed from: ШШ04280428Ш04280428, reason: contains not printable characters */
    private final C0168 f1370428042804280428;

    /* JADX INFO: renamed from: ШШ0428ШШ04280428, reason: contains not printable characters */
    public C0020 f138042804280428;

    /* JADX INFO: renamed from: ШШШ04280428Ш0428, reason: contains not printable characters */
    private final Logger f139042804280428;

    /* JADX INFO: renamed from: ШШШ0428Ш04280428, reason: contains not printable characters */
    private final InterfaceC0167 f140042804280428;

    /* JADX INFO: renamed from: ШШШШ042804280428, reason: contains not printable characters */
    private final InterfaceC0225 f141042804280428;

    /* JADX INFO: renamed from: ШШШШШ04280428, reason: contains not printable characters */
    private boolean f14204280428;

    /* JADX INFO: renamed from: ШШ0428Ш0428Ш0428, reason: contains not printable characters */
    private static final String f128042804280428 = C0441.m1559040F040F040F("Uba#WjkZ[]hlw-mpDLPJQLa\\\u0018L\\V\u001cQ\\V\u007f<BI;IF:F\tLBPHPI'5%1s\t4>/?;<B7\u00136 '&\u0016\"\u0004\u0019'\u001b\"!/k\u0003\t\u0014dqqrji{\bjm\u007fu||", (char) (C0421.m1523046D046D046D046D() ^ (-2116079659)), (char) (C0418.m1516046D046D046D() ^ 1672317493));

    /* JADX INFO: renamed from: Ш04280428Ш0428Ш0428, reason: contains not printable characters */
    public static final C0021 f1270428042804280428 = new C0021(null);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράάρρ$άάάράρρ, reason: contains not printable characters */
    public static final class C0020 {

        /* JADX INFO: renamed from: Х04250425ХХХХ, reason: contains not printable characters */
        private final AbstractC0160 f14304250425;

        /* JADX INFO: renamed from: Х0425ХХХХХ, reason: contains not printable characters */
        private final ScanConfiguration f1440425;

        /* JADX INFO: renamed from: ХХ0425ХХХХ, reason: contains not printable characters */
        private final AbstractC0334 f1450425;

        /* JADX INFO: renamed from: ХХХ0425ХХХ, reason: contains not printable characters */
        private boolean f1460425;

        /* JADX INFO: renamed from: Ш04280428Ш042804280428, reason: contains not printable characters */
        private final Context f14704280428042804280428;

        /* JADX INFO: renamed from: Ш0428Ш0428042804280428, reason: contains not printable characters */
        private final OpeningTriggerMediator f14804280428042804280428;

        /* JADX INFO: renamed from: ШШ04280428042804280428, reason: contains not printable characters */
        private final C0060 f14904280428042804280428;

        /* JADX INFO: renamed from: ШШ0428Ш042804280428, reason: contains not printable characters */
        private final C0149 f1500428042804280428;

        /* JADX INFO: renamed from: ШШШ0428042804280428, reason: contains not printable characters */
        private final C0250 f1510428042804280428;

        public C0020(C0149 c0149, Context context, C0250 c0250, OpeningTriggerMediator openingTriggerMediator, C0060 c0060, ScanConfiguration scanConfiguration, AbstractC0334 abstractC0334, AbstractC0160 abstractC0160, boolean z) {
            Intrinsics.checkParameterIsNotNull(c0149, C0441.m1559040F040F040F("\u001c\u001c,\u001e\u0017\u0018r\u0015\u0011\u001f\"\u0016\u001b\u0019\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079871)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
            Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("(316&83", (char) (C0420.m1522046D046D() ^ 831683005), (char) (C0420.m1522046D046D() ^ 831682820)));
            Intrinsics.checkParameterIsNotNull(c0250, C0441.m1559040F040F040F(" \u0014#&\u0016\u001fx\u001c\u0014\u0010\u001c\u0018\u0014", (char) (C0420.m1522046D046D() ^ 831682988), (char) (C0420.m1522046D046D() ^ 831682817)));
            Intrinsics.checkParameterIsNotNull(openingTriggerMediator, C0441.m1557040F040F040F040F("Lq\u0006F}|m\u0003t\f{2/VV\u0007\u007fhf,Vc", (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0420.m1522046D046D() ^ 831682898), (char) ((-2116079834) ^ C0421.m1523046D046D046D046D())));
            Intrinsics.checkParameterIsNotNull(c0060, C0441.m1557040F040F040F040F("\u0019\u0013\u0012\u0016\u000b\u0014n!\u0011\u001b\"\u0001\u0015!!%(\u001a(", (char) (C0418.m1516046D046D046D() ^ 1672317619), (char) (C0420.m1522046D046D() ^ 831682970), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
            Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1557040F040F040F040F("P\u0006\r#\t}\u0006\u0007\u000b\u0012ioo\fIXX", (char) (C0419.m1520046D046D046D() ^ 402053376), (char) (C0419.m1520046D046D046D() ^ 402053410), (char) (C0420.m1522046D046D() ^ 831682823)));
            Intrinsics.checkParameterIsNotNull(abstractC0334, C0441.m1559040F040F040F("\u0003\u0006\u0010\u0017\u0016\u0006\u0012s\t\u0017\u000b\u0012\u0011\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317610), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            Intrinsics.checkParameterIsNotNull(abstractC0160, C0441.m1559040F040F040F("\u001b\u0014&%r\u001b\u0017\u0012\u001a\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317657), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
            this.f1500428042804280428 = c0149;
            this.f14704280428042804280428 = context;
            this.f1510428042804280428 = c0250;
            this.f14804280428042804280428 = openingTriggerMediator;
            this.f14904280428042804280428 = c0060;
            this.f1440425 = scanConfiguration;
            this.f1450425 = abstractC0334;
            this.f14304250425 = abstractC0160;
            this.f1460425 = z;
        }

        public /* synthetic */ C0020(C0149 c0149, Context context, C0250 c0250, OpeningTriggerMediator openingTriggerMediator, C0060 c0060, ScanConfiguration scanConfiguration, AbstractC0334 abstractC0334, AbstractC0160 abstractC0160, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(c0149, context, c0250, openingTriggerMediator, c0060, scanConfiguration, abstractC0334, abstractC0160, (i & 256) != 0 ? false : z);
        }

        /* JADX INFO: renamed from: ѾѾ047EѾ047E047EѾ, reason: contains not printable characters */
        public static /* synthetic */ C0020 m238047E047E047E(C0020 c0020, C0149 c0149, Context context, C0250 c0250, OpeningTriggerMediator openingTriggerMediator, C0060 c0060, ScanConfiguration scanConfiguration, AbstractC0334 abstractC0334, AbstractC0160 abstractC0160, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                c0149 = c0020.f1500428042804280428;
            }
            if ((i & 2) != 0) {
                context = c0020.f14704280428042804280428;
            }
            if ((i & 4) != 0) {
                c0250 = c0020.f1510428042804280428;
            }
            if ((i & 8) != 0) {
                openingTriggerMediator = c0020.f14804280428042804280428;
            }
            if ((i & 16) != 0) {
                c0060 = c0020.f14904280428042804280428;
            }
            if ((i & 32) != 0) {
                scanConfiguration = c0020.f1440425;
            }
            if ((i & 64) != 0) {
                abstractC0334 = c0020.f1450425;
            }
            if ((i & 128) != 0) {
                abstractC0160 = c0020.f14304250425;
            }
            if ((i & 256) != 0) {
                z = c0020.f1460425;
            }
            AbstractC0160 abstractC0161 = abstractC0160;
            boolean z2 = z;
            ScanConfiguration scanConfiguration2 = scanConfiguration;
            AbstractC0334 abstractC0335 = abstractC0334;
            C0060 c0061 = c0060;
            C0250 c0251 = c0250;
            return c0020.m241047E047E047E047E(c0149, context, c0251, openingTriggerMediator, c0061, scanConfiguration2, abstractC0335, abstractC0161, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0020)) {
                return false;
            }
            C0020 c0020 = (C0020) obj;
            return Intrinsics.areEqual(this.f1500428042804280428, c0020.f1500428042804280428) && Intrinsics.areEqual(this.f14704280428042804280428, c0020.f14704280428042804280428) && Intrinsics.areEqual(this.f1510428042804280428, c0020.f1510428042804280428) && Intrinsics.areEqual(this.f14804280428042804280428, c0020.f14804280428042804280428) && Intrinsics.areEqual(this.f14904280428042804280428, c0020.f14904280428042804280428) && Intrinsics.areEqual(this.f1440425, c0020.f1440425) && Intrinsics.areEqual(this.f1450425, c0020.f1450425) && Intrinsics.areEqual(this.f14304250425, c0020.f14304250425) && this.f1460425 == c0020.f1460425;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v18, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            C0149 c0149 = this.f1500428042804280428;
            int iHashCode = (c0149 != null ? c0149.hashCode() : 0) * 31;
            Context context = this.f14704280428042804280428;
            int iHashCode2 = (iHashCode + (context != null ? context.hashCode() : 0)) * 31;
            C0250 c0250 = this.f1510428042804280428;
            int iHashCode3 = (iHashCode2 + (c0250 != null ? c0250.hashCode() : 0)) * 31;
            OpeningTriggerMediator openingTriggerMediator = this.f14804280428042804280428;
            int iHashCode4 = (iHashCode3 + (openingTriggerMediator != null ? openingTriggerMediator.hashCode() : 0)) * 31;
            C0060 c0060 = this.f14904280428042804280428;
            int iHashCode5 = (iHashCode4 + (c0060 != null ? c0060.hashCode() : 0)) * 31;
            ScanConfiguration scanConfiguration = this.f1440425;
            int iHashCode6 = (iHashCode5 + (scanConfiguration != null ? scanConfiguration.hashCode() : 0)) * 31;
            AbstractC0334 abstractC0334 = this.f1450425;
            int iHashCode7 = (iHashCode6 + (abstractC0334 != null ? abstractC0334.hashCode() : 0)) * 31;
            AbstractC0160 abstractC0160 = this.f14304250425;
            int iHashCode8 = (iHashCode7 + (abstractC0160 != null ? abstractC0160.hashCode() : 0)) * 31;
            boolean z = this.f1460425;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return iHashCode8 + r3;
        }

        public String toString() {
            return GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\"D2F8{9;MA<?\u001c@>NSIPPV!", (char) (C0421.m1523046D046D046D046D() ^ (-2116079640)), (char) (C0418.m1516046D046D046D() ^ 1672317494))).append(this.f1500428042804280428).append(C0441.m1559040F040F040F("C8|\n\n\u0011\u0003\u0017\u0014]", (char) (C0420.m1522046D046D() ^ 831682839), (char) (1672317494 ^ C0418.m1516046D046D046D()))).append(this.f14704280428042804280428).append(C0441.m1557040F040F040F040F("/\"sersipHigakeg1", (char) (C0418.m1516046D046D046D() ^ 1672317638), (char) (C0420.m1522046D046D() ^ 831683061), (char) (C0419.m1520046D046D046D() ^ 402053594))).append(this.f1510428042804280428).append(C0441.m1557040F040F040F040F("\u0016QJhd\u0013'{\u000e GY\u0001F_\u001a\u000e+Qs5o\u0004\u0014w", (char) (C0419.m1520046D046D046D() ^ 402053454), (char) (C0418.m1516046D046D046D() ^ 1672317679), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).append(this.f14804280428042804280428).append(C0441.m1559040F040F040F("\u0012\u0005YQNPCJ#SAIN+=GEGH8D\u000e", (char) (C0420.m1522046D046D() ^ 831682956), (char) (C0420.m1522046D046D() ^ 831682819))).append(this.f14904280428042804280428).append(C0441.m1559040F040F040F("PC\u001a\t\u0002\u000ee\u0011\u001b\u0012\u0018\u0015\u001e\u001a\f\u001e\u001e#%r", (char) (C0420.m1522046D046D() ^ 831683034), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))).append(this.f1440425).append(C0441.m1559040F040F040F("k\u00058\u001doRfwQ\u0001\u0011\u0002?U=/6", (char) (C0421.m1523046D046D046D046D() ^ (-2116079867)), (char) (C0419.m1520046D046D046D() ^ 402053587))).append(this.f1450425).append(C0441.m1557040F040F040F040F("#\u0016\\Ugf4\\XS[`(", (char) (C0421.m1523046D046D046D046D() ^ (-2116079739)), (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))).append(this.f14304250425).append(C0441.m1559040F040F040F("\u0005w@I(<HF\u0015?F<\n", (char) (C0418.m1516046D046D046D() ^ 1672317459), (char) (C0418.m1516046D046D046D() ^ 1672317491))).append(this.f1460425).append(C0441.m1557040F040F040F040F("}", (char) (C0418.m1516046D046D046D() ^ 1672317588), (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0418.m1516046D046D046D() ^ 1672317492))).toString();
        }

        /* JADX INFO: renamed from: Ѿ047E047E047E047E047EѾ, reason: contains not printable characters */
        public final AbstractC0160 m239047E047E047E047E047E() {
            return this.f14304250425;
        }

        /* JADX INFO: renamed from: Ѿ047E047E047EѾ047EѾ, reason: contains not printable characters */
        public final AbstractC0334 m240047E047E047E047E() {
            return this.f1450425;
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾ047E047EѾ, reason: contains not printable characters */
        public final C0020 m241047E047E047E047E(C0149 c0149, Context context, C0250 c0250, OpeningTriggerMediator openingTriggerMediator, C0060 c0060, ScanConfiguration scanConfiguration, AbstractC0334 abstractC0334, AbstractC0160 abstractC0160, boolean z) {
            Intrinsics.checkParameterIsNotNull(c0149, C0441.m1557040F040F040F040F("TTdVOP+MIWZNSQU", (char) (C0418.m1516046D046D046D() ^ 1672317624), (char) (C0419.m1520046D046D046D() ^ 402053465), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
            Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("t.Qy\u001dd6", (char) (C0421.m1523046D046D046D046D() ^ (-2116079854)), (char) (C0419.m1520046D046D046D() ^ 402053587)));
            Intrinsics.checkParameterIsNotNull(c0250, C0441.m1559040F040F040F("3'691:\u0014773?;?", (char) (C0419.m1520046D046D046D() ^ 402053531), (char) (C0420.m1522046D046D() ^ 831682818)));
            Intrinsics.checkParameterIsNotNull(openingTriggerMediator, C0441.m1559040F040F040F("c\u0012va>x\u00106{prNw\rym*?`\u000e x", (char) (C0419.m1520046D046D046D() ^ 402053597), (char) (C0420.m1522046D046D() ^ 831682824)));
            Intrinsics.checkParameterIsNotNull(c0060, C0441.m1559040F040F040F("D\u0010\u001cJN\"[T\u001d))-\u0012\u001b\u0002&oN3", (char) (C0420.m1522046D046D() ^ 831683021), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
            Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1557040F040F040F040F("]NM[1^^W[ZigWkahh", (char) (C0419.m1520046D046D046D() ^ 402053485), (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            Intrinsics.checkParameterIsNotNull(abstractC0334, C0441.m1559040F040F040F("wx\u0001\u0006\u000bx\u0003b}\n{\u0001\u0006\u0012", (char) (C0419.m1520046D046D046D() ^ 402053448), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            Intrinsics.checkParameterIsNotNull(abstractC0160, C0441.m1557040F040F040F040F("<fj\u001bQ+\u0019EF|", (char) (C0419.m1520046D046D046D() ^ 402053616), (char) (C0420.m1522046D046D() ^ 831682897), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
            return new C0020(c0149, context, c0250, openingTriggerMediator, c0060, scanConfiguration, abstractC0334, abstractC0160, z);
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾѾ047EѾ, reason: contains not printable characters */
        public final C0250 m242047E047E047E() {
            return this.f1510428042804280428;
        }

        /* JADX INFO: renamed from: Ѿ047E047EѾѾѾ047E, reason: contains not printable characters */
        public final C0060 m243047E047E047E() {
            return this.f14904280428042804280428;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047E047E047EѾ, reason: contains not printable characters */
        public final Context m244047E047E047E047E() {
            return this.f14704280428042804280428;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047EѾ047EѾ, reason: contains not printable characters */
        public final C0060 m245047E047E047E() {
            return this.f14904280428042804280428;
        }

        /* JADX INFO: renamed from: Ѿ047EѾ047EѾѾ047E, reason: contains not printable characters */
        public final void m246047E047E047E(boolean z) {
            this.f1460425 = z;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾ047E047EѾ, reason: contains not printable characters */
        public final boolean m247047E047E047E() {
            return this.f1460425;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾѾ047EѾ, reason: contains not printable characters */
        public final C0149 m248047E047E() {
            return this.f1500428042804280428;
        }

        /* JADX INFO: renamed from: Ѿ047EѾѾѾѾ047E, reason: contains not printable characters */
        public final C0250 m249047E047E() {
            return this.f1510428042804280428;
        }

        /* JADX INFO: renamed from: ѾѾ047E047E047E047EѾ, reason: contains not printable characters */
        public final C0149 m250047E047E047E047E() {
            return this.f1500428042804280428;
        }

        /* JADX INFO: renamed from: ѾѾ047E047EѾ047EѾ, reason: contains not printable characters */
        public final ScanConfiguration m251047E047E047E() {
            return this.f1440425;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾѾ047EѾ, reason: contains not printable characters */
        public final Context m252047E047E() {
            return this.f14704280428042804280428;
        }

        /* JADX INFO: renamed from: ѾѾ047EѾѾѾ047E, reason: contains not printable characters */
        public final ScanConfiguration m253047E047E() {
            return this.f1440425;
        }

        /* JADX INFO: renamed from: ѾѾѾ047E047E047EѾ, reason: contains not printable characters */
        public final AbstractC0334 m254047E047E047E() {
            return this.f1450425;
        }

        /* JADX INFO: renamed from: ѾѾѾ047EѾ047EѾ, reason: contains not printable characters */
        public final OpeningTriggerMediator m255047E047E() {
            return this.f14804280428042804280428;
        }

        /* JADX INFO: renamed from: ѾѾѾ047EѾѾ047E, reason: contains not printable characters */
        public final boolean m256047E047E() {
            return this.f1460425;
        }

        /* JADX INFO: renamed from: ѾѾѾѾ047E047EѾ, reason: contains not printable characters */
        public final AbstractC0160 m257047E047E() {
            return this.f14304250425;
        }

        /* JADX INFO: renamed from: ѾѾѾѾѾѾ047E, reason: contains not printable characters */
        public final OpeningTriggerMediator m258047E() {
            return this.f14804280428042804280428;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράάρρ$άρράάρρ, reason: contains not printable characters */
    public static final class C0021 {
        private C0021() {
        }

        public /* synthetic */ C0021(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C0019(C0597 c0597, InterfaceC0167 interfaceC0167, C0330 c0330, C0168 c0168, C0217 c0217, InterfaceC0225 interfaceC0225, C0042.C0043 c0043) {
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F("\u000e\u0005\u0007~fy\u0003t\u007f\u0002", (char) (C0418.m1516046D046D046D() ^ 1672317660), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(interfaceC0167, C0441.m1557040F040F040F040F("\u0015\u0016\u0012\u001a\n\r\b\u0012\u0016g\u0004\r\r|\u0005z\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079830)), (char) (C0420.m1522046D046D() ^ 831682994), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(c0330, C0441.m1557040F040F040F040F("Y\\fml\\hJ_mahguJfi{w{\u0004", (char) (C0420.m1522046D046D() ^ 831682937), (char) (C0419.m1520046D046D046D() ^ 402053599), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(c0168, C0441.m1557040F040F040F040F("MFXW%MIDLQ\"<=MGIO", (char) (C0419.m1520046D046D046D() ^ 402053499), (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(c0217, C0441.m1559040F040F040F("JURQXPJC@RFKI*KG=?A9\u001934D>@F", (char) (C0419.m1520046D046D046D() ^ 402053510), (char) (C0420.m1522046D046D() ^ 831682820)));
        Intrinsics.checkParameterIsNotNull(interfaceC0225, C0441.m1557040F040F040F040F("L?NOFMM&BEWSW_", (char) (C0418.m1516046D046D046D() ^ 1672317543), (char) (C0420.m1522046D046D() ^ 831683065), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(c0043, C0441.m1559040F040F040F("\u0003v\u0006\t\u0001\nc\u0007\u0007\u0003\u000f\u000b\u000fo\u0004\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079819)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        this.f1310428042804280428 = c0597;
        this.f140042804280428 = interfaceC0167;
        this.f1330428042804280428 = c0330;
        this.f1370428042804280428 = c0168;
        this.f13004280428042804280428 = c0217;
        this.f141042804280428 = interfaceC0225;
        this.f1340428042804280428 = c0043;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0019.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f139042804280428 = logger;
    }

    /* JADX INFO: renamed from: є04540454є0454єє, reason: contains not printable characters */
    private final boolean m189045404540454(Reader reader) {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("ggSeU", (char) (C0421.m1523046D046D046D046D() ^ (-2116079724)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079748)), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        }
        C0283 f598043c = c0020.m239047E047E047E047E047E().getF598043C();
        if (!(f598043c instanceof Reader)) {
            f598043c = null;
        }
        if (((Reader) f598043c) == null) {
            return false;
        }
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u000bh(\u0019j", (char) (C0420.m1522046D046D() ^ 831682995), (char) (C0418.m1516046D046D046D() ^ 1672317634), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        return c0021.m239047E047E047E047E047E().m8630434043404340434();
    }

    /* JADX INFO: renamed from: є0454єє04540454є, reason: contains not printable characters */
    private final void m190045404540454(Object obj) {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("~\u0001n\u0003t", (char) (C0420.m1522046D046D() ^ 831682827), (char) (C0420.m1522046D046D() ^ 831682818)));
        }
        C0591.m2270040A040A(c0020.m244047E047E047E047E()).m2272040A040A040A(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: єє04540454є0454є, reason: contains not printable characters */
    public final boolean m191045404540454(Reader reader) throws TypeCastException {
        if (!reader.isNetworkSupported()) {
            return false;
        }
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F(">>*<,", (char) (C0421.m1523046D046D046D046D() ^ (-2116079745)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        }
        if (!NetworkTriggerHelper.isNetworkAvailable(c0020.m244047E047E047E047E())) {
            return false;
        }
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1557040F040F040F040F("QrdjldIbun;ia%]Zh<`ddP\\PQ\u0013\u0013", (char) (C0421.m1523046D046D046D046D() ^ (-2116079787)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079791)), (char) (C0420.m1522046D046D() ^ 831682817)));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        if (readerConnectionController == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("C|$A\u0003\"qT\u001e01\u0001Xc\u001cCt\u0017=n\r1=\u0006\u0001Qo\\K2\u0004\u001dW<:b~$3!c|\\D3;eHY\u007flN0\u001cGzu\u001aDN@\u001d+$e\u000e\u000e[\u007fl\u000e\"3\rX+.\u000buQ\r\u0010)\u007f^ka[\u0001\u0011&\u000b!XP+\u007f?g`>e\u0010l=", (char) (C0419.m1520046D046D046D() ^ 402053519), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        NetworkReaderController networkReaderControllerM981045704570457 = ((C0191) readerConnectionController).m981045704570457();
        StringBuilder sb = new StringBuilder();
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\u0018\u0018\u0004\u0016\u0006", (char) (C0419.m1520046D046D046D() ^ 402053558), (char) (C0420.m1522046D046D() ^ 831682819)));
        }
        return networkReaderControllerM981045704570457.openNetworkReaderSynchronous(Uri.parse(sb.append(c0021.m244047E047E047E047E().getString(R.string.networkreaderscheme)).append(C0441.m1557040F040F040F040F("8?\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0418.m1516046D046D046D() ^ 1672317454), (char) (C0420.m1522046D046D() ^ 831682821))).append(reader.networkAddress()).toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: єє04540454єєє, reason: contains not printable characters */
    public final C0209 m19204540454() throws TypeCastException {
        MobileKeys mobileKeysM2320454 = m2320454();
        if (mobileKeysM2320454 == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("(.$#U\u0018\u0015!  $N\u0010\u0012K\u000e\u000b\u001c\u001cF\u001a\u0014C\u0011\u0011\u000fL\r\u0013\t\b:\u000e\u0012\b{5w\u0003\u007f?q\u0003\u0002nmmvx\u00025stflnfkdwp*\\jb&`diYe`R\\\u001d;\\NTVN3L_X-PRM", (char) (C0418.m1516046D046D046D() ^ 1672317681), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        }
        C0209 c0209M9070419041904190419 = ((C0172) mobileKeysM2320454).m9070419041904190419();
        Intrinsics.checkExpressionValueIsNotNull(c0209M9070419041904190419, C0441.m1559040F040F040F("\u0015[^RRVP7J_Z\bBU\u00031l`hl^E`u‛b &Taab21C988\u001eA5+9>*526\u0005\u0007", (char) (C0418.m1516046D046D046D() ^ 1672317479), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        return c0209M9070419041904190419;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: єєє045404540454є, reason: contains not printable characters */
    public static /* synthetic */ void m193045404540454(C0019 c0019, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        c0019.m2170454045404540454(function0);
    }

    /* JADX INFO: renamed from: Ѿ047E047E047EѾ047E047E, reason: contains not printable characters */
    private final void m195047E047E047E047E047E() {
        C0209.m1019041904190419(m19204540454(), this, 0L, 2, null);
        if (this.f14204280428) {
            m193045404540454(this, null, 1, null);
        } else {
            m2140454045404540454();
        }
    }

    /* JADX INFO: renamed from: ѾѾ047EѾ047E047E047E, reason: contains not printable characters */
    private final boolean m204047E047E047E047E(Reader reader) {
        return !m189045404540454(reader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ѾѾѾѾ047E047E047E, reason: contains not printable characters */
    public final void m209047E047E047E(OpeningTriggerAction openingTriggerAction) {
        GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("UC$\u0006`@3tS\n\r\u007fV2\u0016>u\u000b|^M\u0002\u0006z1\u0019y\u001d", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).append(openingTriggerAction.action()).append(C0441.m1559040F040F040F("Hx\u001b\u0011\u001b\u0017\u001d\u0017\u0005+#\u0019b", (char) (C0418.m1516046D046D046D() ^ 1672317653), (char) (C0418.m1516046D046D046D() ^ 1672317501))).append(openingTriggerAction.openingType()).toString();
        if (!m19204540454().m102404190419(this)) {
            onReaderConnectionFailed(openingTriggerAction.reader(), openingTriggerAction.openingType(), OpeningStatus.BUSY);
            return;
        }
        C0283 erVar = openingTriggerAction.reader();
        Reader erVar2 = openingTriggerAction.reader();
        Intrinsics.checkExpressionValueIsNotNull(erVar2, C0441.m1557040F040F040F040F("_aWa]c]I]jo`oq,qebfhv-/", (char) (C0418.m1516046D046D046D() ^ 1672317482), (char) (C0418.m1516046D046D046D() ^ 1672317541), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        if (m204047E047E047E047E(erVar2)) {
            C0020 c0020 = this.f138042804280428;
            if (c0020 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F(")+\u0019-\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
            }
            if (c0020.m253047E047E().connectingToReaderStopsScanning()) {
                C0020 c0021 = this.f138042804280428;
                if (c0021 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("57!5+", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0420.m1522046D046D() ^ 831682816)));
                }
                c0021.m254047E047E047E().m1286045B();
            }
            this.f135042804280428 = new BleSessionReport(openingTriggerAction);
            InterfaceC0173 interfaceC0173M1049042604260426 = this.f13004280428042804280428.m1049042604260426(getScanConfiguration().getReaderConnectionParams(), this, this.f1310428042804280428, this.f141042804280428);
            C0020 c0022 = this.f138042804280428;
            if (c0022 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("**\u001a,\u0018", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            }
            AbstractC0160 abstractC0160M239047E047E047E047E047E = c0022.m239047E047E047E047E047E();
            Intrinsics.checkExpressionValueIsNotNull(erVar, C0441.m1559040F040F040F("\u0004wtxz\t", (char) (C0420.m1522046D046D() ^ 831682960), (char) (C0419.m1520046D046D046D() ^ 402053593)));
            Intrinsics.checkExpressionValueIsNotNull(interfaceC0173M1049042604260426, C0441.m1557040F040F040F040F("MI07NJHM_cp{\u0011IW\u001az\u0005}M", (char) (C0419.m1520046D046D046D() ^ 402053427), (char) (C0418.m1516046D046D046D() ^ 1672317611), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
            if (abstractC0160M239047E047E047E047E047E.m8620434043404340434(erVar, interfaceC0173M1049042604260426)) {
                this.f1360428042804280428 = openingTriggerAction;
                C0020 c0023 = this.f138042804280428;
                if (c0023 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("A\u007f\u001eGC", (char) (C0419.m1520046D046D046D() ^ 402053526), (char) (C0418.m1516046D046D046D() ^ 1672317623), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
                }
                c0023.m243047E047E047E().m551042A042A();
                OpeningType openingType = openingTriggerAction.openingType();
                Intrinsics.checkExpressionValueIsNotNull(openingType, C0441.m1557040F040F040F040F("Pw\u001d,p.7\u000f@SqO#\u001c^\u0011F)v\"`\u0015\f!K\n5R", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0421.m1523046D046D046D046D() ^ (-2116079791)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
                onReaderConnectionOpened(erVar, openingType);
                return;
            }
            m2140454045404540454();
        }
        C0209.m1019041904190419(m19204540454(), this, 0L, 2, null);
    }

    public ScanConfiguration getScanConfiguration() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u0001\u0001l~n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0420.m1522046D046D() ^ 831682867), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        }
        return c0020.m253047E047E();
    }

    public List<Reader> listReaders() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\u0002\u0002m\u007fo", (char) (C0419.m1520046D046D046D() ^ 402053420), (char) (C0420.m1522046D046D() ^ 831682819)));
        }
        return c0020.m249047E047E().m794041A041A();
    }

    public void onReaderConnectionClosed(Reader reader, OpeningResult openingResult) {
        Intrinsics.checkParameterIsNotNull(openingResult, C0441.m1557040F040F040F040F("\u0015S\u0010^!3s$~JT\u000f`", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0421.m1523046D046D046D046D() ^ (-2116079774)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        C0324 c0324M1246041D041D041D041D = C0324.m1246041D041D041D041D(reader, openingResult);
        Intrinsics.checkExpressionValueIsNotNull(c0324M1246041D041D041D041D, C0441.m1557040F040F040F040F("=)\u0005\\{~#f\n.1$Ntxj\u0018|T6\u0012H\u0014\u000f젷P|+W\u0007\u00152vS\u0015\u001fVA\u0006T\u001d\u000f`\u001f!w\u0012\u0010UV", (char) (C0418.m1516046D046D046D() ^ 1672317566), (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        m190045404540454(c0324M1246041D041D041D041D);
    }

    public void onReaderConnectionFailed(Reader reader, OpeningType openingType, OpeningStatus openingStatus) {
        Intrinsics.checkParameterIsNotNull(openingStatus, C0441.m1557040F040F040F040F("\u000em:\u001er>]C\u001e0/L ", (char) (C0419.m1520046D046D046D() ^ 402053573), (char) (C0420.m1522046D046D() ^ 831682821), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        C0324 c0324M1245041D041D041D041D041D = C0324.m1245041D041D041D041D041D(reader, openingType, openingStatus);
        Intrinsics.checkExpressionValueIsNotNull(c0324M1245041D041D041D041D041D, C0441.m1557040F040F040F040F("0`t\u00150VC\tb~\u000f'Ub\u0006\u001fN\u001d&Hj=\r6ၥ\u001fEXz\u000e\u0014U'5\u0018%\u000f-:`6Sio*3_zU$", (char) (C0418.m1516046D046D046D() ^ 1672317589), (char) (C0419.m1520046D046D046D() ^ 402053503), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        m190045404540454(c0324M1245041D041D041D041D041D);
    }

    public void onReaderConnectionOpened(Reader reader, OpeningType openingType) {
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1559040F040F040F("\u0018h+\u001d\b1VkG3*", (char) (C0418.m1516046D046D046D() ^ 1672317662), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        C0324 c0324M1247041D041D041D = C0324.m1247041D041D041D(reader, openingType);
        Intrinsics.checkExpressionValueIsNotNull(c0324M1247041D041D041D, C0441.m1559040F040F040F("+?<@BP\"OOPHGYOVV.`PZa\u001cR_ₖWaYY\u001ei]Z^`n)\u001enpfplrlZ\u0001xn3", (char) (C0418.m1516046D046D046D() ^ 1672317548), (char) (C0420.m1522046D046D() ^ 831682818)));
        m190045404540454(c0324M1247041D041D041D);
    }

    public void open(Reader reader, OpeningType openingType) {
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1559040F040F040F("9-*.0>", (char) (C0418.m1516046D046D046D() ^ 1672317528), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1559040F040F040F("X4z_:z\f(zE@", (char) (C0420.m1522046D046D() ^ 831683047), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        if (m204047E047E047E047E(reader)) {
            this.f1310428042804280428.mo21820457045704570457(new RunnableC0238(this, reader, openingType));
        }
    }

    public void openNetwork(Reader reader, OpeningType openingType, boolean z) {
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1559040F040F040F("wkhln|", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1559040F040F040F("HH<D>B:&J@4", (char) (C0420.m1522046D046D() ^ 831682855), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        this.f1310428042804280428.mo21820457045704570457(new RunnableC0251(this, z, reader, openingType));
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: є0454045404540454єє */
    public void mo700454045404540454(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F(" \u0010\u0011\u0018\u0011\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079686)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079766)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("h[jkbiiNbnnru", (char) (C0419.m1520046D046D046D() ^ 402053629), (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0420.m1522046D046D() ^ 831682820)));
        }
        bleSessionReport.fragmentReceived(bArr);
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є045404540454є0454є, reason: contains not printable characters */
    public void mo2120454045404540454() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("acQeW", (char) (C0419.m1520046D046D046D() ^ 402053392), (char) (C0418.m1516046D046D046D() ^ 1672317588), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        }
        c0020.m258047E().readersInRange();
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("L\b%UL", (char) (C0420.m1522046D046D() ^ 831682904), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        }
        c0021.m254047E047E047E().mo2120454045404540454();
        this.f140042804280428.mo2120454045404540454();
    }

    /* JADX INFO: renamed from: є045404540454єєє, reason: contains not printable characters */
    public final boolean m213045404540454() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("88$6&", (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0420.m1522046D046D() ^ 831683014), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        }
        List<Reader> listM794041A041A = c0020.m249047E047E().m794041A041A();
        if ((listM794041A041A instanceof Collection) && listM794041A041A.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM794041A041A.iterator();
        while (it.hasNext()) {
            if (((Reader) it.next()).isEnhancedTapSupported()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: є04540454є04540454є, reason: contains not printable characters */
    public final void m2140454045404540454() {
        this.f1310428042804280428.mo21820457045704570457(new RunnableC0286(this));
    }

    @Override // p000.InterfaceC0139
    /* JADX INFO: renamed from: є04540454єє0454є, reason: contains not printable characters */
    public void mo215045404540454(C0283 c0283) {
        Intrinsics.checkParameterIsNotNull(c0283, C0441.m1557040F040F040F040F("`\n`\u001e9|", (char) (C0420.m1522046D046D() ^ 831683052), (char) (C0420.m1522046D046D() ^ 831683016), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerUpdated((Reader) c0283);
        Intrinsics.checkExpressionValueIsNotNull(readerVisibilityEvent, C0441.m1557040F040F040F040F("5IFJLZ?S^UOW[Yek8jZdk&k_₠Qmb`tff+vjgkm{*l\u007f-`tquw\u0006=", (char) (C0419.m1520046D046D046D() ^ 402053594), (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        m190045404540454(readerVisibilityEvent);
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є04540454єєєє, reason: contains not printable characters */
    public void mo21604540454() {
        this.f140042804280428.mo21604540454();
    }

    /* JADX INFO: renamed from: є0454є045404540454є, reason: contains not printable characters */
    public final void m2170454045404540454(Function0<Unit> function0) {
        C0020 c0020;
        if (!this.f1310428042804280428.mo21800457045704570457() && (c0020 = this.f138042804280428) != null) {
            if (c0020 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("DF4H:", (char) (C0419.m1520046D046D046D() ^ 402053515), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            }
            c0020.m254047E047E047E().m1283045B045B045B(true);
        }
        this.f1310428042804280428.mo21820457045704570457(new RunnableC0231(this, function0));
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є0454є04540454єє, reason: contains not printable characters */
    public void mo218045404540454() {
        this.f140042804280428.mo218045404540454();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // p000.InterfaceC0119
    /* JADX INFO: renamed from: є0454є0454є0454є, reason: contains not printable characters */
    public void mo219045404540454(SessionState sessionState) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1557040F040F040F040F("3q\u001cl\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0418.m1516046D046D046D() ^ 1672317559), (char) (C0420.m1522046D046D() ^ 831682823)));
        SessionState sessionState2 = SessionState.CLOSED;
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (sessionState == sessionState2) {
            if (bleSessionReport == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u0012\u0005\u0014\u0015\f\u0013\u0013w\f\u0018\u0018\u001c\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079678)), (char) (831682820 ^ C0420.m1522046D046D())));
            }
            bleSessionReport.onClose();
            return;
        }
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\u0010\u0001\u0012\u0011\u0002\u0007\tky\u0004\u0006\b\u0005", (char) (C0418.m1516046D046D046D() ^ 1672317654), (char) (C0420.m1522046D046D() ^ 831682816)));
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strM1559040F040F040F = C0441.m1559040F040F040F("\u001c<(:*c82%!3#!uZ^,", (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0420.m1522046D046D() ^ 831682820));
        StringBuilder sb = new StringBuilder();
        String strName = sessionState.name();
        if (strName == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("NVNO\u0004HGUVX^\u000bNR\u000eRQdf\u0013hd\u0016egg'iqij\u001ftzrh$og}i7vlzt<b\u0005\u0004{\u0002{", (char) (C0418.m1516046D046D046D() ^ 1672317547), (char) (C0420.m1522046D046D() ^ 831682818)));
        }
        String strSubstring = strName.substring(0, 1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, C0441.m1559040F040F040F("J\u0018\r\u000f\u001aG\n\u001dJ\u0016\u000e$\u0010]\u001d\u0013!\u001bb\t+*\"(⅞%+%f35#58\u000e4+-Auj1;2\u0018>57K|", (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0420.m1522046D046D() ^ 831682825)));
        if (strSubstring == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("%-!\"R\u0017\u0012 -/1]\u001d!X\u001d\b\u001b\u0019E\u0017\u0013@\u0010\u001e\u001eY\u001c \u0018\u0015I\u000b\u0011\u0005z2}q\b\u007fM\t~\t\u0003Flzymsi", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        }
        String upperCase = strSubstring.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(upperCase, C0441.m1559040F040F040F(":\bxz\n7u\t:\u0006y\u0010\u007fM\t~pj.Tzymsq46}}d|}\u0018&s\u0013*\u001d\\^", (char) (C0421.m1523046D046D046D046D() ^ (-2116079800)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        StringBuilder sbAppend = sb.append(upperCase);
        String strName2 = sessionState.name();
        if (strName2 == null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("oukj\u001d_\\hggk\u0016WY\u0013URcc\u000ea[\u000bXXV\u0014TZPO\u0002UYOC|F<P:\u0006C7C;\u0001%EB8<4", (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)), (char) (C0420.m1522046D046D() ^ 831682817)));
        }
        String lowerCase = strName2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, C0441.m1557040F040F040F040F("(\u0007\r <zNp/\f\u0015<9\u0018fm\r\u0018p([ir\n\u0015h\u007fVcR\b\"\"A\"RvzOb", (char) (C0420.m1522046D046D() ^ 831682943), (char) (C0418.m1516046D046D046D() ^ 1672317607), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        if (lowerCase == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("GMCBt74@??Cm/1j-*;;e93b00.k,2('Y-1'\u001bT\u001e\u0014(\u0012]\u001b\u000f\u001b\u0013X|\u001d\u001a\u0010\u0014\f", (char) (C0419.m1520046D046D046D() ^ 402053590), (char) (C0420.m1522046D046D() ^ 831682820)));
        }
        String strSubstring2 = lowerCase.substring(1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, C0441.m1559040F040F040F("\u001dj_ad\u0012Tg\u001dh`vZ(g]SM\u0015;UTLRT\u0017\u001dc^L^`G?E?xEG5OR(N=?S\u0005", (char) (C0420.m1522046D046D() ^ 831682932), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        String str = String.format(strM1559040F040F040F, Arrays.copyOf(new Object[]{sbAppend.append(StringsKt.replace$default(strSubstring2, C0441.m1559040F040F040F("3", (char) (C0420.m1522046D046D() ^ 831683013), (char) (C0420.m1522046D046D() ^ 831682825)), C0441.m1559040F040F040F("P", (char) (C0420.m1522046D046D() ^ 831682840), (char) (C0419.m1520046D046D046D() ^ 402053597)), false, 4, (Object) null)).toString()}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str, C0441.m1557040F040F040F040F("|_B;U\u0002\u0005ah\u001d\u0010?\u000bm\u0001G\u001cB\u0019*tVwxE<\u000b\u0014UV\u001c]u\u001d{~X{", (char) (C0419.m1520046D046D046D() ^ 402053450), (char) (C0419.m1520046D046D046D() ^ 402053431), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        bleSessionReport.logEvent(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // p000.InterfaceC0119
    /* JADX INFO: renamed from: є0454є0454єєє, reason: contains not printable characters */
    public void mo22004540454(C0283 c0283, SessionState sessionState) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1559040F040F040F("[LYXMRP4T@RB", (char) (C0419.m1520046D046D046D() ^ 402053456), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        String strM275041D041D041D = C0025.m275041D041D041D(c0283);
        String str = C0441.m1559040F040F040F("<em\\jdcgZ\u0011S^\\[QN^RWU\u0006KELNFD~UFPCy:<;H:GFq", (char) (C0421.m1523046D046D046D046D() ^ (-2116079708)), (char) (C0418.m1516046D046D046D() ^ 1672317488)) + strM275041D041D041D + C0441.m1559040F040F040F("o2FrGI7K=x", (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0419.m1520046D046D046D() ^ 402053593)) + sessionState.name();
        if (c0283 == null) {
            throw new TypeCastException(C0441.m1559040F040F040F("K\u0005.I\u0005k\n>sX[hX]$Mr\u000fGv\u0011;Q bIevG,\f%M42l\u0001\u001f\u0006\u0018V(bz-GmTc\bbT4\u0006]b[\u0006PhD'!\u001ck\u001a\u000f_p\u000f\u0018\u0011m\u001f\u0004a", (char) (C0419.m1520046D046D046D() ^ 402053376), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        }
        Reader reader = (Reader) c0283;
        OpeningTriggerAction openingTriggerAction = this.f1360428042804280428;
        onReaderConnectionFailed(reader, openingTriggerAction != null ? openingTriggerAction.openingType() : null, OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED);
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("(\u0019&%\u001a\u001f\u001d\u007f\u0012\u001c\u001a\u001c\u001d", (char) (C0419.m1520046D046D046D() ^ 402053428), (char) (C0419.m1520046D046D046D() ^ 402053378), (char) (C0420.m1522046D046D() ^ 831682818)));
        }
        bleSessionReport.onDisconnect(sessionState);
        BleSessionReport bleSessionReport2 = this.f135042804280428;
        if (bleSessionReport2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("oI?'\rzc/\"\u0015{hZ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0420.m1522046D046D() ^ 831682969), (char) (C0420.m1522046D046D() ^ 831682823)));
        }
        bleSessionReport2.onClose(OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED);
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("77#5%", (char) (C0418.m1516046D046D046D() ^ 1672317472), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        }
        C0060 c0060M243047E047E047E = c0020.m243047E047E047E();
        BleSessionReport bleSessionReport3 = this.f135042804280428;
        if (bleSessionReport3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("zm|}t{{`t\u0001\u0001\u0005\b", (char) (C0420.m1522046D046D() ^ 831682875), (char) (C0421.m1523046D046D046D046D() ^ (-2116079722)), (char) (C0420.m1522046D046D() ^ 831682820)));
        }
        c0060M243047E047E047E.m548042A042A042A(bleSessionReport3, this.f1320428042804280428);
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("iCd8}", (char) (C0419.m1520046D046D046D() ^ 402053585), (char) (C0421.m1523046D046D046D046D() ^ (-2116079842)), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        }
        OpeningTriggerMediator openingTriggerMediatorM258047E = c0021.m258047E();
        OpeningStatus openingStatus = OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED;
        OpeningTriggerAction openingTriggerAction2 = this.f1360428042804280428;
        openingTriggerMediatorM258047E.sessionFinished(strM275041D041D041D, openingStatus, openingTriggerAction2 != null ? openingTriggerAction2.openingType() : null);
        m195047E047E047E047E047E();
    }

    /* JADX INFO: renamed from: є0454єє0454єє, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0019 getReaderConnectionListener() {
        return this;
    }

    @Override // p000.InterfaceC0139
    /* JADX INFO: renamed from: є0454єєє0454є, reason: contains not printable characters */
    public void mo22204540454(C0283 c0283) {
        Intrinsics.checkParameterIsNotNull(c0283, C0441.m1559040F040F040F("\u001e\u0010\u000b\r\u0015!", (char) (C0420.m1522046D046D() ^ 831682900), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerAppeared((Reader) c0283);
        Intrinsics.checkExpressionValueIsNotNull(readerVisibilityEvent, C0441.m1557040F040F040F040F(",>9;;G*<E:28:6@D\u000f?-5:r6(\u206710$\u001f/!\u001fa+\u001d\u0018\u001a\u001a&R\u0013$O\u0001\u0013\u000e\u0010\u0010\u001cQ", (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        m190045404540454(readerVisibilityEvent);
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: є0454єєєєє */
    public void mo710454(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("X\\eT_]\\RO_-XLL", (char) (C0420.m1522046D046D() ^ 831682822), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        C0345 c0345 = new C0345(bArr);
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("SFUVMTT9MYY]`", (char) (C0419.m1520046D046D046D() ^ 402053501), (char) (C0418.m1516046D046D046D() ^ 1672317571), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        }
        bleSessionReport.onEotReceived(c0345);
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u001c\u001c\b\u001a\n", (char) (C0418.m1516046D046D046D() ^ 1672317520), (char) (C0419.m1520046D046D046D() ^ 402053418), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        }
        c0020.m239047E047E047E047E047E().m87104340434();
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u000e\u000ey\f{", (char) (C0420.m1522046D046D() ^ 831682923), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)), (char) (C0420.m1522046D046D() ^ 831682817)));
        }
        C0060 c0060M243047E047E047E = c0021.m243047E047E047E();
        BleSessionReport bleSessionReport2 = this.f135042804280428;
        if (bleSessionReport2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\r}\u000b\n~\u0004\u0002dv\u0001~\u0001\u0002", (char) (C0420.m1522046D046D() ^ 831682977), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        }
        c0060M243047E047E047E.m548042A042A042A(bleSessionReport2, this.f1320428042804280428);
        C0020 c0022 = this.f138042804280428;
        if (c0022 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("||hzj", (char) (C0419.m1520046D046D046D() ^ 402053485), (char) (C0418.m1516046D046D046D() ^ 1672317578), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        }
        OpeningTriggerMediator openingTriggerMediatorM258047E = c0022.m258047E();
        OpeningTriggerAction openingTriggerAction = this.f1360428042804280428;
        String readerAddress = openingTriggerAction != null ? openingTriggerAction.getReaderAddress() : null;
        BleSessionReport bleSessionReport3 = this.f135042804280428;
        if (bleSessionReport3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u0013?~8\u0005Y\nK+fJQB", (char) (C0419.m1520046D046D046D() ^ 402053572), (char) (C0420.m1522046D046D() ^ 831682914), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        }
        OpeningStatus openingStatus = bleSessionReport3.getOpeningStatus();
        OpeningTriggerAction openingTriggerAction2 = this.f1360428042804280428;
        openingTriggerMediatorM258047E.sessionFinished(readerAddress, openingStatus, openingTriggerAction2 != null ? openingTriggerAction2.openingType() : null);
        if (c0345.m1296041D041D041D041D041D() == OpeningStatus.SUCCESS) {
            OpeningTriggerAction openingTriggerAction3 = this.f1360428042804280428;
            Reader erVar = openingTriggerAction3 != null ? openingTriggerAction3.reader() : null;
            OpeningStatus openingStatusM1296041D041D041D041D041D = c0345.m1296041D041D041D041D041D();
            byte[] bArrM1298045B = c0345.m1298045B();
            OpeningTriggerAction openingTriggerAction4 = this.f1360428042804280428;
            onReaderConnectionClosed(erVar, new OpeningResult(openingStatusM1296041D041D041D041D041D, bArrM1298045B, openingTriggerAction4 != null ? openingTriggerAction4.openingType() : null));
            return;
        }
        OpeningTriggerAction openingTriggerAction5 = this.f1360428042804280428;
        Reader erVar2 = openingTriggerAction5 != null ? openingTriggerAction5.reader() : null;
        OpeningTriggerAction openingTriggerAction6 = this.f1360428042804280428;
        OpeningType openingType = openingTriggerAction6 != null ? openingTriggerAction6.openingType() : null;
        OpeningStatus openingStatusM1296041D041D041D041D041D2 = c0345.m1296041D041D041D041D041D();
        Intrinsics.checkExpressionValueIsNotNull(openingStatusM1296041D041D041D041D041D2, C0441.m1557040F040F040F040F("`0 A\u001f8N\r;8N n\t\u001c)\u0015\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079650)), (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (402053592 ^ C0419.m1520046D046D046D())));
        onReaderConnectionFailed(erVar2, openingType, openingStatusM1296041D041D041D041D041D2);
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: єє0454045404540454є */
    public void mo720454045404540454(EnumC0200 enumC0200, long j) {
        Intrinsics.checkParameterIsNotNull(enumC0200, C0441.m1557040F040F040F040F("\u0001\u0005zn", (char) (C0418.m1516046D046D046D() ^ 1672317505), (char) (C0420.m1522046D046D() ^ 831682941), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("NALMHOK08D@DK", (char) (C0421.m1523046D046D046D046D() ^ (-2116079872)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        }
        bleSessionReport.onTimeout(enumC0200);
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("acQeW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079664)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        }
        c0020.m239047E047E047E047E047E().m87104340434();
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("22\"4 ", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        }
        c0021.m239047E047E047E047E047E().m869043404340434();
        OpeningTriggerAction openingTriggerAction = this.f1360428042804280428;
        Reader erVar = openingTriggerAction != null ? openingTriggerAction.reader() : null;
        OpeningTriggerAction openingTriggerAction2 = this.f1360428042804280428;
        onReaderConnectionFailed(erVar, openingTriggerAction2 != null ? openingTriggerAction2.openingType() : null, OpeningStatus.TIMED_OUT);
        m195047E047E047E047E047E();
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: єє045404540454єє, reason: contains not printable characters */
    public void mo223045404540454() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("Vr\u0002!\n", (char) (C0419.m1520046D046D046D() ^ 402053398), (char) (C0420.m1522046D046D() ^ 831682960), (char) (C0420.m1522046D046D() ^ 831682821)));
        }
        c0020.m258047E().noReadersInRange();
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("%'\u0015)\u001b", (char) (C0418.m1516046D046D046D() ^ 1672317572), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        }
        c0021.m254047E047E047E().mo223045404540454();
        this.f140042804280428.mo223045404540454();
    }

    /* JADX INFO: renamed from: єє0454є04540454є, reason: contains not printable characters */
    public final void m224045404540454(C0020 c0020) {
        Intrinsics.checkParameterIsNotNull(c0020, C0441.m1557040F040F040F040F("\u0015M@P\n\u001d\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079671)), (char) (C0419.m1520046D046D046D() ^ 402053582), (char) (C0420.m1522046D046D() ^ 831682820)));
        this.f138042804280428 = c0020;
    }

    /* JADX INFO: renamed from: єє0454є0454єє, reason: contains not printable characters */
    public final C0020 m22504540454() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("\b;Z\n\u0013", (char) (C0421.m1523046D046D046D046D() ^ (-2116079690)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        }
        return c0020;
    }

    @Override // p000.InterfaceC0139
    /* JADX INFO: renamed from: єє0454єє0454є, reason: contains not printable characters */
    public void mo22604540454(C0283 c0283) {
        Intrinsics.checkParameterIsNotNull(c0283, C0441.m1559040F040F040F("\f}|~\u0003\u000f", (char) (C0420.m1522046D046D() ^ 831682918), (char) (C0420.m1522046D046D() ^ 831682816)));
        ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerDisappeared((Reader) c0283);
        Intrinsics.checkExpressionValueIsNotNull(readerVisibilityEvent, C0441.m1559040F040F040F("$6133?\"4=2*02.8<\u00077%-2j. ῠ)(\u001c\u0017'\u0019\u0017Y#\u0015\u0010\u0012\u0012\u001eJ\u000b\u001cGx\u000b\u0006\b\b\u0014I", (char) (C0421.m1523046D046D046D046D() ^ (-2116079822)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        m190045404540454(readerVisibilityEvent);
    }

    @Override // p000.InterfaceC0119
    /* JADX INFO: renamed from: єє0454єєєє, reason: contains not printable characters */
    public void mo2270454(C0283 c0283, SessionState sessionState) {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1557040F040F040F040F("&\bZN#", (char) (C0420.m1522046D046D() ^ 831682993), (char) (C0418.m1516046D046D046D() ^ 1672317463), (char) (C0420.m1522046D046D() ^ 831682823)));
        String str = C0441.m1559040F040F040F("e\u0011\u001b\f\u001c\u0018\u0019\u001f\u0014L\u0011\u001e\u001e\u001f\u0017\u0016(\u001e%%W\u001d#.\u001f,,-%$6((d=0<1i", (char) (C0421.m1523046D046D046D046D() ^ (-2116079866)), (char) (C0420.m1522046D046D() ^ 831682818)) + C0025.m275041D041D041D(c0283) + C0441.m1557040F040F040F040F("\u0005G[\b\\^L`R\u000e", (char) (C0420.m1522046D046D() ^ 831682881), (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0420.m1522046D046D() ^ 831682820)) + sessionState.name();
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("\u001d;JWNQA\"6NN~\u0002", (char) (C0421.m1523046D046D046D046D() ^ (-2116079860)), (char) (C0420.m1522046D046D() ^ 831683069), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        }
        bleSessionReport.onDisconnect(sessionState);
        m195047E047E047E047E047E();
    }

    /* JADX INFO: renamed from: єєє04540454єє, reason: contains not printable characters */
    public final boolean m22804540454() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("_aOcU", (char) (C0419.m1520046D046D046D() ^ 402053525), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        }
        return c0020.m254047E047E047E().m1284045B045B();
    }

    @Override // p000.InterfaceC0341
    /* JADX INFO: renamed from: єєє0454є0454є, reason: contains not printable characters */
    public void mo22904540454(C0254 c0254) {
        Intrinsics.checkParameterIsNotNull(c0254, C0441.m1557040F040F040F040F("UFES8LKX\\O", (char) (C0418.m1516046D046D046D() ^ 1672317466), (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("_9sb;", (char) (C0418.m1516046D046D046D() ^ 1672317662), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        }
        if (c0020.m254047E047E047E().m1278045B045B045B()) {
            return;
        }
        C0020 c0021 = this.f138042804280428;
        if (c0021 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("{3V\u001eU", (char) (C0418.m1516046D046D046D() ^ 1672317619), (char) (C0418.m1516046D046D046D() ^ 1672317454), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        }
        if (c0021.m256047E047E()) {
            return;
        }
        C0020 c0022 = this.f138042804280428;
        if (c0022 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("B\u001a\u0001nY", (char) (C0419.m1520046D046D046D() ^ 402053398), (char) (C0421.m1523046D046D046D046D() ^ (-2116079667)), (char) (C0420.m1522046D046D() ^ 831682823)));
        }
        if (BleSupportHelper.isBleEnabled(c0022.m244047E047E047E047E())) {
            C0020 c0023 = this.f138042804280428;
            if (c0023 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("giWkU", (char) (C0420.m1522046D046D() ^ 831682955), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
            }
            boolean zM8630434043404340434 = c0023.m239047E047E047E047E047E().m8630434043404340434();
            Reader readerM788041A041A041A = c0023.m249047E047E().m788041A041A041A(c0254);
            if (zM8630434043404340434) {
                return;
            }
            C0252 c0252OnScanReceivedInternal = c0023.m258047E().onScanReceivedInternal(c0023.m244047E047E047E047E(), readerM788041A041A041A);
            EnumC0347 enumC0347M1115041D041D041D = c0252OnScanReceivedInternal.m1115041D041D041D();
            OpeningTriggerAction openingTriggerActionM1112041D041D041D041D = c0252OnScanReceivedInternal.m1112041D041D041D041D();
            if (C0094.m665047C047C(enumC0347M1115041D041D041D, EnumC0347.f109804790479, EnumC0347.f109904790479)) {
                OpeningType openingType = openingTriggerActionM1112041D041D041D041D.openingType();
                Intrinsics.checkExpressionValueIsNotNull(openingType, C0441.m1557040F040F040F040F("\u0016fM VX\u0015S\u0005(K97\u0014q\u001f\u0014,L,", (char) (C0420.m1522046D046D() ^ 831682917), (char) (C0419.m1520046D046D046D() ^ 402053516), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
                openNetwork(readerM788041A041A041A, openingType, enumC0347M1115041D041D041D == EnumC0347.f109904790479);
            } else if (enumC0347M1115041D041D041D == EnumC0347.f11000479) {
                if (m189045404540454(readerM788041A041A041A)) {
                    c0023.m258047E().sessionFinished(openingTriggerActionM1112041D041D041D041D.getReaderAddress(), OpeningStatus.BUSY, openingTriggerActionM1112041D041D041D041D.openingType());
                } else {
                    m209047E047E047E(openingTriggerActionM1112041D041D041D041D);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: єєє0454єєє, reason: contains not printable characters */
    public final InterfaceC0305 m2300454() throws TypeCastException {
        InterfaceC0180 interfaceC0180M2320454 = m2320454();
        if (interfaceC0180M2320454 == null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("An\u001386q]\u0019\u00079~v~Y\u001fp#\u001b \u000fy\u0001\u000b \u0014GN1F\u001aH*\u0001} \u0001>\u000fF\u0006oh\u0002az=k{\r\u007f\u000e6yB(\u0010aww\u0013'0\ta\u000eS\u00059}=\u000eQMu\t\u001dP(`#E>^U\bG|+mY\b!27", (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0418.m1516046D046D046D() ^ 1672317536), (char) (C0420.m1522046D046D() ^ 831682819)));
        }
        InterfaceC0305 interfaceC0305Mo90804190419 = interfaceC0180M2320454.mo90804190419();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0305Mo90804190419, C0441.m1559040F040F040F("Vn>\u001etB[I<\u0015\t\u001b-=QYQ.\u0010);z2\u001dPn\u001d\u0014]p\">]\u0002\u0019O,]OJP@\"\u001d\n{B\u0002i\u0006", (char) (C0420.m1522046D046D() ^ 831682989), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        return interfaceC0305Mo90804190419;
    }

    /* JADX INFO: renamed from: єєєє04540454є, reason: contains not printable characters */
    public final void m23104540454() {
        this.f1310428042804280428.mo21820457045704570457(new RunnableC0281(this));
    }

    /* JADX INFO: renamed from: єєєє0454єє, reason: contains not printable characters */
    public final MobileKeys m2320454() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("wt5\u0019\u0004/-gL\u000bZg1{\u0015}S\u0016\u0014|>wV#J5W", (char) (C0421.m1523046D046D046D046D() ^ (-2116079732)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeys, C0441.m1557040F040F040F040F("\u0007]x4`}\u001c[\u0018F=!B,\u001e@x\u0002O\n3D\u000b$NFo)\u00128c\u0010;hwF\u0003\"", (char) (C0421.m1523046D046D046D046D() ^ (-2116079844)), (char) (C0418.m1516046D046D046D() ^ 1672317665), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        return mobileKeys;
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: єєєєє0454є */
    public void mo730454(byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("[(\u0016Y?*", (char) (C0420.m1522046D046D() ^ 831683049), (char) (C0421.m1523046D046D046D046D() ^ (-2116079863)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F(",M=\"wBi]C\u001f4!Q", (char) (C0418.m1516046D046D046D() ^ 1672317527), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        }
        bleSessionReport.sendingFragment(bArr);
    }

    /* JADX INFO: renamed from: Ѿ047E047EѾ047E047E047E, reason: contains not printable characters */
    public final void m233047E047E047E047E047E(Context context, ScanConfiguration scanConfiguration) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("3\u0005\u0014;V'x", (char) (C0420.m1522046D046D() ^ 831682840), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1559040F040F040F("-\u001c\u0019%x$\"\u0019\u001b\u0018%!\u000f!\u0015\u001a\u0018", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        this.f1310428042804280428.mo21820457045704570457(new RunnableC0249(this, context, scanConfiguration));
    }

    @Override // p000.InterfaceC0341
    /* JADX INFO: renamed from: Ѿ047EѾ047E047E047E047E, reason: contains not printable characters */
    public void mo234047E047E047E047E047E() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1559040F040F040F("##\u000f!\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317691), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        }
        c0020.m249047E047E().m791041A041A();
        c0020.m258047E().start();
        C0591.m2270040A040A(c0020.m244047E047E047E047E()).m2272040A040A040A(ScanStateEvent.scanningStarted());
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: Ѿ047EѾ047EѾ047E047E */
    public void mo90047E047E047E047E(int i) {
    }

    @Override // p000.InterfaceC0119
    /* JADX INFO: renamed from: Ѿ047EѾѾ047E047E047E, reason: contains not printable characters */
    public boolean mo235047E047E047E047E(C0283 c0283, int i) {
        Intrinsics.checkParameterIsNotNull(c0283, C0441.m1557040F040F040F040F("VVfXQR", (char) (C0419.m1520046D046D046D() ^ 402053490), (char) (C0421.m1523046D046D046D046D() ^ (-2116079682)), (char) (C0420.m1522046D046D() ^ 831682817)));
        BleSessionReport bleSessionReport = this.f135042804280428;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("8f?w8zD`>\u0006O\u000bW", (char) (C0418.m1516046D046D046D() ^ 1672317582), (char) (C0420.m1522046D046D() ^ 831683012), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        }
        bleSessionReport.onConnect(i);
        return true;
    }

    @Override // p000.InterfaceC0341
    /* JADX INFO: renamed from: ѾѾ047E047E047E047E047E, reason: contains not printable characters */
    public void mo236047E047E047E047E047E() {
        C0020 c0020 = this.f138042804280428;
        if (c0020 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C0441.m1557040F040F040F040F("c?\u0007t`", (char) (C0421.m1523046D046D046D046D() ^ (-2116079819)), (char) (C0418.m1516046D046D046D() ^ 1672317584), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        }
        c0020.m249047E047E().m793041A041A();
        c0020.m258047E().stop();
        C0591.m2270040A040A(c0020.m244047E047E047E047E()).m2272040A040A040A(ScanStateEvent.scanningStopped());
    }

    @Override // p000.InterfaceC0206
    /* JADX INFO: renamed from: ѾѾ047E047EѾ047E047E */
    public void mo91047E047E047E047E() {
    }

    /* JADX INFO: renamed from: ѾѾѾ047E047E047E047E, reason: contains not printable characters */
    public final C0250 m237047E047E047E047E(ScanConfiguration scanConfiguration, InterfaceC0599 interfaceC0599, SignalFilterCreator signalFilterCreator) {
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1557040F040F040F040F("\u0001JQuyI+%v5F\u001e_}_`\b", (char) (C0419.m1520046D046D046D() ^ 402053590), (char) (C0418.m1516046D046D046D() ^ 1672317642), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("\u0010\u0007\t\u0001h{\u0005vqs", (char) (C0420.m1522046D046D() ^ 831682935), (char) (C0420.m1522046D046D() ^ 831682820)));
        Intrinsics.checkParameterIsNotNull(signalFilterCreator, C0441.m1559040F040F040F("g\\Y_Yc<^ho_kFtl`XLQO", (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        return new C0250(scanConfiguration, interfaceC0599, this, this, signalFilterCreator);
    }
}
