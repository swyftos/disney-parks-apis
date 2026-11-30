package h50;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.service.business.APIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h50.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010!\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004¨\u0006'"}, d2 = {"Lh50/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "Lh50/a$a;", "status", "Lh50/a$a;", "getStatus", "()Lh50/a$a;", "productId", "getProductId", "productContentId", "a", APIConstants.JsonKeys.START_DATE_TIME, "getStartDateTime", "", "partyGuestIds", "Ljava/util/List;", "getPartyGuestIds", "()Ljava/util/List;", "parks", "getParks", "isDayOf", "Z", "b", "()Z", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "getFacilityId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPremierPassBannerDisplayData {
    private final String facilityId;
    private final String id;
    private final boolean isDayOf;
    private final List<Object> parks;
    private final List<String> partyGuestIds;
    private final String productContentId;
    private final String productId;
    private final String startDateTime;
    private final EnumC0027a status;

    /* JADX INFO: renamed from: h50.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lh50/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "REDEEMED", "NOT_REDEEMED", "PARTIALLY_REDEEMED", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0027a {
        REDEEMED,
        NOT_REDEEMED,
        PARTIALLY_REDEEMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0027a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDayOf() {
        return this.isDayOf;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierPassBannerDisplayData)) {
            return false;
        }
        RecommenderPremierPassBannerDisplayData recommenderPremierPassBannerDisplayData = (RecommenderPremierPassBannerDisplayData) other;
        return Intrinsics.areEqual(this.id, recommenderPremierPassBannerDisplayData.id) && this.status == recommenderPremierPassBannerDisplayData.status && Intrinsics.areEqual(this.productId, recommenderPremierPassBannerDisplayData.productId) && Intrinsics.areEqual(this.productContentId, recommenderPremierPassBannerDisplayData.productContentId) && Intrinsics.areEqual(this.startDateTime, recommenderPremierPassBannerDisplayData.startDateTime) && Intrinsics.areEqual(this.partyGuestIds, recommenderPremierPassBannerDisplayData.partyGuestIds) && Intrinsics.areEqual(this.parks, recommenderPremierPassBannerDisplayData.parks) && Intrinsics.areEqual((Object) null, (Object) null) && this.isDayOf == recommenderPremierPassBannerDisplayData.isDayOf && Intrinsics.areEqual(this.facilityId, recommenderPremierPassBannerDisplayData.facilityId);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.status.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productContentId.hashCode()) * 31;
        String str = this.startDateTime;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.partyGuestIds.hashCode()) * 31) + this.parks.hashCode()) * 961) + Boolean.hashCode(this.isDayOf)) * 31) + this.facilityId.hashCode();
    }

    public String toString() {
        return "RecommenderPremierPassBannerDisplayData(id=" + this.id + ", status=" + this.status + ", productId=" + this.productId + ", productContentId=" + this.productContentId + ", startDateTime=" + this.startDateTime + ", partyGuestIds=" + this.partyGuestIds + ", parks=" + this.parks + ", modifiableProduct=" + ((Object) null) + ", isDayOf=" + this.isDayOf + ", facilityId=" + this.facilityId + ")";
    }
}
