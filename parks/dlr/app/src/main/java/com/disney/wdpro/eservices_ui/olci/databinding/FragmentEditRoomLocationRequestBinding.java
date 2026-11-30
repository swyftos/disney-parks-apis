package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.input.PickerTextField;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentEditRoomLocationRequestBinding implements a {
    public final Button btnContinue;
    public final DisneyCheckBox chkBoxRoomReadyOverLocation;
    public final ConstraintLayout llContainer;
    public final PickerTextField pickerRoomLocationRequestOne;
    public final PickerTextField pickerRoomLocationRequestTwo;
    private final ConstraintLayout rootView;
    public final TextView txtRoomLocationDisclaimer;

    private FragmentEditRoomLocationRequestBinding(ConstraintLayout constraintLayout, Button button, DisneyCheckBox disneyCheckBox, ConstraintLayout constraintLayout2, PickerTextField pickerTextField, PickerTextField pickerTextField2, TextView textView) {
        this.rootView = constraintLayout;
        this.btnContinue = button;
        this.chkBoxRoomReadyOverLocation = disneyCheckBox;
        this.llContainer = constraintLayout2;
        this.pickerRoomLocationRequestOne = pickerTextField;
        this.pickerRoomLocationRequestTwo = pickerTextField2;
        this.txtRoomLocationDisclaimer = textView;
    }

    public static FragmentEditRoomLocationRequestBinding bind(View view) {
        DisneyCheckBox disneyCheckBoxA;
        PickerTextField pickerTextFieldA;
        int i = R.id.btn_continue;
        Button button = (Button) b.a(view, i);
        if (button != null && (disneyCheckBoxA = b.a(view, (i = R.id.chk_box_room_ready_over_location))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.picker_room_location_request_one;
            PickerTextField pickerTextFieldA2 = b.a(view, i);
            if (pickerTextFieldA2 != null && (pickerTextFieldA = b.a(view, (i = R.id.picker_room_location_request_two))) != null) {
                i = R.id.txt_room_location_disclaimer;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new FragmentEditRoomLocationRequestBinding(constraintLayout, button, disneyCheckBoxA, constraintLayout, pickerTextFieldA2, pickerTextFieldA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentEditRoomLocationRequestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEditRoomLocationRequestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_room_location_request, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
