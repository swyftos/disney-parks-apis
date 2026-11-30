package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.camera.CameraPreview;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityCommonIdCardScanBinding implements ViewBinding {
    public final CameraPreview cameraPreview;
    public final RealNameOverlayView overlay;
    public final IncludePhotoScanBottomViewBinding photoScanBottomView;
    private final ConstraintLayout rootView;
    public final IncludeScanViewTitleBinding scanViewTitle;

    private ActivityCommonIdCardScanBinding(ConstraintLayout constraintLayout, CameraPreview cameraPreview, RealNameOverlayView realNameOverlayView, IncludePhotoScanBottomViewBinding includePhotoScanBottomViewBinding, IncludeScanViewTitleBinding includeScanViewTitleBinding) {
        this.rootView = constraintLayout;
        this.cameraPreview = cameraPreview;
        this.overlay = realNameOverlayView;
        this.photoScanBottomView = includePhotoScanBottomViewBinding;
        this.scanViewTitle = includeScanViewTitleBinding;
    }

    public static ActivityCommonIdCardScanBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.camera_preview;
        CameraPreview cameraPreview = (CameraPreview) ViewBindings.findChildViewById(view, i);
        if (cameraPreview != null) {
            i = R.id.overlay;
            RealNameOverlayView realNameOverlayView = (RealNameOverlayView) ViewBindings.findChildViewById(view, i);
            if (realNameOverlayView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.photo_scan_bottom_view))) != null) {
                IncludePhotoScanBottomViewBinding includePhotoScanBottomViewBindingBind = IncludePhotoScanBottomViewBinding.bind(viewFindChildViewById);
                i = R.id.scan_view_title;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (viewFindChildViewById2 != null) {
                    return new ActivityCommonIdCardScanBinding((ConstraintLayout) view, cameraPreview, realNameOverlayView, includePhotoScanBottomViewBindingBind, IncludeScanViewTitleBinding.bind(viewFindChildViewById2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityCommonIdCardScanBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCommonIdCardScanBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_common_id_card_scan, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
