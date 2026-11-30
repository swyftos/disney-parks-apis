package fk0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lfk0/a;", Utils.Str.EMPTY_STRING, "<init>", "()V", "a", "b", "Lfk0/a$a;", "Lfk0/a$b;", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public abstract class a {

    /* JADX INFO: renamed from: fk0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lfk0/a$a;", "Lfk0/a;", "<init>", "()V", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class C0021a extends a {

        @NotNull
        public static final C0021a a = new C0021a();

        private C0021a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lfk0/a$b;", "Lfk0/a;", Utils.Str.EMPTY_STRING, "delayDuration", "Ljava/util/concurrent/TimeUnit;", "delayDurationTimeUnit", "<init>", "(JLjava/util/concurrent/TimeUnit;)V", "a", "J", "()J", "b", "Ljava/util/concurrent/TimeUnit;", "()Ljava/util/concurrent/TimeUnit;", "camera-kit-support-camera-common_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long delayDuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final TimeUnit delayDurationTimeUnit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, @NotNull TimeUnit delayDurationTimeUnit) {
            super(null);
            Intrinsics.checkNotNullParameter(delayDurationTimeUnit, "delayDurationTimeUnit");
            this.delayDuration = j;
            this.delayDurationTimeUnit = delayDurationTimeUnit;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDelayDuration() {
            return this.delayDuration;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TimeUnit getDelayDurationTimeUnit() {
            return this.delayDurationTimeUnit;
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}
