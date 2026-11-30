package apptentive.com.android.feedback.platform;

import apptentive.com.android.feedback.model.SDK;
import com.apptentive.android.sdk.Version;
import fb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/platform/DefaultSDKFactory;", "Lfb/a;", "Lapptentive/com/android/feedback/model/SDK;", "", Version.TYPE, "distribution", "distributionVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "create", "()Lapptentive/com/android/feedback/model/SDK;", "Ljava/lang/String;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSDKFactory implements a<SDK> {

    @NotNull
    private final String distribution;

    @NotNull
    private final String distributionVersion;

    @NotNull
    private final String version;

    public DefaultSDKFactory(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, Version.TYPE);
        Intrinsics.checkNotNullParameter(str2, "distribution");
        Intrinsics.checkNotNullParameter(str3, "distributionVersion");
        this.version = str;
        this.distribution = str2;
        this.distributionVersion = str3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // fb.a
    @NotNull
    public SDK create() {
        return new SDK(this.version, "Android", this.distribution, this.distributionVersion, null, null, null, 112, null);
    }
}
