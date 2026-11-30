package com.disney.wdpro.mstemplate.service;

import android.content.Context;
import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipCheckResponse;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateClipModel;
import com.disney.wdpro.mstemplate.service.model.VideoTemplateUploadResponse;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u000bJ,\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;", "", "getVideoTemplateUploadResponse", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateUploadResponseEvent;", "context", "Landroid/content/Context;", "model", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;", "onIntercept", "Lkotlin/Function0;", "", "(Landroid/content/Context;Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVideoTemplateClipCheckResponse", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateClipResponseEvent;", HarmonyConstantsKt.REALLY_SESSION, "", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "VideoTemplateUploadResponseEvent", "VideoTemplateClipResponseEvent", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface VideoTemplateService {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateClipResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipCheckResponse;", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class VideoTemplateClipResponseEvent extends ResponseEvent<VideoTemplateClipCheckResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/VideoTemplateService$VideoTemplateUploadResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateUploadResponse;", "<init>", "()V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class VideoTemplateUploadResponseEvent extends ResponseEvent<VideoTemplateUploadResponse> {
    }

    Object getVideoTemplateClipCheckResponse(Context context, String str, Function0 function0, Continuation continuation);

    Object getVideoTemplateUploadResponse(Context context, VideoTemplateClipModel videoTemplateClipModel, Function0 function0, Continuation continuation);
}
