package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewRoomNotificationsBinding implements a {
    private final ConstraintLayout rootView;
    public final Button rrnBtnEditNotifications;
    public final RoomNotificationFooterBinding rrnFooter;
    public final TextView rrnTxtEmailNotifDesc;
    public final TextView rrnTxtEmailNotifLabel;
    public final TextView rrnTxtMobileNotifDesc;
    public final TextView rrnTxtMobileNotifLabel;
    public final TextView rrnTxtRoomNotificationsIntro;
    public final TextView rrnTxtRoomNotificationsTitle;

    private ReviewRoomNotificationsBinding(ConstraintLayout constraintLayout, Button button, RoomNotificationFooterBinding roomNotificationFooterBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.rrnBtnEditNotifications = button;
        this.rrnFooter = roomNotificationFooterBinding;
        this.rrnTxtEmailNotifDesc = textView;
        this.rrnTxtEmailNotifLabel = textView2;
        this.rrnTxtMobileNotifDesc = textView3;
        this.rrnTxtMobileNotifLabel = textView4;
        this.rrnTxtRoomNotificationsIntro = textView5;
        this.rrnTxtRoomNotificationsTitle = textView6;
    }

    public static ReviewRoomNotificationsBinding bind(View view) {
        View viewA;
        int i = R.id.rrn_btn_edit_notifications;
        Button button = (Button) b.a(view, i);
        if (button != null && (viewA = b.a(view, (i = R.id.rrn_footer))) != null) {
            RoomNotificationFooterBinding roomNotificationFooterBindingBind = RoomNotificationFooterBinding.bind(viewA);
            i = R.id.rrn_txt_email_notif_desc;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.rrn_txt_email_notif_label;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.rrn_txt_mobile_notif_desc;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.rrn_txt_mobile_notif_label;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.rrn_txt_room_notifications_intro;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                i = R.id.rrn_txt_room_notifications_title;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    return new ReviewRoomNotificationsBinding((ConstraintLayout) view, button, roomNotificationFooterBindingBind, textView, textView2, textView3, textView4, textView5, textView6);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReviewRoomNotificationsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReviewRoomNotificationsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.review_room_notifications, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
