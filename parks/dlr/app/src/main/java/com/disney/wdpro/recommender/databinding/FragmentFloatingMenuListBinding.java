package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentFloatingMenuListBinding implements a {
    public final ConstraintLayout bounds;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final TextView menuErrorMessageDescription;
    public final TextView menuErrorMessageTitle;
    private final ConstraintLayout rootView;
    public final RecyclerView rvContent;
    public final Group selectionGroup;
    public final TabMenuView tabMenuList;
    public final LinearLayout tooManyItemsSelected;

    private FragmentFloatingMenuListBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, RecyclerView recyclerView, Group group, TabMenuView tabMenuView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.bounds = constraintLayout2;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout3;
        this.menuErrorMessageDescription = textView;
        this.menuErrorMessageTitle = textView2;
        this.rvContent = recyclerView;
        this.selectionGroup = group;
        this.tabMenuList = tabMenuView;
        this.tooManyItemsSelected = linearLayout;
    }

    public static FragmentFloatingMenuListBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA;
        Group groupA;
        TabMenuView tabMenuViewA;
        int i = R.id.bounds;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = R.id.continue_button;
            Button button = (Button) b.a(view, i);
            if (button != null && (constraintLayoutA = b.a(view, (i = R.id.continue_button_container))) != null) {
                i = R.id.menu_error_message_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.menu_error_message_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null && (recyclerViewA = b.a(view, (i = R.id.rv_content))) != null && (groupA = b.a(view, (i = R.id.selection_group))) != null && (tabMenuViewA = b.a(view, (i = R.id.tab_menu_list))) != null) {
                        i = R.id.too_many_items_selected;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            return new FragmentFloatingMenuListBinding((ConstraintLayout) view, constraintLayoutA2, button, constraintLayoutA, textView, textView2, recyclerViewA, groupA, tabMenuViewA, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFloatingMenuListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFloatingMenuListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_floating_menu_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
