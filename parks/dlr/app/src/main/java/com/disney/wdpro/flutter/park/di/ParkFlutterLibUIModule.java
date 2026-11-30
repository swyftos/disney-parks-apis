package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.disney.wdpro.flutter.park.activities.SearchScreenActivity;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import com.disney.wdpro.flutter.park.fragments.NotificationCenterFragment;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/flutter/park/di/ParkFlutterLibUIModule;", "", "<init>", "()V", "contributeNotificationCenterActivity", "Lcom/disney/wdpro/flutter/park/activities/NotificationCenterActivity;", "contributesNotificationCenterFragment", "Lcom/disney/wdpro/flutter/park/fragments/NotificationCenterFragment;", "contributeSearchScreenActivity", "Lcom/disney/wdpro/flutter/park/activities/SearchScreenActivity;", "contributesSearchScreenFlutterFragment", "Lcom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment;", "contributesFeatureMenuFlutterFragment", "Lcom/disney/wdpro/flutter/park/fragments/FeatureMenuFragment;", "contributesHomeScreenFlutterFragment", "Lcom/disney/wdpro/flutter/park/fragments/HomeScreenFlutterFragment;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ParkFlutterLibUIModule {
    @NotNull
    public abstract NotificationCenterActivity contributeNotificationCenterActivity();

    @NotNull
    public abstract SearchScreenActivity contributeSearchScreenActivity();

    @NotNull
    public abstract FeatureMenuFragment contributesFeatureMenuFlutterFragment();

    @NotNull
    public abstract HomeScreenFlutterFragment contributesHomeScreenFlutterFragment();

    @NotNull
    public abstract NotificationCenterFragment contributesNotificationCenterFragment();

    @NotNull
    public abstract SearchScreenFlutterFragment contributesSearchScreenFlutterFragment();
}
