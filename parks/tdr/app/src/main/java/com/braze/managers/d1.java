package com.braze.managers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f14583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14587f;

    public /* synthetic */ d1() {
        this(false, null, null, 0L, 0L, 0L);
    }

    public final String a() {
        return this.f14584c;
    }

    public final Long b() {
        return this.f14583b;
    }

    public final long c() {
        return this.f14585d;
    }

    public final long d() {
        return this.f14586e;
    }

    public final long e() {
        return this.f14587f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f14582a == d1Var.f14582a && kotlin.jvm.internal.t.a(this.f14583b, d1Var.f14583b) && kotlin.jvm.internal.t.a(this.f14584c, d1Var.f14584c) && this.f14585d == d1Var.f14585d && this.f14586e == d1Var.f14586e && this.f14587f == d1Var.f14587f;
    }

    public final boolean f() {
        return this.f14582a;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f14582a) * 31;
        Long l5 = this.f14583b;
        int iHashCode2 = (iHashCode + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str = this.f14584c;
        return Long.hashCode(this.f14587f) + ((Long.hashCode(this.f14586e) + ((Long.hashCode(this.f14585d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Config(isEnabled=" + this.f14582a + ", sdkDebuggerExpirationTime=" + this.f14583b + ", sdkDebuggerAuthCode=" + this.f14584c + ", sdkDebuggerFlushIntervalBytes=" + this.f14585d + ", sdkDebuggerFlushIntervalSeconds=" + this.f14586e + ", sdkDebuggerMaxPayloadBytes=" + this.f14587f + ")";
    }

    public d1(boolean z4, Long l5, String str, long j5, long j6, long j7) {
        this.f14582a = z4;
        this.f14583b = l5;
        this.f14584c = str;
        this.f14585d = j5;
        this.f14586e = j6;
        this.f14587f = j7;
    }
}
