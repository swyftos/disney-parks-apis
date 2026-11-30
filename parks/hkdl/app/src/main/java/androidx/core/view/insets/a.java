package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ColorDrawable f7498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f7500r;

    public a(int i6) {
        super(i6);
        this.f7498p = new ColorDrawable();
        this.f7500r = 0;
    }

    private void q(int i6) {
        if (this.f7500r != i6) {
            this.f7500r = i6;
            this.f7498p.setColor(i6);
            i(this.f7498p);
        }
    }

    @Override // androidx.core.view.insets.b
    void a(int i6) {
        if (this.f7499q) {
            return;
        }
        q(i6);
    }

    @Override // androidx.core.view.insets.b
    boolean g() {
        return true;
    }

    public void p(int i6) {
        this.f7499q = true;
        q(i6);
    }

    public a(int i6, int i7) {
        this(i6);
        p(i7);
    }
}
