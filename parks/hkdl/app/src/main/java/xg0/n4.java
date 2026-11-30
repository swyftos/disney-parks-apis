package xg0;

import com.microblink.blinkcard.view.surface.IllIIIllII;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class n4 implements Runnable {
    public final /* synthetic */ IllIIIllII a;

    public n4(IllIIIllII illIIIllII) {
        this.a = illIIIllII;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.requestLayout();
    }
}
