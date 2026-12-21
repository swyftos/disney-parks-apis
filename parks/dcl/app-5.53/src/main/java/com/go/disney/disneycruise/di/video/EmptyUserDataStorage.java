package com.go.disney.disneycruise.di.video;

import com.disney.wdpro.httpclient.authentication.PublicToken;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.DisneyApplications;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyUserDataStorage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J!\u0010\u000e\u001a\u0004\u0018\u0001H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0017H\u0016J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\rH\u0016J\u001f\u0010\u001f\u001a\u00020\u0005\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0006\u0010 \u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0016J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0019H\u0016¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/di/video/EmptyUserDataStorage;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "<init>", "()V", "deleteApplicationData", "", "appName", "", "deleteCompactProfile", "deletePublicToken", "clientId", "deleteUserData", "getApplicationData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyApplications;", "getCompactProfile", "T", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getPublicToken", "Lcom/disney/wdpro/httpclient/authentication/PublicToken;", "getSessionEvent", "Lcom/disney/wdpro/httpclient/Constants$SessionEvent;", "getUserData", "Lcom/disney/wdpro/httpclient/authentication/model/DisneyUser;", "resetSessionEvent", "setSessionEvent", "sessionEvent", "storeApplicationData", "data", "storeCompactProfile", "compactProfile", "(Ljava/lang/Object;)V", "storePublicToken", Constants.TOKEN_KEY, "storeUserData", "user", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class EmptyUserDataStorage implements UserDataStorage {
    public void deleteApplicationData(String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
    }

    public void deleteCompactProfile() {
    }

    public void deletePublicToken(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
    }

    public void deleteUserData() {
    }

    public DisneyApplications getApplicationData(String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        return null;
    }

    public <T> T getCompactProfile(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    public PublicToken getPublicToken(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        return null;
    }

    public DisneyUser getUserData() {
        return null;
    }

    public void resetSessionEvent() {
    }

    public void setSessionEvent(com.disney.wdpro.httpclient.Constants.SessionEvent sessionEvent) {
        Intrinsics.checkNotNullParameter(sessionEvent, "sessionEvent");
    }

    public void storeApplicationData(String appName, DisneyApplications data) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public <T> void storeCompactProfile(T compactProfile) {
        Intrinsics.checkNotNullParameter(compactProfile, "compactProfile");
    }

    public void storePublicToken(String clientId, PublicToken token) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(token, Constants.TOKEN_KEY);
    }

    public void storeUserData(DisneyUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public com.disney.wdpro.httpclient.Constants.SessionEvent getSessionEvent() {
        return com.disney.wdpro.httpclient.Constants.SessionEvent.GENERIC;
    }
}
