package apptentive.com.android.feedback.engagement;

import ab.g;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.payload.PayloadSender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/EngagementContextProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/engagement/EngagementContextFactory;", "Lapptentive/com/android/feedback/engagement/Engagement;", "engagement", "Lapptentive/com/android/feedback/payload/PayloadSender;", "payloadSender", "Lab/g;", "executor", "<init>", "(Lapptentive/com/android/feedback/engagement/Engagement;Lapptentive/com/android/feedback/payload/PayloadSender;Lab/g;)V", "get", "()Lapptentive/com/android/feedback/engagement/EngagementContextFactory;", "Lapptentive/com/android/feedback/engagement/Engagement;", "Lapptentive/com/android/feedback/payload/PayloadSender;", "Lab/g;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EngagementContextProvider implements s<EngagementContextFactory> {

    @NotNull
    private final Engagement engagement;

    @NotNull
    private final g executor;

    @NotNull
    private final PayloadSender payloadSender;

    public EngagementContextProvider(@NotNull Engagement engagement, @NotNull PayloadSender payloadSender, @NotNull g gVar) {
        Intrinsics.checkNotNullParameter(engagement, "engagement");
        Intrinsics.checkNotNullParameter(payloadSender, "payloadSender");
        Intrinsics.checkNotNullParameter(gVar, "executor");
        this.engagement = engagement;
        this.payloadSender = payloadSender;
        this.executor = gVar;
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EngagementContextFactory m68get() {
        return new EngagementContextFactory() { // from class: apptentive.com.android.feedback.engagement.EngagementContextProvider.get.1
            @Override // apptentive.com.android.feedback.engagement.EngagementContextFactory
            @NotNull
            public EngagementContext engagementContext() {
                return new EngagementContext(EngagementContextProvider.this.engagement, EngagementContextProvider.this.payloadSender, EngagementContextProvider.this.executor);
            }
        };
    }
}
