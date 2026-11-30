package com.disney.wdpro.photopasslib.download;

import android.net.Uri;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaWorker;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker$doWork$doWorkResult$1", f = "DownloadMediaWorker.kt", i = {0, 1, 2}, l = {87, 89, 91}, m = "invokeSuspend", n = {"mediaWorker", "mediaWorker", "mediaWorker"}, s = {"L$0", "L$0", "L$0"}, v = 1)
@Instrumented
final class DownloadMediaWorker$doWork$doWorkResult$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadMediaWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadMediaWorker$doWork$doWorkResult$1(DownloadMediaWorker downloadMediaWorker, Continuation<? super DownloadMediaWorker$doWork$doWorkResult$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadMediaWorker;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadMediaWorker$doWork$doWorkResult$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        MediaWorker mediaWorker;
        DownloadMediaWorker$doWork$doWorkResult$1 downloadMediaWorker$doWork$doWorkResult$1;
        DownloadMediaWorker downloadMediaWorker;
        Uri uri;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mediaWorker = (MediaWorker) GsonInstrumentation.fromJson(new Gson(), this.this$0.mediaData, MediaWorker.class);
            DownloadMediaWorker downloadMediaWorker2 = this.this$0;
            long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(downloadMediaWorker2.getContext(), R.integer.progress_initial_value);
            this.L$0 = mediaWorker;
            this.label = 1;
            if (downloadMediaWorker2.showProgressPercentage(jIntResToLong, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                downloadMediaWorker = (DownloadMediaWorker) this.L$1;
                ResultKt.throwOnFailure(obj);
                uri = (Uri) obj;
                downloadMediaWorker$doWork$doWorkResult$1 = this;
                downloadMediaWorker.mediaContentUri = uri;
                return String.valueOf(downloadMediaWorker$doWork$doWorkResult$1.this$0.mediaContentUri);
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            downloadMediaWorker = (DownloadMediaWorker) this.L$1;
            ResultKt.throwOnFailure(obj);
            downloadMediaWorker$doWork$doWorkResult$1 = this;
            uri = (Uri) obj;
            downloadMediaWorker.mediaContentUri = uri;
            return String.valueOf(downloadMediaWorker$doWork$doWorkResult$1.this$0.mediaContentUri);
        }
        mediaWorker = (MediaWorker) this.L$0;
        ResultKt.throwOnFailure(obj);
        MediaWorker mediaWorker2 = mediaWorker;
        DownloadMediaWorker downloadMediaWorker3 = this.this$0;
        if (PhotoPassExtensionsUtils.isSDK29OrAbove()) {
            DownloadMediaWorker downloadMediaWorker4 = this.this$0;
            Intrinsics.checkNotNull(mediaWorker2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(mediaWorker2);
            this.L$1 = downloadMediaWorker3;
            this.label = 2;
            Object objDownloadMedia = downloadMediaWorker4.downloadMedia(mediaWorker2, this);
            if (objDownloadMedia != coroutine_suspended) {
                downloadMediaWorker = downloadMediaWorker3;
                obj = objDownloadMedia;
                uri = (Uri) obj;
                downloadMediaWorker$doWork$doWorkResult$1 = this;
                downloadMediaWorker.mediaContentUri = uri;
                return String.valueOf(downloadMediaWorker$doWork$doWorkResult$1.this$0.mediaContentUri);
            }
        } else {
            DownloadMediaWorker downloadMediaWorker5 = this.this$0;
            String mediaToDownload = mediaWorker2.getMediaToDownload();
            String mimeType = mediaWorker2.getMimeType();
            String mediaId = mediaWorker2.getMediaId();
            String underscore = DownloadMediaWorker.INSTANCE.getUNDERSCORE();
            String upperCase = mediaWorker2.getMediaResolution().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            Intrinsics.checkNotNull(mediaWorker2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(mediaWorker2);
            this.L$1 = downloadMediaWorker3;
            this.label = 3;
            downloadMediaWorker$doWork$doWorkResult$1 = this;
            Object objDownloadLegacySDKVersions = downloadMediaWorker5.downloadLegacySDKVersions(mediaToDownload, mimeType, mediaId + underscore + upperCase, mediaWorker2, downloadMediaWorker$doWork$doWorkResult$1);
            if (objDownloadLegacySDKVersions != coroutine_suspended) {
                downloadMediaWorker = downloadMediaWorker3;
                obj = objDownloadLegacySDKVersions;
                uri = (Uri) obj;
                downloadMediaWorker.mediaContentUri = uri;
                return String.valueOf(downloadMediaWorker$doWork$doWorkResult$1.this$0.mediaContentUri);
            }
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
