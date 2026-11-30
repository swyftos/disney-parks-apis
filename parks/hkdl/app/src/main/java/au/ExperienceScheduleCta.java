package au;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: au.h, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lau/h;", "", "", UXProxyConstants.FlowControl.TYPE_KEY, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "analyticsAction", "", "analyticsData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "a", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceScheduleCta {
    private final String analyticsAction;
    private final Map<String, String> analyticsData;
    private final String deepLink;
    private final String type;

    public ExperienceScheduleCta(String str, String str2, String str3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(str2, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        Intrinsics.checkNotNullParameter(str3, "analyticsAction");
        Intrinsics.checkNotNullParameter(map, "analyticsData");
        this.type = str;
        this.deepLink = str2;
        this.analyticsAction = str3;
        this.analyticsData = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsAction() {
        return this.analyticsAction;
    }

    public final Map<String, String> b() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public boolean equals(Object other) {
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

    public String toString() {
        return "ExperienceScheduleCta(type=" + this.type + ", deepLink=" + this.deepLink + ", analyticsAction=" + this.analyticsAction + ", analyticsData=" + this.analyticsData + ")";
    }
}
