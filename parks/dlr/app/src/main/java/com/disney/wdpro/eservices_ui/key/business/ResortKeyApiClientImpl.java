package com.disney.wdpro.eservices_ui.key.business;

import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationDetails;
import com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.DeviceStatusResponse;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.StringUtils;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.business.DestinationCode;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 ;2\u00020\u0001:\u0001;B9\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u0011H\u0012¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u0011H\u0012¢\u0006\u0004\b\u0015\u0010\u0014J-\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u00030\u0010R\u00020\u0011H\u0012¢\u0006\u0004\b\u001d\u0010\u0014J-\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u0006\u0012\u0002\b\u00030!H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u0006\u0012\u0002\b\u00030!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160.8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160.8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00106\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyApiClient;", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/key/utils/StringUtils;", "stringUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;", "deviceUtils", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyEnvironment;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/key/utils/StringUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;)V", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "builder", "setUnregisterParams", "(Lcom/disney/wdpro/httpclient/l$d;)Lcom/disney/wdpro/httpclient/l$d;", "setDeviceInformationParams", "", "deviceModel", "applicationName", "deviceManufactureName", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails;", "createDeviceRegistrationDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails;", "setHeaders", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "getInvitationCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "Lcom/disney/wdpro/httpclient/f0;", "deleteDeviceEndpoint", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;", "detail", "sendFirstTap", "(Lcom/disney/wdpro/eservices_ui/key/dto/status/FirstTapInfo;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/eservices_ui/key/business/ResortKeyEnvironment;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/key/utils/StringUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/key/utils/DeviceUtils;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "", "getOwnerSwid", "()Ljava/util/List;", "ownerSwid", "getDeviceTokens", "deviceTokens", "getDeviceStatusEndPoint", "()Ljava/lang/String;", "deviceStatusEndPoint", "Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "getDeviceStatus", "()Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "deviceStatus", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public class ResortKeyApiClientImpl implements ResortKeyApiClient {

    @NotNull
    private static final String DEVICE_STATUS_ENDPOINT_DLR = "status/";

    @NotNull
    private static final String DEVICE_STATUS_ENDPOINT_WDW = "activate-device/status/";

    @NotNull
    private static final String FIRST_TAP_ENDPOINT = "first-tap/";

    @NotNull
    private static final String OPERATION_TYPE_UNREGISTER = "unregister";

    @NotNull
    private static final String PARAM_DEVICE_ID_TYPE = "deviceIdType";

    @NotNull
    private static final String PARAM_DEVICE_ID_VALUE = "deviceIdValue";

    @NotNull
    private static final String PARAM_DEVICE_TYPE_VALUE = "DEVICE_TOKEN";

    @NotNull
    private static final String PARAM_OPERATION_TYPE = "operationType";

    @NotNull
    private static final String PARAM_OWNER_ID_TYPE = "ownerIdType";

    @NotNull
    private static final String PARAM_OWNER_ID_TYPE_VALUE = "SWID";

    @NotNull
    private static final String PARAM_OWNER_ID_VALUE = "ownerIdValue";

    @NotNull
    private static final String REGISTER_DEVICE_ENDPOINT = "register-device";

    @NotNull
    private static final String REQUEST_HEADER_CLIENT_ORIGIN = "x-client-origin-id";

    @NotNull
    private static final String REQUEST_HEADER_MESSAGE_ID = "x-message-id";

    @NotNull
    private static final String REQUEST_HEADER_TIMESTAMP = "x-request-timestamp";

    @NotNull
    private static final String REQUEST_HEADER_USERNAME = "x-user-name";

    @NotNull
    private static final String TEST = "test";

    @NotNull
    private final y client;

    @NotNull
    private final DeviceUtils deviceUtils;

    @NotNull
    private final ResortKeyEnvironment environment;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final ResortConfiguration resortConfiguration;

    @NotNull
    private final StringUtils stringUtils;

    @Inject
    public ResortKeyApiClientImpl(@NotNull ResortKeyEnvironment resortKeyEnvironment, @NotNull y yVar, @NotNull StringUtils stringUtils, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull DeviceUtils deviceUtils, @NotNull ResortConfiguration resortConfiguration) {
        Intrinsics.checkNotNullParameter(resortKeyEnvironment, "environment");
        Intrinsics.checkNotNullParameter(yVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(stringUtils, "stringUtils");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(deviceUtils, "deviceUtils");
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        this.environment = resortKeyEnvironment;
        this.client = yVar;
        this.stringUtils = stringUtils;
        this.profileUserInfoManager = profileUserInfoManager;
        this.deviceUtils = deviceUtils;
        this.resortConfiguration = resortConfiguration;
    }

    private DeviceRegistrationDetails createDeviceRegistrationDetails(String deviceModel, String applicationName, String deviceManufactureName) {
        return new DeviceRegistrationDetails.Builder(applicationName).setOwnerReferences(getOwnerSwid()).setDeviceInfo(getDeviceTokens(), deviceModel, DeviceUtils.getSystemVersion(), deviceManufactureName).build();
    }

    private List<String> getDeviceTokens() {
        return CollectionsKt.listOf(this.deviceUtils.getDeviceId());
    }

    private List<String> getOwnerSwid() {
        return CollectionsKt.listOf(this.profileUserInfoManager.getSwid());
    }

    private l.d<?> setDeviceInformationParams(l.d<?> builder) {
        l.d<?> dVarU = builder.u(PARAM_DEVICE_ID_TYPE, "DEVICE_TOKEN").u(PARAM_DEVICE_ID_VALUE, this.deviceUtils.getDeviceId()).u(PARAM_OWNER_ID_TYPE, "SWID").u(PARAM_OWNER_ID_VALUE, this.profileUserInfoManager.getSwid());
        Intrinsics.checkNotNullExpressionValue(dVarU, "withParam(...)");
        return dVarU;
    }

    private l.d<?> setHeaders(l.d<?> builder) {
        l.d<?> dVarT = builder.t(REQUEST_HEADER_CLIENT_ORIGIN, TEST).t(REQUEST_HEADER_MESSAGE_ID, this.stringUtils.generateMessageId()).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_USERNAME, this.profileUserInfoManager.getEmail());
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        return dVarT;
    }

    private l.d<?> setUnregisterParams(l.d<?> builder) {
        l.d<?> dVarU = setDeviceInformationParams(builder).u(PARAM_OPERATION_TYPE, OPERATION_TYPE_UNREGISTER);
        Intrinsics.checkNotNullExpressionValue(dVarU, "withParam(...)");
        return dVarU;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient
    @NotNull
    public f0<?> deleteDeviceEndpoint() throws IOException {
        l.d<?> dVarD = y.a.d(this.client.b(this.environment.getResortKeyServiceBaseUrl(), JSONObject.class), (List) null, 1, (Object) null).f(REGISTER_DEVICE_ENDPOINT).m().d();
        Intrinsics.checkNotNullExpressionValue(dVarD, "acceptsJson(...)");
        setHeaders(dVarD);
        setUnregisterParams(dVarD);
        f0<?> f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient
    @NotNull
    public DeviceStatusResponse getDeviceStatus() throws Exception {
        l.d<?> dVarY = y.a.d(this.client.c(this.environment.getResortKeyServiceBaseUrl(), DeviceStatusResponse.class), (List) null, 1, (Object) null).f(getDeviceStatusEndPoint()).m().d().y(new h.a());
        Intrinsics.checkNotNullExpressionValue(dVarY, "withResponseDecoder(...)");
        setDeviceInformationParams(dVarY);
        setHeaders(dVarY);
        Object objC = dVarY.i().c();
        Intrinsics.checkNotNull(objC, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.key.dto.status.DeviceStatusResponse");
        return (DeviceStatusResponse) objC;
    }

    @NotNull
    public String getDeviceStatusEndPoint() {
        String destinationCode = DestinationCode.DLR.getDestinationCode();
        DestinationCode destinationCode2 = this.resortConfiguration.getDestinationCode();
        return StringsKt.equals(destinationCode, destinationCode2 != null ? destinationCode2.getDestinationCode() : null, true) ? DEVICE_STATUS_ENDPOINT_DLR : DEVICE_STATUS_ENDPOINT_WDW;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient
    @NotNull
    public DeviceRegistrationResponse getInvitationCode(@Nullable String deviceModel, @Nullable String applicationName, @Nullable String deviceManufactureName) throws Exception {
        Gson gsonCreate = new j.b().b().create();
        DeviceRegistrationDetails deviceRegistrationDetailsCreateDeviceRegistrationDetails = createDeviceRegistrationDetails(deviceModel, applicationName, deviceManufactureName);
        l.d<?> dVarY = y.a.d(this.client.d(this.environment.getResortKeyServiceBaseUrl(), DeviceRegistrationResponse.class), (List) null, 1, (Object) null).f(REGISTER_DEVICE_ENDPOINT).p(gsonCreate == null ? gsonCreate.toJson(deviceRegistrationDetailsCreateDeviceRegistrationDetails) : GsonInstrumentation.toJson(gsonCreate, deviceRegistrationDetailsCreateDeviceRegistrationDetails)).m().d().y(new h.a());
        Intrinsics.checkNotNullExpressionValue(dVarY, "withResponseDecoder(...)");
        setHeaders(dVarY);
        Object objC = dVarY.i().c();
        Intrinsics.checkNotNull(objC, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.key.dto.register.DeviceRegistrationResponse");
        return (DeviceRegistrationResponse) objC;
    }

    @Override // com.disney.wdpro.eservices_ui.key.business.ResortKeyApiClient
    @NotNull
    public f0<?> sendFirstTap(@Nullable FirstTapInfo detail) throws Exception {
        Gson gsonCreate = new j.b().b().create();
        l.d<?> dVarD = y.a.d(this.client.d(this.environment.getResortKeyServiceBaseUrl(), JSONObject.class), (List) null, 1, (Object) null).f(FIRST_TAP_ENDPOINT).p(gsonCreate == null ? gsonCreate.toJson(detail) : GsonInstrumentation.toJson(gsonCreate, detail)).m().d();
        Intrinsics.checkNotNullExpressionValue(dVarD, "acceptsJson(...)");
        setHeaders(dVarD);
        f0<?> f0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
