package com.disney.wdpro.android.mdx.application;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: classes32.dex */
public enum k {
    CHARGE_ACCOUNT_ID(0, true, false),
    FAMILY_AND_FRIENDS_PLUS_ME_ID_LIST(0, true, false),
    FASTPASS_PLUS_EXPERIENCES(x.I(1), true, false),
    FRIENDS(x.N(5), true, false),
    FRIEND_AVATAR_UPDATED(x.N(5), true, false),
    LAST_CARD_ADDED(0, true, false),
    LAST_SEEN_USER(0, true, false),
    MAGIC_BANDS_SELF_MANAGED_BANDS_CARDS(0, true, false),
    MAGIC_BANDS_MANAGED_GUESTS_BANDS_CARDS(0, true, false),
    MAGIC_BANDS_ORDERS_NUMBER(x.N(10), true, false),
    MAGIC_BANDS_CAG_BANDS(0, true, false),
    MENUITEM_TO_LAUNCH(0, false, false),
    MY_PLANS_CURRENT_DATE(x.P(30), true, false),
    NAVIGATION_BUNDLE(0, false, false),
    NOTIFICATION_MESSAGES(x.N(5), true, false),
    NOTIFICATION_RECEIVED_INVITES(x.N(5), true, false),
    NOTIFICATION_SENT_INVITES(x.N(5), true, false),
    RESERVATION_ROOMS_AND_PACKAGES(x.I(1), true, false),
    RESERVATION_DINING(x.I(1), true, false),
    SWID(0, true, false),
    TICKETS_AND_PASSES_ACTIVE(x.N(10), true, false),
    TICKETS_AND_PASSES_PAST(x.N(10), true, false),
    TICKETS_AND_PASSES_WILL_CALL_TICKET_ORDER(0, true, false),
    TICKETS_ACTIVE_MAP(x.N(30), true, false),
    TICKETS_PAST_MAP(x.N(30), true, false),
    CAG_MEPS(x.N(5), true, false),
    MAGIC_BAND_MEP(x.N(10), true, false);

    private boolean mSerializable;
    private boolean mSessionManaged;
    private long mTTL;

    k(long j, boolean z, boolean z2) {
        this.mTTL = j;
        this.mSessionManaged = z;
        this.mSerializable = z2;
    }

    public long getTTL() {
        return this.mTTL;
    }

    public boolean isSerializable() {
        return this.mSerializable;
    }

    public boolean isSessionManaged() {
        return this.mSessionManaged;
    }
}
