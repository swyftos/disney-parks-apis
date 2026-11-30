package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.CallToAction;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PhotoPassCTA extends CallToAction {
    private final Context context;
    private final String photoPassURL;

    public PhotoPassCTA(Context context, String str) {
        this.context = context;
        this.photoPassURL = str;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: getNavigationEntry */
    public NavigationEntry getNavigation() {
        return new IntentNavigationEntry.Builder(new Intent("android.intent.action.VIEW", Uri.parse(this.photoPassURL))).build();
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    public int iconStringResource() {
        return R.string.icon_disney_vision;
    }

    @Override // com.disney.wdpro.support.views.CallToAction
    /* JADX INFO: renamed from: textResource */
    public int getTxt() {
        return com.disney.wdpro.facilityui.R.string.finder_detail_photopass_button;
    }
}
