package com.disney.wdpro.support.activities;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Deprecated
public class t extends r implements k70.a, com.disney.wdpro.support.widget.q {
    protected View fragmentContainer;
    protected SnowballHeader snowballHeader;
    protected ViewGroup snowballHeaderContainer;

    @Override // com.disney.wdpro.support.activities.p
    protected int getLayoutResourceId() {
        return j70.i.activity_swipe_to_dismiss_with_header;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.r, com.disney.wdpro.support.activities.p
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.snowballHeaderContainer = (ViewGroup) findViewById(j70.g.snowball_header_container);
        this.snowballHeader = (SnowballHeader) findViewById(j70.g.snowball_header);
        this.fragmentContainer = findViewById(j70.g.fragment_container);
        setScreenTitle(getIntent().getStringExtra("EXTRA_SCREEN_TITLE"));
    }

    @Override // com.disney.wdpro.support.widget.q
    public void setScreenTitle(CharSequence charSequence) {
        this.snowballHeader.setHeaderTitle(charSequence);
    }

    @Override // k70.a
    public void setScreenTitleContentDescription(String str) {
        this.snowballHeader.setTitleContentDescription(str);
    }
}
