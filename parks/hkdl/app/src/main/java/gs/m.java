package gs;

import com.disney.wdpro.facility.dto.HubPreferencesResponseDTO;
import com.disney.wdpro.facility.dto.PreferenceGuestResponseDTO;
import com.disney.wdpro.facility.dto.request.PreferenceRequestBody;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class m {
    private AuthenticationManager authenticatorManager;
    private FacilityEnvironment facilityEnvironment;
    private y httpApiClient;

    @Inject
    public m(FacilityEnvironment facilityEnvironment, y yVar, AuthenticationManager authenticationManager) {
        this.httpApiClient = yVar;
        this.authenticatorManager = authenticationManager;
        this.facilityEnvironment = facilityEnvironment;
    }

    public f0<PreferenceGuestResponseDTO> a() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), PreferenceGuestResponseDTO.class).b().f("guest/swid").g(this.authenticatorManager.getUserSwid()).f("selection").m().d().i();
    }

    public f0<HubPreferencesResponseDTO> b() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f("guest/swid").g(this.authenticatorManager.getUserSwid()).f("selection").m().d().i();
    }

    public f0<HubPreferencesResponseDTO> c(PreferenceRequestBody preferenceRequestBody) throws IOException {
        return this.httpApiClient.e(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f("guest/swid").g(this.authenticatorManager.getUserSwid()).f("selection").m().p(preferenceRequestBody).d().i();
    }
}
