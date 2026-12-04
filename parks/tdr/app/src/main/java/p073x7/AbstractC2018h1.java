package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCalendarListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2018h1 extends ViewDataBinding {
    public final ViewPager w;
    public final TextView x;

    protected AbstractC2018h1(Object obj, View view, int i, ViewPager viewPager, TextView textView) {
        super(obj, view, i);
        this.w = viewPager;
        this.x = textView;
    }

    public static AbstractC2018h1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2018h1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2018h1) ViewDataBinding.q(layoutInflater, R$layout.custom_calendar_list, viewGroup, z, obj);
    }
}
