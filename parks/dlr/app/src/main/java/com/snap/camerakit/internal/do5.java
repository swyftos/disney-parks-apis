package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class do5 implements pq2 {
    public final /* synthetic */ iy5 a;
    public final /* synthetic */ Iterable b;

    public do5(iy5 iy5Var, Iterable iterable) {
        this.a = iy5Var;
        this.b = iterable;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hi4] */
    public static final void b(iy5 iy5Var, Iterable iterable, bx4 bx4Var, fg0 fg0Var) {
        vc0.j(iy5Var, "this$0");
        vc0.j(iterable, "$events");
        vc0.j(bx4Var, "$stub");
        vc0.j(fg0Var, "emitter");
        try {
            ((rq4) fg0Var).a(iy5Var.a.b(iterable, bx4Var, iy5Var.f));
        } catch (rv3 e) {
            fu0.a.d("GrpcMetricEventPublisher", e, "Failure while publishing events due to [" + e.getMessage() + ']', new Object[0]);
            ((rq4) fg0Var).b(e);
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final r05 a(final bx4 bx4Var) {
        vc0.j(bx4Var, "stub");
        final iy5 iy5Var = this.a;
        final Iterable iterable = this.b;
        return wj3.o(new hw() { // from class: com.snap.camerakit.internal.co5
            @Override // com.snap.camerakit.internal.hw
            public final void a(fg0 fg0Var) {
                do5.b(iy5Var, iterable, bx4Var, fg0Var);
            }
        });
    }
}
