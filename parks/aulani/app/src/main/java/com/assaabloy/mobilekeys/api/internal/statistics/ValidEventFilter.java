package com.assaabloy.mobilekeys.api.internal.statistics;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/assaabloy/mobilekeys/api/internal/statistics/ValidEventFilter;", "", "events", "", "", "(Ljava/util/Set;)V", "getEvents", "()Ljava/util/Set;", "mobilekeys-api"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public final class ValidEventFilter {
    private final Set<String> events;

    public ValidEventFilter(Set<String> set) {
        Intrinsics.checkParameterIsNotNull(set, χχχχξχχ.ЏЏ040FЏ040F040F040F("]o_ipp", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079725)), (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053604), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079839))));
        this.events = set;
    }

    public final Set<String> getEvents() {
        return this.events;
    }
}
