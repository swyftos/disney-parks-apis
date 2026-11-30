package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.views.GeneraItemLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityGeneralSettingBinding implements ViewBinding {
    public final GeneraItemLayout generaItemCameraPermission;
    public final GeneraItemLayout generaItemLocationPermission;
    public final GeneraItemLayout generaItemNotificationPermission;
    public final GeneraItemLayout generaItemRecommendNotification;
    public final GeneraItemLayout generaItemShangHaiDisneyNotification;
    public final GeneraItemLayout generaItemWaltDisneyNotification;
    public final GeneraItemLayout generaItemWritePermission;
    public final LinearLayoutCompat notificationLayout;
    public final AppCompatTextView notificationTitleTextView;
    public final LinearLayoutCompat permissionLayout;
    public final AppCompatTextView permissionTitleTextView;
    public final LinearLayoutCompat recommendNotificationLayout;
    public final AppCompatTextView recommendTitleTextView;
    private final LinearLayoutCompat rootView;
    public final View titleBar;

    private ActivityGeneralSettingBinding(LinearLayoutCompat linearLayoutCompat, GeneraItemLayout generaItemLayout, GeneraItemLayout generaItemLayout2, GeneraItemLayout generaItemLayout3, GeneraItemLayout generaItemLayout4, GeneraItemLayout generaItemLayout5, GeneraItemLayout generaItemLayout6, GeneraItemLayout generaItemLayout7, LinearLayoutCompat linearLayoutCompat2, AppCompatTextView appCompatTextView, LinearLayoutCompat linearLayoutCompat3, AppCompatTextView appCompatTextView2, LinearLayoutCompat linearLayoutCompat4, AppCompatTextView appCompatTextView3, View view) {
        this.rootView = linearLayoutCompat;
        this.generaItemCameraPermission = generaItemLayout;
        this.generaItemLocationPermission = generaItemLayout2;
        this.generaItemNotificationPermission = generaItemLayout3;
        this.generaItemRecommendNotification = generaItemLayout4;
        this.generaItemShangHaiDisneyNotification = generaItemLayout5;
        this.generaItemWaltDisneyNotification = generaItemLayout6;
        this.generaItemWritePermission = generaItemLayout7;
        this.notificationLayout = linearLayoutCompat2;
        this.notificationTitleTextView = appCompatTextView;
        this.permissionLayout = linearLayoutCompat3;
        this.permissionTitleTextView = appCompatTextView2;
        this.recommendNotificationLayout = linearLayoutCompat4;
        this.recommendTitleTextView = appCompatTextView3;
        this.titleBar = view;
    }

    public static ActivityGeneralSettingBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.generaItemCameraPermission;
        GeneraItemLayout generaItemLayout = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
        if (generaItemLayout != null) {
            i = R.id.generaItemLocationPermission;
            GeneraItemLayout generaItemLayout2 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
            if (generaItemLayout2 != null) {
                i = R.id.generaItemNotificationPermission;
                GeneraItemLayout generaItemLayout3 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
                if (generaItemLayout3 != null) {
                    i = R.id.generaItemRecommendNotification;
                    GeneraItemLayout generaItemLayout4 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
                    if (generaItemLayout4 != null) {
                        i = R.id.generaItemShangHaiDisneyNotification;
                        GeneraItemLayout generaItemLayout5 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
                        if (generaItemLayout5 != null) {
                            i = R.id.generaItemWaltDisneyNotification;
                            GeneraItemLayout generaItemLayout6 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
                            if (generaItemLayout6 != null) {
                                i = R.id.generaItemWritePermission;
                                GeneraItemLayout generaItemLayout7 = (GeneraItemLayout) ViewBindings.findChildViewById(view, i);
                                if (generaItemLayout7 != null) {
                                    i = R.id.notificationLayout;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                    if (linearLayoutCompat != null) {
                                        i = R.id.notificationTitleTextView;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                        if (appCompatTextView != null) {
                                            i = R.id.permissionLayout;
                                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                            if (linearLayoutCompat2 != null) {
                                                i = R.id.permissionTitleTextView;
                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                if (appCompatTextView2 != null) {
                                                    i = R.id.recommendNotificationLayout;
                                                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayoutCompat3 != null) {
                                                        i = R.id.recommendTitleTextView;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                        if (appCompatTextView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                                                            return new ActivityGeneralSettingBinding((LinearLayoutCompat) view, generaItemLayout, generaItemLayout2, generaItemLayout3, generaItemLayout4, generaItemLayout5, generaItemLayout6, generaItemLayout7, linearLayoutCompat, appCompatTextView, linearLayoutCompat2, appCompatTextView2, linearLayoutCompat3, appCompatTextView3, viewFindChildViewById);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityGeneralSettingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGeneralSettingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_general_setting, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
