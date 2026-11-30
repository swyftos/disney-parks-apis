package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.s0;
import com.disney.wdpro.dash.couchbase.C0043w;
import javax.inject.Inject;
import kotlin.Unit;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class AboutActivity extends com.disney.wdpro.support.activities.a implements com.disney.wdpro.park.fragments.d.a {

    @Inject
    public com.disney.wdpro.park.finder.b finderConfiguration;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;
    private C0043w secretSettingsCertValidator;

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) AboutActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Unit unit) {
        m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m0() {
        if (this.parkAppConfiguration.j()) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).navigator.w(new Intent((Context) this, (Class<?>) SettingsActivity.class)).navigate();
    }

    protected void n0(boolean z) {
        if (z) {
            return;
        }
        m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(new com.disney.wdpro.park.fragments.d()).m().navigate();
        }
        C0043w c0043w = new C0043w(this, ((com.disney.wdpro.commons.d) this).crashHelper);
        this.secretSettingsCertValidator = c0043w;
        c0043w.d().observe(this, new s0() { // from class: com.disney.wdpro.park.activities.a
            public final void onChanged(Object obj) {
                this.a.l0((Unit) obj);
            }
        });
    }

    protected void onResume() {
        super/*com.disney.wdpro.support.activities.p*/.onResume();
    }

    @Override // com.disney.wdpro.park.fragments.d.a
    public void q() {
        n0(this.parkAppConfiguration.j());
    }

    @Override // com.disney.wdpro.park.fragments.d.a
    public void setTitle(String str, String str2) {
        setScreenTitle(str);
        setScreenTitleContentDescription(str2);
    }
}
