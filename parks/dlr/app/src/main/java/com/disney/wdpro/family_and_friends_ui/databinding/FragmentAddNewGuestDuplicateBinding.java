package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.profile_ui.ui.views.FixedHeightListView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAddNewGuestDuplicateBinding implements a {
    public final GlueTextHyperionButton addGuestButton;
    public final GlueTextHyperionButton doNotAddGuestButton;
    public final FixedHeightListView existingDuplicateFriendsList;
    public final FriendsFamilyGuestDuplicateItemBinding friendsFamilyGuestDuplicateItem;
    public final ScrollView mepScrollView;
    private final ScrollView rootView;

    private FragmentAddNewGuestDuplicateBinding(ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton, GlueTextHyperionButton glueTextHyperionButton2, FixedHeightListView fixedHeightListView, FriendsFamilyGuestDuplicateItemBinding friendsFamilyGuestDuplicateItemBinding, ScrollView scrollView2) {
        this.rootView = scrollView;
        this.addGuestButton = glueTextHyperionButton;
        this.doNotAddGuestButton = glueTextHyperionButton2;
        this.existingDuplicateFriendsList = fixedHeightListView;
        this.friendsFamilyGuestDuplicateItem = friendsFamilyGuestDuplicateItemBinding;
        this.mepScrollView = scrollView2;
    }

    public static FragmentAddNewGuestDuplicateBinding bind(View view) {
        FixedHeightListView fixedHeightListViewA;
        View viewA;
        int i = R.id.add_guest_button;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.do_not_add_guest_button;
            GlueTextHyperionButton glueTextHyperionButton2 = (GlueTextHyperionButton) b.a(view, i);
            if (glueTextHyperionButton2 != null && (fixedHeightListViewA = b.a(view, (i = R.id.existing_duplicate_friends_list))) != null && (viewA = b.a(view, (i = R.id.friends_family_guest_duplicate_item))) != null) {
                ScrollView scrollView = (ScrollView) view;
                return new FragmentAddNewGuestDuplicateBinding(scrollView, glueTextHyperionButton, glueTextHyperionButton2, fixedHeightListViewA, FriendsFamilyGuestDuplicateItemBinding.bind(viewA), scrollView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddNewGuestDuplicateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddNewGuestDuplicateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_new_guest_duplicate, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
