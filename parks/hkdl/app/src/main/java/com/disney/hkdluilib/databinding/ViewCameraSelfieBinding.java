package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ViewCameraSelfieBinding implements a {
    public final ImageView avatar;
    public final View cameraAreaBackground;
    public final TextView cameraHints;
    public final ImageView capturedImage;
    public final LinearLayout confirmBottomButtonVC;
    public final HyperionButton confirmButton;
    public final TextView disabledLabel;
    public final ImageView flipCameraButton;
    public final HyperionButton permissionDeniedButton;
    public final LinearLayout permissionDeniedContainer;
    public final TextView permissionDeniedLabel;
    public final PreviewView preview;
    public final TextView retake;
    private final ConstraintLayout rootView;
    public final ImageView takePictureButton;

    private ViewCameraSelfieBinding(ConstraintLayout constraintLayout, ImageView imageView, View view, TextView textView, ImageView imageView2, LinearLayout linearLayout, HyperionButton hyperionButton, TextView textView2, ImageView imageView3, HyperionButton hyperionButton2, LinearLayout linearLayout2, TextView textView3, PreviewView previewView, TextView textView4, ImageView imageView4) {
        this.rootView = constraintLayout;
        this.avatar = imageView;
        this.cameraAreaBackground = view;
        this.cameraHints = textView;
        this.capturedImage = imageView2;
        this.confirmBottomButtonVC = linearLayout;
        this.confirmButton = hyperionButton;
        this.disabledLabel = textView2;
        this.flipCameraButton = imageView3;
        this.permissionDeniedButton = hyperionButton2;
        this.permissionDeniedContainer = linearLayout2;
        this.permissionDeniedLabel = textView3;
        this.preview = previewView;
        this.retake = textView4;
        this.takePictureButton = imageView4;
    }

    public static ViewCameraSelfieBinding bind(View view) {
        View viewA;
        HyperionButton hyperionButtonA;
        HyperionButton hyperionButtonA2;
        PreviewView previewViewA;
        int i = R.id.avatar;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (viewA = b.a(view, (i = R.id.cameraAreaBackground))) != null) {
            i = R.id.cameraHints;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.capturedImage;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null) {
                    i = R.id.confirmBottomButtonVC;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (hyperionButtonA = b.a(view, (i = R.id.confirmButton))) != null) {
                        i = R.id.disabledLabel;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.flipCameraButton;
                            ImageView imageView3 = (ImageView) b.a(view, i);
                            if (imageView3 != null && (hyperionButtonA2 = b.a(view, (i = R.id.permissionDeniedButton))) != null) {
                                i = R.id.permissionDeniedContainer;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.permissionDeniedLabel;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null && (previewViewA = b.a(view, (i = R.id.preview))) != null) {
                                        i = R.id.retake;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.takePictureButton;
                                            ImageView imageView4 = (ImageView) b.a(view, i);
                                            if (imageView4 != null) {
                                                return new ViewCameraSelfieBinding((ConstraintLayout) view, imageView, viewA, textView, imageView2, linearLayout, hyperionButtonA, textView2, imageView3, hyperionButtonA2, linearLayout2, textView3, previewViewA, textView4, imageView4);
                                            }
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

    public static ViewCameraSelfieBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCameraSelfieBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_camera_selfie, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
