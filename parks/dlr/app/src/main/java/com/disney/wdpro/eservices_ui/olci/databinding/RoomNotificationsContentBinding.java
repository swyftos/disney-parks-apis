package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomNotificationsContentBinding implements a {
    public final RoomNotificationFooterBinding rncFooter;
    public final LabelTextFieldWithCheckbox rncTextFieldEmail;
    public final LabelTextFieldWithCheckbox rncTextFieldMobile;
    public final TextView rncTxtResortArrivalDetail;
    private final ConstraintLayout rootView;

    private RoomNotificationsContentBinding(ConstraintLayout constraintLayout, RoomNotificationFooterBinding roomNotificationFooterBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox2, TextView textView) {
        this.rootView = constraintLayout;
        this.rncFooter = roomNotificationFooterBinding;
        this.rncTextFieldEmail = labelTextFieldWithCheckbox;
        this.rncTextFieldMobile = labelTextFieldWithCheckbox2;
        this.rncTxtResortArrivalDetail = textView;
    }

    public static RoomNotificationsContentBinding bind(View view) {
        int i = R.id.rnc_footer;
        View viewA = b.a(view, i);
        if (viewA != null) {
            RoomNotificationFooterBinding roomNotificationFooterBindingBind = RoomNotificationFooterBinding.bind(viewA);
            i = R.id.rnc_text_field_email;
            LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = (LabelTextFieldWithCheckbox) b.a(view, i);
            if (labelTextFieldWithCheckbox != null) {
                i = R.id.rnc_text_field_mobile;
                LabelTextFieldWithCheckbox labelTextFieldWithCheckbox2 = (LabelTextFieldWithCheckbox) b.a(view, i);
                if (labelTextFieldWithCheckbox2 != null) {
                    i = R.id.rnc_txt_resort_arrival_detail;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new RoomNotificationsContentBinding((ConstraintLayout) view, roomNotificationFooterBindingBind, labelTextFieldWithCheckbox, labelTextFieldWithCheckbox2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RoomNotificationsContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RoomNotificationsContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.room_notifications_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
