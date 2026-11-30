package com.go.disney.disneycruise.athome.activity;

import android.view.MenuItem;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class DclFoundationAtHomeActivity$$ExternalSyntheticLambda0 implements NavigationBarView.OnItemSelectedListener {
    public final /* synthetic */ DclFoundationAtHomeActivity f$0;

    public /* synthetic */ DclFoundationAtHomeActivity$$ExternalSyntheticLambda0(DclFoundationAtHomeActivity dclFoundationAtHomeActivity) {
        this.f$0 = dclFoundationAtHomeActivity;
    }

    @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        return this.f$0.onItemSelected(menuItem).booleanValue();
    }
}
