package com.disney.wdpro.android.mdx.fragments.add_guest;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.disney.wdpro.reservations_linking_ui.model.AddedFriendModel;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class AddAGuestActivity extends kl.a implements l.e, l.f {
    public static final int ADD_A_GUEST_REQUEST_CODE = 1000;
    private static final String ADD_GUEST_NON_BOOKABLE_PLAN = "Add_guest_non_bookable_flow";
    public static final String EXTRA_FRIEND = "EXTRA_FRIEND";
    public static final String EXTRA_PARTY_MEMBER = "EXTRA_PARTY_MEMBERS";

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) AddAGuestActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p1(Intent intent) {
        setResult(-1, intent);
        onDismiss();
    }

    public static Intent q1(Context context) {
        Intent intentCreateIntent = createIntent(context);
        intentCreateIntent.putExtra(ADD_GUEST_NON_BOOKABLE_PLAN, true);
        return intentCreateIntent;
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l.e
    public void d() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.disney.wdpro.support.activities.k*/.finish();
        overridePendingTransition(vk.a.do_nothing, vk.a.slide_out_to_right);
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l.e
    public void g(AddedFriendModel addedFriendModel, List<SuggestedFriend> list) {
        n1(com.disney.wdpro.android.mdx.fragments.my_plans.add_guest.b.o0(addedFriendModel, list));
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l.f
    public SnowballHeader getHeader() {
        return getSnowballHeader();
    }

    @Override // com.disney.wdpro.android.mdx.fragments.add_guest.l.e
    public void m(Profile profile) {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_FRIEND, (Serializable) profile);
        p1(intent);
    }

    public void onBackPressed() {
        if (com.disney.wdpro.commons.utils.c.a(this)) {
            return;
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            o1(com.disney.wdpro.android.mdx.fragments.my_plans.add_guest.e.g1());
            hideDismissNavigation();
            disableAutoDismissNavigation();
        }
    }
}
