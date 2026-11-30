package apptentive.com.android.feedback.platform;

import android.content.Context;
import apptentive.com.android.core.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/platform/AndroidFileSystemProvider;", "Lapptentive/com/android/core/s;", "Lapptentive/com/android/feedback/platform/FileSystem;", "Landroid/content/Context;", "context", "", "domain", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "get", "()Lapptentive/com/android/feedback/platform/FileSystem;", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "applicationContext", "Landroid/content/Context;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidFileSystemProvider implements s<FileSystem> {
    private final Context applicationContext;

    @NotNull
    private final String domain;

    public AndroidFileSystemProvider(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "domain");
        this.domain = str;
        this.applicationContext = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FileSystem m135get() {
        Context context = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(context, "applicationContext");
        return new AndroidFileSystem(context, this.domain);
    }
}
