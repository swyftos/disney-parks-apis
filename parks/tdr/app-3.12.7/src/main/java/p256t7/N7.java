package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PhotoListFacilitySmallIconView;

/* JADX INFO: compiled from: ListItemPhotoListSubHeaderBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class N7 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected Boolean f52578A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected Boolean f52579B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PhotoListFacilitySmallIconView f52580w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52582y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected String f52583z;

    protected N7(Object obj, View view, int i10, PhotoListFacilitySmallIconView photoListFacilitySmallIconView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f52580w = photoListFacilitySmallIconView;
        this.f52581x = textView;
        this.f52582y = textView2;
    }

    public abstract void D(Boolean bool);

    public abstract void E(String str);

    public abstract void F(Boolean bool);
}
