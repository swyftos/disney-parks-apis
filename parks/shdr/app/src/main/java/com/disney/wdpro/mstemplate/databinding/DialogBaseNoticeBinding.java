package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DialogBaseNoticeBinding implements ViewBinding {
    public final Guideline centerHorizontalGuideline;
    public final View dialogDividerHorizontal;
    public final AppCompatTextView dialogMessage;
    public final NestedScrollView dialogMessageScrollview;
    public final AppCompatTextView dialogPermissionContinueEditing;
    public final AppCompatTextView dialogPermissionExit;
    public final AppCompatTextView dialogTitle;
    private final ConstraintLayout rootView;

    private DialogBaseNoticeBinding(ConstraintLayout constraintLayout, Guideline guideline, View view, AppCompatTextView appCompatTextView, NestedScrollView nestedScrollView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.rootView = constraintLayout;
        this.centerHorizontalGuideline = guideline;
        this.dialogDividerHorizontal = view;
        this.dialogMessage = appCompatTextView;
        this.dialogMessageScrollview = nestedScrollView;
        this.dialogPermissionContinueEditing = appCompatTextView2;
        this.dialogPermissionExit = appCompatTextView3;
        this.dialogTitle = appCompatTextView4;
    }

    public static DialogBaseNoticeBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.center_horizontal_guideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
        if (guideline != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dialog_divider_horizontal))) != null) {
            i = R.id.dialog_message;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
            if (appCompatTextView != null) {
                i = R.id.dialog_message_scrollview;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                if (nestedScrollView != null) {
                    i = R.id.dialog_permission_continue_editing;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                    if (appCompatTextView2 != null) {
                        i = R.id.dialog_permission_exit;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                        if (appCompatTextView3 != null) {
                            i = R.id.dialog_title;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                            if (appCompatTextView4 != null) {
                                return new DialogBaseNoticeBinding((ConstraintLayout) view, guideline, viewFindChildViewById, appCompatTextView, nestedScrollView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogBaseNoticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogBaseNoticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_base_notice, viewGroup, false);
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
