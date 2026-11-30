package bs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.olci.ui.views.CustomFloatLabelTextField;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements s9.a {
    public final DisneyCheckBox checkbox;
    private final View rootView;
    public final CustomFloatLabelTextField textfield;

    private c(View view, DisneyCheckBox disneyCheckBox, CustomFloatLabelTextField customFloatLabelTextField) {
        this.rootView = view;
        this.checkbox = disneyCheckBox;
        this.textfield = customFloatLabelTextField;
    }

    public static c a(View view) {
        int i = xr.a.checkbox;
        DisneyCheckBox disneyCheckBoxA = s9.b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = xr.a.textfield;
            CustomFloatLabelTextField customFloatLabelTextField = (CustomFloatLabelTextField) s9.b.a(view, i);
            if (customFloatLabelTextField != null) {
                return new c(view, disneyCheckBoxA, customFloatLabelTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(xr.c.custom_labeltexfield, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
