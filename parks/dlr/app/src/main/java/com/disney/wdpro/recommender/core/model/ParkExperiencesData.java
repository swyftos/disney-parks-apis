package com.disney.wdpro.recommender.core.model;

import androidx.lifecycle.r0;
import com.disney.wdpro.facility.model.Facility;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eRD\u0010\u0012\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0010`\u00110\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "", "<init>", "()V", "", "clear", "Landroidx/lifecycle/r0;", "", "Lcom/disney/wdpro/facility/model/Facility;", "availableExperiences", "Landroidx/lifecycle/r0;", "getAvailableExperiences", "()Landroidx/lifecycle/r0;", "setAvailableExperiences", "(Landroidx/lifecycle/r0;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "unavailableExperiences", "getUnavailableExperiences", "setUnavailableExperiences", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkExperiencesData {
    public static final int $stable = 8;

    @NotNull
    private r0<List<Facility>> availableExperiences = new r0<>();

    @NotNull
    private r0<HashMap<Facility, String>> unavailableExperiences = new r0<>();

    public final void clear() {
        List list = (List) this.availableExperiences.getValue();
        if (list != null) {
            list.clear();
        }
        HashMap map = (HashMap) this.unavailableExperiences.getValue();
        if (map != null) {
            map.clear();
        }
    }

    @NotNull
    public final r0<List<Facility>> getAvailableExperiences() {
        return this.availableExperiences;
    }

    @NotNull
    public final r0<HashMap<Facility, String>> getUnavailableExperiences() {
        return this.unavailableExperiences;
    }

    public final void setAvailableExperiences(@NotNull r0<List<Facility>> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.availableExperiences = r0Var;
    }

    public final void setUnavailableExperiences(@NotNull r0<HashMap<Facility, String>> r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "<set-?>");
        this.unavailableExperiences = r0Var;
    }
}
