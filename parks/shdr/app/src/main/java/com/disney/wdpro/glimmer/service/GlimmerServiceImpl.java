package com.disney.wdpro.glimmer.service;

import android.content.Context;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.glimmer.model.GlimmerBaseResponse;
import com.disney.wdpro.glimmer.model.GlimmerShareResponse;
import com.disney.wdpro.glimmer.model.IntroVideoResponse;
import com.disney.wdpro.glimmer.model.UserStartStatusResponse;
import com.disney.wdpro.glimmer.ui.binding.model.GlimmerTicketListResponse;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;
import com.google.common.net.HttpHeaders;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerServiceImpl implements GlimmerService {
    public static final Companion Companion = new Companion(null);
    private final GlimmerEnvironment environment;
    private final OAuthApiClient oAuthApiClient;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public GlimmerServiceImpl(OAuthApiClient oAuthApiClient, GlimmerEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object bindTicket(String str, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.BindTicketEvent bindTicketEvent = new GlimmerService.BindTicketEvent();
        try {
            Object payload = this.oAuthApiClient.post(this.environment.getZBaseV1Service(), GlimmerBaseResponse.class).withGuestAuthentication().appendEncodedPath("glimmer/ticket-bind/bind").withBody(MapsKt.mapOf(TuplesKt.to(FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, str))).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.glimmer.model.GlimmerBaseResponse<kotlin.Boolean?>");
            bindTicketEvent.setResult((GlimmerBaseResponse) payload);
        } catch (Exception e) {
            bindTicketEvent.setResult(false);
            e.printStackTrace();
        }
        safeContinuation.resumeWith(Result.m3346constructorimpl(bindTicketEvent));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object getIntroVideoInfo(Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.IntroVideoResponseEvent introVideoResponseEvent = new GlimmerService.IntroVideoResponseEvent();
        try {
            Object payload = this.oAuthApiClient.get(this.environment.getZBaseV1Service(), IntroVideoResponse.class).withPublicAuthentication().appendEncodedPath("glimmer/intro-video").acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            introVideoResponseEvent.setResult((IntroVideoResponse) payload);
        } catch (Exception e) {
            introVideoResponseEvent.setResult(false);
            e.printStackTrace();
        }
        safeContinuation.resumeWith(Result.m3346constructorimpl(introVideoResponseEvent));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object getUserStarStatus(Context context, final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.UserStarStatusEvent userStarStatusEvent = new GlimmerService.UserStarStatusEvent();
        String appLanguage = LanguageChangeManager.INSTANCE.getAppLanguage(context);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.post(this.environment.getZBaseV1Service(), UserStartStatusResponse.class).withGuestAuthentication().appendEncodedPath("glimmer/user/state").withHeader(HttpHeaders.ACCEPT_LANGUAGE, appLanguage).withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.glimmer.service.GlimmerServiceImpl$getUserStarStatus$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int i) {
                    return i == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            UserStartStatusResponse userStartStatusResponse = (UserStartStatusResponse) payload;
            if (!ref$BooleanRef.element) {
                userStarStatusEvent.setResult(userStartStatusResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userStarStatusEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                userStarStatusEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userStarStatusEvent));
            }
            e.printStackTrace();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object getUserTicketList(final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.UserTicketListEvent userTicketListEvent = new GlimmerService.UserTicketListEvent();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.get(this.environment.getZBaseV1Service(), GlimmerTicketListResponse.class).withGuestAuthentication().withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.glimmer.service.GlimmerServiceImpl$getUserTicketList$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int i) {
                    return i == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).appendEncodedPath("glimmer/ticket-bind/list").acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            GlimmerTicketListResponse glimmerTicketListResponse = (GlimmerTicketListResponse) payload;
            if (!ref$BooleanRef.element) {
                userTicketListEvent.setResult(glimmerTicketListResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userTicketListEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                userTicketListEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userTicketListEvent));
            }
            e.printStackTrace();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object shareGlimmerUser(final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.UserShareEvent userShareEvent = new GlimmerService.UserShareEvent();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.post(this.environment.getZBaseV1Service(), GlimmerBaseResponse.class).withGuestAuthentication().withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.glimmer.service.GlimmerServiceImpl$shareGlimmerUser$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int i) {
                    return i == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).appendEncodedPath("glimmer/share").acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.disney.wdpro.glimmer.model.GlimmerBaseResponse<kotlin.Boolean?>");
            GlimmerBaseResponse glimmerBaseResponse = (GlimmerBaseResponse) payload;
            if (!ref$BooleanRef.element) {
                userShareEvent.setResult(glimmerBaseResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userShareEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                userShareEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userShareEvent));
            }
            e.printStackTrace();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.glimmer.service.GlimmerService
    public Object sharePosterData(String str, final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        GlimmerService.UserSharaPostEvent userSharaPostEvent = new GlimmerService.UserSharaPostEvent();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.get(this.environment.getZBaseV1Service(), GlimmerShareResponse.class).withGuestAuthentication().withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.glimmer.service.GlimmerServiceImpl$sharePosterData$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int i) {
                    return i == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).appendEncodedPath("glimmer/share/poster").acceptsJson().withParam("type", "IMAGE").withParam("scene", str).withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            GlimmerShareResponse glimmerShareResponse = (GlimmerShareResponse) payload;
            if (!ref$BooleanRef.element) {
                userSharaPostEvent.setResult(glimmerShareResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userSharaPostEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                userSharaPostEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(userSharaPostEvent));
            }
            e.printStackTrace();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
