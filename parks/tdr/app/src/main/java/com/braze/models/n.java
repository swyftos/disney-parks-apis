package com.braze.models;

import com.braze.support.DateTimeUtils;
import java.util.UUID;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n extends p {
    public n() {
        UUID uuidRandomUUID = UUID.randomUUID();
        t.e(uuidRandomUUID, "randomUUID(...)");
        q qVar = new q(uuidRandomUUID);
        double dNowInSecondsPrecise = DateTimeUtils.nowInSecondsPrecise();
        t.f(qVar, "sessionId");
        super(qVar, dNowInSecondsPrecise, null, false);
    }

    @Override // com.braze.models.p
    public final Double e() {
        return this.f14836c;
    }

    @Override // com.braze.models.p
    public final String toString() {
        return "\nMutableSession(sessionId=" + f() + ", startTime=" + g() + ", endTime=" + this.f14836c + ", isSealed=" + h() + ", duration=" + d() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, double d5, Double d6, boolean z4) {
        super(qVar, d5, d6, z4);
        t.f(qVar, "sessionId");
    }
}
