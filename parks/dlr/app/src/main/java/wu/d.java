package wu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class d implements z9.a {
    public final LinearLayout fullScreenErrorViewGroup;
    public final MALoaderLayout loaderLayout;
    private final ConstraintLayout rootView;

    private d(ConstraintLayout constraintLayout, LinearLayout linearLayout, MALoaderLayout mALoaderLayout) {
        this.rootView = constraintLayout;
        this.fullScreenErrorViewGroup = linearLayout;
        this.loaderLayout = mALoaderLayout;
    }

    public static d a(View view) {
        MALoaderLayout mALoaderLayoutA;
        int i = gu.l.fullScreenErrorViewGroup;
        LinearLayout linearLayout = (LinearLayout) z9.b.a(view, i);
        if (linearLayout == null || (mALoaderLayoutA = z9.b.a(view, (i = gu.l.loaderLayout))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new d((ConstraintLayout) view, linearLayout, mALoaderLayoutA);
    }

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(gu.n.hawkeye_fragment_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
