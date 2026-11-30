package com.braze.models;

import com.braze.support.DateTimeUtils;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n extends p {
    public n() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        q qVar = new q(uuidRandomUUID);
        double dNowInSecondsPrecise = DateTimeUtils.nowInSecondsPrecise();
        Intrinsics.checkNotNullParameter(qVar, "sessionId");
        super(qVar, dNowInSecondsPrecise, null, false);
    }

    @Override // com.braze.models.p
    public final Double d() {
        return this.c;
    }

    @Override // com.braze.models.p
    public final String toString() {
        return "\nMutableSession(sessionId=" + e() + ", startTime=" + f() + ", endTime=" + this.c + ", isSealed=" + g() + ", duration=" + c() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, double d, Double d2, boolean z) {
        super(qVar, d, d2, z);
        Intrinsics.checkNotNullParameter(qVar, "sessionId");
    }
}
