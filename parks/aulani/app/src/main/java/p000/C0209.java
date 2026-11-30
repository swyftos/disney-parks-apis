package p000;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδαδααδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0001J\u001a\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/ExclusiveLock;", "", "clock", "Lcom/assaabloy/mobilekeys/api/internal/Clock;", "(Lcom/assaabloy/mobilekeys/api/internal/Clock;)V", "key", "lockedAt", "", "lockedUntil", "assertMaximumLockTime", "", "now", "hasLock", "", "tryLockWith", "tryUnlockWith", "backoffDelay", "mobilekeys-api"}, k = 1, mv = {1, 1, 16})
public final class C0209 {

    /* JADX INFO: renamed from: њ045A045A045Aњ045A045A, reason: contains not printable characters */
    private long f732045A045A045A045A045A;

    /* JADX INFO: renamed from: њ045Aњњ045A045A045A, reason: contains not printable characters */
    private final InterfaceC0203 f733045A045A045A045A;

    /* JADX INFO: renamed from: њњ045A045Aњ045A045A, reason: contains not printable characters */
    private Object f734045A045A045A045A;

    /* JADX INFO: renamed from: њњњњ045A045A045A, reason: contains not printable characters */
    private long f735045A045A045A;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0209() {
        InterfaceC0203 interfaceC0203 = null;
        this(interfaceC0203, 1, interfaceC0203);
    }

    public C0209(InterfaceC0203 interfaceC0203) {
        Intrinsics.checkParameterIsNotNull(interfaceC0203, C0441.m1559040F040F040F("S[]PW", (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        this.f733045A045A045A045A = interfaceC0203;
    }

    public /* synthetic */ C0209(InterfaceC0203 interfaceC0203, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0224() : interfaceC0203);
    }

    /* JADX INFO: renamed from: Й0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static /* synthetic */ boolean m1019041904190419(C0209 c0209, Object obj, long j, int i, Object obj2) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return c0209.m10210419041904190419(obj, j);
    }

    /* JADX INFO: renamed from: ЙЙ0419ЙЙЙ0419, reason: contains not printable characters */
    private final void m102004190419(long j) {
        if (j >= this.f732045A045A045A045A045A && j > this.f735045A045A045A + 20000) {
            throw new IllegalStateException(C0441.m1559040F040F040F("bdm1\u0018", (char) (C0420.m1522046D046D() ^ 831683058), (char) (C0419.m1520046D046D046D() ^ 402053593)) + j + C0441.m1559040F040F040F("0vSt\u0017Y%\u001b \u0006GQ", (char) (C0420.m1522046D046D() ^ 831682820), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))) + this.f735045A045A045A + C0441.m1559040F040F040F("Gsn\u000e\ndNu\u001b\u0015\u001do#vd", (char) (C0419.m1520046D046D046D() ^ 402053441), (char) (C0419.m1520046D046D046D() ^ 402053598)) + this.f732045A045A045A045A045A + C0441.m1557040F040F040F040F("~^z\no=s", (char) (C0419.m1520046D046D046D() ^ 402053513), (char) (C0421.m1523046D046D046D046D() ^ (-2116079670)), (char) (C0419.m1520046D046D046D() ^ 402053596)) + this.f734045A045A045A045A);
        }
    }

    /* JADX INFO: renamed from: Й041904190419ЙЙ0419, reason: contains not printable characters */
    public final synchronized boolean m10210419041904190419(Object obj, long j) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(obj, C0441.m1557040F040F040F040F("I:A", (char) (C0420.m1522046D046D() ^ 831682977), (char) (C0419.m1520046D046D046D() ^ 402053584), (char) (C0420.m1522046D046D() ^ 831682822)));
        if (this.f734045A045A045A045A == obj) {
            this.f732045A045A045A045A045A = this.f733045A045A045A045A.mo10130419041904190419() + j;
            this.f734045A045A045A045A = null;
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* JADX INFO: renamed from: Й04190419ЙЙЙ0419, reason: contains not printable characters */
    public final boolean m1022041904190419(Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, C0441.m1559040F040F040F("JEZ", (char) (C0420.m1522046D046D() ^ 831683037), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        return this.f734045A045A045A045A == obj;
    }

    /* JADX INFO: renamed from: ЙЙ04190419ЙЙ0419, reason: contains not printable characters */
    public final boolean m1023041904190419(Object obj) {
        return m1019041904190419(this, obj, 0L, 2, null);
    }

    /* JADX INFO: renamed from: ЙЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public final synchronized boolean m102404190419(Object obj) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(obj, C0441.m1557040F040F040F040F("\u0019}9", (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0420.m1522046D046D() ^ 831682871), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        long jMo10130419041904190419 = this.f733045A045A045A045A.mo10130419041904190419();
        if (this.f734045A045A045A045A != null || jMo10130419041904190419 < this.f732045A045A045A045A045A) {
            m102004190419(jMo10130419041904190419);
            z = false;
        } else {
            this.f734045A045A045A045A = obj;
            this.f735045A045A045A = jMo10130419041904190419;
            z = true;
        }
        return z;
    }
}
