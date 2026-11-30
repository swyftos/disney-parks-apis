package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c implements z9.a {
    public final Button btnAdd;
    public final EditText keyEditText;
    private final LinearLayout rootView;
    public final EditText valueEditText;

    private c(LinearLayout linearLayout, Button button, EditText editText, EditText editText2) {
        this.rootView = linearLayout;
        this.btnAdd = button;
        this.keyEditText = editText;
        this.valueEditText = editText2;
    }

    public static c a(View view) {
        int i = w6.btnAdd;
        Button button = (Button) z9.b.a(view, i);
        if (button != null) {
            i = w6.keyEditText;
            EditText editText = (EditText) z9.b.a(view, i);
            if (editText != null) {
                i = w6.valueEditText;
                EditText editText2 = (EditText) z9.b.a(view, i);
                if (editText2 != null) {
                    return new c((LinearLayout) view, button, editText, editText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.dialog_add_custom_header, viewGroup, false);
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
