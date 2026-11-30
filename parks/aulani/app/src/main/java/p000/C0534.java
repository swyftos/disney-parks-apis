package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.MigrationException;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/soft/migration/MigrateTask;", "Lcom/assaabloy/mobilekeys/api/internal/async/ApiTask;", "migrationSteps", "", "Lcom/assaabloy/mobilekeys/api/internal/soft/migration/Migrator;", "eventManager", "Lcom/assaabloy/mobilekeys/api/internal/statistics/EventManager;", "callback", "Lcom/assaabloy/mobilekeys/api/MobileKeysCallback;", "(Ljava/util/List;Lcom/assaabloy/mobilekeys/api/internal/statistics/EventManager;Lcom/assaabloy/mobilekeys/api/MobileKeysCallback;)V", "LOGGER", "Lorg/slf4j/Logger;", "execute", "Lcom/assaabloy/mobilekeys/api/internal/async/ApiResult;", "throwMigrationFailed", "", "finishedMigrations", "", "failedStep", "exception", "Lcom/assaabloy/mobilekeys/api/internal/util/ApiException;", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0534 implements InterfaceC0195 {

    /* JADX INFO: renamed from: ј04580458ј0458ј0458, reason: contains not printable characters */
    public static int f24990458045804580458 = 19;

    /* JADX INFO: renamed from: ј0458ј04580458ј0458, reason: contains not printable characters */
    public static int f25000458045804580458 = 1;

    /* JADX INFO: renamed from: јј045804580458ј0458, reason: contains not printable characters */
    public static int f25010458045804580458 = 2;

    /* JADX INFO: renamed from: јјј04580458ј0458, reason: contains not printable characters */
    public static int f2502045804580458;

    /* JADX INFO: renamed from: ОО041E041E041E041E041E, reason: contains not printable characters */
    private final Logger f2503041E041E041E041E041E;

    /* JADX INFO: renamed from: л043B043Bлллл, reason: contains not printable characters */
    private final MobileKeysCallback f2504043B043B;

    /* JADX INFO: renamed from: л043Bллллл, reason: contains not printable characters */
    private final List<InterfaceC0255> f2505043B;

    /* JADX INFO: renamed from: лл043Bлллл, reason: contains not printable characters */
    private final InterfaceC0305 f2506043B;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕϕϕϕ$όόϕϕϕϕϕ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class C0535 {

        /* JADX INFO: renamed from: ллл043Bллл, reason: contains not printable characters */
        public static final /* synthetic */ int[] f2507043B;

        /* JADX INFO: renamed from: ј04580458јј04580458, reason: contains not printable characters */
        public static int f25080458045804580458 = 2;

        /* JADX INFO: renamed from: ј0458јјј04580458, reason: contains not printable characters */
        public static int f2509045804580458 = 0;

        /* JADX INFO: renamed from: јј0458јј04580458, reason: contains not printable characters */
        public static int f2510045804580458 = 1;

        static {
            int[] iArr = new int[InterfaceC0255.EnumC0256.valuesCustom().length];
            f2507043B = iArr;
            InterfaceC0255.EnumC0256 enumC0256 = InterfaceC0255.EnumC0256.f855043B043B;
            if (((m207904580458() + f2510045804580458) * m207904580458()) % f25080458045804580458 != f2509045804580458) {
                f2509045804580458 = m207904580458();
            }
            iArr[enumC0256.ordinal()] = 1;
            iArr[InterfaceC0255.EnumC0256.f856043B043B.ordinal()] = 2;
            iArr[InterfaceC0255.EnumC0256.f854043B043B043B.ordinal()] = 3;
        }

        /* JADX INFO: renamed from: јјјјј04580458, reason: contains not printable characters */
        public static int m207904580458() {
            return 44;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0534(List<? extends InterfaceC0255> list, InterfaceC0305 interfaceC0305, MobileKeysCallback mobileKeysCallback) {
        Intrinsics.checkParameterIsNotNull(list, C0441.m1557040F040F040F040F(";O\u0005(Pz(CyvQZ\u001d5", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0420.m1522046D046D() ^ 831682856), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        this.f2505043B = list;
        this.f2506043B = interfaceC0305;
        this.f2504043B043B = mobileKeysCallback;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0534.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2503041E041E041E041E041E = logger;
    }

    public /* synthetic */ C0534(List list, InterfaceC0305 interfaceC0305, MobileKeysCallback mobileKeysCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : interfaceC0305, (i & 4) != 0 ? null : mobileKeysCallback);
    }

    /* JADX INFO: renamed from: ј0458045804580458ј0458, reason: contains not printable characters */
    public static int m207704580458045804580458() {
        return 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MigrationException */
    /* JADX INFO: renamed from: ѱѱѱѱѱ0471ѱ, reason: contains not printable characters */
    private final Void m20780471(List<String> list, String str, ApiException apiException) throws MigrationException {
        String str2 = C0441.m1557040F040F040F040F("\u001743?/C9@@r", (char) (C0418.m1516046D046D046D() ^ 1672317448), (char) (C0419.m1520046D046D046D() ^ 402053463), (char) (C0420.m1522046D046D() ^ 831682816)) + str + C0441.m1557040F040F040F040F("zdp\u007fe@\b", (char) (C0420.m1522046D046D() ^ 831682906), (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0419.m1520046D046D046D() ^ 402053592));
        InterfaceC0305 interfaceC0305 = this.f2506043B;
        if (interfaceC0305 != null) {
            interfaceC0305.mo1160047104710471(new C0242(list, str));
        }
        if (apiException == null) {
            throw new MigrationException(GeneratedOutlineSupport.outline0(C0441.m1559040F040F040F("\u007f\u001d\u0018$\u0018,\u001e%)[~z\b\f\u0002\u0002B\n\u0010\u0014F\u0015\u000e\r\u001d\r\u001d\u0013\u001e\u001eL!\u0007x\u00011", (char) (C0419.m1520046D046D046D() ^ 402053609), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), str));
        }
        int i = f24990458045804580458;
        if (((f25000458045804580458 + i) * i) % f25010458045804580458 != f2502045804580458) {
            f24990458045804580458 = m207704580458045804580458();
            f2502045804580458 = 55;
        }
        throw new MigrationException(GeneratedOutlineSupport.outline0(C0441.m1557040F040F040F040F("4vJ*\rT\r^\r<Ju[ViXp-a>tu,b\u0010J\u000f=\u0017z.\u0010Z\u001f\\b", (char) (C0420.m1522046D046D() ^ 831683045), (char) (C0418.m1516046D046D046D() ^ 1672317528), (char) (C0419.m1520046D046D046D() ^ 402053592)), str), apiException);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.MigrationException */
    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() throws MigrationException {
        InterfaceC0305 interfaceC0305;
        String str = this.f2505043B.size() + C0441.m1557040F040F040F040F("tH4E<CnB<k=?7", (char) (C0420.m1522046D046D() ^ 831683002), (char) (C0419.m1520046D046D046D() ^ 402053579), (char) (C0420.m1522046D046D() ^ 831682817));
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0255 interfaceC0255 : this.f2505043B) {
            GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("9[SRLPH\u007fLGDN<NBGE\u0010t", (char) (C0419.m1520046D046D046D() ^ 402053570), (char) (C0420.m1522046D046D() ^ 831682823))).append(C0094.m656047C047C047C047C(interfaceC0255)).toString();
            try {
                int i = C0535.f2507043B[interfaceC0255.mo1127040A040A040A().ordinal()];
                if (i == 1) {
                    String str2 = C0441.m1559040F040F040F("!89?:.0j3./9#5-2L\u0017\u007f", (char) (C0420.m1522046D046D() ^ 831682866), (char) (C0419.m1520046D046D046D() ^ 402053595)) + C0094.m656047C047C047C047C(interfaceC0255);
                } else if (i == 2) {
                    arrayList.add(C0094.m656047C047C047C047C(interfaceC0255));
                } else if (i == 3) {
                    m20780471(arrayList, C0094.m656047C047C047C047C(interfaceC0255), null);
                    throw null;
                }
            } catch (ApiException e) {
                m20780471(arrayList, C0094.m656047C047C047C047C(interfaceC0255), e);
                throw null;
            }
        }
        if (!arrayList.isEmpty() && (interfaceC0305 = this.f2506043B) != null) {
            interfaceC0305.mo1160047104710471(new C0259(arrayList));
        }
        MobileKeysCallback mobileKeysCallback = this.f2504043B043B;
        if (mobileKeysCallback == null) {
            return new C0557(true);
        }
        C0573 c0573 = new C0573(mobileKeysCallback);
        int i2 = f24990458045804580458;
        if ((i2 * (f25000458045804580458 + i2)) % f25010458045804580458 != 0) {
            f24990458045804580458 = 4;
            f2502045804580458 = m207704580458045804580458();
        }
        return c0573;
    }
}
