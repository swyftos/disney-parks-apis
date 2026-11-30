package com.disney.hkdlprofile.manager;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.NavigationEntry;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface ProfilePluginProvider {
    Intent getLinkAnnualPassIntent(Context context);

    Intent getLinkMainEntrancePassIntent(Context context);

    Intent getMagicBandsIntent(Context context);

    Intent getResetPinIntent(Context context);

    NavigationEntry getSignInCancelNavigationEntry(Context context);
}
