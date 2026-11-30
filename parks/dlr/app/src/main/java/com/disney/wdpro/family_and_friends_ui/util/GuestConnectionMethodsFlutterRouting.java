package com.disney.wdpro.family_and_friends_ui.util;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.settings.f;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/settings/f;)V", "", "resolveTripExploreOmnibusOverride", "(Lcom/disney/wdpro/commons/settings/f;)Ljava/lang/Boolean;", "", "flagKey", "isCurrentAppAtOrAbove", "(Ljava/lang/String;)Z", "shouldRouteToFlutterGuestConnection", "()Z", "isOmnibusTripOverrideEnabled", "(Lcom/disney/wdpro/commons/settings/f;)Z", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/commons/settings/f;", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestConnectionMethodsFlutterRouting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestConnectionMethodsFlutterRouting.kt\ncom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class GuestConnectionMethodsFlutterRouting {

    @NotNull
    public static final String MIN_APP_VERSION_FN_FRIC_KEY = "minAppVersionFnFRIC";

    @NotNull
    public static final String MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR_KEY = "minAppVersionOmnibusTripExploreNavBar";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final f secretConfig;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<String> TRIP_EXPLORE_OMNIBUS_GETTERS = CollectionsKt.listOf(new String[]{"getProfileTripExploreOmnibusEnabled", "isProfileTripExploreOmnibusEnabled", "getTripExploreOmnibusEnabled", "isTripExploreOmnibusEnabled"});

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting$Companion;", "", "<init>", "()V", "MIN_APP_VERSION_FN_FRIC_KEY", "", "MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR_KEY", "TRIP_EXPLORE_OMNIBUS_GETTERS", "", "getTRIP_EXPLORE_OMNIBUS_GETTERS", "()Ljava/util/List;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<String> getTRIP_EXPLORE_OMNIBUS_GETTERS() {
            return GuestConnectionMethodsFlutterRouting.TRIP_EXPLORE_OMNIBUS_GETTERS;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[f.b.values().length];
            try {
                iArr[f.b.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.b.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.b.REMOTE_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public GuestConnectionMethodsFlutterRouting(@NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar, "secretConfig");
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.secretConfig = fVar;
    }

    private final boolean isCurrentAppAtOrAbove(String flagKey) {
        String asString = RemoteConfigurationKt.getAsString(this.remoteConfiguration, flagKey);
        if (asString != null) {
            return this.appVersionUtils.b(asString, false);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Boolean resolveTripExploreOmnibusOverride(f fVar) throws NoWhenBranchMatchedException {
        Method method;
        Object obj;
        Object obj2;
        Iterator<T> it = TRIP_EXPLORE_OMNIBUS_GETTERS.iterator();
        do {
            if (!it.hasNext()) {
                method = null;
                break;
            }
            String str = (String) it.next();
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(fVar.getClass().getMethod(str, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            method = (Method) obj2;
        } while (method == null);
        if (method == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(method.invoke(fVar, null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        if (!(obj instanceof f.b)) {
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[((f.b) obj).ordinal()];
        if (i == 1) {
            return Boolean.TRUE;
        }
        if (i == 2) {
            return Boolean.FALSE;
        }
        if (i == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isOmnibusTripOverrideEnabled(@NotNull f secretConfig) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        return Intrinsics.areEqual(resolveTripExploreOmnibusOverride(secretConfig), Boolean.TRUE);
    }

    public final boolean shouldRouteToFlutterGuestConnection() {
        if (isCurrentAppAtOrAbove(MIN_APP_VERSION_FN_FRIC_KEY) || Intrinsics.areEqual(resolveTripExploreOmnibusOverride(this.secretConfig), Boolean.TRUE)) {
            return true;
        }
        return isCurrentAppAtOrAbove(MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR_KEY);
    }
}
