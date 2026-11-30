package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RoomNotificationFooterBinding implements a {
    public final ExpandableView rnfRoomNotificationExpandable;
    public final TextView rnfTxtPrivacyPolicy;
    private final ConstraintLayout rootView;

    private RoomNotificationFooterBinding(ConstraintLayout constraintLayout, ExpandableView expandableView, TextView textView) {
        this.rootView = constraintLayout;
        this.rnfRoomNotificationExpandable = expandableView;
        this.rnfTxtPrivacyPolicy = textView;
    }

    public static RoomNotificationFooterBinding bind(View view) {
        int i = R.id.rnf_room_notification_expandable;
        ExpandableView expandableViewA = b.a(view, i);
        if (expandableViewA != null) {
            i = R.id.rnf_txt_privacy_policy;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new RoomNotificationFooterBinding((ConstraintLayout) view, expandableViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RoomNotificationFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RoomNotificationFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.room_notification_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
