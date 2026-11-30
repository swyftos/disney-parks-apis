package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentEditNotificationsBinding implements a {
    public final Button btnContinue;
    public final RoomNotificationsContentBinding enfNotificationContent;
    private final ConstraintLayout rootView;
    public final ScrollView scroll;
    public final TextView txtRoomNotificationsIntro;

    private FragmentEditNotificationsBinding(ConstraintLayout constraintLayout, Button button, RoomNotificationsContentBinding roomNotificationsContentBinding, ScrollView scrollView, TextView textView) {
        this.rootView = constraintLayout;
        this.btnContinue = button;
        this.enfNotificationContent = roomNotificationsContentBinding;
        this.scroll = scrollView;
        this.txtRoomNotificationsIntro = textView;
    }

    public static FragmentEditNotificationsBinding bind(View view) {
        View viewA;
        int i = R.id.btn_continue;
        Button button = (Button) b.a(view, i);
        if (button != null && (viewA = b.a(view, (i = R.id.enf_notification_content))) != null) {
            RoomNotificationsContentBinding roomNotificationsContentBindingBind = RoomNotificationsContentBinding.bind(viewA);
            i = R.id.scroll;
            ScrollView scrollView = (ScrollView) b.a(view, i);
            if (scrollView != null) {
                i = R.id.txt_room_notifications_intro;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new FragmentEditNotificationsBinding((ConstraintLayout) view, button, roomNotificationsContentBindingBind, scrollView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentEditNotificationsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEditNotificationsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_edit_notifications, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
