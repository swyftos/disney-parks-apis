package com.twilio.conversations;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.util.ErrorInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaUploadListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/twilio/conversations/MediaUploadListener;", "", "onStarted", "", "onProgress", AnalyticsAttribute.BYTES_SENT_ATTRIBUTE, "", "onCompleted", "mediaSid", "", "onFailed", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MediaUploadListener {

    /* JADX INFO: compiled from: MediaUploadListener.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onCompleted(MediaUploadListener mediaUploadListener, String str) {
            Intrinsics.checkNotNullParameter(str, "mediaSid");
        }

        public static void onFailed(MediaUploadListener mediaUploadListener, ErrorInfo errorInfo) {
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        }

        public static void onProgress(MediaUploadListener mediaUploadListener, long j) {
        }

        public static void onStarted(MediaUploadListener mediaUploadListener) {
        }
    }

    void onCompleted(String mediaSid);

    void onFailed(ErrorInfo errorInfo);

    void onProgress(long bytesSent);

    void onStarted();
}
