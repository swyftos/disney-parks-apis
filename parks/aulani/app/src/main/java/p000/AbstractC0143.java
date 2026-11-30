package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import p000.C0283;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααΰαα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001d\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH&¢\u0006\u0002\u0010 J\u0015\u0010!\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0000H&¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00028\u00002\u0006\u0010%\u001a\u00020&¢\u0006\u0002\u0010'J\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000)J\u0015\u0010*\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0002\u0010+J\u0015\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0000¢\u0006\u0002\b0J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000)H\u0002J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0016J\b\u00104\u001a\u00020-H\u0016J\b\u00105\u001a\u00020-H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00018\u00008\u00000\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010\u0016\u001aB\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00180\u0018\u0012\f\u0012\n \u0013*\u0004\u0018\u00018\u00008\u0000 \u0013* \u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00180\u0018\u0012\f\u0012\n \u0013*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/ScanResultMonitor;", "T", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "", "scanConfiguration", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/ScanResultMonitorCallback;", "proximityListener", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/PeripheralProximityListener;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/ScanResultMonitorCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/PeripheralProximityListener;)V", "LOGGER", "Lorg/slf4j/Logger;", "advertisementPackageFactory", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/parser/AdvertisementPackageFactory;", "cleanupPulseCallback", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/Hmm;", "kotlin.jvm.PlatformType", "enhancedTapsAvailable", "", "peripherals", "", "", "", "readerCleanupPulse", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/Pulse;", "createPeripheralDevice", "address", "advertisement", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/parser/AdvertisementPackage;", "(Ljava/lang/String;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/parser/AdvertisementPackage;)Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "createSnapshot", "actual", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;)Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "deviceScanned", "scanRecord", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanRecord;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanRecord;)Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "listKnownPeripherals", "", "peripheralForAddress", "(Ljava/lang/String;)Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "removeExpiredPeripherals", "", "currentTimestamp", "", "removeExpiredPeripherals$ble_release", "rssiSortedPeripherals", "scheduleCleanupTask", "start", "stop", "tearDown", "ble_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbstractC0143<T extends C0283> {

    /* JADX INFO: renamed from: ш044804480448шш0448, reason: contains not printable characters */
    private final C0122<T> f5230448044804480448;

    /* JADX INFO: renamed from: ш04480448ш0448ш0448, reason: contains not printable characters */
    private final InterfaceC0349 f5240448044804480448;

    /* JADX INFO: renamed from: ш0448ш04480448ш0448, reason: contains not printable characters */
    private final InterfaceC0167 f5250448044804480448;

    /* JADX INFO: renamed from: ш0448ш0448шш0448, reason: contains not printable characters */
    private final Logger f526044804480448;

    /* JADX INFO: renamed from: ш0448шш0448ш0448, reason: contains not printable characters */
    private final C0159 f527044804480448;

    /* JADX INFO: renamed from: шш04480448шш0448, reason: contains not printable characters */
    private final Map<String, T> f528044804480448;

    /* JADX INFO: renamed from: шш0448ш0448ш0448, reason: contains not printable characters */
    private int f529044804480448;

    /* JADX INFO: renamed from: шшш04480448ш0448, reason: contains not printable characters */
    private final InterfaceC0139 f530044804480448;

    /* JADX INFO: renamed from: шшшш0448ш0448, reason: contains not printable characters */
    private final RunnableC0574<?> f53104480448;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααΰαα$αΰΰαΰαα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u0001H\u0002H\u00020\u0005H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "T", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "entry", "", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0144 extends Lambda implements Function1<Map.Entry<String, T>, Boolean> {

        /* JADX INFO: renamed from: ш0448044804480448ш0448, reason: contains not printable characters */
        public final /* synthetic */ long f53204480448044804480448;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0144(long j) {
            super(1);
            this.f53204480448044804480448 = j;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(m797041A041A((Map.Entry) obj));
        }

        /* JADX INFO: renamed from: К041AК041AККК, reason: contains not printable characters */
        public final boolean m797041A041A(Map.Entry<String, T> entry) {
            Intrinsics.checkParameterIsNotNull(entry, C0441.m1557040F040F040F040F("`5QKN", (char) (C0421.m1523046D046D046D046D() ^ (-2116079769)), (char) (C0420.m1522046D046D() ^ 831683041), (char) (C0419.m1520046D046D046D() ^ 402053598)));
            T value = entry.getValue();
            long j = this.f53204480448044804480448;
            Intrinsics.checkExpressionValueIsNotNull(value, C0441.m1559040F040F040F("_S_U[RNZHR", (char) (C0420.m1522046D046D() ^ 831682960), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            if (j <= value.m1175045B045B045B().m817041A041A041A()) {
                return false;
            }
            Logger unused = AbstractC0143.this.f526044804480448;
            C0227 c0227M806041A041A = value.m1174045B045B045B().m806041A041A();
            Intrinsics.checkExpressionValueIsNotNull(c0227M806041A041A, C0441.m1559040F040F040F("0$0&,#\u001f+\u0019#c\u0016\u0018)\u0017#$\u0018!\u0012\u0019\u0010\u0018\u001dw\b\t\u0010\u0005\n\u0007N\u0016\u0004\f\u0001\u000b\r]y\fw==", (char) (C0420.m1522046D046D() ^ 831682880), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            if (c0227M806041A041A.m1082041904190419()) {
                AbstractC0143.this.f529044804480448--;
                if (AbstractC0143.this.f529044804480448 < 1) {
                    Logger unused2 = AbstractC0143.this.f526044804480448;
                    AbstractC0143.this.f5250448044804480448.mo218045404540454();
                }
            }
            AbstractC0143.this.f530044804480448.mo22604540454(AbstractC0143.this.mo795045B045B(value));
            return true;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααΰαα$ααΰαΰαα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "T", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "p1", "", "Lkotlin/ParameterName;", "name", "currentTimestamp", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final /* synthetic */ class C0145 extends FunctionReference implements Function1<Long, Unit> {
        public C0145(AbstractC0143 abstractC0143) {
            super(1, abstractC0143);
        }

        public final String getName() {
            return C0441.m1557040F040F040F040F("\u001b\r\u0014\u0015\u001b\tg\u001a\u0011\t\u0011\u0003\u0001k\u007f\f\u0002\b~z\u0007t~\u0005", (char) (C0418.m1516046D046D046D() ^ 1672317639), (char) (C0421.m1523046D046D046D046D() ^ (-2116079676)), (char) (C0420.m1522046D046D() ^ 831682818));
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(AbstractC0143.class);
        }

        public final String getSignature() {
            return C0441.m1557040F040F040F040F("T($\u0002oWZ2C[#H.er\\d\u0015\tfP?h2|z\nc38{a8~\u0006vl0;<", (char) (C0420.m1522046D046D() ^ 831682958), (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0418.m1516046D046D046D() ^ 1672317489));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m798041A(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ККК041AККК, reason: contains not printable characters */
        public final void m798041A(long j) {
            ((AbstractC0143) ((FunctionReference) this).receiver).m792041A041A041A(j);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααΰαα$αααΰΰαα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {1, 1, 16})
    public static final class C0146<T> implements Comparator<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            C0283 c0283 = (C0283) t2;
            Intrinsics.checkExpressionValueIsNotNull(c0283, C0441.m1557040F040F040F040F("r|", (char) (C0418.m1516046D046D046D() ^ 1672317628), (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            Integer numValueOf = Integer.valueOf(c0283.m1175045B045B045B().m818041A041A041A());
            C0283 c0284 = (C0283) t;
            Intrinsics.checkExpressionValueIsNotNull(c0284, C0441.m1559040F040F040F("EQ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079671)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(c0284.m1175045B045B045B().m818041A041A041A()));
        }
    }

    public AbstractC0143(InterfaceC0349 interfaceC0349, InterfaceC0599 interfaceC0599, InterfaceC0139 interfaceC0139, InterfaceC0167 interfaceC0167) {
        Intrinsics.checkParameterIsNotNull(interfaceC0349, C0441.m1559040F040F040F("\f|{\n_\r\r\u0006\n\t\u0018\u0016\u0006\u001a\u0010\u0017\u0017", (char) (C0421.m1523046D046D046D046D() ^ (-2116079831)), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1557040F040F040F040F("(w3\u0001&\u000fQ\u0019Q\t", (char) (C0419.m1520046D046D046D() ^ 402053397), (char) (C0418.m1516046D046D046D() ^ 1672317581), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Intrinsics.checkParameterIsNotNull(interfaceC0139, C0441.m1557040F040F040F040F("&\u001e \u001b\u0010\n\u0003\u0006", (char) (C0418.m1516046D046D046D() ^ 1672317558), (char) (C0418.m1516046D046D046D() ^ 1672317645), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        Intrinsics.checkParameterIsNotNull(interfaceC0167, C0441.m1559040F040F040F("),*4&+(4:\u000e,79+5-;", (char) (C0419.m1520046D046D046D() ^ 402053479), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        this.f5240448044804480448 = interfaceC0349;
        this.f530044804480448 = interfaceC0139;
        this.f5250448044804480448 = interfaceC0167;
        Logger logger = LoggerFactory.getLogger((Class<?>) AbstractC0143.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f526044804480448 = logger;
        Map<String, T> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        this.f528044804480448 = mapSynchronizedMap;
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap, C0441.m1557040F040F040F040F("B8F>F?=K;GO", (char) (C0421.m1523046D046D046D046D() ^ (-2116079871)), (char) (C0418.m1516046D046D046D() ^ 1672317542), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        C0122<T> c0122 = new C0122<>(mapSynchronizedMap, new C0145(this));
        this.f5230448044804480448 = c0122;
        this.f53104480448 = new RunnableC0574<>(interfaceC0599, c0122, interfaceC0349.scanCleanupInterval());
        this.f527044804480448 = new C0159(interfaceC0349.defaultAdvertisementVendorData());
    }

    /* JADX INFO: renamed from: К041A041A041A041AКК, reason: contains not printable characters */
    private final List<T> m781041A041A041A041A() {
        return CollectionsKt.sortedWith(this.f528044804480448.values(), new C0146());
    }

    /* JADX INFO: renamed from: ККККК041AК, reason: contains not printable characters */
    private final void m787041A() {
        this.f53104480448.m22430445();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: К041A041AК041AКК, reason: contains not printable characters */
    public final T m788041A041A041A(C0254 c0254) {
        boolean z;
        Object obj;
        int i;
        Intrinsics.checkParameterIsNotNull(c0254, C0441.m1559040F040F040F("\u0001qp~cwv\u0004\bz", (char) (C0419.m1520046D046D046D() ^ 402053506), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        boolean zIsEmpty = this.f528044804480448.isEmpty();
        String strM1125045B045B045B = c0254.m1125045B045B045B();
        C0148 c0148M845041A041A041A = this.f527044804480448.m845041A041A041A(c0254.m1121045B045B045B045B());
        Map<String, T> map = this.f528044804480448;
        Intrinsics.checkExpressionValueIsNotNull(map, C0441.m1557040F040F040F040F("~t\u0003z\u0003{y\bw\u0004\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079853)), (char) (C0419.m1520046D046D046D() ^ 402053516), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        Object obj2 = map.get(strM1125045B045B045B);
        if (obj2 == null) {
            Intrinsics.checkExpressionValueIsNotNull(strM1125045B045B045B, C0441.m1559040F040F040F("\u0006\b\u0007\u0014\u0006\u0013\u0012", (char) (C0420.m1522046D046D() ^ 831683052), (char) (C0420.m1522046D046D() ^ 831682819)));
            Intrinsics.checkExpressionValueIsNotNull(c0148M845041A041A041A, C0441.m1557040F040F040F040F("~,%vjW3_8+\nubh`E4\u0015\u0002b", (char) (C0418.m1516046D046D046D() ^ 1672317481), (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
            C0283 c0283Mo796045B = mo796045B(strM1125045B045B045B, c0148M845041A041A041A);
            C0227 c0227M806041A041A = c0283Mo796045B.m1174045B045B045B().m806041A041A();
            Intrinsics.checkExpressionValueIsNotNull(c0227M806041A041A, C0441.m1557040F040F040F040F("\u001e\u0010\u000b\r\r\u0019S\u0006\b\u0019\u0007\u0013\u0014\b\u0011\u0002\t\u007f\b\rgwx\u007ftyv>\u0006s{pz|Mi{g--", (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            if (c0227M806041A041A.m1082041904190419()) {
                this.f529044804480448++;
            }
            map.put(strM1125045B045B045B, (T) c0283Mo796045B);
            z = true;
            obj = c0283Mo796045B;
        } else {
            z = false;
            obj = obj2;
        }
        C0283 c0283 = (C0283) obj;
        if (!z) {
            Intrinsics.checkExpressionValueIsNotNull(c0283, C0441.m1559040F040F040F("+><=1;B!5268F", (char) (C0418.m1516046D046D046D() ^ 1672317558), (char) ((-2116079828) ^ C0421.m1523046D046D046D046D())));
            C0227 c0227M806041A041A2 = c0283.m1174045B045B045B().m806041A041A();
            Intrinsics.checkExpressionValueIsNotNull(c0227M806041A041A2, C0441.m1557040F040F040F040F("XiedV^c@RMOO[\u0016HJ[IUVJSDKBJO*:;B7<9\u0001H6>3=?\u0010,>*oo", (char) (C0419.m1520046D046D046D() ^ 402053491), (char) (C0418.m1516046D046D046D() ^ 1672317482), (char) ((-2116079836) ^ C0421.m1523046D046D046D046D())));
            boolean zM1082041904190419 = c0227M806041A041A2.m1082041904190419();
            C0227 c0227M806041A041A3 = c0148M845041A041A041A.m806041A041A();
            Intrinsics.checkExpressionValueIsNotNull(c0227M806041A041A3, C0441.m1557040F040F040F040F("fhygsthqbi`hmHXY`UZW\u001ffT\\Q[].J\\H\u000e\u000e", (char) (C0419.m1520046D046D046D() ^ 402053412), (char) (C0420.m1522046D046D() ^ 831683064), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
            boolean zM10820419041904110 = c0227M806041A041A3.m1082041904190419();
            if (zM1082041904190419 != zM10820419041904110) {
                if (zM10820419041904110) {
                    i = this.f529044804480448 + 1;
                } else if (zM1082041904190419) {
                    i = this.f529044804480448 - 1;
                }
                this.f529044804480448 = i;
            }
        }
        c0283.m1179045B045B(c0254, c0148M845041A041A041A, this.f5240448044804480448.rssiSensitivity());
        if (zIsEmpty) {
            this.f5250448044804480448.mo2120454045404540454();
        }
        if (this.f529044804480448 > 0) {
            this.f5250448044804480448.mo21604540454();
        } else {
            this.f5250448044804480448.mo218045404540454();
        }
        Intrinsics.checkExpressionValueIsNotNull(c0283, C0441.m1559040F040F040F("BUSTHRY8LIMO]", (char) (C0418.m1516046D046D046D() ^ 1672317673), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        T t = (T) mo795045B045B(c0283);
        InterfaceC0139 interfaceC0139 = this.f530044804480448;
        if (z) {
            interfaceC0139.mo22204540454(t);
            return t;
        }
        interfaceC0139.mo215045404540454(t);
        return t;
    }

    /* JADX INFO: renamed from: К041A041AКК041AК, reason: contains not printable characters */
    public void m789041A041A041A() {
        this.f528044804480448.clear();
        this.f529044804480448 = 0;
    }

    /* JADX INFO: renamed from: К041AК041A041AКК, reason: contains not printable characters */
    public final T m790041A041A041A(String str) {
        Object next;
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("Mc.G\u0005&\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317607), (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        Iterator<T> it = this.f528044804480448.values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (StringsKt.equals(((C0283) next).address(), str, true)) {
                return (T) next;
            }
        }
        next = null;
        return (T) next;
    }

    /* JADX INFO: renamed from: К041AККК041AК, reason: contains not printable characters */
    public void m791041A041A() {
        this.f53104480448.m2239044504450445();
        m787041A();
    }

    /* JADX INFO: renamed from: КК041A041A041AКК, reason: contains not printable characters */
    public final void m792041A041A041A(long j) {
        boolean zIsEmpty = this.f528044804480448.isEmpty();
        CollectionsKt.removeAll(this.f528044804480448.entrySet(), new C0144(j - this.f5240448044804480448.scanTimeout()));
        if (!this.f528044804480448.isEmpty() || zIsEmpty) {
            return;
        }
        this.f5250448044804480448.mo223045404540454();
    }

    /* JADX INFO: renamed from: КК041AКК041AК, reason: contains not printable characters */
    public void m793041A041A() {
        this.f53104480448.m2239044504450445();
    }

    /* JADX INFO: renamed from: ККК041A041AКК, reason: contains not printable characters */
    public final List<T> m794041A041A() {
        return m781041A041A041A041A();
    }

    /* JADX INFO: renamed from: ћћ045Bћ045Bћћ, reason: contains not printable characters */
    public abstract T mo795045B045B(T t);

    /* JADX INFO: renamed from: ћћћћ045Bћћ, reason: contains not printable characters */
    public abstract T mo796045B(String str, C0148 c0148);
}
