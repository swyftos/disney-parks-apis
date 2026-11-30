package com.disney.wdpro.ticketsandpasses.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.ticketsandpasses.linking.utils.AdjustFontScaleUtils;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesStaticBlockoutCalendarFragment;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesStaticBlockoutCalendarActivity extends f {
    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    public int getLayoutResourceId() {
        return R.layout.activity_static_blockout_calendar;
    }

    public void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AdjustFontScaleUtils.adjustFontScale(this, getResources().getConfiguration());
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.k();
        }
        ((d) this).navigator.v(TicketsAndPassesStaticBlockoutCalendarFragment.newInstance(getIntent().getStringExtra("KEY_INTENT_EXTRA_WEBVIEW_URL"), getIntent().getStringExtra("KEY_INTENT_EXTRA_WEBVIEW_TITLE"))).m().l().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivity(Intent intent) {
        try {
            super/*android.content.Context*/.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
        }
    }
}
