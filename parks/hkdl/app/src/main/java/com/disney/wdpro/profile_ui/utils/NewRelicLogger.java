package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001:\u0006%&'()*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", "eventType", "Lqm/n;", "crashHelper", "", "authzClientId", "<init>", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;Lqm/n;Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;", "eventName", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "eventData", "", "logDebugEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "logInfoEvent", "logWarningEvent", "", "throwable", "logErrorEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Ljava/lang/Throwable;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "eventLogType", "logEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", "Lqm/n;", "Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "newRelicLoggerDataProvider", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "getNewRelicLoggerDataProvider", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "setNewRelicLoggerDataProvider", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;)V", "NewRelicLoggerDataProvider", "EventType", "EventName", "EventDataName", "EventLogType", "EventData", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewRelicLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicLogger.kt\ncom/disney/wdpro/profile_ui/utils/NewRelicLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public class NewRelicLogger {
    private final String authzClientId;
    private final n crashHelper;
    private final EventType eventType;
    private NewRelicLoggerDataProvider newRelicLoggerDataProvider;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b.\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010C\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\u009c\u0001\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00072\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u0006\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001d\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010:8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006P"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "", "logType", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "swid", "", "isLoggedIn", "", "clientId", "identityVersion", "elapsedTime", "", "source", "destination", ResidencyVerificationHandler.ERROR_CODE, "errorDescription", "errorReason", "createAccount", "<init>", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getLogType", "()Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "setLogType", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;)V", "getSwid", "()Ljava/lang/String;", "setSwid", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setLoggedIn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getClientId", "setClientId", "getIdentityVersion", "setIdentityVersion", "getElapsedTime", "()Ljava/lang/Float;", "setElapsedTime", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getSource", "()Ljava/lang/Object;", "setSource", "(Ljava/lang/Object;)V", "getDestination", "setDestination", "getErrorCode", "setErrorCode", "getErrorDescription", "setErrorDescription", "getErrorReason", "setErrorReason", "getCreateAccount", "()Z", "setCreateAccount", "(Z)V", "map", "", "getMap", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNewRelicLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicLogger.kt\ncom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
    public static final /* data */ class EventData {
        private String clientId;
        private boolean createAccount;
        private Object destination;
        private Float elapsedTime;
        private String errorCode;
        private String errorDescription;
        private String errorReason;
        private String identityVersion;
        private Boolean isLoggedIn;
        private EventLogType logType;
        private Object source;
        private String swid;

        public EventData() {
            this(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        }

        public static /* synthetic */ EventData copy$default(EventData eventData, EventLogType eventLogType, String str, Boolean bool, String str2, String str3, Float f, Object obj, Object obj2, String str4, String str5, String str6, boolean z, int i, Object obj3) {
            if ((i & 1) != 0) {
                eventLogType = eventData.logType;
            }
            if ((i & 2) != 0) {
                str = eventData.swid;
            }
            if ((i & 4) != 0) {
                bool = eventData.isLoggedIn;
            }
            if ((i & 8) != 0) {
                str2 = eventData.clientId;
            }
            if ((i & 16) != 0) {
                str3 = eventData.identityVersion;
            }
            if ((i & 32) != 0) {
                f = eventData.elapsedTime;
            }
            if ((i & 64) != 0) {
                obj = eventData.source;
            }
            if ((i & 128) != 0) {
                obj2 = eventData.destination;
            }
            if ((i & 256) != 0) {
                str4 = eventData.errorCode;
            }
            if ((i & 512) != 0) {
                str5 = eventData.errorDescription;
            }
            if ((i & 1024) != 0) {
                str6 = eventData.errorReason;
            }
            if ((i & 2048) != 0) {
                z = eventData.createAccount;
            }
            String str7 = str6;
            boolean z2 = z;
            String str8 = str4;
            String str9 = str5;
            Object obj4 = obj;
            Object obj5 = obj2;
            String str10 = str3;
            Float f2 = f;
            return eventData.copy(eventLogType, str, bool, str2, str10, f2, obj4, obj5, str8, str9, str7, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EventLogType getLogType() {
            return this.logType;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getErrorDescription() {
            return this.errorDescription;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getErrorReason() {
            return this.errorReason;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getCreateAccount() {
            return this.createAccount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSwid() {
            return this.swid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIsLoggedIn() {
            return this.isLoggedIn;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getClientId() {
            return this.clientId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIdentityVersion() {
            return this.identityVersion;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Float getElapsedTime() {
            return this.elapsedTime;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Object getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Object getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        public final EventData copy(EventLogType logType, String swid, Boolean isLoggedIn, String clientId, String identityVersion, Float elapsedTime, Object source, Object destination, String errorCode, String errorDescription, String errorReason, boolean createAccount) {
            return new EventData(logType, swid, isLoggedIn, clientId, identityVersion, elapsedTime, source, destination, errorCode, errorDescription, errorReason, createAccount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventData)) {
                return false;
            }
            EventData eventData = (EventData) other;
            return this.logType == eventData.logType && Intrinsics.areEqual(this.swid, eventData.swid) && Intrinsics.areEqual(this.isLoggedIn, eventData.isLoggedIn) && Intrinsics.areEqual(this.clientId, eventData.clientId) && Intrinsics.areEqual(this.identityVersion, eventData.identityVersion) && Intrinsics.areEqual(this.elapsedTime, eventData.elapsedTime) && Intrinsics.areEqual(this.source, eventData.source) && Intrinsics.areEqual(this.destination, eventData.destination) && Intrinsics.areEqual(this.errorCode, eventData.errorCode) && Intrinsics.areEqual(this.errorDescription, eventData.errorDescription) && Intrinsics.areEqual(this.errorReason, eventData.errorReason) && this.createAccount == eventData.createAccount;
        }

        public final String getClientId() {
            return this.clientId;
        }

        public final boolean getCreateAccount() {
            return this.createAccount;
        }

        public final Object getDestination() {
            return this.destination;
        }

        public final Float getElapsedTime() {
            return this.elapsedTime;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorDescription() {
            return this.errorDescription;
        }

        public final String getErrorReason() {
            return this.errorReason;
        }

        public final String getIdentityVersion() {
            return this.identityVersion;
        }

        public final EventLogType getLogType() {
            return this.logType;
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
            return v80.i.c(MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(key3, name2), TuplesKt.to(EventDataName.ClientId.getKey(), this.clientId), TuplesKt.to(EventDataName.IdentityVersion.getKey(), this.identityVersion), TuplesKt.to(EventDataName.ElapsedTime.getKey(), this.elapsedTime), TuplesKt.to(EventDataName.IsLoggedIn.getKey(), this.isLoggedIn), TuplesKt.to(EventDataName.ErrorCode.getKey(), this.errorCode), TuplesKt.to(EventDataName.ErrorDescription.getKey(), this.errorDescription), TuplesKt.to(EventDataName.ErrorReason.getKey(), this.errorReason)}));
        }

        public final Object getSource() {
            return this.source;
        }

        public final String getSwid() {
            return this.swid;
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
            String str3 = this.identityVersion;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Float f = this.elapsedTime;
            int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
            Object obj = this.source;
            int iHashCode7 = (iHashCode6 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.destination;
            int iHashCode8 = (iHashCode7 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            String str4 = this.errorCode;
            int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.errorDescription;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.errorReason;
            return ((iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.createAccount);
        }

        public final Boolean isLoggedIn() {
            return this.isLoggedIn;
        }

        public final void setClientId(String str) {
            this.clientId = str;
        }

        public final void setCreateAccount(boolean z) {
            this.createAccount = z;
        }

        public final void setDestination(Object obj) {
            this.destination = obj;
        }

        public final void setElapsedTime(Float f) {
            this.elapsedTime = f;
        }

        public final void setErrorCode(String str) {
            this.errorCode = str;
        }

        public final void setErrorDescription(String str) {
            this.errorDescription = str;
        }

        public final void setErrorReason(String str) {
            this.errorReason = str;
        }

        public final void setIdentityVersion(String str) {
            this.identityVersion = str;
        }

        public final void setLogType(EventLogType eventLogType) {
            this.logType = eventLogType;
        }

        public final void setLoggedIn(Boolean bool) {
            this.isLoggedIn = bool;
        }

        public final void setSource(Object obj) {
            this.source = obj;
        }

        public final void setSwid(String str) {
            this.swid = str;
        }

        public String toString() {
            return "EventData(logType=" + this.logType + ", swid=" + this.swid + ", isLoggedIn=" + this.isLoggedIn + ", clientId=" + this.clientId + ", identityVersion=" + this.identityVersion + ", elapsedTime=" + this.elapsedTime + ", source=" + this.source + ", destination=" + this.destination + ", errorCode=" + this.errorCode + ", errorDescription=" + this.errorDescription + ", errorReason=" + this.errorReason + ", createAccount=" + this.createAccount + ")";
        }

        public EventData(EventLogType eventLogType, String str, Boolean bool, String str2, String str3, Float f, Object obj, Object obj2, String str4, String str5, String str6, boolean z) {
            this.logType = eventLogType;
            this.swid = str;
            this.isLoggedIn = bool;
            this.clientId = str2;
            this.identityVersion = str3;
            this.elapsedTime = f;
            this.source = obj;
            this.destination = obj2;
            this.errorCode = str4;
            this.errorDescription = str5;
            this.errorReason = str6;
            this.createAccount = z;
        }

        public /* synthetic */ EventData(EventLogType eventLogType, String str, Boolean bool, String str2, String str3, Float f, Object obj, Object obj2, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : eventLogType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : f, (i & 64) != 0 ? null : obj, (i & 128) != 0 ? null : obj2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventDataName;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "LogType", "Swid", "IsLoggedIn", "ClientId", "IdentityVersion", "ElapsedTime", LightBoxNavigationEntry.SOURCE, LightBoxNavigationEntry.DESTINATION, "ErrorCode", "ErrorDescription", "ErrorReason", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventDataName {
        LogType("logType"),
        Swid("swid"),
        IsLoggedIn("isGuestLoggedIn"),
        ClientId("clientId"),
        IdentityVersion("identityVersion"),
        ElapsedTime("elapsedTime"),
        Source("source"),
        Destination("destination"),
        ErrorCode(ResidencyVerificationHandler.ERROR_CODE),
        ErrorDescription("errorDescription"),
        ErrorReason("errorReason");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String key;

        EventDataName(String str) {
            this.key = str;
        }

        public static EnumEntries<EventDataName> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "", com.disney.wdpro.service.utils.Constants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Debug", "Info", "Warning", "Error", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventLogType {
        Debug("debug"),
        Info("info"),
        Warning("warning"),
        Error("error");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        EventLogType(String str) {
            this.value = str;
        }

        public static EnumEntries<EventLogType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "GetTokenFailure", "GetGuestFailure", "LaunchIdentityFlow", "LoginSuccess", "RegistrationSuccess", "IdentityFlowFailure", "LaunchReauth", "ReauthSuccess", "ReauthFailure", "LogoutPostActionSuccess", "LaunchUpdateProfile", "UpdateProfileSuccess", "UpdateProfileFailure", "DeleteAccountSuccess", "ExpandedProfileSuccess", "ExpandedProfileFailure", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventName {
        GetTokenFailure("GetToken_Failure"),
        GetGuestFailure("GetGuest_Failure"),
        LaunchIdentityFlow("LaunchIdentityFlow"),
        LoginSuccess("Login_Success"),
        RegistrationSuccess("Registration_Success"),
        IdentityFlowFailure("IdentityFlow_Failure"),
        LaunchReauth("LaunchReauth"),
        ReauthSuccess("Reauth_Success"),
        ReauthFailure("Reauth_Failure"),
        LogoutPostActionSuccess("Logout_PostAction_Success"),
        LaunchUpdateProfile("LaunchProfile"),
        UpdateProfileSuccess("Profile_Success"),
        UpdateProfileFailure("Profile_Failure"),
        DeleteAccountSuccess("DeleteAccount_Success"),
        ExpandedProfileSuccess("AggregateProfile_DataFetch_Success"),
        ExpandedProfileFailure("AggregateProfile_DataFetch_Failure");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String key;

        EventName(String str) {
            this.key = str;
        }

        public static EnumEntries<EventName> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventType;", "", "tableName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTableName", "()Ljava/lang/String;", "Profile", "ProfileOneId", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventType {
        Profile("Mobile_Profile"),
        ProfileOneId("Mobile_Profile_OneID");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String tableName;

        EventType(String str) {
            this.tableName = str;
        }

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final String getTableName() {
            return this.tableName;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$NewRelicLoggerDataProvider;", "", "swid", "", "getSwid", "()Ljava/lang/String;", "isGuestLoggedIn", "", "()Z", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NewRelicLoggerDataProvider {
        String getSwid();

        boolean isGuestLoggedIn();
    }

    public NewRelicLogger(EventType eventType, n nVar, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(str, "authzClientId");
        this.eventType = eventType;
        this.crashHelper = nVar;
        this.authzClientId = str;
    }

    public static /* synthetic */ void logDebugEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDebugEvent");
        }
        if ((i & 2) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logDebugEvent(eventName, eventData2);
    }

    public static /* synthetic */ void logErrorEvent$default(NewRelicLogger newRelicLogger, EventName eventName, Throwable th, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logErrorEvent");
        }
        if ((i & 4) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logErrorEvent(eventName, th, eventData2);
    }

    public static /* synthetic */ void logEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventLogType eventLogType, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logEvent");
        }
        if ((i & 4) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logEvent(eventName, eventLogType, eventData2);
    }

    public static /* synthetic */ void logInfoEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logInfoEvent");
        }
        if ((i & 2) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logInfoEvent(eventName, eventData2);
    }

    public static /* synthetic */ void logWarningEvent$default(NewRelicLogger newRelicLogger, EventName eventName, EventData eventData, int i, Object obj) {
        EventData eventData2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logWarningEvent");
        }
        if ((i & 2) != 0) {
            eventData2 = new EventData(null, null, null, null, null, null, null, null, null, null, null, false, 4095, null);
        } else {
            eventData2 = eventData;
        }
        newRelicLogger.logWarningEvent(eventName, eventData2);
    }

    public final NewRelicLoggerDataProvider getNewRelicLoggerDataProvider() {
        return this.newRelicLoggerDataProvider;
    }

    public final void logDebugEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Debug, eventData);
    }

    public final void logErrorEvent(EventName eventName, Throwable throwable, EventData eventData) {
        String localizedMessage;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Objects.toString(eventName);
        Objects.toString(throwable);
        Objects.toString(eventData);
        String localizedMessage2 = throwable.getLocalizedMessage();
        if (localizedMessage2 != null) {
            eventData.setErrorDescription(localizedMessage2);
        }
        Throwable cause = throwable.getCause();
        if (cause != null && (localizedMessage = cause.getLocalizedMessage()) != null) {
            eventData.setErrorReason(localizedMessage);
        }
        logEvent(eventName, EventLogType.Error, eventData);
        if (throwable instanceof Exception) {
            throwable.toString();
            this.crashHelper.recordHandledException((Exception) throwable);
        } else {
            throwable.toString();
            this.crashHelper.logHandledException(throwable);
        }
    }

    protected void logEvent(EventName eventName, EventLogType eventLogType, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventLogType, "eventLogType");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Map<String, Object> map = eventData.getMap();
        Objects.toString(eventName);
        Objects.toString(eventLogType);
        Objects.toString(map);
        eventData.setLogType(eventLogType);
        eventData.setClientId(this.authzClientId);
        NewRelicLoggerDataProvider newRelicLoggerDataProvider = this.newRelicLoggerDataProvider;
        eventData.setLoggedIn(newRelicLoggerDataProvider != null ? Boolean.valueOf(newRelicLoggerDataProvider.isGuestLoggedIn()) : Boolean.FALSE);
        String swid = eventData.getSwid();
        if (swid == null || StringsKt.isBlank(swid)) {
            NewRelicLoggerDataProvider newRelicLoggerDataProvider2 = this.newRelicLoggerDataProvider;
            eventData.setSwid(newRelicLoggerDataProvider2 != null ? newRelicLoggerDataProvider2.getSwid() : null);
        }
        this.eventType.getTableName();
        eventName.getKey();
        Objects.toString(eventData.getMap());
        this.crashHelper.recordCustomEvent(this.eventType.getTableName(), eventName.getKey(), eventData.getMap());
    }

    public final void logInfoEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Info, eventData);
    }

    public final void logWarningEvent(EventName eventName, EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        logEvent(eventName, EventLogType.Warning, eventData);
    }

    public final void setNewRelicLoggerDataProvider(NewRelicLoggerDataProvider newRelicLoggerDataProvider) {
        this.newRelicLoggerDataProvider = newRelicLoggerDataProvider;
    }
}
