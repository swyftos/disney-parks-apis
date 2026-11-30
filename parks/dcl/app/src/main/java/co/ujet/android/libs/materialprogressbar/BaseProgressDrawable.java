package co.ujet.android.libs.materialprogressbar;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseProgressDrawable extends BasePaintDrawable implements IntrinsicPaddingDrawable {
    public boolean h = true;

    @Override // co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public boolean b() {
        return this.h;
    }

    @Override // co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public void b(boolean z) {
        if (this.h != z) {
            this.h = z;
            invalidateSelf();
        }
    }
}
