package apptentive.com.android.feedback.backend;

import apptentive.com.android.feedback.model.EngagementManifest;
import fb.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/backend/EngagementManifestService;", "", "", "conversationToken", "conversationId", "Lkotlin/Function1;", "Lfb/l;", "Lapptentive/com/android/feedback/model/EngagementManifest;", "", "callback", "fetchEngagementManifest", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface EngagementManifestService {
    void fetchEngagementManifest(@NotNull String conversationToken, @NotNull String conversationId, @NotNull Function1<? super l<EngagementManifest>, Unit> callback);
}
