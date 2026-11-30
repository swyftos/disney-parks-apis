package com.disney.wdpro.commons.incognitomode;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.google.common.collect.Maps;
import com.google.common.net.HttpHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClientImpl;", "Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClient;", "environment", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "<init>", "(Lcom/disney/wdpro/commons/CommonsEnvironment;Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "postAppIncognitoModeStatisticsUrl", "", UIProperty.action, "", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IncognitoModeApiClientImpl implements IncognitoModeApiClient {
    public static final String FIRST_POPUP_BTN_AGREE = "first_popup_btn_agree";
    public static final String FIRST_POPUP_BTN_REJECT = "first_popup_btn_reject";
    public static final String SECOND_POPUP_BTN_AGREE = "second_popup_btn_agree";
    public static final String SECOND_POPUP_BTN_REJECT = "second_popup_btn_reject";
    private final CommonsEnvironment environment;
    private final OAuthApiClient oAuthApiClient;
    private static final String KEY_ACTION = UIProperty.action;

    @Inject
    public IncognitoModeApiClientImpl(CommonsEnvironment environment, OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        this.environment = environment;
        this.oAuthApiClient = oAuthApiClient;
    }

    @Override // com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient
    public void postAppIncognitoModeStatisticsUrl(String action) throws IOException {
        Intrinsics.checkNotNullParameter(action, "action");
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        mapNewHashMap.put(KEY_ACTION, action);
        try {
            this.oAuthApiClient.post(this.environment.getServiceBaseUrl(), Void.class).withPublicAuthentication().withHeader(HttpHeaders.CACHE_CONTROL, "no-cache").appendEncodedPath("app-admin-service/api/collect/data").acceptsJson().setJsonContentType().withBody(mapNewHashMap).execute();
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
