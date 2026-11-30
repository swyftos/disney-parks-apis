package t2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lt2/e0;", "", "Lz2/j0;", "root", "<init>", "(Lz2/j0;)V", "Lt2/c0;", "pointerEvent", "Lt2/p0;", "positionCalculator", "", "isInBounds", "Lt2/q0;", "b", "(Lt2/c0;Lt2/p0;Z)I", "", "c", "()V", "a", "Lz2/j0;", "getRoot", "()Lz2/j0;", "Lt2/f;", "Lt2/f;", "hitPathTracker", "Lt2/b0;", "Lt2/b0;", "pointerInputChangeEventProducer", "Lz2/w;", "d", "Lz2/w;", "hitResult", "e", "Z", "isProcessing", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f hitPathTracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b0 pointerInputChangeEventProducer = new b0();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z2.w hitResult = new z2.w();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessing;

    public e0(@NotNull z2.j0 j0Var) {
        this.root = j0Var;
        this.hitPathTracker = new f(j0Var.p());
    }

    public final void a() {
        this.hitPathTracker.c();
    }

    public final int b(@NotNull c0 pointerEvent, @NotNull p0 positionCalculator, boolean isInBounds) {
        int i6;
        boolean z5;
        boolean z6;
        if (this.isProcessing) {
            return f0.a(false, false, false);
        }
        boolean z7 = true;
        try {
            this.isProcessing = true;
            h hVarB = this.pointerInputChangeEventProducer.b(pointerEvent, positionCalculator);
            int iL = hVarB.b().l();
            while (true) {
                if (i6 >= iL) {
                    z5 = true;
                    break;
                }
                PointerInputChange pointerInputChangeN = hVarB.b().n(i6);
                i6 = (pointerInputChangeN.getPressed() || pointerInputChangeN.getPreviousPressed()) ? 0 : i6 + 1;
                z5 = false;
                break;
            }
            int iL2 = hVarB.b().l();
            for (int i7 = 0; i7 < iL2; i7++) {
                PointerInputChange pointerInputChangeN2 = hVarB.b().n(i7);
                if (z5 || p.b(pointerInputChangeN2)) {
                    z2.j0.K0(this.root, pointerInputChangeN2.getPosition(), this.hitResult, pointerInputChangeN2.getType(), false, 8, null);
                    if (!this.hitResult.isEmpty()) {
                        this.hitPathTracker.b(pointerInputChangeN2.getId(), this.hitResult, p.b(pointerInputChangeN2));
                        this.hitResult.clear();
                    }
                }
            }
            boolean zD = this.hitPathTracker.d(hVarB, isInBounds);
            if (hVarB.getSuppressMovementConsumption()) {
                z6 = false;
                break;
            }
            int iL3 = hVarB.b().l();
            int i8 = 0;
            while (true) {
                if (i8 >= iL3) {
                    z6 = false;
                    break;
                }
                PointerInputChange pointerInputChangeN3 = hVarB.b().n(i8);
                if (p.l(pointerInputChangeN3) && pointerInputChangeN3.p()) {
                    z6 = true;
                    break;
                }
                i8++;
            }
            int iL4 = hVarB.b().l();
            int i9 = 0;
            while (true) {
                if (i9 >= iL4) {
                    z7 = false;
                    break;
                }
                if (hVarB.b().n(i9).p()) {
                    break;
                }
                i9++;
            }
            return f0.a(zD, z6, z7);
        } finally {
            this.isProcessing = false;
        }
    }

    public final void c() {
        if (this.isProcessing) {
            return;
        }
        this.pointerInputChangeEventProducer.a();
        this.hitPathTracker.e();
    }
}
