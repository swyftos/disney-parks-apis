package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.s0;
import javax.inject.Inject;
import kotlin.Unit;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class AboutActivity extends com.disney.wdpro.support.activities.a implements com.disney.wdpro.park.fragments.d.a {

    @Inject
    public b20.b finderConfiguration;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;
    private ep.y secretSettingsCertValidator;

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) AboutActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(Unit unit) {
        z2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void z2() {
        if (this.parkAppConfiguration.j()) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.w(new Intent((Context) this, (Class<?>) SettingsActivity.class)).navigate();
    }

    protected void A2(boolean z) {
        if (z) {
            return;
        }
        z2();
    }

    @Override // com.disney.wdpro.park.fragments.d.a
    public void X0() {
        A2(this.parkAppConfiguration.j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(new com.disney.wdpro.park.fragments.d()).m().navigate();
        }
        ep.y yVar = new ep.y(this, ((com.disney.wdpro.commons.d) this).crashHelper);
        this.secretSettingsCertValidator = yVar;
        yVar.d().observe(this, new s0() { // from class: com.disney.wdpro.park.activities.a
            public final void onChanged(Object obj) {
                this.a.y2((Unit) obj);
            }
        });
    }

    protected void onResume() {
        super/*com.disney.wdpro.support.activities.p*/.onResume();
    }

    @Override // com.disney.wdpro.park.fragments.d.a
    public void setTitle(String str, String str2) {
        setScreenTitle(str);
        setScreenTitleContentDescription(str2);
    }
}
