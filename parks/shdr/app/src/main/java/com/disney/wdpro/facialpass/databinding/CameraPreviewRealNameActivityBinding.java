package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.camera.CameraPreview;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CameraPreviewRealNameActivityBinding implements ViewBinding {
    public final CameraPreview cameraPreview;
    public final ImageView captureImageView;
    public final ScanLoadingViewBinding loadingViewgroup;
    public final ImageView outLineImageView;
    public final RealNameOverlayView overlay;
    private final RelativeLayout rootView;
    public final TextView scanCancelTextview;
    public final TextView scanRetakeTextview;
    public final ImageView switchCameraImageView;
    public final TextView titleTextView;
    public final TextView uploadTextview;

    private CameraPreviewRealNameActivityBinding(RelativeLayout relativeLayout, CameraPreview cameraPreview, ImageView imageView, ScanLoadingViewBinding scanLoadingViewBinding, ImageView imageView2, RealNameOverlayView realNameOverlayView, TextView textView, TextView textView2, ImageView imageView3, TextView textView3, TextView textView4) {
        this.rootView = relativeLayout;
        this.cameraPreview = cameraPreview;
        this.captureImageView = imageView;
        this.loadingViewgroup = scanLoadingViewBinding;
        this.outLineImageView = imageView2;
        this.overlay = realNameOverlayView;
        this.scanCancelTextview = textView;
        this.scanRetakeTextview = textView2;
        this.switchCameraImageView = imageView3;
        this.titleTextView = textView3;
        this.uploadTextview = textView4;
    }

    public static CameraPreviewRealNameActivityBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.camera_preview;
        CameraPreview cameraPreview = (CameraPreview) ViewBindings.findChildViewById(view, i);
        if (cameraPreview != null) {
            i = R.id.capture_image_view;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.loading_viewgroup))) != null) {
                ScanLoadingViewBinding scanLoadingViewBindingBind = ScanLoadingViewBinding.bind(viewFindChildViewById);
                i = R.id.out_line_image_view;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.overlay;
                    RealNameOverlayView realNameOverlayView = (RealNameOverlayView) ViewBindings.findChildViewById(view, i);
                    if (realNameOverlayView != null) {
                        i = R.id.scan_cancel_textview;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.scan_retake_textview;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.switch_camera_image_view;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.title_text_view;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.upload_textview;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            return new CameraPreviewRealNameActivityBinding((RelativeLayout) view, cameraPreview, imageView, scanLoadingViewBindingBind, imageView2, realNameOverlayView, textView, textView2, imageView3, textView3, textView4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CameraPreviewRealNameActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CameraPreviewRealNameActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.camera_preview_real_name_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
