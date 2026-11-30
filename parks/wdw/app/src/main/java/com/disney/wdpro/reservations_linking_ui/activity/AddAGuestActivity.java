package com.disney.wdpro.reservations_linking_ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.fragment.b;
import com.disney.wdpro.reservations_linking_ui.fragment.c;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.util.List;
import t60.a;

/* JADX INFO: loaded from: classes26.dex */
public class AddAGuestActivity extends a implements b.n, b.o {
    public static final int ADD_A_GUEST_REQUEST_CODE = 1000;
    public static final String EXTRA_FRIEND = "EXTRA_FRIEND";

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) AddAGuestActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j1(Intent intent) {
        setResult(-1, intent);
        onDismiss();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.o
    public void I(boolean z) {
        if (z) {
            getHeader().show();
        } else {
            getHeader().hide();
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.n
    public void d() {
        finish();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.n
    public void g(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        ((d) this).navigator.v(com.disney.wdpro.reservations_linking_ui.fragment.a.h0(addedFriendModel, list)).withAnimations(new g()).navigate();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.o
    public SnowballHeader getHeader() {
        return super.getSnowballHeader();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.n
    public void m(Profile profile) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_FRIEND, (Serializable) profile);
        j1(intent);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            ((d) this).navigator.v(c.X0()).m().navigate();
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.b.o
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
    }
}
