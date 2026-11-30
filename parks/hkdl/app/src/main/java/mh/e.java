package mh;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e extends f<Drawable> {
    public e(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // mh.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
