package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;

/* JADX INFO: renamed from: x7.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentUnlockTutorialBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2184z6 extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final OnlineCheckInVideoView x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2184z6(Object obj, View view, int i, ConstraintLayout constraintLayout, OnlineCheckInVideoView onlineCheckInVideoView, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = onlineCheckInVideoView;
        this.y = textView;
        this.z = textView2;
        this.A = olcToolbar;
    }
}
