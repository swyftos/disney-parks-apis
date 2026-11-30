package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dto.FacilitySearchResponseDTO;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilitySearchApiClientImpl implements FacilitySearchApiClient {
    private static final String QUERY_PARAM = "q";
    private static final String REGION_PARAM = "region";
    private static final String SEARCH_SEGMENT = "search";
    private static final String SERVICE_PATH = "/explorer-service/public/destinations";
    private FacilityEnvironment environment;
    private FacilityDAO facilityDAO;
    private OAuthApiClient httpApiClient;
    private DisneyLocale locale;

    @Inject
    public FacilitySearchApiClientImpl(OAuthApiClient oAuthApiClient, FacilityDAO facilityDAO, FacilityEnvironment facilityEnvironment, DisneyLocale disneyLocale) {
        this.httpApiClient = (OAuthApiClient) Preconditions.checkNotNull(oAuthApiClient);
        this.environment = (FacilityEnvironment) Preconditions.checkNotNull(facilityEnvironment);
        this.facilityDAO = (FacilityDAO) Preconditions.checkNotNull(facilityDAO);
        this.locale = (DisneyLocale) Preconditions.checkNotNull(disneyLocale);
    }

    @Override // com.disney.wdpro.facility.business.FacilitySearchApiClient
    public List<Facility> distanceLimitBasedSearch(String str, String str2, double d, double d2, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            List<String> results = ((FacilitySearchResponseDTO) this.httpApiClient.get(this.environment.getServiceBaseUrl() + SERVICE_PATH, FacilitySearchResponseDTO.class).withPublicAuthentication().appendEncodedPath(str).appendEncodedPath("search").withParam(QUERY_PARAM, str2).withParam("region", this.locale.getRegion()).acceptsJson().execute().getPayload()).getResults();
            List<Facility> listFindWithIdBasedDistanceLimit = this.facilityDAO.findWithIdBasedDistanceLimit(results, d, d2, i);
            LinkedHashMap linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
            Iterator<String> it = results.iterator();
            while (it.hasNext()) {
                linkedHashMapNewLinkedHashMap.put(it.next(), new ArrayList());
            }
            for (Facility facility : listFindWithIdBasedDistanceLimit) {
                if (facility.getLatitude() != TangramUtils.DEFAULT_ZERO_MARGIN && facility.getLongitude() != TangramUtils.DEFAULT_ZERO_MARGIN) {
                    ((List) linkedHashMapNewLinkedHashMap.get(facility.getAncestorFacility() == null ? facility.getId() : facility.getAncestorFacility())).add(facility);
                }
            }
            Iterator it2 = linkedHashMapNewLinkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.addAll((List) ((Map.Entry) it2.next()).getValue());
            }
            return arrayList;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.disney.wdpro.facility.business.FacilitySearchApiClient
    public List<Facility> search(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            List<String> results = ((FacilitySearchResponseDTO) this.httpApiClient.get(this.environment.getServiceBaseUrl() + SERVICE_PATH, FacilitySearchResponseDTO.class).withPublicAuthentication().appendEncodedPath(str).appendEncodedPath("search").withParam(QUERY_PARAM, str2).withParam("region", this.locale.getRegion()).acceptsJson().execute().getPayload()).getResults();
            List<Facility> listFindWithIdList = this.facilityDAO.findWithIdList(results);
            LinkedHashMap linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
            Iterator<String> it = results.iterator();
            while (it.hasNext()) {
                linkedHashMapNewLinkedHashMap.put(it.next(), new ArrayList());
            }
            for (Facility facility : listFindWithIdList) {
                ((List) linkedHashMapNewLinkedHashMap.get(facility.getAncestorFacility() == null ? facility.getId() : facility.getAncestorFacility())).add(facility);
            }
            Iterator it2 = linkedHashMapNewLinkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.addAll((List) ((Map.Entry) it2.next()).getValue());
            }
            return arrayList;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
