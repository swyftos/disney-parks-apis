package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodingStatusRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.ErrorResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/impl/SelfEncodeApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodeApiClient;", "Lcom/disney/wdpro/httpclient/x;", "client", "Ly70/a;", "selfEncodeEnvironment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/x;Ly70/a;Lcom/disney/wdpro/commons/i18n/a;)V", "", "generateTransactionId", "()Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;", "trackRequest", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "trackAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;", "encodingStatusRequest", "", "encodeStatusAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;)Lkotlinx/coroutines/w0;", "generateMessageId", "Lcom/disney/wdpro/httpclient/x;", "Ly70/a;", "Lcom/disney/wdpro/commons/i18n/a;", "transactionId", "Ljava/lang/String;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class SelfEncodeApiClientImpl implements SelfEncodeApiClient {

    @NotNull
    private static final String API_PATH = "guest-experience-media/self-encode/track";
    private static final char CHAR_ONE = '1';
    private static final char CHAR_ZERO = '0';

    @NotNull
    private static final String ENCODE_API_PATH = "guest-experience-media/media/encoding-status";
    private static final int FIRST_DIGIT = 0;
    private static final int FIRST_RANDOM_BOUND = 9;

    @NotNull
    private static final String HEADER_DISNEY_CONTENT_LANG = "x-disney-content-lang";
    private static final int MESSAGE_ID_LENGTH = 11;
    private static final int RANDOM_BOUND = 10;

    @NotNull
    private static final String REQUEST_HEADER_ACCEPT_LANGUAGE = "accept-language";

    @NotNull
    private static final String REQUEST_HEADER_APP = "x-disney-ui";

    @NotNull
    private static final String REQUEST_HEADER_APP_VAL = "android-app";

    @NotNull
    private static final String REQUEST_HEADER_MSG_ID = "x-disney-message-id";

    @NotNull
    private static final String REQUEST_HEADER_TIMESTAMP = "x-disney-request-timestamp";

    @NotNull
    private static final String REQUEST_HEADER_TRANSACTION = "x-disney-se-transaction-id";

    @NotNull
    private static final String REQUEST_HEADER_USER_NAME = "x-disney-user-name";

    @NotNull
    private static final String REQUEST_USER_NAME = "encodeapp";

    @NotNull
    private final x client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final y70.a selfEncodeEnvironment;

    @Nullable
    private String transactionId;

    @Inject
    public SelfEncodeApiClientImpl(@NotNull x xVar, @NotNull y70.a aVar, @NotNull a aVar2) {
        Intrinsics.checkNotNullParameter(xVar, "client");
        Intrinsics.checkNotNullParameter(aVar, "selfEncodeEnvironment");
        Intrinsics.checkNotNullParameter(aVar2, "disneyLocale");
        this.client = xVar;
        this.selfEncodeEnvironment = aVar;
        this.disneyLocale = aVar2;
    }

    private final String generateTransactionId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.transactionId = upperCase;
        return upperCase;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient
    @NotNull
    public w0<Integer> encodeStatusAsync(@NotNull EncodingStatusRequest encodingStatusRequest) {
        Intrinsics.checkNotNullParameter(encodingStatusRequest, "encodingStatusRequest");
        h.a aVar = new h.a();
        Gson gsonCreate = new j.b().b().serializeNulls().create();
        String json = gsonCreate == null ? gsonCreate.toJson(encodingStatusRequest) : GsonInstrumentation.toJson(gsonCreate, encodingStatusRequest);
        l.d dVarT = x.a.d(this.client.d(this.selfEncodeEnvironment.c(), TrackResponse.class), null, 1, null).f(ENCODE_API_PATH).t(REQUEST_HEADER_USER_NAME, REQUEST_USER_NAME).t(REQUEST_HEADER_MSG_ID, generateMessageId());
        String strGenerateTransactionId = this.transactionId;
        if (strGenerateTransactionId == null) {
            strGenerateTransactionId = generateTransactionId();
        }
        return z.a(Integer.valueOf(dVarT.t(REQUEST_HEADER_TRANSACTION, strGenerateTransactionId).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_ACCEPT_LANGUAGE, this.disneyLocale.d()).t("x-disney-content-lang", this.disneyLocale.d()).t("x-disney-ui", REQUEST_HEADER_APP_VAL).m().p("[" + json + "]").d().y(aVar).r(ErrorResponse.class).i().d()));
    }

    @NotNull
    public final String generateMessageId() {
        Random random = new Random();
        char[] cArr = new char[MESSAGE_ID_LENGTH];
        cArr[0] = (char) (random.nextInt(9) + 49);
        for (int i = 1; i < MESSAGE_ID_LENGTH; i++) {
            cArr[i] = (char) (random.nextInt(10) + 48);
        }
        return new String(cArr);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodeApiClient
    @NotNull
    public w0<TrackResponse> trackAsync(@NotNull TrackRequest trackRequest) {
        Intrinsics.checkNotNullParameter(trackRequest, "trackRequest");
        h.a aVar = new h.a();
        Gson gsonCreate = new j.b().b().serializeNulls().create();
        return z.a(x.a.d(this.client.d(this.selfEncodeEnvironment.c(), TrackResponse.class), null, 1, null).f(API_PATH).t(REQUEST_HEADER_USER_NAME, REQUEST_USER_NAME).t(REQUEST_HEADER_MSG_ID, generateMessageId()).t(REQUEST_HEADER_TRANSACTION, generateTransactionId()).t(REQUEST_HEADER_TIMESTAMP, String.valueOf(System.currentTimeMillis())).t(REQUEST_HEADER_ACCEPT_LANGUAGE, this.disneyLocale.d()).t("x-disney-content-lang", this.disneyLocale.d()).t("x-disney-ui", REQUEST_HEADER_APP_VAL).m().d().p(gsonCreate == null ? gsonCreate.toJson(trackRequest) : GsonInstrumentation.toJson(gsonCreate, trackRequest)).y(aVar).r(ErrorResponse.class).i().c());
    }
}
