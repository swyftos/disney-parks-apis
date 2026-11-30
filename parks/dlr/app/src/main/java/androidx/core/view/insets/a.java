package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ColorDrawable f7384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f7386r;

    public a(int i6) {
        super(i6);
        this.f7384p = new ColorDrawable();
        this.f7386r = 0;
    }

    private void q(int i6) {
        if (this.f7386r != i6) {
            this.f7386r = i6;
            this.f7384p.setColor(i6);
            i(this.f7384p);
        }
    }

    @Override // androidx.core.view.insets.b
    void a(int i6) {
        if (this.f7385q) {
            return;
        }
        q(i6);
    }

    @Override // androidx.core.view.insets.b
    boolean g() {
        return true;
    }

    public void p(int i6) {
        this.f7385q = true;
        q(i6);
    }

    public a(int i6, int i7) {
        this(i6);
        p(i7);
    }
}
