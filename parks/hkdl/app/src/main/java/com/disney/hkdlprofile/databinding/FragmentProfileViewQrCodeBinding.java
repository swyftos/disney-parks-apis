package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FragmentProfileViewQrCodeBinding implements a {
    public final HyperionButton btnScanQrCode;
    public final ImageView ivQrCode;
    public final ImageView ivQrRefresh;
    private final ConstraintLayout rootView;
    public final TextView tvCountdownTime;
    public final TextView tvCountdownTitle;
    public final TextView tvIdNumber;

    private FragmentProfileViewQrCodeBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.btnScanQrCode = hyperionButton;
        this.ivQrCode = imageView;
        this.ivQrRefresh = imageView2;
        this.tvCountdownTime = textView;
        this.tvCountdownTitle = textView2;
        this.tvIdNumber = textView3;
    }

    public static FragmentProfileViewQrCodeBinding bind(View view) {
        int i = R.id.btn_scan_qr_code;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.iv_qr_code;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.iv_qr_refresh;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null) {
                    i = R.id.tv_countdown_time;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.tv_countdown_title;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_id_number;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new FragmentProfileViewQrCodeBinding((ConstraintLayout) view, hyperionButtonA, imageView, imageView2, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentProfileViewQrCodeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentProfileViewQrCodeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_profile_view_qr_code, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
