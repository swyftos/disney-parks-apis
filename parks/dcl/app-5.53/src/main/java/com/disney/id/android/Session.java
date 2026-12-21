package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.TrackerEventKey;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: Session.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001:\u0002%&J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\fJ/\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001d\u0010\u001eR\u001e\u0010$\u001a\u0004\u0018\u00010\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/disney/id/android/Session;", "", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "", "refreshTokenExpired", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Z", "", "loadGuestFromStorage", "(Lcom/disney/id/android/tracker/TrackerEventKey;)V", "shouldGuestBeRefreshed", "isLoggedIn", "()Z", "Lcom/disney/id/android/OptionalConfigs;", "optionalConfigs", "", "conversationId", "end", "(Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "notifyOwnerOfLogout", "()V", "Lcom/disney/id/android/Session$ResultCallback;", "callback", "refreshGuest", "(Lcom/disney/id/android/Session$ResultCallback;Lcom/disney/id/android/OptionalConfigs;Ljava/lang/String;)V", "highTrust", "", "delayUntilRefresh", "sourceEventInfo", "scheduleTokenRefresh", "(JLjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/id/android/Session$Owner;", "getOwner", "()Lcom/disney/id/android/Session$Owner;", "setOwner", "(Lcom/disney/id/android/Session$Owner;)V", "owner", "Owner", "ResultCallback", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Session {

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/Session$Owner;", "", "Lorg/json/JSONObject;", "ppuData", "", "conversationId", "", "tokenRefreshSuccess", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "", "ppus", "tokenRefreshPPU", "(Ljava/util/List;)V", "Lcom/disney/id/android/OneIDError;", "error", "tokenRefreshFailure", "(Lcom/disney/id/android/OneIDError;)V", "notifyOfLogout", "()V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface Owner {
        void notifyOfLogout();

        void tokenRefreshFailure(OneIDError error);

        void tokenRefreshPPU(List<Object> ppus);

        void tokenRefreshSuccess(JSONObject ppuData, String conversationId);
    }

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/Session$ResultCallback;", "", "onFailure", "", "error", "Lcom/disney/id/android/OneIDError;", "onSuccess", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface ResultCallback {
        void onFailure(OneIDError error);

        void onSuccess();
    }

    void end(OptionalConfigs optionalConfigs, String conversationId);

    boolean highTrust();

    boolean isLoggedIn();

    void loadGuestFromStorage(TrackerEventKey trackerEventKey);

    void notifyOwnerOfLogout();

    void refreshGuest(ResultCallback callback, OptionalConfigs optionalConfigs, String conversationId);

    boolean refreshTokenExpired(TrackerEventKey trackerEventKey);

    void scheduleTokenRefresh(long delayUntilRefresh, String conversationId, String sourceEventInfo);

    void setOwner(Owner owner);

    boolean shouldGuestBeRefreshed(TrackerEventKey trackerEventKey);

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static /* synthetic */ void end$default(Session session, OptionalConfigs optionalConfigs, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
            }
            if ((i & 1) != 0) {
                optionalConfigs = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            session.end(optionalConfigs, str);
        }
    }
}
