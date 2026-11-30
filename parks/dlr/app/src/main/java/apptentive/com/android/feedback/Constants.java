package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/Constants;", "", "()V", "API_VERSION", "", "CONVERSATION_PATH", "", "REDACTED_DATA", "SDK_VERSION", "SERVER_URL", "buildHttpPath", "path", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Constants {
    public static final int API_VERSION = 15;

    @NotNull
    private static final String CONVERSATION_PATH = "/conversations/:conversation_id/";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String REDACTED_DATA = "<REDACTED>";

    @NotNull
    public static final String SDK_VERSION = "7.0.0";

    @NotNull
    public static final String SERVER_URL = "https://api.apptentive.com";

    private Constants() {
    }

    @NotNull
    public final String buildHttpPath(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return CONVERSATION_PATH + path;
    }
}
