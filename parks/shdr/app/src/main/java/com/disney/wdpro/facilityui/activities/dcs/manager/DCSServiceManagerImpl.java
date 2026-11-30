package com.disney.wdpro.facilityui.activities.dcs.manager;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityAccessResponse;
import com.disney.wdpro.facilityui.activities.dcs.response.DCSFacilityResponse;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl;", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManager;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/facility/model/FacilityEnvironment;)V", "disneyConciergeServiceFacilityInfoUrl", "", "fetchDCSFacilityInfo", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityResponseEvent;", FinderDetailMapActivity.EXTRA_KEY_PRODUCT_TYPE_ID, FinderDetailMapActivity.EXTRA_KEY_PACKAGE_ID, "fetchDCSAccessFacility", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityAccessResponseEvent;", "type", UIProperty.action_value, "fetchDCSAccessFacilityNew", "skuValue", RtspHeaders.DATE, "noCache", "preload", "DCSFacilityResponseEvent", "DCSFacilityAccessResponseEvent", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DCSServiceManagerImpl implements DCSServiceManager {
    private final String disneyConciergeServiceFacilityInfoUrl;
    private final FacilityEnvironment environment;
    private final OAuthApiClient oAuthApiClient;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityAccessResponseEvent;", "Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "Lcom/disney/wdpro/facilityui/activities/dcs/response/DCSFacilityAccessResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DCSFacilityAccessResponseEvent extends ResponseEvent<DCSFacilityAccessResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityResponseEvent;", "Lcom/disney/wdpro/profile_ui/manager/ResponseEvent;", "Lcom/disney/wdpro/facilityui/activities/dcs/response/DCSFacilityResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DCSFacilityResponseEvent extends ResponseEvent<DCSFacilityResponse> {
    }

    @Inject
    public DCSServiceManagerImpl(OAuthApiClient oAuthApiClient, FacilityEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
        this.disneyConciergeServiceFacilityInfoUrl = "/lexicon-view-assembler-service";
    }

    @Override // com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager
    public DCSFacilityAccessResponseEvent fetchDCSAccessFacility(String type, String value) throws Exception {
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        String str = (this.environment.getServiceBaseUrl() + this.disneyConciergeServiceFacilityInfoUrl) + "/v2/product-finder/?type=" + type + "&value=" + value;
        DCSFacilityAccessResponseEvent dCSFacilityAccessResponseEvent = new DCSFacilityAccessResponseEvent();
        try {
            dCSFacilityAccessResponseEvent.setResult(this.oAuthApiClient.get(str, DCSFacilityAccessResponse.class).withPublicAuthentication().withResponseDecoder(gsonDecoder).acceptsJson().setJsonContentType().execute());
            return dCSFacilityAccessResponseEvent;
        } catch (IOException e) {
            dCSFacilityAccessResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return dCSFacilityAccessResponseEvent;
        }
    }

    @Override // com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager
    public DCSFacilityAccessResponseEvent fetchDCSAccessFacilityNew(String skuValue, String date) {
        String str = this.environment.getServiceBaseUrl() + "/unified-list-service/dpa/dcs-detail/" + skuValue + "?date=" + date;
        DCSFacilityAccessResponseEvent dCSFacilityAccessResponseEvent = new DCSFacilityAccessResponseEvent();
        try {
            dCSFacilityAccessResponseEvent.setResult(this.oAuthApiClient.get(str, DCSFacilityAccessResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return dCSFacilityAccessResponseEvent;
        } catch (IOException e) {
            dCSFacilityAccessResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return dCSFacilityAccessResponseEvent;
        }
    }

    @Override // com.disney.wdpro.facilityui.activities.dcs.manager.DCSServiceManager
    public DCSFacilityResponseEvent fetchDCSFacilityInfo(String productTypeID, String packageID) throws Exception {
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        String str = (this.environment.getServiceBaseUrl() + this.disneyConciergeServiceFacilityInfoUrl) + "/product-types/" + productTypeID + "?affiliations=STD_GST&destinationId=shdr&storeId=shdr_mobile&groupInfoId=" + packageID;
        DCSFacilityResponseEvent dCSFacilityResponseEvent = new DCSFacilityResponseEvent();
        try {
            dCSFacilityResponseEvent.setResult(this.oAuthApiClient.get(str, DCSFacilityResponse.class).withPublicAuthentication().withResponseDecoder(gsonDecoder).acceptsJson().setJsonContentType().execute());
            return dCSFacilityResponseEvent;
        } catch (IOException e) {
            dCSFacilityResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return dCSFacilityResponseEvent;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public DCSServiceManager noCache() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public DCSServiceManager preload() {
        throw new UnsupportedOperationException();
    }
}
