package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκκκκϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0228 implements InterfaceC0298 {

    /* JADX INFO: renamed from: ѩ0469ѩ04690469ѩѩ, reason: contains not printable characters */
    private final Logger f804046904690469;

    /* JADX INFO: renamed from: ѩѩ046904690469ѩѩ, reason: contains not printable characters */
    private final int f805046904690469;

    /* JADX INFO: renamed from: ѩѩѩ04690469ѩѩ, reason: contains not printable characters */
    private Pair<Long, C0316> f80604690469;

    public C0228() {
        this(0, 1, null);
    }

    public C0228(int i) {
        this.f805046904690469 = i;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0228.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f804046904690469 = logger;
    }

    public /* synthetic */ C0228(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? C0586.f2671043F043F043F043F : i);
    }

    /* JADX INFO: renamed from: ѕ04550455ѕѕѕѕ, reason: contains not printable characters */
    private final InterfaceC0309 m109104550455(InterfaceC0309 interfaceC0309) {
        if (interfaceC0309 instanceof C0316) {
            return m10930455((C0316) interfaceC0309);
        }
        return interfaceC0309 instanceof C0303 ? m10920455((C0303) interfaceC0309) : interfaceC0309;
    }

    /* JADX INFO: renamed from: ѕ0455ѕѕѕѕѕ, reason: contains not printable characters */
    private final C0316 m10920455(C0303 c0303) {
        Pair<Long, C0316> pair = this.f80604690469;
        C0316 c0316 = pair != null ? (C0316) pair.getSecond() : null;
        if (c0316 != null) {
            this.f80604690469 = null;
            return c0316.m12300455045504550455((255 & 1) != 0 ? c0316.f1027042F042F : null, (255 & 2) != 0 ? c0316.f1022042F042F042F : 0, (255 & 4) != 0 ? c0316.f1028042F042F : 0L, (255 & 8) != 0 ? c0316.f1023042F042F042F : null, (255 & 16) != 0 ? c0316.f1025042F042F042F : 0L, (255 & 32) != 0 ? c0316.f1020042F042F042F042F : 0L, (255 & 64) != 0 ? c0316.f1029042F042F : 0L, (255 & 128) != 0 ? c0316.f1024042F042F042F : null, (255 & 256) != 0 ? c0316.f1026042F042F042F : Integer.valueOf(c0303.m120104550455()), (255 & 512) != 0 ? c0316.f1021042F042F042F042F : Integer.valueOf(c0303.m120204550455()));
        }
        String str = C0094.m656047C047C047C047C(c0303) + C0441.m1557040F040F040F040F("5x|\u0006tq\u0002rrp+k|({njvh\"js\u001fll\u001c\\mlgZ_VhXV\u0011E]Z\\OV/_MUZ", (char) (C0418.m1516046D046D046D() ^ 1672317506), (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0419.m1520046D046D046D() ^ 402053593));
        return null;
    }

    /* JADX INFO: renamed from: ѕѕ0455ѕѕѕѕ, reason: contains not printable characters */
    private final C0316 m10930455(C0316 c0316) throws Throwable {
        Pair<Long, C0316> pair = this.f80604690469;
        C0316 c0317 = pair != null ? (C0316) pair.getSecond() : null;
        try {
            this.f80604690469 = TuplesKt.to(Long.valueOf(((Long) Class.forName(C0441.m1559040F040F040F("#/$1-& h),e\n/((\u0018\u001fs\u001c\u001e\u0011\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079720)), (char) (C0420.m1522046D046D() ^ 831682823))).getMethod(C0441.m1559040F040F040F("\u0005YR\b\u001dc4\u0005Zx{(ksY", (char) (C0418.m1516046D046D046D() ^ 1672317595), (char) (C0420.m1522046D046D() ^ 831682824)), new Class[0]).invoke(null, new Object[0])).longValue()), c0316);
            if (c0317 == null) {
                return null;
            }
            GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u001e\u0011\u001b\u0012\u0018\u001e\u0018Q\u001b\u0019!\u001aV", (char) (C0418.m1516046D046D046D() ^ 1672317602), (char) (C0420.m1522046D046D() ^ 831682924), (char) (C0419.m1520046D046D046D() ^ 402053599))).append(C0094.m656047C047C047C047C(c0317)).append(C0441.m1559040F040F040F("S,\u001f+ (//[/#&)46(6.4.g.8.>F>Co\u0017%r8JH8LBII", (char) (C0421.m1523046D046D046D046D() ^ (-2116079691)), (char) (C0420.m1522046D046D() ^ 831682825))).toString();
            return c0317;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: ѱѱѱ0471047104710471, reason: contains not printable characters */
    private final boolean m10940471047104710471(Pair<Long, ? extends InterfaceC0309> pair) throws Throwable {
        try {
            return ((Long) Class.forName(C0441.m1557040F040F040F040F("=I>KG@:\u0003CF\u007f$IBB29\u000e68+2", (char) (C0418.m1516046D046D046D() ^ 1672317654), (char) (C0421.m1523046D046D046D046D() ^ (-2116079717)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)))).getMethod(C0441.m1559040F040F040F("IOCQSDB/A<FMAD;", (char) (C0419.m1520046D046D046D() ^ 402053509), (char) (C0420.m1522046D046D() ^ 831682820)), new Class[0]).invoke(null, new Object[0])).longValue() > ((Number) pair.getFirst()).longValue() + ((long) this.f805046904690469);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: ѕѕѕ0455ѕѕѕ, reason: contains not printable characters */
    public final void m10950455(Pair<Long, C0316> pair) {
        this.f80604690469 = pair;
    }

    /* JADX INFO: renamed from: ѱ04710471ѱ047104710471, reason: contains not printable characters */
    public final int m109604710471047104710471() {
        return this.f805046904690469;
    }

    /* JADX INFO: renamed from: ѱ0471ѱ0471047104710471, reason: contains not printable characters */
    public final Pair<Long, C0316> m109704710471047104710471() {
        return this.f80604690469;
    }

    /* JADX INFO: renamed from: ѱѱ04710471047104710471, reason: contains not printable characters */
    public final Logger m109804710471047104710471() {
        return this.f804046904690469;
    }

    @Override // p000.InterfaceC0298
    /* JADX INFO: renamed from: ѱѱ0471047104710471ѱ, reason: contains not printable characters */
    public Iterable<InterfaceC0309> mo10990471047104710471(Iterable<? extends InterfaceC0309> iterable) {
        Intrinsics.checkParameterIsNotNull(iterable, C0441.m1559040F040F040F(" kH.{M", (char) (C0421.m1523046D046D046D046D() ^ (-2116079716)), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        ArrayList arrayList = new ArrayList();
        Iterator<? extends InterfaceC0309> it = iterable.iterator();
        while (it.hasNext()) {
            InterfaceC0309 interfaceC0309M109104550455 = m109104550455(it.next());
            if (interfaceC0309M109104550455 != null) {
                arrayList.add(interfaceC0309M109104550455);
            }
        }
        Pair<Long, C0316> pair = this.f80604690469;
        if (pair == null || !m10940471047104710471(pair)) {
            return arrayList;
        }
        this.f80604690469 = null;
        return CollectionsKt.plus(arrayList, pair.getSecond());
    }
}
