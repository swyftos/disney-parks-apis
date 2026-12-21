package apptentive.com.android.feedback.engagement;

import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.payload.PayloadSender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EngagementContextFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/engagement/EngagementContextProvider;", "Lapptentive/com/android/core/Provider;", "Lapptentive/com/android/feedback/engagement/EngagementContextFactory;", "engagement", "Lapptentive/com/android/feedback/engagement/Engagement;", "payloadSender", "Lapptentive/com/android/feedback/payload/PayloadSender;", "executor", "Lapptentive/com/android/concurrent/Executors;", "(Lapptentive/com/android/feedback/engagement/Engagement;Lapptentive/com/android/feedback/payload/PayloadSender;Lapptentive/com/android/concurrent/Executors;)V", "get", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EngagementContextProvider implements Provider<EngagementContextFactory> {
    private final Engagement engagement;
    private final Executors executor;
    private final PayloadSender payloadSender;

    public EngagementContextProvider(Engagement engagement, PayloadSender payloadSender, Executors executors) {
        Intrinsics.checkNotNullParameter(engagement, "engagement");
        Intrinsics.checkNotNullParameter(payloadSender, "payloadSender");
        Intrinsics.checkNotNullParameter(executors, "executor");
        this.engagement = engagement;
        this.payloadSender = payloadSender;
        this.executor = executors;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EngagementContextFactory m62get() {
        return new EngagementContextFactory() { // from class: apptentive.com.android.feedback.engagement.EngagementContextProvider.get.1
            @Override // apptentive.com.android.feedback.engagement.EngagementContextFactory
            public EngagementContext engagementContext() {
                return new EngagementContext(EngagementContextProvider.this.engagement, EngagementContextProvider.this.payloadSender, EngagementContextProvider.this.executor);
            }
        };
    }
}
