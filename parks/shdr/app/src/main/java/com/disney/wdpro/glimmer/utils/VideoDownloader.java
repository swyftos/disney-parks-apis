package com.disney.wdpro.glimmer.utils;

import android.content.Context;
import android.os.Environment;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class VideoDownloader {
    private final OkHttpClient client;
    private Job downloadJob;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.utils.VideoDownloader$downloadVideo$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $directory;
        final /* synthetic */ File $file;
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $keyVideoName;
        final /* synthetic */ Function2 $onDownloadComplete;
        final /* synthetic */ String $videoUrl;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VideoDownloader this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.glimmer.utils.VideoDownloader$downloadVideo$1$1, reason: invalid class name and collision with other inner class name */
        static final class C01491 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $onDownloadComplete;
            final /* synthetic */ Response $response;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01491(Function2 function2, Response response, Continuation continuation) {
                super(2, continuation);
                this.$onDownloadComplete = function2;
                this.$response = response;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01491(this.$onDownloadComplete, this.$response, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C01491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onDownloadComplete.invoke(null, "Request failed with code: " + this.$response.code());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.glimmer.utils.VideoDownloader$downloadVideo$1$3, reason: invalid class name */
        static final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $onDownloadComplete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$onDownloadComplete = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$onDownloadComplete, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onDownloadComplete.invoke(null, "Download timed out");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.glimmer.utils.VideoDownloader$downloadVideo$1$4, reason: invalid class name */
        static final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ IOException $e;
            final /* synthetic */ Function2 $onDownloadComplete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Function2 function2, IOException iOException, Continuation continuation) {
                super(2, continuation);
                this.$onDownloadComplete = function2;
                this.$e = iOException;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$onDownloadComplete, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onDownloadComplete.invoke(null, "IO Exception: " + this.$e.getMessage());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.glimmer.utils.VideoDownloader$downloadVideo$1$5, reason: invalid class name */
        static final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ Exception $e;
            final /* synthetic */ Function2 $onDownloadComplete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(Function2 function2, Exception exc, Continuation continuation) {
                super(2, continuation);
                this.$onDownloadComplete = function2;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$onDownloadComplete, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onDownloadComplete.invoke(null, "Unexpected error: " + this.$e.getMessage());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, VideoDownloader videoDownloader, File file, File file2, Function2 function2, Context context, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.$videoUrl = str;
            this.this$0 = videoDownloader;
            this.$directory = file;
            this.$file = file2;
            this.$onDownloadComplete = function2;
            this.$context = context;
            this.$keyVideoName = str2;
            this.$fileName = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$videoUrl, this.this$0, this.$directory, this.$file, this.$onDownloadComplete, this.$context, this.$keyVideoName, this.$fileName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f7, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r0, r3, r12) == r1) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r0, r3, r12) == r1) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0125, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r13, r0, r12) == r1) goto L60;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.glimmer.utils.VideoDownloader.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public VideoDownloader() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(3L, timeUnit).readTimeout(3L, timeUnit).writeTimeout(3L, timeUnit);
        this.client = builderWriteTimeout == null ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
    }

    public final void cancelCurrentDownload() {
        Job job = this.downloadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.downloadJob = null;
    }

    public final void downloadVideo(Context context, String str, String keyVideoName, Function2 onDownloadComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keyVideoName, "keyVideoName");
        Intrinsics.checkNotNullParameter(onDownloadComplete, "onDownloadComplete");
        cancelCurrentDownload();
        if (str == null || str.length() == 0) {
            onDownloadComplete.invoke(null, "videoUrl is empty");
            return;
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, "/", (String) null, 2, (Object) null);
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "Videos");
        File file2 = new File(file, strSubstringAfterLast$default);
        if (!SharedPreferenceUtility.getString(context, keyVideoName, "").equals(strSubstringAfterLast$default)) {
            this.downloadJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(str, this, file, file2, onDownloadComplete, context, keyVideoName, strSubstringAfterLast$default, null), 3, null);
            return;
        }
        onDownloadComplete.invoke("file://" + file2.getAbsolutePath(), null);
    }
}
