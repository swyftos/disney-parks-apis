package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFacilitySmallIconView;

/* JADX INFO: compiled from: ListItemPhotoListSubHeaderBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class P7 extends ViewDataBinding {
    protected Boolean A;
    protected Boolean B;
    public final PhotoListFacilitySmallIconView w;
    public final TextView x;
    public final TextView y;
    protected String z;

    protected P7(Object obj, View view, int i, PhotoListFacilitySmallIconView photoListFacilitySmallIconView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = photoListFacilitySmallIconView;
        this.x = textView;
        this.y = textView2;
    }

    public abstract void D(Boolean bool);

    public abstract void E(String str);

    public abstract void F(Boolean bool);
}
