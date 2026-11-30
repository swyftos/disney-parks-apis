package p000;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏκϏκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/FileSystemProtectionFailedEvent;", "Lcom/assaabloy/mobilekeys/api/internal/statistics/StatisticsEventImpl;", "error", "Lcom/assaabloy/mobilekeys/api/internal/statistics/FileSystemProtectionFailedEvent$EventError;", "isStartupPhase", "", "(Lcom/assaabloy/mobilekeys/api/internal/statistics/FileSystemProtectionFailedEvent$EventError;Z)V", "EventError", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0272 extends C0304 {

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏϏκϏκ$κϏϏϏκϏκ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/FileSystemProtectionFailedEvent$EventError;", "", "(Ljava/lang/String;I)V", "DECRYPTION_ERROR", "ENCRYPTION_ERROR", "NO_KEYS_DECRYPTION", "NO_KEYS_ENCRYPTION", "DEVICE_ID_HMAC", "NIL_KEY_DECRYPTION", "NIL_KEY_ENCRYPTION", "VAULT_CORRUPTION", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
    public enum EnumC0273 {
        f906043B043B043B043B,
        f903043B043B043B043B043B,
        f907043B043B043B043B,
        f904043B043B043B043B043B,
        f905043B043B043B043B043B,
        f9090469,
        f9100469,
        f90804690469
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0272(EnumC0273 enumC0273, boolean z) {
        super(InterfaceC0309.EnumC0310.f97304690469046904690469, TuplesKt.to(C0441.m1559040F040F040F("\u0017CFBH", (char) (C0419.m1520046D046D046D() ^ 402053514), (char) (C0420.m1522046D046D() ^ 831682817)), enumC0273.name()), TuplesKt.to(C0441.m1557040F040F040F040F("55!122,:*!\u0019*\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079776)), (char) (C0420.m1522046D046D() ^ 831683031), (char) (C0418.m1516046D046D046D() ^ 1672317494)), Boolean.valueOf(z)));
        Intrinsics.checkParameterIsNotNull(enumC0273, C0441.m1559040F040F040F("\"01/3", (char) (C0418.m1516046D046D046D() ^ 1672317583), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
    }

    public /* synthetic */ C0272(EnumC0273 enumC0273, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC0273, (i & 2) != 0 ? false : z);
    }
}
