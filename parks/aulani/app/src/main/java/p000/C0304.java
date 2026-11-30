package p000;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏκϏκϏϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005\"\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u000bH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u000bH\u0016R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEventImpl;", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent;", "eventType", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent$EventType;", "items", "", "Lkotlin/Pair;", "", "", "(Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent$EventType;[Lkotlin/Pair;)V", "eventProperties", "", "increments", "", "properties", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public class C0304 implements InterfaceC0309 {

    /* JADX INFO: renamed from: Я042F042FЯЯЯЯ, reason: contains not printable characters */
    private final InterfaceC0309.EnumC0310 f965042F042F;

    /* JADX INFO: renamed from: ЯЯ042FЯЯЯЯ, reason: contains not printable characters */
    private final Map<String, Object> f966042F;

    public C0304(InterfaceC0309.EnumC0310 enumC0310, Pair<String, ?>... pairArr) {
        Intrinsics.checkParameterIsNotNull(enumC0310, C0441.m1557040F040F040F040F("]m[chGkaU", (char) (C0421.m1523046D046D046D046D() ^ (-2116079825)), (char) (C0418.m1516046D046D046D() ^ 1672317640), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(pairArr, C0441.m1559040F040F040F("^hX_d", (char) (C0419.m1520046D046D046D() ^ 402053621), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        this.f965042F042F = enumC0310;
        this.f966042F = MapsKt.toMap(pairArr);
    }

    @Override // p000.InterfaceC0309
    /* JADX INFO: renamed from: ѕ0455ѕѕѕ0455ѕ, reason: contains not printable characters and from getter */
    public InterfaceC0309.EnumC0310 getF965042F042F() {
        return this.f965042F042F;
    }

    @Override // p000.InterfaceC0309
    /* JADX INFO: renamed from: ѕѕ0455ѕѕ0455ѕ, reason: contains not printable characters */
    public Map<String, Object> mo120404550455() {
        return this.f966042F;
    }

    @Override // p000.InterfaceC0309
    /* JADX INFO: renamed from: ѱѱѱѱ047104710471 */
    public Map<String, Number> mo1133047104710471() {
        return MapsKt.emptyMap();
    }
}
