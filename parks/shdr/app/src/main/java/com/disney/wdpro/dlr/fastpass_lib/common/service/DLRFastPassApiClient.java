package com.disney.wdpro.dlr.fastpass_lib.common.service;

import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassEligibleDates;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffersWithConflicts;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRFastPassBookStatus;
import com.disney.wdpro.fastpassui.model.LockOffer;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.support.models.FastPassParks;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface DLRFastPassApiClient {
    @CacheEvict(regions = {DLRFastPassCacheRegions.DLR_FASTPASS_PARTY})
    void cleanPartyCache();

    DLRFastPassBookStatus getDlrBookStatus(String str, String str2, List<String> list) throws IOException;

    @Cacheable(region = DLRFastPassCacheRegions.DLR_FASTPASS_ELIGIBLE_DATE)
    DLRFastPassEligibleDates getDlrEligibleDates(List<String> list, String str) throws IOException;

    DLRFastPassTimeAndExperienceOffersWithConflicts getDlrExperiencesTimes(List<String> list, String str, String str2, String str3, String str4, String str5, String str6) throws IOException;

    @Cacheable(region = DLRFastPassCacheRegions.DLR_FASTPASS_PARTY)
    DLRFastPassAllPartyMembers getDlrParty(String str, List<FastPassParks> list, String str2) throws JsonParseException, IOException;

    LockOffer lockOffer(String str, String str2) throws IOException;

    DLRFastPassTimeAndExperienceOffersWithConflicts refreshAttractionOffer(List<String> list, String str, String str2, String str3, String str4, String str5) throws IOException;
}
