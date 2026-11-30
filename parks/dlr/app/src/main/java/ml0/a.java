package ml0;

import android.os.Build;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xl0.SourceInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lml0/a;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "a", "Z", "hasRecordingStarted", "b", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final a c = new a();

    @NotNull
    private static final SourceInfo d = new SourceInfo("android_view_autocapture", "0.8.6", "Android " + Build.VERSION.RELEASE, MapsKt.emptyMap());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean hasRecordingStarted;

    /* JADX INFO: renamed from: ml0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lml0/a$a;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lml0/a;", "INSTANCE", "Lml0/a;", "a", "()Lml0/a;", "Lxl0/b;", "sourceInfo", "Lxl0/b;", "b", "()Lxl0/b;", Utils.Str.EMPTY_STRING, "c", "()Z", "isRecording", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a() {
            return a.c;
        }

        @NotNull
        public final SourceInfo b() {
            return a.d;
        }

        public final boolean c() {
            return a().hasRecordingStarted;
        }

        private Companion() {
        }
    }
}
