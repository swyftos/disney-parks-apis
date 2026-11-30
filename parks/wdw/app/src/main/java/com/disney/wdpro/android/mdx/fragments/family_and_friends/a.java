package com.disney.wdpro.android.mdx.fragments.family_and_friends;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class a extends com.disney.wdpro.commons.f {
    public String getAnalyticsPageName() {
        return "tools/profile/familyfriends/managedfriend/profile/invite/faq";
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        requireActivity().setTitle(k.family_friends_title);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(i.fragment_my_account_family_and_friends_invite_faq, viewGroup, false);
    }
}
