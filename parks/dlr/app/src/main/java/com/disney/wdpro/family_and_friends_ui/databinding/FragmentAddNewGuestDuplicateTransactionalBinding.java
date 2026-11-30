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
public final class FragmentAddNewGuestDuplicateTransactionalBinding implements a {
    public final GlueTextHyperionButton addGuestButton;
    public final FixedHeightListView existingDuplicateFriendsList;
    public final FriendsFamilyGuestDuplicateTransactionalItemBinding friendsFamilyGuestDuplicateItem;
    public final ScrollView mepScrollView;
    private final ScrollView rootView;

    private FragmentAddNewGuestDuplicateTransactionalBinding(ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton, FixedHeightListView fixedHeightListView, FriendsFamilyGuestDuplicateTransactionalItemBinding friendsFamilyGuestDuplicateTransactionalItemBinding, ScrollView scrollView2) {
        this.rootView = scrollView;
        this.addGuestButton = glueTextHyperionButton;
        this.existingDuplicateFriendsList = fixedHeightListView;
        this.friendsFamilyGuestDuplicateItem = friendsFamilyGuestDuplicateTransactionalItemBinding;
        this.mepScrollView = scrollView2;
    }

    public static FragmentAddNewGuestDuplicateTransactionalBinding bind(View view) {
        FixedHeightListView fixedHeightListViewA;
        View viewA;
        int i = R.id.add_guest_button;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton == null || (fixedHeightListViewA = b.a(view, (i = R.id.existing_duplicate_friends_list))) == null || (viewA = b.a(view, (i = R.id.friends_family_guest_duplicate_item))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ScrollView scrollView = (ScrollView) view;
        return new FragmentAddNewGuestDuplicateTransactionalBinding(scrollView, glueTextHyperionButton, fixedHeightListViewA, FriendsFamilyGuestDuplicateTransactionalItemBinding.bind(viewA), scrollView);
    }

    public static FragmentAddNewGuestDuplicateTransactionalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddNewGuestDuplicateTransactionalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_new_guest_duplicate_transactional, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
