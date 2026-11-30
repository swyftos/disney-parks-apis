package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lzm0/i;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", "requestReAuthentication", "()Lzm0/i;", "LoginResult", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MALoginNavigator {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LoginResult {
        SUCCESS,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LoginResult> getEntries() {
            return $ENTRIES;
        }
    }

    @NotNull
    i<LoginResult> requestReAuthentication();
}
