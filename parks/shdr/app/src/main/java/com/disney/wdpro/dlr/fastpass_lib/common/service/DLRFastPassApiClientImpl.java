package com.disney.wdpro.dlr.fastpass_lib.common.service;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassPartyMemberConflict;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassEligibleDates;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassExperienceGroup;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassExperiencesOffers;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassOfferResponse;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffers;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffersErrorModel;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffersWithConflicts;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRLockOfferResponse;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.DLRFastPassBookOfferTransformer;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRBookStatusResponse;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRFastPassBookStatus;
import com.disney.wdpro.fastpassui.business.tranformer.ExperienceTransformer;
import com.disney.wdpro.fastpassui.business.tranformer.TransformerConstants;
import com.disney.wdpro.fastpassui.deserializer.DateDeserializer;
import com.disney.wdpro.fastpassui.deserializer.EntitlementStatusDeserializer;
import com.disney.wdpro.fastpassui.model.Conflict;
import com.disney.wdpro.fastpassui.model.ConflictType;
import com.disney.wdpro.fastpassui.model.EntitlementStatus;
import com.disney.wdpro.fastpassui.model.Experience;
import com.disney.wdpro.fastpassui.model.ExperienceOfferSets;
import com.disney.wdpro.fastpassui.model.ExperienceStatus;
import com.disney.wdpro.fastpassui.model.GuestConflicts;
import com.disney.wdpro.fastpassui.model.ImpactedScheduleItem;
import com.disney.wdpro.fastpassui.model.LockOffer;
import com.disney.wdpro.fastpassui.model.OfferTime;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.support.models.FastPassParks;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassApiClientImpl implements DLRFastPassApiClient {
    private static final int FASTPASS_TIMEOUT_MILLISECONDS = 15000;
    private final DLRFastPassEnvironment environment;
    private final OAuthApiClient oAuthApiClient;
    protected final Time time;

    @Inject
    public DLRFastPassApiClientImpl(OAuthApiClient oAuthApiClient, DLRFastPassEnvironment dLRFastPassEnvironment, Time time) {
        this.oAuthApiClient = oAuthApiClient;
        this.environment = dLRFastPassEnvironment;
        this.time = time;
    }

    private static String createDbId(String str, String str2) {
        return String.format(TransformerConstants.DB_ID_STRING_FORMATTER, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Experience transformExperience(DLRFastPassExperiencesOffers dLRFastPassExperiencesOffers, ExperienceStatus experienceStatus) {
        String str;
        String str2;
        String locationType;
        String strCreateDbId = createDbId(dLRFastPassExperiencesOffers.getId(), dLRFastPassExperiencesOffers.getType());
        String strCreateLocationDbId = ExperienceTransformer.createLocationDbId(dLRFastPassExperiencesOffers.getId(), null, strCreateDbId);
        if (dLRFastPassExperiencesOffers.getOffers().size() > 0) {
            DLRFastPassOfferResponse dLRFastPassOfferResponse = dLRFastPassExperiencesOffers.getOffers().get(0);
            String locationId = dLRFastPassOfferResponse.getLocationId();
            String strCreateLocationDbId2 = ExperienceTransformer.createLocationDbId(dLRFastPassExperiencesOffers.getId(), locationId, strCreateDbId);
            locationType = dLRFastPassOfferResponse.getLocationType();
            str2 = locationId;
            str = strCreateLocationDbId2;
        } else {
            str = strCreateLocationDbId;
            str2 = null;
            locationType = null;
        }
        Experience experience = new Experience(null, dLRFastPassExperiencesOffers.getId(), dLRFastPassExperiencesOffers.getType(), str2, locationType, strCreateDbId, str);
        experience.setExperienceStatus(experienceStatus);
        return experience;
    }

    private List<ExperienceOfferSets> transformExperiencesOffersResponse(List<DLRFastPassExperiencesOffers> list) {
        return FluentIterable.from(list).transform(transformToOfferSets(list)).toList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Function<DLRFastPassOfferResponse, OfferTime> transformOffersToOfferTimes(List<DLRFastPassOfferResponse> list) {
        return new Function<DLRFastPassOfferResponse, OfferTime>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClientImpl.2
            @Override // com.google.common.base.Function
            public OfferTime apply(DLRFastPassOfferResponse dLRFastPassOfferResponse) {
                Conflict conflict;
                List<ImpactedScheduleItem> impactedScheduleItems = dLRFastPassOfferResponse.getImpactedScheduleItems() != null ? dLRFastPassOfferResponse.getImpactedScheduleItems() : new ArrayList<>();
                ArrayList arrayList = new ArrayList();
                if (dLRFastPassOfferResponse.getConflicts() != null) {
                    for (DLRFastPassPartyMemberConflict dLRFastPassPartyMemberConflict : dLRFastPassOfferResponse.getConflicts()) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(dLRFastPassOfferResponse.getId());
                        String message = dLRFastPassPartyMemberConflict.getMessage();
                        ConflictType conflictType = ConflictType.FP_TIER_MAX_REACHED;
                        if (message.equals(conflictType.name())) {
                            conflict = new Conflict(arrayList3, conflictType);
                        } else {
                            String message2 = dLRFastPassPartyMemberConflict.getMessage();
                            ConflictType conflictType2 = ConflictType.ENTITLEMENT_OVERLAP;
                            conflict = message2.equals(conflictType2.name()) ? new Conflict(arrayList3, conflictType2) : null;
                        }
                        if (conflict != null) {
                            arrayList2.add(conflict);
                        }
                        arrayList.add(new GuestConflicts(dLRFastPassPartyMemberConflict.getGuestXid(), arrayList2));
                    }
                }
                return new OfferTime(dLRFastPassOfferResponse.getId(), dLRFastPassOfferResponse.getStartDateTime(), dLRFastPassOfferResponse.getEndDateTime(), dLRFastPassOfferResponse.getShowStartTime(), dLRFastPassOfferResponse.getShowEndTime(), dLRFastPassOfferResponse.isLocked(), arrayList, impactedScheduleItems, dLRFastPassOfferResponse.getLocationId());
            }
        };
    }

    private Function<DLRFastPassExperiencesOffers, ExperienceOfferSets> transformToOfferSets(List<DLRFastPassExperiencesOffers> list) {
        return new Function<DLRFastPassExperiencesOffers, ExperienceOfferSets>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClientImpl.1
            @Override // com.google.common.base.Function
            public ExperienceOfferSets apply(DLRFastPassExperiencesOffers dLRFastPassExperiencesOffers) {
                return new ExperienceOfferSets(DLRFastPassApiClientImpl.transformExperience(dLRFastPassExperiencesOffers, dLRFastPassExperiencesOffers.getStatus()), FluentIterable.from(dLRFastPassExperiencesOffers.getOffers()).transform(DLRFastPassApiClientImpl.transformOffersToOfferTimes(dLRFastPassExperiencesOffers.getOffers())).toList());
            }
        };
    }

    public void cancelEntitlements(List<String> list) throws IOException {
        Preconditions.checkNotNull(list, "entitlements cannot be null!");
        Preconditions.checkState(!list.isEmpty(), "entitlements cannot be empty!");
        this.oAuthApiClient.delete(this.environment.getFastPassServiceUrl(), Object.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").appendPath("orchestration").appendEncodedPath(String.format(Joiner.on(';').join("entitlement", "entitlement-ids=%s", new Object[0]), Joiner.on(',').join(list))).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute();
    }

    public void cancelOfferSet(String str) throws IOException {
        Preconditions.checkNotNull(str, "requestId cannot be null!");
        this.oAuthApiClient.delete(this.environment.getFastPassServiceUrl(), Object.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").appendPath("orchestration").appendEncodedPath(String.format("offer;request-id=%s", str)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute();
    }

    public void cleanCache() {
    }

    public void cleanEligibleDateCache() {
        String.format("Cache region: %s cleaned", DLRFastPassCacheRegions.DLR_FASTPASS_ELIGIBLE_DATE);
    }

    public void cleanGeneralCache() {
        String.format("Cache region: %s cleaned", DLRFastPassCacheRegions.DLR_FASTPASS_PARTY);
    }

    public void cleanGuestImageCache() {
        String.format("Cache region: %s cleaned", "guest_image");
    }

    public void cleanParkDateCache() {
        String.format("Cache region: %s cleaned", DLRFastPassCacheRegions.DLR_FASTPASS_PARK_DATE);
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public void cleanPartyCache() {
        String.format("Cache region: %s cleaned", DLRFastPassCacheRegions.DLR_FASTPASS_PARTY);
    }

    public void cleanPlansCache() {
        String.format("Cache region: %s cleaned", DLRFastPassCacheRegions.DLR_FASTPASS_PLANS);
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public DLRFastPassBookStatus getDlrBookStatus(String str, String str2, List<String> list) throws IOException {
        Preconditions.checkNotNull(str, "offer cannot be null!");
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        GsonBuilder builder = gsonDecoder.getBuilder();
        builder.registerTypeAdapter(Date.class, new DLRFastPassDateDeserializer(this.time));
        builder.registerTypeAdapter(EntitlementStatus.class, new EntitlementStatusDeserializer());
        HashMap mapNewHashMap = Maps.newHashMap();
        if (list != null && !list.isEmpty()) {
            mapNewHashMap.put("guestsToExclude", list);
        }
        return DLRFastPassBookOfferTransformer.transformBookStatusResponse((DLRBookStatusResponse) this.oAuthApiClient.post(this.environment.getFastPassServiceUrl(), DLRBookStatusResponse.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").withHeader("X-Guest-ID", str2).appendPath("orchestration").appendPath("offer").appendPath(str).withBody(mapNewHashMap).withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).acceptsJson().setJsonContentType().execute().getPayload(), this.time);
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public DLRFastPassEligibleDates getDlrEligibleDates(List<String> list, String str) throws IOException {
        String str2 = String.format("eligible-dates;guest-xids=%s", Joiner.on(',').join(list));
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        gsonDecoder.getBuilder().registerTypeAdapter(Date.class, new DateDeserializer(this.time));
        return (DLRFastPassEligibleDates) this.oAuthApiClient.get(this.environment.getFastPassServiceUrl(), DLRFastPassEligibleDates.class).withGuestAuthentication().withHeader("X-Guest-ID", str).appendPath("orchestration").appendEncodedPath(str2).withParam("includeAssets", "false").withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public DLRFastPassTimeAndExperienceOffersWithConflicts getDlrExperiencesTimes(List<String> list, String str, String str2, String str3, String str4, String str5, String str6) throws IOException {
        String str7;
        Preconditions.checkNotNull(list, "guestXids cannot be null!");
        Preconditions.checkState(!list.isEmpty(), "guestXids cannot be empty!");
        Preconditions.checkNotNull(str2, "startDate cannot be null!");
        String strJoin = Joiner.on(',').join(list);
        if (str3 != null && str4 != null) {
            str7 = String.format("park/%s/%s/offers;guest-xids=%s;start-time=%s;end-time=%s", str, str2, strJoin, str3, str4);
        } else if (str3 != null) {
            str7 = String.format("park/%s/%s/offers;guest-xids=%s;start-time=%s", str, str2, strJoin, str3);
        } else {
            str7 = str4 != null ? String.format("park/%s/%s/offers;guest-xids=%s;end-time=%s", str, str2, strJoin, str4) : String.format("park/%s/%s/offers;guest-xids=%s", str, str2, strJoin);
        }
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        gsonDecoder.getBuilder().registerTypeAdapter(Date.class, new DLRFastPassDateDeserializer(this.time));
        return transformAllPartyMembersResponse((DLRFastPassTimeAndExperienceOffers) this.oAuthApiClient.post(this.environment.getFastPassServiceUrl(), DLRFastPassTimeAndExperienceOffers.class).withGuestAuthentication().withHeader("X-Guest-ID", str5).appendPath("orchestration").appendEncodedPath(str7).withParam("includeAssets", "false").withParam(HybridConstant.SBP_CATEGORY_CODE, str6).withParam("checkResponse", "false").withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).withErrorPayload(DLRFastPassTimeAndExperienceOffersErrorModel.class).acceptsJson().setJsonContentType().execute().getPayload());
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public DLRFastPassAllPartyMembers getDlrParty(String str, List<FastPassParks> list, String str2) throws JsonParseException, IOException {
        Preconditions.checkNotNull(str, "swid cannot be null!");
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        GsonBuilder builder = gsonDecoder.getBuilder();
        builder.registerTypeAdapter(FastPassParks.class, new DLRFastPassParksDeserializer(list));
        builder.registerTypeAdapter(Date.class, new DateDeserializer(this.time));
        builder.registerTypeAdapter(EntitlementStatus.class, new EntitlementStatusDeserializer());
        return (DLRFastPassAllPartyMembers) this.oAuthApiClient.get(this.environment.getFastPassServiceUrl(), DLRFastPassAllPartyMembers.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").withHeader("X-Guest-ID", str).appendPath("orchestration").appendPath("guest").appendPath(str).appendPath("party").withParam(HybridConstant.SBP_CATEGORY_CODE, str2).withParam("show-order-vids", "true").withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public LockOffer lockOffer(String str, String str2) throws IOException {
        Preconditions.checkNotNull(str, "offerId cannot be null!");
        Preconditions.checkState(!str.isEmpty(), "offerId cannot be empty!");
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        gsonDecoder.getBuilder().registerTypeAdapter(Date.class, new DateDeserializer(this.time));
        return DLRLockOfferResponse.transform((DLRLockOfferResponse) this.oAuthApiClient.post(this.environment.getFastPassServiceUrl(), DLRLockOfferResponse.class).withGuestAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache, max-age=0").withHeader("X-Guest-ID", str2).appendPath("orchestration").appendPath("inventory").appendPath(str).withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).acceptsJson().setJsonContentType().execute().getPayload());
    }

    @Override // com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient
    public DLRFastPassTimeAndExperienceOffersWithConflicts refreshAttractionOffer(List<String> list, String str, String str2, String str3, String str4, String str5) throws IOException {
        Preconditions.checkNotNull(list, "guestXids cannot be null!");
        Preconditions.checkState(!list.isEmpty(), "guestXids cannot be empty!");
        Preconditions.checkNotNull(str2, "startDate cannot be null!");
        String str6 = String.format("park/%s/%s/offers;guest-xids=%s", str, str2, Joiner.on(',').join(list));
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        gsonDecoder.getBuilder().registerTypeAdapter(Date.class, new DLRFastPassDateDeserializer(this.time));
        return transformAllPartyMembersResponse((DLRFastPassTimeAndExperienceOffers) this.oAuthApiClient.post(this.environment.getFastPassServiceUrl(), DLRFastPassTimeAndExperienceOffers.class).withGuestAuthentication().withHeader("X-Guest-ID", str4).appendPath("orchestration").appendEncodedPath(str6).withParam("includeAssets", "false").withParam(HybridConstant.SBP_CATEGORY_CODE, str5).withParam("experienceId", str3).withResponseDecoder(gsonDecoder).withConnectionTimeout(15000).withReadTimeout(15000).acceptsJson().setJsonContentType().execute().getPayload());
    }

    protected DLRFastPassTimeAndExperienceOffersWithConflicts transformAllPartyMembersResponse(DLRFastPassTimeAndExperienceOffers dLRFastPassTimeAndExperienceOffers) throws IOException {
        HashMap map = new HashMap();
        if (dLRFastPassTimeAndExperienceOffers.getUnavailableExperiences() != null && dLRFastPassTimeAndExperienceOffers.getUnavailableExperiences().size() > 0) {
            dLRFastPassTimeAndExperienceOffers.getExperienceGroups().add(new DLRFastPassExperienceGroup("4", dLRFastPassTimeAndExperienceOffers.getUnavailableExperiences()));
        }
        if (dLRFastPassTimeAndExperienceOffers.getExperienceGroups() != null) {
            for (DLRFastPassExperienceGroup dLRFastPassExperienceGroup : dLRFastPassTimeAndExperienceOffers.getExperienceGroups()) {
                map.put(dLRFastPassExperienceGroup.getId(), transformExperiencesOffersResponse(dLRFastPassExperienceGroup.getExperiences()));
            }
        }
        DLRFastPassTimeAndExperienceOffersWithConflicts dLRFastPassTimeAndExperienceOffersWithConflicts = new DLRFastPassTimeAndExperienceOffersWithConflicts(dLRFastPassTimeAndExperienceOffers.getRequestId(), map, null);
        dLRFastPassTimeAndExperienceOffersWithConflicts.setOriginalData(dLRFastPassTimeAndExperienceOffers);
        return dLRFastPassTimeAndExperienceOffersWithConflicts;
    }
}
