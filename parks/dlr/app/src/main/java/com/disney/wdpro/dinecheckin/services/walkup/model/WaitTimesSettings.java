package com.disney.wdpro.dinecheckin.services.walkup.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesSettings;", "Ljava/io/Serializable;", "maxPartySizeLimit", "", "waitTimeMaxPeriodInMinutes", "walkupEnabled", "", "content", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimeContent;", "<init>", "(IIZLcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimeContent;)V", "getMaxPartySizeLimit", "()I", "getWaitTimeMaxPeriodInMinutes", "getWalkupEnabled", "()Z", "getContent", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimeContent;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimesSettings implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final WaitTimeContent content;
    private final int maxPartySizeLimit;
    private final int waitTimeMaxPeriodInMinutes;
    private final boolean walkupEnabled;

    public WaitTimesSettings(int i, int i2, boolean z, @Nullable WaitTimeContent waitTimeContent) {
        this.maxPartySizeLimit = i;
        this.waitTimeMaxPeriodInMinutes = i2;
        this.walkupEnabled = z;
        this.content = waitTimeContent;
    }

    @Nullable
    public final WaitTimeContent getContent() {
        return this.content;
    }

    public final int getMaxPartySizeLimit() {
        return this.maxPartySizeLimit;
    }

    public final int getWaitTimeMaxPeriodInMinutes() {
        return this.waitTimeMaxPeriodInMinutes;
    }

    public final boolean getWalkupEnabled() {
        return this.walkupEnabled;
    }
}
