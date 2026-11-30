package com.disney.wdpro.recommender.services.model;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderUserUtils;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderUserUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderUserUtils$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "isNewUser", "(Lcom/disney/wdpro/httpclient/authentication/f;Landroid/content/SharedPreferences;)Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isNewUser(@NotNull f authenticationManager, @NotNull SharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            return (authenticationManager.isUserAuthenticated() && Intrinsics.areEqual(authenticationManager.getUserSwid(), sharedPreferences.getString(RecommenderConstants.LAST_USER_ID, ""))) ? false : true;
        }

        private Companion() {
        }
    }
}
