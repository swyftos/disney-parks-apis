package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredRoomNotificationsBinding implements a {
    public final RoomNotificationsContentBinding rncContent;
    private final ConstraintLayout rootView;
    public final TextView rrnTxtRoomNotificationsIntro;
    public final TextView rrnTxtRoomNotificationsTitle;

    private RequiredRoomNotificationsBinding(ConstraintLayout constraintLayout, RoomNotificationsContentBinding roomNotificationsContentBinding, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.rncContent = roomNotificationsContentBinding;
        this.rrnTxtRoomNotificationsIntro = textView;
        this.rrnTxtRoomNotificationsTitle = textView2;
    }

    public static RequiredRoomNotificationsBinding bind(View view) {
        int i = R.id.rnc_content;
        View viewA = b.a(view, i);
        if (viewA != null) {
            RoomNotificationsContentBinding roomNotificationsContentBindingBind = RoomNotificationsContentBinding.bind(viewA);
            int i2 = R.id.rrn_txt_room_notifications_intro;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                i2 = R.id.rrn_txt_room_notifications_title;
                TextView textView2 = (TextView) b.a(view, i2);
                if (textView2 != null) {
                    return new RequiredRoomNotificationsBinding((ConstraintLayout) view, roomNotificationsContentBindingBind, textView, textView2);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RequiredRoomNotificationsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RequiredRoomNotificationsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.required_room_notifications, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
