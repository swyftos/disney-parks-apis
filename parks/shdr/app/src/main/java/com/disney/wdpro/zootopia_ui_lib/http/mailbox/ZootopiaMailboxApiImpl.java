package com.disney.wdpro.zootopia_ui_lib.http.mailbox;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaConstants;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiPathConstant;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaDeleteMessageResponse;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailboxListResponse;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMessageMarkReadResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApiImpl;", "Lcom/disney/wdpro/zootopia_ui_lib/http/mailbox/ZootopiaMailboxApi;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "getOAuthApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setOAuthApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "getEnvironment", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "requestMailboxList", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailboxListResponse;", "messageType", "", "pageIndex", "", "deleteMessage", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaDeleteMessageResponse;", "messageId", "markMessageRead", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMessageMarkReadResponse;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaMailboxApiImpl implements ZootopiaMailboxApi {
    private ZootopiaEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    public ZootopiaMailboxApiImpl(OAuthApiClient oAuthApiClient, ZootopiaEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi
    public ZootopiaDeleteMessageResponse deleteMessage(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Object payload = this.oAuthApiClient.delete(this.environment.getAppServiceBaseUrl() + "/unified-messaging-platform/api/v2/guest/zootopia/messages", ZootopiaDeleteMessageResponse.class).withGuestAuthentication().withHeader(ZootopiaConstants.KEY_ZOOTOPIA_APP_ID, ZootopiaConstants.VALUE_ZOOTOPIA_APP_ID).appendPath(messageId).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaDeleteMessageResponse) payload;
    }

    public final ZootopiaEnvironment getEnvironment() {
        return this.environment;
    }

    public final OAuthApiClient getOAuthApiClient() {
        return this.oAuthApiClient;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi
    public ZootopiaMessageMarkReadResponse markMessageRead(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Object payload = this.oAuthApiClient.put(this.environment.getAppServiceBaseUrl() + ZootopiaApiPathConstant.PATH_MAILBOX_MARK_READ, ZootopiaMessageMarkReadResponse.class).withGuestAuthentication().withHeader(ZootopiaConstants.KEY_ZOOTOPIA_APP_ID, ZootopiaConstants.VALUE_ZOOTOPIA_APP_ID).appendPath(messageId).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaMessageMarkReadResponse) payload;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi
    public ZootopiaMailboxListResponse requestMailboxList(String messageType, int pageIndex) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Object payload = this.oAuthApiClient.get(this.environment.getAppServiceBaseUrl() + "/unified-messaging-platform/api/v2/guest/zootopia/messages", ZootopiaMailboxListResponse.class).withGuestAuthentication().withHeader(ZootopiaConstants.KEY_ZOOTOPIA_APP_ID, ZootopiaConstants.VALUE_ZOOTOPIA_APP_ID).appendPath(messageType).appendPath(String.valueOf(pageIndex)).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaMailboxListResponse) payload;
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
