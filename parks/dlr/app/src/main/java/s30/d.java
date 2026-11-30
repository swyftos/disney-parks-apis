package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Spinner;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d implements z9.a {
    public final TextInputEditText keyEditText;
    public final TextInputLayout keyInputLayout;
    public final Spinner keySpinner;
    private final LinearLayout rootView;
    public final TextInputEditText valueEditText;

    private d(LinearLayout linearLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Spinner spinner, TextInputEditText textInputEditText2) {
        this.rootView = linearLayout;
        this.keyEditText = textInputEditText;
        this.keyInputLayout = textInputLayout;
        this.keySpinner = spinner;
        this.valueEditText = textInputEditText2;
    }

    public static d a(View view) {
        TextInputLayout textInputLayoutA;
        TextInputEditText textInputEditTextA;
        int i = w6.keyEditText;
        TextInputEditText textInputEditTextA2 = z9.b.a(view, i);
        if (textInputEditTextA2 != null && (textInputLayoutA = z9.b.a(view, (i = w6.keyInputLayout))) != null) {
            i = w6.keySpinner;
            Spinner spinner = (Spinner) z9.b.a(view, i);
            if (spinner != null && (textInputEditTextA = z9.b.a(view, (i = w6.valueEditText))) != null) {
                return new d((LinearLayout) view, textInputEditTextA2, textInputLayoutA, spinner, textInputEditTextA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static d c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static d d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.dialog_add_debug_remote_configuration, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
