package com.disney.wdpro.zootopia_ui_lib.http.task;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiPathConstant;
import com.disney.wdpro.zootopia_ui_lib.model.requestparams.ZootopiaReportTaskRequestParams;
import com.disney.wdpro.zootopia_ui_lib.model.task.ZootopiaReportTaskResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApiImpl;", "Lcom/disney/wdpro/zootopia_ui_lib/http/task/ZootopiaTaskApi;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "getOAuthApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setOAuthApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "getEnvironment", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "reportTask", "Lcom/disney/wdpro/zootopia_ui_lib/model/task/ZootopiaReportTaskResponse;", "params", "Lcom/disney/wdpro/zootopia_ui_lib/model/requestparams/ZootopiaReportTaskRequestParams;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaTaskApiImpl implements ZootopiaTaskApi {
    private ZootopiaEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    public ZootopiaTaskApiImpl(OAuthApiClient oAuthApiClient, ZootopiaEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    public final ZootopiaEnvironment getEnvironment() {
        return this.environment;
    }

    public final OAuthApiClient getOAuthApiClient() {
        return this.oAuthApiClient;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApi
    public ZootopiaReportTaskResponse reportTask(ZootopiaReportTaskRequestParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object payload = this.oAuthApiClient.post(this.environment.getAppServiceBaseUrl() + ZootopiaApiPathConstant.PATH_REPORT_TASK, ZootopiaReportTaskResponse.class).withGuestAuthentication().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().withBody(params).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaReportTaskResponse) payload;
    }

    public final void setEnvironment(ZootopiaEnvironment zootopiaEnvironment) {
        Intrinsics.checkNotNullParameter(zootopiaEnvironment, "<set-?>");
        this.environment = zootopiaEnvironment;
    }

    public final void setOAuthApiClient(OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "<set-?>");
        this.oAuthApiClient = oAuthApiClient;
    }
}
