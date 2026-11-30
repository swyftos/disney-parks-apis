package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class id0 implements mo2 {
    public static final id0 a = new id0();

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        fu0.a.b("EventAggregator", th, "Failure while publishing events", new Object[0]);
    }
}
