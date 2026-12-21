package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCalendarListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4942f1 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ViewPager f53364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53365x;

    protected AbstractC4942f1(Object obj, View view, int i10, ViewPager viewPager, TextView textView) {
        super(obj, view, i10);
        this.f53364w = viewPager;
        this.f53365x = textView;
    }

    public static AbstractC4942f1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC4942f1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC4942f1) ViewDataBinding.q(layoutInflater, R$layout.custom_calendar_list, viewGroup, z10, obj);
    }
}
