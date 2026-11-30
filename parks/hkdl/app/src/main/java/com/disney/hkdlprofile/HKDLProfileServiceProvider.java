package com.disney.hkdlprofile;

import android.content.Context;
import com.disney.hkdlprofile.apiHelper.HKDLCollectableAPIInterface;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H&J8\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0019H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "", "sendSignOut", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "apiInterface", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", "isLoggedIn", "", "getHKDLAvatar", "Lcom/disney/hkdlprofile/model/HKDLAvatar;", "getHKDLUserProfile", "Lcom/disney/hkdlprofile/model/HKDLUserProfile;", "autoLogin", "callback", "getCollectables", "Lcom/disney/hkdlprofile/apiHelper/HKDLCollectableAPIInterface;", "isFeatureEnabled", "featureId", "", "getProfileDeeplinkNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "subFeature", "parameters", "", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLProfileServiceProvider {
    void autoLogin(Context context, HKDLDAPICallInterface callback);

    void getCollectables(Context context, HKDLCollectableAPIInterface callback);

    HKDLAvatar getHKDLAvatar(Context context);

    HKDLUserProfile getHKDLUserProfile(Context context);

    NavigationEntry<?> getProfileDeeplinkNavigationEntry(Context context, String subFeature, Map<String, String> parameters);

    boolean isFeatureEnabled(String featureId);

    boolean isLoggedIn(Context context);

    void sendSignOut(Context context, HKDLDAPICallInterface apiInterface);
}
