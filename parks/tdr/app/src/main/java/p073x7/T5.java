package p073x7;

import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.list.PaymentOptionsRadioGroupView;

/* JADX INFO: compiled from: FragmentPaymentMethodsChangeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T5 extends ViewDataBinding {
    public final TextView w;
    public final PaymentOptionsRadioGroupView x;
    public final ScrollView y;
    public final OlcToolbar z;

    protected T5(Object obj, View view, int i, TextView textView, PaymentOptionsRadioGroupView paymentOptionsRadioGroupView, ScrollView scrollView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = paymentOptionsRadioGroupView;
        this.y = scrollView;
        this.z = olcToolbar;
    }
}
