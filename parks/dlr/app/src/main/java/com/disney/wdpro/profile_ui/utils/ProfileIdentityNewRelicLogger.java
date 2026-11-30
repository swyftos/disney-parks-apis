package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "authzClientId", "<init>", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)V", "", "startTime", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "getEventData", "(J)Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;", "eventName", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;", "eventLogType", "eventData", "", "logEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventLogType;Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;)V", "logDebugEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;J)V", "logInfoEvent", "", "throwable", "logErrorEvent", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventName;Ljava/lang/Throwable;J)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "identityVersion", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "getIdentityVersion", "()Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "setIdentityVersion", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewRelicLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewRelicLogger.kt\ncom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public final class ProfileIdentityNewRelicLogger extends NewRelicLogger {

    @Nullable
    private IdentityClient.IdentityVersion identityVersion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileIdentityNewRelicLogger(@NotNull o oVar, @NotNull String str) {
        super(NewRelicLogger.EventType.ProfileOneId, oVar, str);
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(str, "authzClientId");
    }

    private final NewRelicLogger.EventData getEventData(long startTime) {
        return new NewRelicLogger.EventData(null, null, null, null, null, Float.valueOf((System.currentTimeMillis() - startTime) / 1000.0f), null, null, null, null, null, false, 4063, null);
    }

    @Nullable
    public final IdentityClient.IdentityVersion getIdentityVersion() {
        return this.identityVersion;
    }

    public final void logDebugEvent(@NotNull NewRelicLogger.EventName eventName, long startTime) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        super.logDebugEvent(eventName, getEventData(startTime));
    }

    public final void logErrorEvent(@NotNull NewRelicLogger.EventName eventName, @NotNull Throwable throwable, long startTime) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.logErrorEvent(eventName, throwable, getEventData(startTime));
    }

    @Override // com.disney.wdpro.profile_ui.utils.NewRelicLogger
    protected void logEvent(@NotNull NewRelicLogger.EventName eventName, @NotNull NewRelicLogger.EventLogType eventLogType, @NotNull NewRelicLogger.EventData eventData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventLogType, "eventLogType");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        IdentityClient.IdentityVersion identityVersion = this.identityVersion;
        eventData.setIdentityVersion(identityVersion != null ? identityVersion.name() : null);
        super.logEvent(eventName, eventLogType, eventData);
    }

    public final void logInfoEvent(@NotNull NewRelicLogger.EventName eventName, long startTime) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        super.logInfoEvent(eventName, getEventData(startTime));
    }

    public final void setIdentityVersion(@Nullable IdentityClient.IdentityVersion identityVersion) {
        this.identityVersion = identityVersion;
    }
}
