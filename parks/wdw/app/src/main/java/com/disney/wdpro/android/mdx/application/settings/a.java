package com.disney.wdpro.android.mdx.application.settings;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0019\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u001b\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\u001f\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\t¨\u0006\""}, d2 = {"Lcom/disney/wdpro/android/mdx/application/settings/a;", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "friendEnvironment", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Lcom/disney/wdpro/friendsservices/FriendEnvironment;Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "a", "()I", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "Landroid/content/Context;", C4Constants.LogDomain.DEFAULT, "serviceBaseUrl", "Ljava/lang/String;", "getServiceBaseUrl", "()Ljava/lang/String;", "friendsByPlansServiceUrl", "getFriendsByPlansServiceUrl", "gamFriendsByPlansServiceUrl", "getGamFriendsByPlansServiceUrl", "profileServicesUrl", "getProfileServicesUrl", "assemblyServiceUrl", "getAssemblyServiceUrl", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "apimExpandServiceUrl", "getApimExpandServiceUrl", "chargeAccountServiceUrl", "getChargeAccountServiceUrl", "friendsByPlansAPIURLVersion", "I", "getFriendsByPlansAPIURLVersion", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements FriendEnvironment {

    @NotNull
    private final String apimExpandServiceUrl;

    @NotNull
    private final String assemblyServiceUrl;

    @NotNull
    private final String chargeAccountServiceUrl;

    @NotNull
    private final Context context;

    @NotNull
    private final FriendEnvironment friendEnvironment;
    private final int friendsByPlansAPIURLVersion;

    @NotNull
    private final String friendsByPlansServiceUrl;

    @NotNull
    private final String gamAssemblyServiceUrl;

    @NotNull
    private final String gamFriendsByPlansServiceUrl;

    @NotNull
    private final String profileServicesUrl;

    @NotNull
    private final String serviceBaseUrl;

    public a(@NotNull FriendEnvironment friendEnvironment, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(friendEnvironment, "friendEnvironment");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.friendEnvironment = friendEnvironment;
        this.context = context;
        this.serviceBaseUrl = friendEnvironment.getServiceBaseUrl();
        this.friendsByPlansServiceUrl = friendEnvironment.getFriendsByPlansServiceUrl();
        this.gamFriendsByPlansServiceUrl = friendEnvironment.getGamFriendsByPlansServiceUrl();
        this.profileServicesUrl = friendEnvironment.getProfileServicesUrl();
        this.assemblyServiceUrl = friendEnvironment.getAssemblyServiceUrl();
        this.gamAssemblyServiceUrl = friendEnvironment.getGamAssemblyServiceUrl();
        this.apimExpandServiceUrl = friendEnvironment.getApimExpandServiceUrl();
        this.chargeAccountServiceUrl = friendEnvironment.getChargeAccountServiceUrl();
        this.friendsByPlansAPIURLVersion = a();
    }

    private final int a() {
        String string = x.k(this.context).getString(e.PREF_FRIENDS_BY_PLANS_API, C4Constants.LogDomain.DEFAULT);
        if (string == null || string.length() == 0) {
            return 0;
        }
        return Integer.parseInt(string);
    }

    @NotNull
    public String getApimExpandServiceUrl() {
        return this.apimExpandServiceUrl;
    }

    @NotNull
    public String getAssemblyServiceUrl() {
        return this.assemblyServiceUrl;
    }

    @NotNull
    public String getChargeAccountServiceUrl() {
        return this.chargeAccountServiceUrl;
    }

    public int getFriendsByPlansAPIURLVersion() {
        return this.friendsByPlansAPIURLVersion;
    }

    @NotNull
    public String getFriendsByPlansServiceUrl() {
        return this.friendsByPlansServiceUrl;
    }

    @NotNull
    public String getGamAssemblyServiceUrl() {
        return this.gamAssemblyServiceUrl;
    }

    @NotNull
    public String getGamFriendsByPlansServiceUrl() {
        return this.gamFriendsByPlansServiceUrl;
    }

    @NotNull
    public String getProfileServicesUrl() {
        return this.profileServicesUrl;
    }

    @NotNull
    public String getServiceBaseUrl() {
        return this.serviceBaseUrl;
    }
}
