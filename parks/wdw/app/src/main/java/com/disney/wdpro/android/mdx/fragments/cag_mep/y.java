package com.disney.wdpro.android.mdx.fragments.cag_mep;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.android.mdx.activities.profile.MepActivity;

/* JADX INFO: loaded from: classes33.dex */
public class y extends com.disney.wdpro.commons.f {
    private MepActivity mepActivity;

    public static y h0() {
        return new y();
    }

    public String getAnalyticsPageName() {
        return "tools/profile/aboutme/edit/mep/add";
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(vk.i.fragment_mep_secondary_pass_information, viewGroup, false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        try {
            MepActivity mepActivityRequireActivity = requireActivity();
            this.mepActivity = mepActivityRequireActivity;
            mepActivityRequireActivity.setTitle(com.disney.wdpro.commons.utils.m.a(getString(vk.k.secondary_pass_screen_title)));
        } catch (ClassCastException unused) {
            throw new ClassCastException(requireActivity().toString() + " should be a MepActivity");
        }
    }
}
