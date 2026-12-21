package com.braze.models;

import com.braze.support.DateTimeUtils;
import java.util.UUID;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n extends p {
    public n() {
        UUID uuidRandomUUID = UUID.randomUUID();
        C4448t.e(uuidRandomUUID, "randomUUID(...)");
        q sessionId = new q(uuidRandomUUID);
        double dNowInSecondsPrecise = DateTimeUtils.nowInSecondsPrecise();
        C4448t.f(sessionId, "sessionId");
        super(sessionId, dNowInSecondsPrecise, null, false);
    }

    @Override // com.braze.models.p
    public final Double e() {
        return this.f24314c;
    }

    @Override // com.braze.models.p
    public final String toString() {
        return "\nMutableSession(sessionId=" + f() + ", startTime=" + g() + ", endTime=" + this.f24314c + ", isSealed=" + h() + ", duration=" + d() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q sessionId, double d10, Double d11, boolean z10) {
        super(sessionId, d10, d11, z10);
        C4448t.f(sessionId, "sessionId");
    }
}
