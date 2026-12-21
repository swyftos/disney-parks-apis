package com.braze.managers;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f24061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f24064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24065f;

    public /* synthetic */ d1() {
        this(false, null, null, 0L, 0L, 0L);
    }

    public final String a() {
        return this.f24062c;
    }

    public final Long b() {
        return this.f24061b;
    }

    public final long c() {
        return this.f24063d;
    }

    public final long d() {
        return this.f24064e;
    }

    public final long e() {
        return this.f24065f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f24060a == d1Var.f24060a && C4448t.a(this.f24061b, d1Var.f24061b) && C4448t.a(this.f24062c, d1Var.f24062c) && this.f24063d == d1Var.f24063d && this.f24064e == d1Var.f24064e && this.f24065f == d1Var.f24065f;
    }

    public final boolean f() {
        return this.f24060a;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f24060a) * 31;
        Long l10 = this.f24061b;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f24062c;
        return Long.hashCode(this.f24065f) + ((Long.hashCode(this.f24064e) + ((Long.hashCode(this.f24063d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Config(isEnabled=" + this.f24060a + ", sdkDebuggerExpirationTime=" + this.f24061b + ", sdkDebuggerAuthCode=" + this.f24062c + ", sdkDebuggerFlushIntervalBytes=" + this.f24063d + ", sdkDebuggerFlushIntervalSeconds=" + this.f24064e + ", sdkDebuggerMaxPayloadBytes=" + this.f24065f + ")";
    }

    public d1(boolean z10, Long l10, String str, long j10, long j11, long j12) {
        this.f24060a = z10;
        this.f24061b = l10;
        this.f24062c = str;
        this.f24063d = j10;
        this.f24064e = j11;
        this.f24065f = j12;
    }
}
