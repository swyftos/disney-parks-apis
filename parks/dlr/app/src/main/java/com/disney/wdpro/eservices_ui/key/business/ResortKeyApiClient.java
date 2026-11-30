package com.disney.wdpro.eservices_ui.key.business;

import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.DeviceStatusResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.disney.wdpro.httpclient.f0;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "", "", "deviceModel", "applicationName", "deviceManufactureName", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "getInvitationCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "Lcom/disney/wdpro/httpclient/f0;", "deleteDeviceEndpoint", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "detail", "sendFirstTap", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "getDeviceStatus", "()Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "deviceStatus", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortKeyApiClient {
    @Nullable
    f0<?> deleteDeviceEndpoint() throws IOException;

    @Nullable
    DeviceStatusResponse getDeviceStatus() throws Exception;

    @Nullable
    DeviceRegistrationResponse getInvitationCode(@Nullable String deviceModel, @Nullable String applicationName, @Nullable String deviceManufactureName) throws Exception;

    @Nullable
    f0<?> sendFirstTap(@Nullable FirstTapInfo detail) throws Exception;
}
