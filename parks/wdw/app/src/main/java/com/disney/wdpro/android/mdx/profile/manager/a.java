package com.disney.wdpro.android.mdx.profile.manager;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.android.mdx.activities.profile.MepActivity;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.qr_core.display.ui.QRShowActivity;
import i40.c;
import p50.e;

/* JADX INFO: loaded from: classes33.dex */
@Deprecated
public class a implements ProfilePluginProvider {
    boolean isMepForWebEnabled;
    private final c mepEnvironment;
    private Vendomatic vendomatic;

    public a(c cVar, Vendomatic vendomatic) {
        this.mepEnvironment = cVar;
        this.vendomatic = vendomatic;
    }

    public Intent getLinkAnnualPassIntent(Context context) {
        return null;
    }

    public Intent getLinkMainEntrancePassIntent(Context context) {
        this.isMepForWebEnabled = this.vendomatic.isMepForWebEnabled();
        return this.isMepForWebEnabled ? new Intent("android.intent.action.VIEW", Uri.parse(this.mepEnvironment.q())) : MepActivity.createIntent(context);
    }

    public LinkMembershipItem getLinkMembershipItem() {
        return new LinkMembershipItem.Builder().withLinkMainEntrancePass().build();
    }

    public NavigationEntry getMagicBandsNavigationEntry(Context context) {
        return new DeepLinkNavigationEntry.b(q0.a(context, uy.c.MAGIC_BANDS_AND_MORE.getLink())).k();
    }

    public Intent getResetPinIntent(Context context) {
        return null;
    }

    public Intent getShowQRIntent(Context context) {
        return QRShowActivity.f1(context, e.DEFAULT);
    }

    public NavigationEntry getSignInCancelNavigationEntry(Context context) {
        IntentNavigationEntry.b bVar = new IntentNavigationEntry.b(ProfileTabViewActivity.createTabIntent(context));
        int i = vk.a.do_nothing;
        return bVar.withAnimations(new NavigationEntry.b(i, i)).q().o().m();
    }
}
