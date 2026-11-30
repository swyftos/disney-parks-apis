package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.views.GradientView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GuestParkingInformationBinding implements a {
    public final View bottomDivider;
    public final ConstraintLayout detailsContainer;
    public final View divider;
    public final AppCompatTextView garageName;
    public final GradientView gradientView;
    public final Group groupLevel;
    public final ImageView imageView;
    public final RowLevelContainerBinding level;
    public final AppCompatTextView parkName;
    public final ConstraintLayout parkingInfoConstraint;
    private final ConstraintLayout rootView;
    public final RowLevelContainerBinding row;
    public final View verticalDivider;

    private GuestParkingInformationBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, View view2, AppCompatTextView appCompatTextView, GradientView gradientView, Group group, ImageView imageView, RowLevelContainerBinding rowLevelContainerBinding, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout3, RowLevelContainerBinding rowLevelContainerBinding2, View view3) {
        this.rootView = constraintLayout;
        this.bottomDivider = view;
        this.detailsContainer = constraintLayout2;
        this.divider = view2;
        this.garageName = appCompatTextView;
        this.gradientView = gradientView;
        this.groupLevel = group;
        this.imageView = imageView;
        this.level = rowLevelContainerBinding;
        this.parkName = appCompatTextView2;
        this.parkingInfoConstraint = constraintLayout3;
        this.row = rowLevelContainerBinding2;
        this.verticalDivider = view3;
    }

    public static GuestParkingInformationBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        AppCompatTextView appCompatTextViewA;
        Group groupA;
        View viewA2;
        int i = R.id.bottom_divider;
        View viewA3 = b.a(view, i);
        if (viewA3 != null && (constraintLayoutA = b.a(view, (i = R.id.details_container))) != null && (viewA = b.a(view, (i = R.id.divider))) != null && (appCompatTextViewA = b.a(view, (i = R.id.garageName))) != null) {
            i = R.id.gradientView;
            GradientView gradientView = (GradientView) b.a(view, i);
            if (gradientView != null && (groupA = b.a(view, (i = R.id.group_level))) != null) {
                i = R.id.image_view;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null && (viewA2 = b.a(view, (i = R.id.level))) != null) {
                    RowLevelContainerBinding rowLevelContainerBindingBind = RowLevelContainerBinding.bind(viewA2);
                    i = R.id.parkName;
                    AppCompatTextView appCompatTextViewA2 = b.a(view, i);
                    if (appCompatTextViewA2 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i = R.id.row;
                        View viewA4 = b.a(view, i);
                        if (viewA4 != null) {
                            RowLevelContainerBinding rowLevelContainerBindingBind2 = RowLevelContainerBinding.bind(viewA4);
                            i = R.id.vertical_divider;
                            View viewA5 = b.a(view, i);
                            if (viewA5 != null) {
                                return new GuestParkingInformationBinding(constraintLayout, viewA3, constraintLayoutA, viewA, appCompatTextViewA, gradientView, groupA, imageView, rowLevelContainerBindingBind, appCompatTextViewA2, constraintLayout, rowLevelContainerBindingBind2, viewA5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestParkingInformationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestParkingInformationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_parking_information, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
