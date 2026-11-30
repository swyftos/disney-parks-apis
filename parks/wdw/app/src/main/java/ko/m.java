package ko;

import com.disney.wdpro.facility.dto.HubPreferencesResponseDTO;
import com.disney.wdpro.facility.dto.PreferenceGuestResponseDTO;
import com.disney.wdpro.facility.dto.request.PreferenceRequestBody;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static final String GUEST_PATH = "guest/swid";
    private static final String SELECTION_PATH = "selection";
    private AuthenticationManager authenticatorManager;
    private FacilityEnvironment facilityEnvironment;
    private x httpApiClient;

    @Inject
    public m(FacilityEnvironment facilityEnvironment, x xVar, AuthenticationManager authenticationManager) {
        this.httpApiClient = xVar;
        this.authenticatorManager = authenticationManager;
        this.facilityEnvironment = facilityEnvironment;
    }

    public e0<PreferenceGuestResponseDTO> a() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), PreferenceGuestResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().d().i();
    }

    public e0<HubPreferencesResponseDTO> b() throws IOException {
        return this.httpApiClient.c(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().d().i();
    }

    public e0<Void> c(PreferenceRequestBody preferenceRequestBody) throws IOException {
        return this.httpApiClient.e(this.facilityEnvironment.getPreferenceUrl(), Void.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().p(preferenceRequestBody).d().i();
    }

    public e0<HubPreferencesResponseDTO> d(PreferenceRequestBody preferenceRequestBody) throws IOException {
        return this.httpApiClient.e(this.facilityEnvironment.getPreferenceUrl(), HubPreferencesResponseDTO.class).b().f(GUEST_PATH).g(this.authenticatorManager.getUserSwid()).f(SELECTION_PATH).m().p(preferenceRequestBody).d().i();
    }
}
