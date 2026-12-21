package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Subscription.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/Subscription;", "Ljava/io/Serializable;", "code", "", "isSubscribed", "", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "()Z", "status", "Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "getStatus", "()Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "SubscriptionStatus", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Subscription implements Serializable {
    private final String code;
    private final boolean isSubscribed;
    private final SubscriptionStatus status;

    /* JADX INFO: compiled from: Subscription.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "", "Ljava/io/Serializable;", "(Ljava/lang/String;I)V", "ACCEPTED", "DECLINED", "PENDING", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum SubscriptionStatus implements Serializable {
        ACCEPTED,
        DECLINED,
        PENDING
    }

    public Subscription(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
        this.isSubscribed = z;
    }

    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: isSubscribed, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    public final SubscriptionStatus getStatus() {
        return this.status;
    }
}
