package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentPinResetGuestPickerBinding implements a {
    public final GlueTextView pinResetDescription;
    public final ListView pinResetListGuestPicker;
    private final LinearLayout rootView;

    private FragmentPinResetGuestPickerBinding(LinearLayout linearLayout, GlueTextView glueTextView, ListView listView) {
        this.rootView = linearLayout;
        this.pinResetDescription = glueTextView;
        this.pinResetListGuestPicker = listView;
    }

    public static FragmentPinResetGuestPickerBinding bind(View view) {
        int i = R.id.pin_reset_description;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            i = R.id.pinResetListGuestPicker;
            ListView listView = (ListView) b.a(view, i);
            if (listView != null) {
                return new FragmentPinResetGuestPickerBinding((LinearLayout) view, glueTextView, listView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPinResetGuestPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPinResetGuestPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pin_reset_guest_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
