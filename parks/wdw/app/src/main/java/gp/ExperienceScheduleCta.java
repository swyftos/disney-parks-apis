package gp;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gp.h, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgp/h;", "", "", "type", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "analyticsAction", "", "analyticsData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceScheduleCta {

    @NotNull
    private final String analyticsAction;

    @NotNull
    private final Map<String, String> analyticsData;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String type;

    public ExperienceScheduleCta(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        Intrinsics.checkNotNullParameter(str3, "analyticsAction");
        Intrinsics.checkNotNullParameter(map, "analyticsData");
        this.type = str;
        this.deepLink = str2;
        this.analyticsAction = str3;
        this.analyticsData = map;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsAction() {
        return this.analyticsAction;
    }

    @NotNull
    public final Map<String, String> b() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceScheduleCta)) {
            return false;
        }
        ExperienceScheduleCta experienceScheduleCta = (ExperienceScheduleCta) other;
        return Intrinsics.areEqual(this.type, experienceScheduleCta.type) && Intrinsics.areEqual(this.deepLink, experienceScheduleCta.deepLink) && Intrinsics.areEqual(this.analyticsAction, experienceScheduleCta.analyticsAction) && Intrinsics.areEqual(this.analyticsData, experienceScheduleCta.analyticsData);
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.deepLink.hashCode()) * 31) + this.analyticsAction.hashCode()) * 31) + this.analyticsData.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceScheduleCta(type=" + this.type + ", deepLink=" + this.deepLink + ", analyticsAction=" + this.analyticsAction + ", analyticsData=" + this.analyticsData + ")";
    }
}
