package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;

/* JADX INFO: compiled from: ActivityUseDateSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J0 extends ViewDataBinding {
    public final Button A;
    public final TextView B;
    public final View C;
    public final Button D;
    public final TextView E;
    public final Button F;
    public final CardView G;
    public final TextView H;
    public final TextView I;
    public final OlcToolbar J;
    public final GridLayout K;
    public final Group L;
    public final TextView M;
    public final TextView N;
    public final TextView w;
    public final CalendarListView x;
    public final ConstraintLayout y;
    public final ConstraintLayout z;

    protected J0(Object obj, View view, int i, TextView textView, CalendarListView calendarListView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, TextView textView2, View view2, Button button2, TextView textView3, Button button3, CardView cardView, TextView textView4, TextView textView5, OlcToolbar olcToolbar, GridLayout gridLayout, Group group, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.w = textView;
        this.x = calendarListView;
        this.y = constraintLayout;
        this.z = constraintLayout2;
        this.A = button;
        this.B = textView2;
        this.C = view2;
        this.D = button2;
        this.E = textView3;
        this.F = button3;
        this.G = cardView;
        this.H = textView4;
        this.I = textView5;
        this.J = olcToolbar;
        this.K = gridLayout;
        this.L = group;
        this.M = textView6;
        this.N = textView7;
    }
}
