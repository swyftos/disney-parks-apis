package com.disney.wdpro.friendsservices;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0012\u0010\u0016\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/FriendEnvironment;", StringUtils.EMPTY, "assemblyServiceUrl", StringUtils.EMPTY, "getAssemblyServiceUrl", "()Ljava/lang/String;", "gamAssemblyServiceUrl", "getGamAssemblyServiceUrl", "apimExpandServiceUrl", "getApimExpandServiceUrl", "serviceBaseUrl", "getServiceBaseUrl", "friendsByPlansServiceUrl", "getFriendsByPlansServiceUrl", "friendsByPlansAPIURLVersion", StringUtils.EMPTY, "getFriendsByPlansAPIURLVersion", "()I", "gamFriendsByPlansServiceUrl", "getGamFriendsByPlansServiceUrl", "profileServicesUrl", "getProfileServicesUrl", "chargeAccountServiceUrl", "getChargeAccountServiceUrl", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FriendEnvironment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int F_AND_F_FRIENDS_BY_PLANS_NEW_URL_VERSION = 0;
    public static final int F_AND_F_FRIENDS_BY_PLANS_OLD_URL_VERSION = 1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/friendsservices/FriendEnvironment$Companion;", StringUtils.EMPTY, "<init>", "()V", "F_AND_F_FRIENDS_BY_PLANS_NEW_URL_VERSION", StringUtils.EMPTY, "F_AND_F_FRIENDS_BY_PLANS_OLD_URL_VERSION", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int F_AND_F_FRIENDS_BY_PLANS_NEW_URL_VERSION = 0;
        public static final int F_AND_F_FRIENDS_BY_PLANS_OLD_URL_VERSION = 1;

        private Companion() {
        }
    }

    @NotNull
    String getApimExpandServiceUrl();

    @NotNull
    String getAssemblyServiceUrl();

    @NotNull
    String getChargeAccountServiceUrl();

    int getFriendsByPlansAPIURLVersion();

    @NotNull
    String getFriendsByPlansServiceUrl();

    @NotNull
    String getGamAssemblyServiceUrl();

    @NotNull
    String getGamFriendsByPlansServiceUrl();

    @NotNull
    String getProfileServicesUrl();

    @NotNull
    String getServiceBaseUrl();
}
