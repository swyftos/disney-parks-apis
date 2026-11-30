package lh0;

import com.microblink.blinkcard.view.surface.lIlIIIIlIl;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Runnable {
    public final /* synthetic */ lIlIIIIlIl a;

    public o(lIlIIIIlIl liliiiilil) {
        this.a = liliiiilil;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.requestLayout();
    }
}
