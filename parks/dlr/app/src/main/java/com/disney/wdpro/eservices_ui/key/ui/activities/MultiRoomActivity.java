package com.disney.wdpro.eservices_ui.key.ui.activities;

import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.eservices_ui.key.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.MultiRoomFragment;
import com.disney.wdpro.eservices_ui.key.ui.fragments.interfaces.HeaderHandler;
import com.disney.wdpro.support.activities.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class MultiRoomActivity extends f implements HeaderHandler {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_unlock);
        if (bundle == null) {
            ((d) this).navigator.v(MultiRoomFragment.newInstance((ArrayList) ((List) getIntent().getSerializableExtra(BaseUnlockActivity.EXTRA_ROOMS_LIST)))).m().o(R.id.fragment_container).navigate();
        }
        getStackComponent().hideDismissNavigation();
    }

    public void returnToDigitalKeyScreen() {
        ((d) this).navigator.j();
    }

    @Override // com.disney.wdpro.eservices_ui.key.ui.fragments.interfaces.HeaderHandler
    public void setToolbarTitleAndContentDescription(String str, String str2) {
        getStackComponent().setTitleAndContentDescription(str, str2);
    }
}
