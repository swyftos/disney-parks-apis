package com.disney.wdpro.service.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/service/model/Subscription;", "Ljava/io/Serializable;", "code", "", "isSubscribed", "", "<init>", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "()Z", "status", "Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "getStatus", "()Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "SubscriptionStatus", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Subscription implements Serializable {

    @NotNull
    private final String code;
    private final boolean isSubscribed;

    @Nullable
    private final SubscriptionStatus status;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/Subscription$SubscriptionStatus;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "ACCEPTED", "DECLINED", "PENDING", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SubscriptionStatus implements Serializable {
        ACCEPTED,
        DECLINED,
        PENDING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<SubscriptionStatus> getEntries() {
            return $ENTRIES;
        }
    }

    public Subscription(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
        this.isSubscribed = z;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final SubscriptionStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: isSubscribed, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }
}
