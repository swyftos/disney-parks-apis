package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.media3.ui.PlayerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityTemplatePreviewBinding implements ViewBinding {
    public final View bgTemplateInfo;
    public final ConstraintLayout clCreateNow;
    public final ConstraintLayout clHintTagLocked;
    public final ConstraintLayout clLayoutHintLocked;
    public final LinearLayout constraintLayoutDescription;
    public final ConstraintLayout constraintLayoutHintLocked;
    public final ConstraintLayout constraintLayoutHintTag;
    public final Group groupHintDescription;
    public final Group groupHintLocked;
    public final AppCompatImageView imgHintLocked;
    public final IncludeBaseTitleBinding includeTitle;
    public final PlayerView playerView;
    private final ConstraintLayout rootView;
    public final AppCompatTextView textGoBind;
    public final AppCompatTextView textTemplateTag;
    public final AppCompatTextView textTemplateTagLocked;
    public final DynamicSizingTextView tvCreateNow;
    public final AppCompatTextView tvDescription;
    public final AppCompatTextView tvDuration;
    public final AppCompatTextView tvHintLocked;
    public final AppCompatTextView tvUserName;
    public final AppCompatTextView tvUserNameLocked;
    public final AppCompatTextView tvValidDate;
    public final View viewLineDivider;

    private ActivityTemplatePreviewBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, LinearLayout linearLayout, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, Group group, Group group2, AppCompatImageView appCompatImageView, IncludeBaseTitleBinding includeBaseTitleBinding, PlayerView playerView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, DynamicSizingTextView dynamicSizingTextView, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6, AppCompatTextView appCompatTextView7, AppCompatTextView appCompatTextView8, AppCompatTextView appCompatTextView9, View view2) {
        this.rootView = constraintLayout;
        this.bgTemplateInfo = view;
        this.clCreateNow = constraintLayout2;
        this.clHintTagLocked = constraintLayout3;
        this.clLayoutHintLocked = constraintLayout4;
        this.constraintLayoutDescription = linearLayout;
        this.constraintLayoutHintLocked = constraintLayout5;
        this.constraintLayoutHintTag = constraintLayout6;
        this.groupHintDescription = group;
        this.groupHintLocked = group2;
        this.imgHintLocked = appCompatImageView;
        this.includeTitle = includeBaseTitleBinding;
        this.playerView = playerView;
        this.textGoBind = appCompatTextView;
        this.textTemplateTag = appCompatTextView2;
        this.textTemplateTagLocked = appCompatTextView3;
        this.tvCreateNow = dynamicSizingTextView;
        this.tvDescription = appCompatTextView4;
        this.tvDuration = appCompatTextView5;
        this.tvHintLocked = appCompatTextView6;
        this.tvUserName = appCompatTextView7;
        this.tvUserNameLocked = appCompatTextView8;
        this.tvValidDate = appCompatTextView9;
        this.viewLineDivider = view2;
    }

    public static ActivityTemplatePreviewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.bg_template_info;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null) {
            i = R.id.cl_create_now;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.cl_hint_tag_locked;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R.id.cl_layout_hint_locked;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout3 != null) {
                        i = R.id.constraintLayout_description;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.constraintLayout_hint_locked;
                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout4 != null) {
                                i = R.id.constraintLayout_hint_tag;
                                ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout5 != null) {
                                    i = R.id.group_hint_description;
                                    Group group = (Group) ViewBindings.findChildViewById(view, i);
                                    if (group != null) {
                                        i = R.id.group_hint_locked;
                                        Group group2 = (Group) ViewBindings.findChildViewById(view, i);
                                        if (group2 != null) {
                                            i = R.id.img_hint_locked;
                                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                            if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
                                                IncludeBaseTitleBinding includeBaseTitleBindingBind = IncludeBaseTitleBinding.bind(viewFindChildViewById);
                                                i = R.id.playerView;
                                                PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(view, i);
                                                if (playerView != null) {
                                                    i = R.id.text_go_bind;
                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                    if (appCompatTextView != null) {
                                                        i = R.id.text_template_tag;
                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                        if (appCompatTextView2 != null) {
                                                            i = R.id.text_template_tag_locked;
                                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                            if (appCompatTextView3 != null) {
                                                                i = R.id.tv_create_now;
                                                                DynamicSizingTextView dynamicSizingTextView = (DynamicSizingTextView) ViewBindings.findChildViewById(view, i);
                                                                if (dynamicSizingTextView != null) {
                                                                    i = R.id.tv_description;
                                                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                    if (appCompatTextView4 != null) {
                                                                        i = R.id.tv_duration;
                                                                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (appCompatTextView5 != null) {
                                                                            i = R.id.tv_hint_locked;
                                                                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                            if (appCompatTextView6 != null) {
                                                                                i = R.id.tv_user_name;
                                                                                AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                                if (appCompatTextView7 != null) {
                                                                                    i = R.id.tv_user_name_locked;
                                                                                    AppCompatTextView appCompatTextView8 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (appCompatTextView8 != null) {
                                                                                        i = R.id.tv_valid_date;
                                                                                        AppCompatTextView appCompatTextView9 = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (appCompatTextView9 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_line_divider))) != null) {
                                                                                            return new ActivityTemplatePreviewBinding((ConstraintLayout) view, viewFindChildViewById3, constraintLayout, constraintLayout2, constraintLayout3, linearLayout, constraintLayout4, constraintLayout5, group, group2, appCompatImageView, includeBaseTitleBindingBind, playerView, appCompatTextView, appCompatTextView2, appCompatTextView3, dynamicSizingTextView, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9, viewFindChildViewById2);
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

    public static ActivityTemplatePreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTemplatePreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_template_preview, viewGroup, false);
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
