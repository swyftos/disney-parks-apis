package p000;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏϏκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/EventManagerLogImpl;", "Lcom/assaabloy/mobilekeys/api/internal/statistics/EventManager;", "()V", "LOGGER", "Lorg/slf4j/Logger;", "initializeTimedEvent", "", "eventType", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent$EventType;", "reloadProperties", "sendEvent", "event", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEvent;", "setEnvironment", "environment", "", "startup", "keyCount", "", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0274 implements InterfaceC0305 {

    /* JADX INFO: renamed from: л043B043B043B043B043Bл, reason: contains not printable characters */
    private final Logger f912043B043B043B043B043B;

    public C0274() {
        Logger logger = LoggerFactory.getLogger((Class<?>) C0274.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f912043B043B043B043B043B = logger;
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ04710471ѱѱѱ0471, reason: contains not printable characters */
    public void mo1160047104710471(InterfaceC0309 interfaceC0309) {
        Intrinsics.checkParameterIsNotNull(interfaceC0309, C0441.m1557040F040F040F040F("btdnu", (char) (C0420.m1522046D046D() ^ 831682947), (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        interfaceC0309.getF965042F042F().getF995042F();
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ0471ѱ0471ѱѱ0471, reason: contains not printable characters */
    public void mo1161047104710471(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("\u0012\u001c%\u0019#!!!\u001a$+", (char) (C0418.m1516046D046D046D() ^ 1672317580), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        Integer.valueOf(i);
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ0471ѱѱѱѱ0471, reason: contains not printable characters */
    public void mo116204710471(InterfaceC0309.EnumC0310 enumC0310) {
        Intrinsics.checkParameterIsNotNull(enumC0310, C0441.m1559040F040F040F("aq_gtSwmY", (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱѱ0471ѱѱѱ0471, reason: contains not printable characters */
    public void mo116304710471() {
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱѱѱ0471ѱѱ0471, reason: contains not printable characters */
    public void mo116404710471(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F(":BI;C?=;2:?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079729)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
    }
}
