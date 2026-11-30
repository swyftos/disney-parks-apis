package ph;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes13.dex */
public class e extends f<Drawable> {
    public e(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ph.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
