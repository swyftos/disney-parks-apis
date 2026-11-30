package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.views.CustomFloatLabelTextField;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CustomLabeltexfieldBinding implements a {
    public final DisneyCheckBox checkbox;
    private final View rootView;
    public final CustomFloatLabelTextField textfield;

    private CustomLabeltexfieldBinding(View view, DisneyCheckBox disneyCheckBox, CustomFloatLabelTextField customFloatLabelTextField) {
        this.rootView = view;
        this.checkbox = disneyCheckBox;
        this.textfield = customFloatLabelTextField;
    }

    public static CustomLabeltexfieldBinding bind(View view) {
        int i = R.id.checkbox;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = R.id.textfield;
            CustomFloatLabelTextField customFloatLabelTextField = (CustomFloatLabelTextField) b.a(view, i);
            if (customFloatLabelTextField != null) {
                return new CustomLabeltexfieldBinding(view, disneyCheckBoxA, customFloatLabelTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomLabeltexfieldBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.custom_labeltexfield, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
