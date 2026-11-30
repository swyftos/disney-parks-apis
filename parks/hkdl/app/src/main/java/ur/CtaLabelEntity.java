package ur;

import com.disney.hkdlreservation.analytics.AnalyticsConstants;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ur.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0004\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0004\"\u0004\b#\u0010\u0017R\"\u0010$\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0004\"\u0004\b&\u0010\u0017R\"\u0010'\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lur/c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", NotificationCenterActivity.NOTIFICATION_ID, "Ljava/lang/Long;", "d", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", AnalyticsConstants.tag.PAGE_NAME, "Ljava/lang/String;", "e", "setPageName", "(Ljava/lang/String;)V", "text", "g", "setText", "primary", "Z", "f", "()Z", "setPrimary", "(Z)V", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "c", "setDeepLink", "analyticsTrackAction", "a", "setAnalyticsTrackAction", "contentDetailId", "J", "b", "()J", "setContentDetailId", "(J)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaLabelEntity {
    private String analyticsTrackAction;
    private long contentDetailId;
    private String deepLink;
    private Long id;
    private String pageName;
    private boolean primary;
    private String text;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsTrackAction() {
        return this.analyticsTrackAction;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getContentDetailId() {
        return this.contentDetailId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaLabelEntity)) {
            return false;
        }
        CtaLabelEntity ctaLabelEntity = (CtaLabelEntity) other;
        return Intrinsics.areEqual(this.id, ctaLabelEntity.id) && Intrinsics.areEqual(this.pageName, ctaLabelEntity.pageName) && Intrinsics.areEqual(this.text, ctaLabelEntity.text) && this.primary == ctaLabelEntity.primary && Intrinsics.areEqual(this.deepLink, ctaLabelEntity.deepLink) && Intrinsics.areEqual(this.analyticsTrackAction, ctaLabelEntity.analyticsTrackAction) && this.contentDetailId == ctaLabelEntity.contentDetailId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Long l = this.id;
        return ((((((((((((l == null ? 0 : l.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.primary)) * 31) + this.deepLink.hashCode()) * 31) + this.analyticsTrackAction.hashCode()) * 31) + Long.hashCode(this.contentDetailId);
    }

    public String toString() {
        return "CtaLabelEntity(id=" + this.id + ", pageName=" + this.pageName + ", text=" + this.text + ", primary=" + this.primary + ", deepLink=" + this.deepLink + ", analyticsTrackAction=" + this.analyticsTrackAction + ", contentDetailId=" + this.contentDetailId + ")";
    }
}
