package pb;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import okio.g;
import okio.o;
import okio.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0017"}, d2 = {"Lpb/a;", "Lokio/o;", "Lokio/q0;", "delegate", "<init>", "(Lokio/q0;)V", "Lokio/g;", "bytes", "", "x", "(Lokio/g;)J", "Lokio/e;", "sink", "byteCount", "a", "(Lokio/e;J)J", "", "request", "(J)Z", "read", "Lokio/e;", "buffer", "b", "coil-gif_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class a extends o {

    @NotNull
    private static final C0073a b = new C0073a(null);

    @NotNull
    private static final g c = g.d.b("0021F904");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final okio.e buffer;

    /* JADX INFO: renamed from: pb.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lpb/a$a;", "", "<init>", "()V", "Lokio/g;", "FRAME_DELAY_START_MARKER", "Lokio/g;", "", "FRAME_DELAY_START_MARKER_SIZE_BYTES", "I", "MINIMUM_FRAME_DELAY", "DEFAULT_FRAME_DELAY", "coil-gif_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    private static final class C0073a {
        public /* synthetic */ C0073a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0073a() {
        }
    }

    public a(@NotNull q0 q0Var) {
        super(q0Var);
        this.buffer = new okio.e();
    }

    private final long a(okio.e sink, long byteCount) {
        return RangesKt.coerceAtLeast(this.buffer.read(sink, byteCount), 0L);
    }

    private final boolean request(long byteCount) {
        if (this.buffer.size() >= byteCount) {
            return true;
        }
        long size = byteCount - this.buffer.size();
        return super.read(this.buffer, size) == size;
    }

    private final long x(g bytes) {
        long jQ = -1;
        while (true) {
            jQ = this.buffer.Q(bytes.h(0), jQ + 1);
            if (jQ == -1 || (request(bytes.size()) && this.buffer.A(jQ, bytes))) {
                break;
            }
        }
        return jQ;
    }

    public long read(@NotNull okio.e sink, long byteCount) {
        request(byteCount);
        if (this.buffer.size() == 0) {
            return byteCount == 0 ? 0L : -1L;
        }
        long jA = 0;
        while (true) {
            long jX = x(c);
            if (jX == -1) {
                break;
            }
            jA += a(sink, jX + ((long) 4));
            if (request(5L) && this.buffer.P(4L) == 0 && (((UByte.constructor-impl(this.buffer.P(2L)) & 255) << 8) | (UByte.constructor-impl(this.buffer.P(1L)) & 255)) < 2) {
                sink.V0(this.buffer.P(0L));
                sink.V0(10);
                sink.V0(0);
                this.buffer.skip(3L);
            }
        }
        if (jA < byteCount) {
            jA += a(sink, byteCount - jA);
        }
        if (jA == 0) {
            return -1L;
        }
        return jA;
    }
}
