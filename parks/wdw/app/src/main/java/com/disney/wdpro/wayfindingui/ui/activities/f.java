package com.disney.wdpro.wayfindingui.ui.activities;

import android.content.Intent;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public class f {
    public static final String EXTRA_IS_FOUNDATION_SCREEN = "isFoundationScreen";
    private r activity;
    private boolean isFoundationScreen;

    public f(r rVar) {
        this.activity = rVar;
        this.isFoundationScreen = rVar.getIntent().getBooleanExtra("isFoundationScreen", true);
        rVar.findViewById(r90.f.tabContainer).setVisibility(this.isFoundationScreen ? 0 : 8);
    }

    public void a() {
        this.activity.finishAfterTransition();
        if (this.isFoundationScreen) {
            return;
        }
        this.activity.overridePendingTransition(r90.a.do_nothing, r90.a.slide_out_to_right);
    }

    public IntentNavigationEntry.b b(Intent intent) {
        intent.putExtra("isFoundationScreen", this.isFoundationScreen);
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(intent);
        if (this.isFoundationScreen) {
            bVar.x(r90.f.tabContainer, this.activity.getString(i.foundationTransitionName));
            return bVar;
        }
        bVar.withAnimations(new com.disney.wdpro.support.anim.e());
        return bVar;
    }
}
