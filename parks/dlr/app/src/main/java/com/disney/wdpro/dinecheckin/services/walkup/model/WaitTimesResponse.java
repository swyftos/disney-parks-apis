package com.disney.wdpro.dinecheckin.services.walkup.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B]\u00122\u0010\u0002\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u0001`\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0003j\b\u0012\u0004\u0012\u00020\n`\u0006¢\u0006\u0004\b\u000b\u0010\fR=\u0010\u0002\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0003j\b\u0012\u0004\u0012\u00020\n`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "Ljava/io/Serializable;", "links", "Ljava/util/ArrayList;", "", "", "Lkotlin/collections/ArrayList;", CheckInServiceConstantsKt.PATH_SETTINGS, "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesSettings;", "waitTimes", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "<init>", "(Ljava/util/ArrayList;Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesSettings;Ljava/util/ArrayList;)V", "getLinks", "()Ljava/util/ArrayList;", "getSettings", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesSettings;", "getWaitTimes", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WaitTimesResponse implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final ArrayList<Map<String, String>> links;

    @Nullable
    private final WaitTimesSettings settings;

    @NotNull
    private final ArrayList<LocationWaitTime> waitTimes;

    public WaitTimesResponse(@Nullable ArrayList<Map<String, String>> arrayList, @Nullable WaitTimesSettings waitTimesSettings, @NotNull ArrayList<LocationWaitTime> arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList2, "waitTimes");
        this.links = arrayList;
        this.settings = waitTimesSettings;
        this.waitTimes = arrayList2;
    }

    @Nullable
    public final ArrayList<Map<String, String>> getLinks() {
        return this.links;
    }

    @Nullable
    public final WaitTimesSettings getSettings() {
        return this.settings;
    }

    @NotNull
    public final ArrayList<LocationWaitTime> getWaitTimes() {
        return this.waitTimes;
    }
}
