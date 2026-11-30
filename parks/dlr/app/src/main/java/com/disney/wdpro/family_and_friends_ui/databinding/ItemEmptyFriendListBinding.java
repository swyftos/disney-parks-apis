package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemEmptyFriendListBinding implements a {
    private final LinearLayout rootView;

    private ItemEmptyFriendListBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static ItemEmptyFriendListBinding bind(View view) {
        if (view != null) {
            return new ItemEmptyFriendListBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemEmptyFriendListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemEmptyFriendListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_empty_friend_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
