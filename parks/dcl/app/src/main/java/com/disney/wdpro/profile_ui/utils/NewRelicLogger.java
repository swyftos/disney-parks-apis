package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.util.FlexExtKt;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NewRelicLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001:\u0006%&'()*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "", "authzClientId", "<init>", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;Lcom/disney/wdpro/analytics/CrashHelper;Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;", "eventName", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "eventLogType", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "", "logEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "logDebugEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "logInfoEvent", "logWarningEvent", "", "throwable", "logErrorEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Ljava/lang/Throwable;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", "Lcom/disney/wdpro/analytics/CrashHelper;", "Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "newRelicLoggerDataProvider", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "getNewRelicLoggerDataProvider", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "setNewRelicLoggerDataProvider", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;)V", "EventData", "EventDataName", "EventLogType", "EventName", "EventType", "NewRelicLoggerDataProvider", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewRelicLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicLogger.kt\ncom/disney/wdpro/profile_ui/utils/NewRelicLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
public class NewRelicLogger {
    private final String authzClientId;
    private final CrashHelper crashHelper;
    private final EventType eventType;
    private NewRelicLoggerDataProvider newRelicLoggerDataProvider;

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "", "isGuestLoggedIn", "", "()Z", "swid", "", "getSwid", "()Ljava/lang/String;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface NewRelicLoggerDataProvider {
        String getSwid();

        boolean isGuestLoggedIn();
    }

    public NewRelicLogger(EventType eventType, CrashHelper crashHelper, String authzClientId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(authzClientId, "authzClientId");
        this.eventType = eventType;
        this.crashHelper = crashHelper;
        this.authzClientId = authzClientId;
    }

    public final void setNewRelicLoggerDataProvider(NewRelicLoggerDataProvider newRelicLoggerDataProvider) {
        this.newRelicLoggerDataProvider = newRelicLoggerDataProvider;
    }

    public static /* synthetic */ void logDebugEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDebugEvent");
        }
        if ((i & 2) != 0) {
            eventData = new EventData(null, null, null, null, null, null, null, null, null, 511, null);
        }
        newRelicLogger.logDebugEvent(eventName, eventData);
    }

    public final void logDebugEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Debug, eventData);
    }

    public static /* synthetic */ void logInfoEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logInfoEvent");
        }
        if ((i & 2) != 0) {
            eventData = new EventData(null, null, null, null, null, null, null, null, null, 511, null);
        }
        newRelicLogger.logInfoEvent(eventName, eventData);
    }

    public final void logInfoEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Info, eventData);
    }

    public static /* synthetic */ void logWarningEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logWarningEvent");
        }
        if ((i & 2) != 0) {
            eventData = new EventData(null, null, null, null, null, null, null, null, null, 511, null);
        }
        newRelicLogger.logWarningEvent(eventName, eventData);
    }

    public final void logWarningEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Warning, eventData);
    }

    public static /* synthetic */ void logErrorEvent$default(NewRelicLogger newRelicLogger, EventName eventName, Throwable th, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logErrorEvent");
        }
        if ((i & 4) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, 511, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logErrorEvent(eventName, th, eventData2);
    }

    public final void logErrorEvent(EventName eventName, Throwable throwable, EventData eventData) {
        String localizedMessage;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        DLog.d("logErrorEvent(" + eventName + ", " + throwable + ", " + eventData + ")", new Object[0]);
        String localizedMessage2 = throwable.getLocalizedMessage();
        if (localizedMessage2 != null) {
            Intrinsics.checkNotNullExpressionValue(localizedMessage2, "localizedMessage");
            eventData.setErrorDescription(localizedMessage2);
        }
        Throwable cause = throwable.getCause();
        if (cause != null && (localizedMessage = cause.getLocalizedMessage()) != null) {
            Intrinsics.checkNotNullExpressionValue(localizedMessage, "localizedMessage");
            eventData.setErrorReason(localizedMessage);
        }
        logEvent(eventName, EventLogType.Error, eventData);
        if (throwable instanceof Exception) {
            DLog.d("crashHelper.recordHandledException(" + throwable + ")", new Object[0]);
            this.crashHelper.recordHandledException((Exception) throwable);
            return;
        }
        DLog.d("crashHelper.logHandledException(" + throwable + ")", new Object[0]);
        this.crashHelper.logHandledException(throwable);
    }

    private final void logEvent(EventName eventName, EventLogType eventLogType, EventData eventData) {
        NewRelicLoggerDataProvider newRelicLoggerDataProvider;
        String swid;
        DLog.d("logEvent(" + eventName + ", " + eventLogType + ", " + eventData.getMap() + ")", new Object[0]);
        eventData.setLogType(eventLogType);
        eventData.setClientId(this.authzClientId);
        NewRelicLoggerDataProvider newRelicLoggerDataProvider2 = this.newRelicLoggerDataProvider;
        eventData.setLoggedIn(newRelicLoggerDataProvider2 != null ? Boolean.valueOf(newRelicLoggerDataProvider2.isGuestLoggedIn()) : Boolean.FALSE);
        String swid2 = eventData.getSwid();
        if ((swid2 == null || StringsKt.isBlank(swid2)) && (newRelicLoggerDataProvider = this.newRelicLoggerDataProvider) != null && (swid = newRelicLoggerDataProvider.getSwid()) != null && !StringsKt.isBlank(swid)) {
            eventData.setSwid(swid);
        }
        DLog.d("crashHelper.recordCustomEvent(" + this.eventType.getTableName() + ", " + eventName.getKey() + ", " + eventData.getMap() + ")", new Object[0]);
        this.crashHelper.recordCustomEvent(this.eventType.getTableName(), eventName.getKey(), eventData.getMap());
    }

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", "", "tableName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTableName", "()Ljava/lang/String;", "Profile", "ProfileOneId", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EventType {
        Profile("Mobile_Profile"),
        ProfileOneId("Mobile_Profile_OneID");

        private final String tableName;

        EventType(String str) {
            this.tableName = str;
        }

        public final String getTableName() {
            return this.tableName;
        }
    }

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GetTokenSuccess", "GetTokenFailure", "GetGuest", "GetGuestSuccess", "GetGuestFailure", "LaunchLogin", "LoginSuccess", "LoginFailure", "LoginClosed", "LoginPostActionSuccess", "LaunchReauth", "ReauthSuccess", "ReauthFailure", "ReauthClosed", "ReauthPostActionSuccess", "LogoutPostActionSuccess", "LaunchRegistration", "RegistrationSuccess", "RegistrationFailure", "RegistrationClosed", "RegistrationPostActionSuccess", "LaunchUpdateProfile", "UpdateProfileSuccess", "UpdateProfileFailure", "UpdateProfileClosed", "UpdateProfilePostActionSuccess", "ExpandedProfileSuccess", "ExpandedProfileFailure", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EventName {
        GetTokenSuccess("OneID_DataFetch_Tokens_Success"),
        GetTokenFailure("OneID_DataFetch_Tokens_Failure"),
        GetGuest("Get_Guest"),
        GetGuestSuccess("OneID_DataFetch_FullProfile_Success"),
        GetGuestFailure("OneID_DataFetch_FullProfile_Failure"),
        LaunchLogin("Launch_Login"),
        LoginSuccess("Login_Success"),
        LoginFailure("Login_Failure"),
        LoginClosed("Login_Cancelled_User"),
        LoginPostActionSuccess("Login_PostAction_Success"),
        LaunchReauth("Launch_Reauth"),
        ReauthSuccess("Reauth_Success"),
        ReauthFailure("Reauth_Failure"),
        ReauthClosed("SecondarySignIn_Cancelled_User"),
        ReauthPostActionSuccess("SecondarySignIn_PostAction_Success"),
        LogoutPostActionSuccess("Logout_PostAction_Success"),
        LaunchRegistration("Launch_Registration"),
        RegistrationSuccess("Registration_Success"),
        RegistrationFailure("Registration_Failure"),
        RegistrationClosed("Registration_Cancelled_User"),
        RegistrationPostActionSuccess("Registration_PostAction_Success"),
        LaunchUpdateProfile("Launch_Profile"),
        UpdateProfileSuccess("UpdateProfile_Success"),
        UpdateProfileFailure("UpdateProfile_Failure"),
        UpdateProfileClosed("UpdateProfile_Cancelled_User"),
        UpdateProfilePostActionSuccess("UpdateProfile_PostAction_Success"),
        ExpandedProfileSuccess("AggregateProfile_DataFetch_Success"),
        ExpandedProfileFailure("AggregateProfile_DataFetch_Failure");

        private final String key;

        EventName(String str) {
            this.key = str;
        }

        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventDataName;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LogType", "Swid", "IsLoggedIn", "ClientId", "Source", AnalyticsConstants.MY_PLANS_DESTINATION_ACTION, "ErrorCode", "ErrorDescription", "ErrorReason", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EventDataName {
        LogType("logType"),
        Swid("swid"),
        IsLoggedIn("isGuestLoggedIn"),
        ClientId("clientId"),
        Source("source"),
        Destination("destination"),
        ErrorCode(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE),
        ErrorDescription("errorDescription"),
        ErrorReason("errorReason");

        private final String key;

        EventDataName(String str) {
            this.key = str;
        }

        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Debug", "Info", "Warning", com.go.disney.disneycruise.athome.utils.AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EventLogType {
        Debug("debug"),
        Info("info"),
        Warning("warning"),
        Error("error");

        private final String value;

        EventLogType(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: NewRelicLogger.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\u0007\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010 R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010 R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u0010 R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "logType", "", "swid", "", "isLoggedIn", "clientId", "source", "destination", com.go.disney.disneycruise.athome.utils.AnalyticsConstants.WEB_FLOW_ERROR_CODE, "errorDescription", "errorReason", "<init>", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "getLogType", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "setLogType", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;)V", "Ljava/lang/String;", "getSwid", "setSwid", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setLoggedIn", "(Ljava/lang/Boolean;)V", "getClientId", "setClientId", "Ljava/lang/Object;", "getSource", "()Ljava/lang/Object;", "setSource", "(Ljava/lang/Object;)V", "getDestination", "setDestination", "getErrorCode", "setErrorCode", "getErrorDescription", "setErrorDescription", "getErrorReason", "setErrorReason", "", "getMap", "()Ljava/util/Map;", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNewRelicLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicLogger.kt\ncom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
    public static final /* data */ class EventData {
        private String clientId;
        private Object destination;
        private String errorCode;
        private String errorDescription;
        private String errorReason;
        private Boolean isLoggedIn;
        private EventLogType logType;
        private Object source;
        private String swid;

        public EventData() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventData)) {
                return false;
            }
            EventData eventData = (EventData) other;
            return this.logType == eventData.logType && Intrinsics.areEqual(this.swid, eventData.swid) && Intrinsics.areEqual(this.isLoggedIn, eventData.isLoggedIn) && Intrinsics.areEqual(this.clientId, eventData.clientId) && Intrinsics.areEqual(this.source, eventData.source) && Intrinsics.areEqual(this.destination, eventData.destination) && Intrinsics.areEqual(this.errorCode, eventData.errorCode) && Intrinsics.areEqual(this.errorDescription, eventData.errorDescription) && Intrinsics.areEqual(this.errorReason, eventData.errorReason);
        }

        public int hashCode() {
            EventLogType eventLogType = this.logType;
            int iHashCode = (eventLogType == null ? 0 : eventLogType.hashCode()) * 31;
            String str = this.swid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.isLoggedIn;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str2 = this.clientId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Object obj = this.source;
            int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.destination;
            int iHashCode6 = (iHashCode5 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            String str3 = this.errorCode;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.errorDescription;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.errorReason;
            return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "EventData(logType=" + this.logType + ", swid=" + this.swid + ", isLoggedIn=" + this.isLoggedIn + ", clientId=" + this.clientId + ", source=" + this.source + ", destination=" + this.destination + ", errorCode=" + this.errorCode + ", errorDescription=" + this.errorDescription + ", errorReason=" + this.errorReason + ")";
        }

        public EventData(EventLogType eventLogType, String str, Boolean bool, String str2, Object obj, Object obj2, String str3, String str4, String str5) {
            this.logType = eventLogType;
            this.swid = str;
            this.isLoggedIn = bool;
            this.clientId = str2;
            this.source = obj;
            this.destination = obj2;
            this.errorCode = str3;
            this.errorDescription = str4;
            this.errorReason = str5;
        }

        public /* synthetic */ EventData(EventLogType eventLogType, String str, Boolean bool, String str2, Object obj, Object obj2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : eventLogType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : obj, (i & 32) != 0 ? null : obj2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5);
        }

        public final void setLogType(EventLogType eventLogType) {
            this.logType = eventLogType;
        }

        public final String getSwid() {
            return this.swid;
        }

        public final void setSwid(String str) {
            this.swid = str;
        }

        public final void setLoggedIn(Boolean bool) {
            this.isLoggedIn = bool;
        }

        public final void setClientId(String str) {
            this.clientId = str;
        }

        public final void setErrorDescription(String str) {
            this.errorDescription = str;
        }

        public final void setErrorReason(String str) {
            this.errorReason = str;
        }

        public final Map<String, Object> getMap() {
            Object name;
            String key = EventDataName.LogType.getKey();
            EventLogType eventLogType = this.logType;
            Object name2 = null;
            Pair pair = TuplesKt.to(key, eventLogType != null ? eventLogType.getValue() : null);
            Pair pair2 = TuplesKt.to(EventDataName.Swid.getKey(), this.swid);
            String key2 = EventDataName.Source.getKey();
            Object obj = this.source;
            if (obj != null) {
                name = obj instanceof String ? obj : null;
                if (name == null) {
                    name = obj.getClass().getName();
                }
            } else {
                name = null;
            }
            Pair pair3 = TuplesKt.to(key2, name);
            String key3 = EventDataName.Destination.getKey();
            Object obj2 = this.destination;
            if (obj2 != null) {
                name2 = obj2 instanceof String ? obj2 : null;
                if (name2 == null) {
                    name2 = obj2.getClass().getName();
                }
            }
            return FlexExtKt.removeNullValues(MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(key3, name2), TuplesKt.to(EventDataName.ClientId.getKey(), this.clientId), TuplesKt.to(EventDataName.IsLoggedIn.getKey(), this.isLoggedIn), TuplesKt.to(EventDataName.ErrorCode.getKey(), this.errorCode), TuplesKt.to(EventDataName.ErrorDescription.getKey(), this.errorDescription), TuplesKt.to(EventDataName.ErrorReason.getKey(), this.errorReason)));
        }
    }
}
