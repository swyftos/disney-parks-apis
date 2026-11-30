package com.disney.wdpro.dinecheckin.services.walkup.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpSettingsContent;", "Ljava/io/Serializable;", "guestAlreadyAddedToWaitListText", "", "waitTimeExceedsMaxTimeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuestAlreadyAddedToWaitListText", "()Ljava/lang/String;", "getWaitTimeExceedsMaxTimeText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpSettingsContent implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final String guestAlreadyAddedToWaitListText;

    @Nullable
    private final String waitTimeExceedsMaxTimeText;

    public WalkUpSettingsContent(@Nullable String str, @Nullable String str2) {
        this.guestAlreadyAddedToWaitListText = str;
        this.waitTimeExceedsMaxTimeText = str2;
    }

    @Nullable
    public final String getGuestAlreadyAddedToWaitListText() {
        return this.guestAlreadyAddedToWaitListText;
    }

    @Nullable
    public final String getWaitTimeExceedsMaxTimeText() {
        return this.waitTimeExceedsMaxTimeText;
    }
}
