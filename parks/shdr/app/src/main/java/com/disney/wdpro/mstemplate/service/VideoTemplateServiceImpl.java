package com.disney.wdpro.mstemplate.service;

import android.content.Context;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;
import com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipCheckResponse;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipModel;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateUploadResponse;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/VideoTemplateServiceImpl;", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "oAuthApiClient", "Lcom/disney/wdpro/mstemplate/di/VideoTemplateEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/mstemplate/di/VideoTemplateEnvironment;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;", "model", "Lkotlin/Function0;", "", "onIntercept", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateUploadResponseEvent;", "getVideoTemplateUploadResponse", "(Landroid/content/Context;Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", HarmonyConstantsKt.REALLY_SESSION, "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateClipResponseEvent;", "getVideoTemplateClipCheckResponse", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "getOAuthApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "Lcom/disney/wdpro/mstemplate/di/VideoTemplateEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/mstemplate/di/VideoTemplateEnvironment;", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoTemplateServiceImpl implements VideoTemplateService {
    private final VideoTemplateEnvironment environment;
    private final OAuthApiClient oAuthApiClient;

    public VideoTemplateServiceImpl(OAuthApiClient oAuthApiClient, VideoTemplateEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    @Override // com.disney.wdpro.mstemplate.service.VideoTemplateService
    public Object getVideoTemplateClipCheckResponse(Context context, String str, final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        VideoTemplateService.VideoTemplateClipResponseEvent videoTemplateClipResponseEvent = new VideoTemplateService.VideoTemplateClipResponseEvent();
        String appLanguage = LanguageChangeManager.INSTANCE.getAppLanguage(context);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.get(this.environment.getZBaseV1Service(), VideoTemplateClipCheckResponse.class).withGuestAuthentication().appendEncodedPath("glimmer/clip/check/request").appendPath(str).withHeader(HttpHeaders.ACCEPT_LANGUAGE, appLanguage).withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.mstemplate.service.VideoTemplateServiceImpl$getVideoTemplateClipCheckResponse$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int statusCode) {
                    return statusCode == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).acceptsAll().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            VideoTemplateClipCheckResponse videoTemplateClipCheckResponse = (VideoTemplateClipCheckResponse) payload;
            if (!ref$BooleanRef.element) {
                videoTemplateClipResponseEvent.setResult(videoTemplateClipCheckResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(videoTemplateClipResponseEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                videoTemplateClipResponseEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(videoTemplateClipResponseEvent));
            }
            e.printStackTrace();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.disney.wdpro.mstemplate.service.VideoTemplateService
    public Object getVideoTemplateUploadResponse(Context context, VideoTemplateClipModel videoTemplateClipModel, final Function0 function0, Continuation continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        VideoTemplateService.VideoTemplateUploadResponseEvent videoTemplateUploadResponseEvent = new VideoTemplateService.VideoTemplateUploadResponseEvent();
        String appLanguage = LanguageChangeManager.INSTANCE.getAppLanguage(context);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        try {
            Object payload = this.oAuthApiClient.post(this.environment.getZBaseV1Service(), VideoTemplateUploadResponse.class).withGuestAuthentication().appendEncodedPath("glimmer/clip/check").withHeader(HttpHeaders.ACCEPT_LANGUAGE, appLanguage).withBody(videoTemplateClipModel).withResponseInterceptor(new ResponseInterceptor() { // from class: com.disney.wdpro.mstemplate.service.VideoTemplateServiceImpl$getVideoTemplateUploadResponse$2$payload$1
                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public void intercept(Response response) {
                    ref$BooleanRef.element = true;
                    function0.mo3339invoke();
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean interceptResponse(int statusCode) {
                    return statusCode == 429;
                }

                @Override // com.disney.wdpro.httpclient.ResponseInterceptor
                public boolean shouldRetryRequest() {
                    return false;
                }
            }).setJsonContentType().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            VideoTemplateUploadResponse videoTemplateUploadResponse = (VideoTemplateUploadResponse) payload;
            if (!ref$BooleanRef.element) {
                videoTemplateUploadResponseEvent.setResult(videoTemplateUploadResponse);
                safeContinuation.resumeWith(Result.m3346constructorimpl(videoTemplateUploadResponseEvent));
            }
        } catch (Exception e) {
            if (!ref$BooleanRef.element) {
                videoTemplateUploadResponseEvent.setResult(false);
                safeContinuation.resumeWith(Result.m3346constructorimpl(videoTemplateUploadResponseEvent));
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
