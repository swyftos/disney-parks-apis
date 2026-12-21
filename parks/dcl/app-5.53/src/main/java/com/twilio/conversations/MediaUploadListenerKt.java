package com.twilio.conversations;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.util.ErrorInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaUploadListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u000e\b\u0006\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0006\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u00062#\b\u0006\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00040\u00062#\b\u0006\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"MediaUploadListener", "Lcom/twilio/conversations/MediaUploadListener;", "onStarted", "Lkotlin/Function0;", "", "onProgress", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", AnalyticsAttribute.BYTES_SENT_ATTRIBUTE, "onCompleted", "", "mediaSid", "onFailed", "Lcom/twilio/util/ErrorInfo;", "errorInfo", "convo-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MediaUploadListenerKt {
    public static /* synthetic */ MediaUploadListener MediaUploadListener$default(Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0<Unit>() { // from class: com.twilio.conversations.MediaUploadListenerKt.MediaUploadListener.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2240invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m2240invoke();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            function1 = new Function1<Long, Unit>() { // from class: com.twilio.conversations.MediaUploadListenerKt.MediaUploadListener.2
                public final void invoke(long j) {
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke(((Number) obj2).longValue());
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function2 = new Function1<String, Unit>() { // from class: com.twilio.conversations.MediaUploadListenerKt.MediaUploadListener.3
                public final void invoke(String str) {
                    Intrinsics.checkNotNullParameter(str, "it");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function3 = new Function1<ErrorInfo, Unit>() { // from class: com.twilio.conversations.MediaUploadListenerKt.MediaUploadListener.4
                public final void invoke(ErrorInfo errorInfo) {
                    Intrinsics.checkNotNullParameter(errorInfo, "it");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((ErrorInfo) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(function0, "onStarted");
        Intrinsics.checkNotNullParameter(function1, "onProgress");
        Intrinsics.checkNotNullParameter(function2, "onCompleted");
        Intrinsics.checkNotNullParameter(function3, "onFailed");
        return new AnonymousClass5(function0, function1, function2, function3);
    }

    /* JADX INFO: renamed from: com.twilio.conversations.MediaUploadListenerKt$MediaUploadListener$5, reason: invalid class name */
    /* JADX INFO: compiled from: MediaUploadListener.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/twilio/conversations/MediaUploadListenerKt$MediaUploadListener$5", "Lcom/twilio/conversations/MediaUploadListener;", "onStarted", "", "onProgress", AnalyticsAttribute.BYTES_SENT_ATTRIBUTE, "", "onCompleted", "mediaSid", "", "onFailed", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass5 implements MediaUploadListener {
        final /* synthetic */ Function1<String, Unit> $onCompleted;
        final /* synthetic */ Function1<ErrorInfo, Unit> $onFailed;
        final /* synthetic */ Function1<Long, Unit> $onProgress;
        final /* synthetic */ Function0<Unit> $onStarted;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function0<Unit> function0, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Function1<? super ErrorInfo, Unit> function3) {
            this.$onStarted = function0;
            this.$onProgress = function1;
            this.$onCompleted = function2;
            this.$onFailed = function3;
        }

        @Override // com.twilio.conversations.MediaUploadListener
        public void onStarted() {
            this.$onStarted.invoke();
        }

        @Override // com.twilio.conversations.MediaUploadListener
        public void onProgress(long bytesSent) {
            this.$onProgress.invoke(Long.valueOf(bytesSent));
        }

        @Override // com.twilio.conversations.MediaUploadListener
        public void onCompleted(String mediaSid) {
            Intrinsics.checkNotNullParameter(mediaSid, "mediaSid");
            this.$onCompleted.invoke(mediaSid);
        }

        @Override // com.twilio.conversations.MediaUploadListener
        public void onFailed(ErrorInfo errorInfo) {
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            this.$onFailed.invoke(errorInfo);
        }
    }

    public static final MediaUploadListener MediaUploadListener(Function0<Unit> function0, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Function1<? super ErrorInfo, Unit> function3) {
        Intrinsics.checkNotNullParameter(function0, "onStarted");
        Intrinsics.checkNotNullParameter(function1, "onProgress");
        Intrinsics.checkNotNullParameter(function2, "onCompleted");
        Intrinsics.checkNotNullParameter(function3, "onFailed");
        return new AnonymousClass5(function0, function1, function2, function3);
    }
}
