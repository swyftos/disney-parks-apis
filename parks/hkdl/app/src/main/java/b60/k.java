package b60;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\"\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u000b¨\u0006\u001d"}, d2 = {"Lb60/k;", "Lb60/h;", "", "e", "()V", "c", "h", "g", "Lb60/n;", "newState", "i", "(Lb60/n;)V", "", "position", "I", "getPosition", "()I", "activeStarIdleStart", "activeStarIdleEnd", "extinguishStar", "moveForward", "totalFrames", "state", "Lb60/n;", "getState", "()Lb60/n;", "setState", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class k extends h {
    private static int loadedPosition;
    private final int activeStarIdleEnd;
    private final int activeStarIdleStart;
    private final int extinguishStar;
    private final int moveForward;
    private final int position;
    private n state;
    private int totalFrames;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b60.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lb60/k$a;", "", "<init>", "()V", "", "loadedPosition", "I", "getLoadedPosition", "()I", "a", "(I)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i) {
            k.loadedPosition = i;
        }

        private Companion() {
        }
    }

    @Override // b60.h
    public void c() {
        LogInstrumentation.i("onLoaded", String.valueOf(this.position));
        super.c();
    }

    @Override // b60.h
    public void e() {
        super.e();
        this.totalFrames = (int) getView().getMaxFrame();
        getView().setSpeed(1.0f);
    }

    public final void g() {
        LogInstrumentation.i("lottie", "extinguishStar");
        i(n.EXTINGUISH);
        getView().z(this.extinguishStar, this.moveForward);
        getView().setRepeatCount(0);
        getView().t();
    }

    public final void h() {
        LogInstrumentation.i("lottie", "idleActive");
        i(n.ACTIVE_STAR_IDLE);
        getView().z(this.activeStarIdleStart, this.activeStarIdleEnd);
        getView().setRepeatCount(0);
        getView().t();
    }

    public final void i(n newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != this.state) {
            this.state = newState;
        }
    }
}
