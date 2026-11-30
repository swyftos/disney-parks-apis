package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ColorDrawable f7201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f7203r;

    public a(int i6) {
        super(i6);
        this.f7201p = new ColorDrawable();
        this.f7203r = 0;
    }

    private void q(int i6) {
        if (this.f7203r != i6) {
            this.f7203r = i6;
            this.f7201p.setColor(i6);
            i(this.f7201p);
        }
    }

    @Override // androidx.core.view.insets.b
    void a(int i6) {
        if (this.f7202q) {
            return;
        }
        q(i6);
    }

    @Override // androidx.core.view.insets.b
    boolean g() {
        return true;
    }

    public void p(int i6) {
        this.f7202q = true;
        q(i6);
    }

    public a(int i6, int i7) {
        this(i6);
        p(i7);
    }
}
