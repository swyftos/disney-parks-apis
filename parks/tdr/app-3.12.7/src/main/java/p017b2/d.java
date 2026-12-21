package p017b2;

import org.chromium.support_lib_boundary.VisualStateCallbackBoundaryInterface;
import p003a2.c;

/* JADX INFO: compiled from: VisualStateCallbackAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements VisualStateCallbackBoundaryInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c.b f22589a;

    public d(c.b bVar) {
        this.f22589a = bVar;
    }

    @Override // org.chromium.support_lib_boundary.VisualStateCallbackBoundaryInterface
    public void onComplete(long j10) {
        this.f22589a.onComplete(j10);
    }
}
