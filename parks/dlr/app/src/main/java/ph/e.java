package ph;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e extends f<Drawable> {
    public e(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ph.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
