package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.StringktKt;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeParams;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodingEnvironment;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0001 B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\n\u0012\u0002\b\u00030\fR\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u00030\fR\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodingApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodingEnvironment;", "selfEncodeEnvironment", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodingEnvironment;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/commons/i18n/a;)V", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "builder", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;", "params", "", "url", "setSelfEncodeInformationParams", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/l$d;", "reservationNumber", "getPath", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodingEligibleAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodingEnvironment;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncodingApiClientImpl implements SelfEncodingApiClient {

    @NotNull
    private static final String API_PATH = "reservation-web-api/v1/reservations/%s/self-encode";

    @NotNull
    private static final String BANNER_INFO_PARAM = "bannerInfo";

    @NotNull
    private static final String HEADER_DISNEY_CONTENT_LANG = "x-disney-content-lang";

    @NotNull
    private static final String REQUEST_HEADER_ACCEPT_LANGUAGE = "accept-language";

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
    private static final String STATIC_ENV = "static";

    @NotNull
    private final x client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final SelfEncodingEnvironment selfEncodeEnvironment;

    @Inject
    public SelfEncodingApiClientImpl(@NotNull x xVar, @NotNull SelfEncodingEnvironment selfEncodingEnvironment, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(selfEncodingEnvironment, "selfEncodeEnvironment");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = xVar;
        this.selfEncodeEnvironment = selfEncodingEnvironment;
        this.profileUserInfoManager = profileUserInfoManager;
        this.disneyLocale = aVar;
    }

    private final String getPath(String reservationNumber) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(API_PATH, Arrays.copyOf(new Object[]{reservationNumber}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final l.d<?> setSelfEncodeInformationParams(l.d<?> builder, SelfEncodeParams params, String url) {
        if (!StringsKt.contains$default(url, STATIC_ENV, false, 2, (Object) null)) {
            builder.u("resortId", params.getFacilityId());
        }
        if (!StringsKt.contains$default(url, STATIC_ENV, false, 2, (Object) null) && params.getBannerInfo()) {
            builder.u(BANNER_INFO_PARAM, String.valueOf(params.getBannerInfo()));
        }
        return builder;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingApiClient
    @NotNull
    public w0<SelfEncodeEligibleResponse> selfEncodingEligibleAsync(@NotNull SelfEncodeParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        h.a aVar = new h.a();
        String selfEncodingUrl = this.selfEncodeEnvironment.getSelfEncodingUrl();
        l.d<?> dVarY = x.a.d(this.client.c(selfEncodingUrl, SelfEncodeEligibleResponse.class), null, 1, null).f(getPath(params.getReservationId())).t(REQUEST_HEADER_USERNAME, this.profileUserInfoManager.getEmail()).t("x-disney-ui", REQUEST_HEADER_UI_VALUE).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_MSG_ID, StringktKt.generateMessageId()).t(REQUEST_HEADER_ACCEPT_LANGUAGE, this.disneyLocale.d()).t("x-disney-content-lang", this.disneyLocale.d()).m().d().y(aVar);
        Intrinsics.checkNotNull(dVarY);
        setSelfEncodeInformationParams(dVarY, params, selfEncodingUrl);
        return z.a(dVarY.i().c());
    }
}
