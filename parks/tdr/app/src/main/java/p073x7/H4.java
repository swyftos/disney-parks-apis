package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentContentConflictBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class H4 extends ViewDataBinding {
    public final B6 w;
    public final TextView x;
    public final OlcToolbar y;

    protected H4(Object obj, View view, int i, B6 b9, TextView textView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = b9;
        this.x = textView;
        this.y = olcToolbar;
    }

    public static H4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static H4 E(LayoutInflater layoutInflater, Object obj) {
        return (H4) ViewDataBinding.q(layoutInflater, R$layout.fragment_content_conflict, (ViewGroup) null, false, obj);
    }
}
