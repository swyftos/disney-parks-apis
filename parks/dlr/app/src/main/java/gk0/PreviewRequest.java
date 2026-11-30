package gk0;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gk0.y, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgk0/y;", Utils.Str.EMPTY_STRING, "Lfk0/b$a;", "configuration", Utils.Str.EMPTY_STRING, "Lcom/snap/camerakit/ImageProcessor$Input$d;", "inputOptions", "<init>", "(Lfk0/b$a;Ljava/util/Set;)V", Utils.Str.EMPTY_STRING, "toString", "()Ljava/lang/String;", Utils.Str.EMPTY_STRING, "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Lfk0/b$a;", "()Lfk0/b$a;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "camera-kit-support-camerax_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class PreviewRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final fk0.b.a configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final Set<ImageProcessor.Input.d> inputOptions;

    public PreviewRequest(@NotNull fk0.b.a configuration, @NotNull Set<? extends ImageProcessor.Input.d> inputOptions) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(inputOptions, "inputOptions");
        this.configuration = configuration;
        this.inputOptions = inputOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final fk0.b.a getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final Set<ImageProcessor.Input.d> b() {
        return this.inputOptions;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewRequest)) {
            return false;
        }
        PreviewRequest previewRequest = (PreviewRequest) other;
        return Intrinsics.areEqual(this.configuration, previewRequest.configuration) && Intrinsics.areEqual(this.inputOptions, previewRequest.inputOptions);
    }

    public int hashCode() {
        return (this.configuration.hashCode() * 31) + this.inputOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreviewRequest(configuration=" + this.configuration + ", inputOptions=" + this.inputOptions + ')';
    }
}
