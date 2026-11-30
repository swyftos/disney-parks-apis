package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellTemplateDetailTodoListItemBinding implements ViewBinding {
    public final View downLine;
    public final CircleImageView imageIv;
    public final AppCompatTextView indexTv;
    public final MaterialTextView nameTv;
    public final ImageView reminderBgIv;
    public final FrameLayout reminderFl;
    public final MaterialTextView reminderTv;
    private final LinearLayout rootView;
    public final MaterialTextView tagTv;
    public final View upLine;

    private CellTemplateDetailTodoListItemBinding(LinearLayout linearLayout, View view, CircleImageView circleImageView, AppCompatTextView appCompatTextView, MaterialTextView materialTextView, ImageView imageView, FrameLayout frameLayout, MaterialTextView materialTextView2, MaterialTextView materialTextView3, View view2) {
        this.rootView = linearLayout;
        this.downLine = view;
        this.imageIv = circleImageView;
        this.indexTv = appCompatTextView;
        this.nameTv = materialTextView;
        this.reminderBgIv = imageView;
        this.reminderFl = frameLayout;
        this.reminderTv = materialTextView2;
        this.tagTv = materialTextView3;
        this.upLine = view2;
    }

    public static CellTemplateDetailTodoListItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.down_line;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.image_iv;
            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
            if (circleImageView != null) {
                i = R.id.index_tv;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                if (appCompatTextView != null) {
                    i = R.id.name_tv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.reminder_bg_iv;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.reminder_fl;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout != null) {
                                i = R.id.reminder_tv;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.tag_tv;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.up_line))) != null) {
                                        return new CellTemplateDetailTodoListItemBinding((LinearLayout) view, viewFindChildViewById2, circleImageView, appCompatTextView, materialTextView, imageView, frameLayout, materialTextView2, materialTextView3, viewFindChildViewById);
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

    public static CellTemplateDetailTodoListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellTemplateDetailTodoListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_template_detail_todo_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
