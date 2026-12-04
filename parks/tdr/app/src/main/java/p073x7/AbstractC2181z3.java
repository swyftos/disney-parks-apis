package p073x7;

import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.ui.common.PassPagerView;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;

/* JADX INFO: renamed from: x7.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomTicketDetailListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2181z3 extends ViewDataBinding {
    public final ImageButton w;
    public final ReloadButton x;
    public final PassPagerView y;
    public final ViewPager z;

    protected AbstractC2181z3(Object obj, View view, int i, ImageButton imageButton, ReloadButton reloadButton, PassPagerView passPagerView, ViewPager viewPager) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = reloadButton;
        this.y = passPagerView;
        this.z = viewPager;
    }
}
