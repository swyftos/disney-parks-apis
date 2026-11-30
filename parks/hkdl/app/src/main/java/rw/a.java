package rw;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010)\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0019\u0010+\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(R\u0019\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u0019\u0010/\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u0004\u001a\u0004\b2\u0010\u0006R\u0019\u00103\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u0004\u001a\u0004\b4\u0010\u0006R\u0019\u00105\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(R\u0019\u00107\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u0010(R\u0019\u00109\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b:\u0010(R\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010@\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\bA\u0010?¨\u0006B"}, d2 = {"Lrw/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "ownerId", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "loggedInGuestId", "m", "type", "v", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "kind", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "k", "()Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "Ljava/util/List;", "j", "()Ljava/util/List;", MethodChannelParams.FACILITY_ID, "h", "facilityName", "i", "location", "l", "Lcom/disney/wdpro/service/model/itinerary/Asset;", "assets", "a", "Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "subType", "Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "u", "()Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", C4Constants.LogDomain.DEFAULT, "multipleExperiences", "Ljava/lang/Boolean;", "o", "()Ljava/lang/Boolean;", "multipleParks", "p", "overrideTimes", "q", "displayStartDate", "e", "displayStartTime", "f", "displayEndDate", "c", "displayEndTime", "d", "modifiable", "n", "cancellable", "b", "experienceEndsBeforeParkClose", "g", "Ljava/util/Date;", "showStartDateTime", "Ljava/util/Date;", "t", "()Ljava/util/Date;", "showEndDateTime", "s", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {
    private final List<Asset> assets;
    private final Boolean cancellable;
    private final String displayEndDate;
    private final String displayEndTime;
    private final String displayStartDate;
    private final String displayStartTime;
    private final Boolean experienceEndsBeforeParkClose;
    private final String facilityId;
    private final String facilityName;
    private final List<Guest> guests;
    private final LineEntitlementKind kind;
    private final String location;
    private final String loggedInGuestId;
    private final Boolean modifiable;
    private final Boolean multipleExperiences;
    private final Boolean multipleParks;
    private final Boolean overrideTimes;
    private final String ownerId;
    private final Date showEndDateTime;
    private final Date showStartDateTime;
    private final FastPassSubtype subType;
    private final String type;

    public final List<Asset> a() {
        return this.assets;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getCancellable() {
        return this.cancellable;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDisplayEndDate() {
        return this.displayEndDate;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDisplayStartDate() {
        return this.displayStartDate;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    public final List<Guest> j() {
        return this.guests;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final LineEntitlementKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getMultipleExperiences() {
        return this.multipleExperiences;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getMultipleParks() {
        return this.multipleParks;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getOverrideTimes() {
        return this.overrideTimes;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getOwnerId() {
        return this.ownerId;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Date getShowEndDateTime() {
        return this.showEndDateTime;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final FastPassSubtype getSubType() {
        return this.subType;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getType() {
        return this.type;
    }
}
