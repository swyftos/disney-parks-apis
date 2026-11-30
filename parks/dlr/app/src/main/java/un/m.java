package un;

import com.disney.wdpro.facility.dto.HubPreferencesResponseDTO;
import com.disney.wdpro.facility.dto.PreferenceGuestResponseDTO;
import com.disney.wdpro.facility.dto.request.PreferenceRequestBody;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class m {
    private static final String GUEST_PATH = "guest/swid";
    private static final String SELECTION_PATH = "selection";
    private com.disney.wdpro.httpclient.authentication.f authenticatorManager;
    private FacilityEnvironment facilityEnvironment;
    private y httpApiClient;

    @Inject
    public m(FacilityEnvironment facilityEnvironment, y yVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        this.httpApiClient = yVar;
        this.authenticatorManager = fVar;
        this.facilityEnvironment = facilityEnvironment;
    }

    public f0<PreferenceGuestResponseDTO> a() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), PreferenceGuestResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().d().i();
    }

    public f0<HubPreferencesResponseDTO> b() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().d().i();
    }

    public f0<Void> c(PreferenceRequestBody preferenceRequestBody) throws IOException {
        return this.httpApiClient.e(this.facilityEnvironment.getPreferenceUrl(), Void.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().p(preferenceRequestBody).d().i();
    }

    public f0<HubPreferencesResponseDTO> d(PreferenceRequestBody preferenceRequestBody) throws IOException {
        return this.httpApiClient.e(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().p(preferenceRequestBody).d().i();
    }
}
