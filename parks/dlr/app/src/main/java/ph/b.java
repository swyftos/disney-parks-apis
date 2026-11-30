package ph;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b extends f<Bitmap> {
    public b(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ph.f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(Bitmap bitmap) {
        ((ImageView) this.a).setImageBitmap(bitmap);
    }
}
