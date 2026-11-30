package lh0;

import com.microblink.blinkcard.view.surface.IllIIIllII;

/* JADX INFO: loaded from: classes3.dex */
public final class o4 implements Runnable {
    public final /* synthetic */ IllIIIllII a;

    public o4(IllIIIllII illIIIllII) {
        this.a = illIIIllII;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.requestLayout();
    }
}
