package com.disney.wdpro.eservices_ui.commons.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.CheckoutEnvironment;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutError;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.StringktKt;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/service/CheckoutApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/commons/data/service/CheckoutApiClient;", "Lcom/disney/wdpro/httpclient/x;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/CheckoutEnvironment;", "environment", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/commons/business/CheckoutEnvironment;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/commons/i18n/a;)V", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "getPath", "(Ljava/lang/String;)Ljava/lang/String;", CheckoutApiClientImpl.RESORT_ID_PARAM, CheckoutApiClientImpl.SCREEN_TITLE_PARAM, "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "fetchCheckoutDetailsAsync", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "", "updateCheckoutAsync", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/commons/business/CheckoutEnvironment;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutApiClientImpl implements CheckoutApiClient {

    @NotNull
    private static final String API_PATH = "%s/checkout";

    @NotNull
    private static final String CHECKOUT_SOURCE_PROCESS_PARAM = "checkOutSourceProcess";

    @NotNull
    private static final String CHECKOUT_SOURCE_PROCESS_VALUE = "MDXCheckOut";

    @NotNull
    private static final String REQUEST_HEADER_CONTENT_LANG = "accept-language";

    @NotNull
    private static final String REQUEST_HEADER_CONTENT_LANG_VAL = "en-us";

    @NotNull
    private static final String REQUEST_HEADER_MSG_ID = "x-disney-message-id";

    @NotNull
    private static final String REQUEST_HEADER_TIMESTAMP = "x-disney-request-timestamp";

    @NotNull
    private static final String REQUEST_HEADER_UI = "x-disney-ui";

    @NotNull
    private static final String REQUEST_HEADER_UI_VALUE = "app";

    @NotNull
    private static final String REQUEST_HEADER_USERNAME = "x-disney-user-name";

    @NotNull
    private static final String RESORT_ID_PARAM = "resortId";

    @NotNull
    private static final String SCREEN_TITLE_PARAM = "screenTitle";

    @NotNull
    private final x client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final CheckoutEnvironment environment;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public CheckoutApiClientImpl(@NotNull x xVar, @NotNull CheckoutEnvironment checkoutEnvironment, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(xVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(checkoutEnvironment, "environment");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = xVar;
        this.environment = checkoutEnvironment;
        this.profileUserInfoManager = profileUserInfoManager;
        this.disneyLocale = aVar;
    }

    private final String getPath(String reservationNumber) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(API_PATH, Arrays.copyOf(new Object[]{reservationNumber}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient
    @NotNull
    public w0<CheckoutDetails> fetchCheckoutDetailsAsync(@NotNull String reservationNumber, @NotNull String resortId, @NotNull String screenTitle) throws IOException {
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(resortId, RESORT_ID_PARAM);
        Intrinsics.checkNotNullParameter(screenTitle, SCREEN_TITLE_PARAM);
        return z.a(x.a.d(this.client.c(this.environment.getCheckoutApiUrl(), CheckoutDetails.class), (List) null, 1, (Object) null).f(getPath(reservationNumber)).t(REQUEST_HEADER_USERNAME, this.profileUserInfoManager.getEmail()).t("x-disney-ui", REQUEST_HEADER_UI_VALUE).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_MSG_ID, StringktKt.generateMessageId()).t(REQUEST_HEADER_CONTENT_LANG, REQUEST_HEADER_CONTENT_LANG_VAL).u(RESORT_ID_PARAM, resortId).u(SCREEN_TITLE_PARAM, screenTitle).t(ResortCardsApiClientImpl.HEADER_CONTENT_LANG, this.disneyLocale.d()).m().d().y(new h.a()).r(CheckoutError.class).i().c());
    }

    @Override // com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient
    @NotNull
    public w0<Integer> updateCheckoutAsync(@NotNull String reservationNumber, @NotNull String resortId) {
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(resortId, RESORT_ID_PARAM);
        return z.a(Integer.valueOf(x.a.d(this.client.e(this.environment.getCheckoutApiUrl(), CheckoutDetails.class), (List) null, 1, (Object) null).f(getPath(reservationNumber)).t(REQUEST_HEADER_USERNAME, this.profileUserInfoManager.getEmail()).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_MSG_ID, StringktKt.generateMessageId()).t(REQUEST_HEADER_CONTENT_LANG, REQUEST_HEADER_CONTENT_LANG_VAL).t("x-disney-ui", REQUEST_HEADER_UI_VALUE).u(RESORT_ID_PARAM, resortId).u(CHECKOUT_SOURCE_PROCESS_PARAM, CHECKOUT_SOURCE_PROCESS_VALUE).t(ResortCardsApiClientImpl.HEADER_CONTENT_LANG, this.disneyLocale.d()).m().d().y(new h.a()).r(CheckoutError.class).i().d()));
    }
}
