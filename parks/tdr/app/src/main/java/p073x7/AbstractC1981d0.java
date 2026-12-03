package p073x7;

import android.view.View;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNotificationSettingsBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1981d0 extends ViewDataBinding {
    public final View A;
    public final ConstraintLayout B;
    public final TextView C;
    public final TextView D;
    public final Guideline E;
    public final Guideline F;
    public final SwitchCompat G;
    public final TextView H;
    public final OlcToolbar I;
    public final Space J;
    public final Group w;
    public final TextView x;
    public final TextView y;
    public final Barrier z;

    protected AbstractC1981d0(Object obj, View view, int i, Group group, TextView textView, TextView textView2, Barrier barrier, View view2, ConstraintLayout constraintLayout, TextView textView3, TextView textView4, Guideline guideline, Guideline guideline2, SwitchCompat switchCompat, TextView textView5, OlcToolbar olcToolbar, Space space) {
        super(obj, view, i);
        this.w = group;
        this.x = textView;
        this.y = textView2;
        this.z = barrier;
        this.A = view2;
        this.B = constraintLayout;
        this.C = textView3;
        this.D = textView4;
        this.E = guideline;
        this.F = guideline2;
        this.G = switchCompat;
        this.H = textView5;
        this.I = olcToolbar;
        this.J = space;
    }
}
