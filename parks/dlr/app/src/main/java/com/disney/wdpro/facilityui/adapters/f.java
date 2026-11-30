package com.disney.wdpro.facilityui.adapters;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.HyperionButton;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class f extends ie0.b {
    public TextView alertIcon;
    public TextView alertText;
    public FrameLayout buttonContainer;
    public TextView buttonLabel;
    public TextView defaultImage;
    public View divider;
    public TextView facilityFlagIcon;
    public TextView facilityFlagLabel;
    public TextView fastpassIcon;
    public ViewGroup fastpassInfo;
    public TextView fastpassLabel;
    public x finderItem;
    public HyperionButton hyperionButton;
    public ImageView image;
    public FrameLayout imageContainer;
    public TextView location;
    public TextView partySize;
    public TextView status;
    public TextView title;
    public TextView waitTime;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return i == 16 ? super.performAccessibilityAction(view, 262144, bundle) : super.performAccessibilityAction(view, i, bundle);
        }
    }

    public f(View view) {
        super(view);
        this.image = (ImageView) view.findViewById(j2.image);
        this.defaultImage = (TextView) view.findViewById(j2.default_image);
        this.title = (TextView) view.findViewById(j2.txt_title);
        this.location = (TextView) view.findViewById(j2.txt_location);
        this.status = (TextView) view.findViewById(j2.txt_status);
        this.waitTime = (TextView) view.findViewById(j2.txt_wait_time);
        this.partySize = (TextView) view.findViewById(j2.txt_party_size);
        this.facilityFlagIcon = (TextView) view.findViewById(j2.facility_flag_icon);
        this.facilityFlagLabel = (TextView) view.findViewById(j2.facility_flag_label);
        TextView textView = (TextView) view.findViewById(j2.fastpass_icon);
        this.fastpassIcon = textView;
        if (textView != null) {
            textView.setContentDescription(m.a(view.getContext().getString(n2.fastpass_accessibility_icon_voice_over)));
        }
        this.fastpassLabel = (TextView) view.findViewById(j2.fastpass_label);
        this.fastpassInfo = (ViewGroup) view.findViewById(j2.fastpass_info);
        this.divider = view.findViewById(j2.list_divider);
        this.buttonContainer = (FrameLayout) view.findViewById(j2.action_button_container);
        this.hyperionButton = view.findViewById(j2.hyperion_action_button);
        this.buttonLabel = (TextView) view.findViewById(j2.action_button_label);
        this.alertIcon = (TextView) view.findViewById(j2.alert_icon);
        this.alertText = (TextView) view.findViewById(j2.alert_text);
        this.imageContainer = (FrameLayout) view.findViewById(j2.image_container);
        view.setAccessibilityDelegate(new a());
    }
}
