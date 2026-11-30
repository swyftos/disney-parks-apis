package zu;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zu.k0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lzu/k0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", NotificationCenterActivity.NOTIFICATION_ID, "Ljava/lang/String;", "b", "thumbnailImageUrl", "i", "thumbnailImagePlaceHolderRes", "I", "h", "thumbnailContentDescription", "g", "name", "e", "location", "c", "Lzu/l0;", UXProxyConstants.SemanticAction.STATUS_KEY, "Lzu/l0;", "f", "()Lzu/l0;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStory", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "d", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "Lzu/e;", "affiliationTag", "Lzu/e;", "a", "()Lzu/e;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationDetailCardModel {
    public static final int $stable = 8;
    private final AffiliationTagModel affiliationTag;
    private final String id;
    private final String location;
    private final LocationMediaStoryModel mediaStory;
    private final String name;
    private final l0 status;
    private final String thumbnailContentDescription;
    private final int thumbnailImagePlaceHolderRes;
    private final String thumbnailImageUrl;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AffiliationTagModel getAffiliationTag() {
        return this.affiliationTag;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LocationMediaStoryModel getMediaStory() {
        return this.mediaStory;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationDetailCardModel)) {
            return false;
        }
        LocationDetailCardModel locationDetailCardModel = (LocationDetailCardModel) other;
        return Intrinsics.areEqual(this.id, locationDetailCardModel.id) && Intrinsics.areEqual(this.thumbnailImageUrl, locationDetailCardModel.thumbnailImageUrl) && this.thumbnailImagePlaceHolderRes == locationDetailCardModel.thumbnailImagePlaceHolderRes && Intrinsics.areEqual(this.thumbnailContentDescription, locationDetailCardModel.thumbnailContentDescription) && Intrinsics.areEqual(this.name, locationDetailCardModel.name) && Intrinsics.areEqual(this.location, locationDetailCardModel.location) && Intrinsics.areEqual(this.status, locationDetailCardModel.status) && Intrinsics.areEqual(this.mediaStory, locationDetailCardModel.mediaStory) && Intrinsics.areEqual(this.affiliationTag, locationDetailCardModel.affiliationTag);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final l0 getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getThumbnailContentDescription() {
        return this.thumbnailContentDescription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getThumbnailImagePlaceHolderRes() {
        return this.thumbnailImagePlaceHolderRes;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.id.hashCode() * 31) + this.thumbnailImageUrl.hashCode()) * 31) + Integer.hashCode(this.thumbnailImagePlaceHolderRes)) * 31) + this.thumbnailContentDescription.hashCode()) * 31) + this.name.hashCode()) * 31) + this.location.hashCode()) * 31) + this.status.hashCode()) * 31) + this.mediaStory.hashCode()) * 31;
        AffiliationTagModel affiliationTagModel = this.affiliationTag;
        return iHashCode + (affiliationTagModel == null ? 0 : affiliationTagModel.hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getThumbnailImageUrl() {
        return this.thumbnailImageUrl;
    }

    public String toString() {
        return "LocationDetailCardModel(id=" + this.id + ", thumbnailImageUrl=" + this.thumbnailImageUrl + ", thumbnailImagePlaceHolderRes=" + this.thumbnailImagePlaceHolderRes + ", thumbnailContentDescription=" + this.thumbnailContentDescription + ", name=" + this.name + ", location=" + this.location + ", status=" + this.status + ", mediaStory=" + this.mediaStory + ", affiliationTag=" + this.affiliationTag + ")";
    }
}
