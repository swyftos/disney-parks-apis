package p000;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰΰααα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B-\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/Hmm;", "T", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/PulseCallback;", "Ljava/lang/Void;", "peripherals", "", "", "removeExpired", "Lkotlin/Function1;", "", "", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "getPeripherals", "()Ljava/util/Map;", "getRemoveExpired", "()Lkotlin/jvm/functions/Function1;", "onPulsation", "callbackObject", "ble_release"}, k = 1, mv = {1, 1, 16})
public final class C0122<T> implements InterfaceC0590<Void> {

    /* JADX INFO: renamed from: ш04480448шшш0448, reason: contains not printable characters */
    private final Map<String, T> f487044804480448;

    /* JADX INFO: renamed from: шшш0448шш0448, reason: contains not printable characters */
    private final Function1<Long, Unit> f48804480448;

    /* JADX WARN: Multi-variable type inference failed */
    public C0122(Map<String, T> map, Function1<? super Long, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(map, C0441.m1557040F040F040F040F("\u0002w\u0006}\u0006~|\u000bz\u0007\u000f", (char) (C0420.m1522046D046D() ^ 831682917), (char) (C0420.m1522046D046D() ^ 831682986), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(function1, C0441.m1557040F040F040F040F("0$-08(\t=60:..", (char) (C0419.m1520046D046D046D() ^ 402053395), (char) (C0420.m1522046D046D() ^ 831682955), (char) (C0420.m1522046D046D() ^ 831682820)));
        this.f487044804480448 = map;
        this.f48804480448 = function1;
    }

    @Override // p000.InterfaceC0590
    /* JADX INFO: renamed from: К041A041AКККК, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo733041A(Void r4) throws Throwable {
        if (this.f487044804480448.isEmpty()) {
            return;
        }
        try {
            this.f48804480448.invoke(Long.valueOf(((Long) Class.forName(C0441.m1557040F040F040F040F("lxmzvoi2ru/Sxqqah=egZa", (char) (C0419.m1520046D046D046D() ^ 402053470), (char) (C0421.m1523046D046D046D046D() ^ (-2116079820)), (char) (C0418.m1516046D046D046D() ^ 1672317493))).getMethod(C0441.m1559040F040F040F("\u001cU84vCRX4\u0005\nW}\u0010\u007f", (char) (C0418.m1516046D046D046D() ^ 1672317569), (char) (C0420.m1522046D046D() ^ 831682821)), new Class[0]).invoke(null, new Object[0])).longValue()));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: К041AККККК, reason: contains not printable characters */
    public final Function1<Long, Unit> m753041A() {
        return this.f48804480448;
    }

    /* JADX INFO: renamed from: ћћ045B045B045B045B045B, reason: contains not printable characters */
    public final Map<String, T> m754045B045B045B045B045B() {
        return this.f487044804480448;
    }
}
