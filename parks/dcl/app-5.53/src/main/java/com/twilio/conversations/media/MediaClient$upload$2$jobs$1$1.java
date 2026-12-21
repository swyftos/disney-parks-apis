package com.twilio.conversations.media;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: MediaClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.conversations.media.MediaClient$upload$2$jobs$1$1", f = "MediaClient.kt", i = {0, 1}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED, 31}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nMediaClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient$upload$2$jobs$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,101:1\n78#2,9:102\n*S KotlinDebug\n*F\n+ 1 MediaClient.kt\ncom/twilio/conversations/media/MediaClient$upload$2$jobs$1$1\n*L\n31#1:102,9\n*E\n"})
final class MediaClient$upload$2$jobs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ MediaUploadItem $item;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaClient$upload$2$jobs$1$1(MediaClient mediaClient, MediaUploadItem mediaUploadItem, Continuation<? super MediaClient$upload$2$jobs$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaClient;
        this.$item = mediaUploadItem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaClient$upload$2$jobs$1$1(this.this$0, this.$item, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Semaphore semaphore;
        MediaClient mediaClient;
        MediaUploadItem mediaUploadItem;
        Throwable th;
        Semaphore semaphore2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                semaphore = this.this$0.semaphore;
                MediaClient mediaClient2 = this.this$0;
                MediaUploadItem mediaUploadItem2 = this.$item;
                this.L$0 = semaphore;
                this.L$1 = mediaClient2;
                this.L$2 = mediaUploadItem2;
                this.label = 1;
                if (semaphore.acquire(this) != coroutine_suspended) {
                    mediaClient = mediaClient2;
                    mediaUploadItem = mediaUploadItem2;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                semaphore2 = (Semaphore) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    String str = (String) obj;
                    semaphore2.release();
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    semaphore2.release();
                    throw th;
                }
            }
            mediaUploadItem = (MediaUploadItem) this.L$2;
            mediaClient = (MediaClient) this.L$1;
            Semaphore semaphore3 = (Semaphore) this.L$0;
            ResultKt.throwOnFailure(obj);
            semaphore = semaphore3;
            this.L$0 = semaphore;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objUploadItem = mediaClient.uploadItem(mediaUploadItem, this);
            if (objUploadItem != coroutine_suspended) {
                Semaphore semaphore4 = semaphore;
                obj = objUploadItem;
                semaphore2 = semaphore4;
                String str2 = (String) obj;
                semaphore2.release();
                return str2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Semaphore semaphore5 = semaphore;
            th = th3;
            semaphore2 = semaphore5;
            semaphore2.release();
            throw th;
        }
    }
}
