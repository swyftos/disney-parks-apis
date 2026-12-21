package co.ujet.android.libs.materialprogressbar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
