package kt;

import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import bp.m;
import ls.j2;
import ls.n2;
import ns.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d extends f {
    public ImageView diamond;

    public d(View view) {
        super(view);
        this.diamond = (ImageView) view.findViewById(j2.diamond);
        this.diamond.setContentDescription(m.a(view.getContext().getString(n2.character_list_item_collapsed)));
    }

    public void f(boolean z, boolean z2) {
        RotateAnimation rotateAnimation = z ? new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f) : new RotateAnimation(0.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        if (z2) {
            rotateAnimation.setDuration(500L);
        } else {
            rotateAnimation.setDuration(0L);
        }
        rotateAnimation.setFillAfter(true);
        this.diamond.startAnimation(rotateAnimation);
    }
}
