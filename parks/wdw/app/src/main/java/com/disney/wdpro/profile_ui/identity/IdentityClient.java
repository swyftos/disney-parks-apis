package com.disney.wdpro.profile_ui.identity;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
import com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4;
import com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 #2\u00020\u0001:\u0002\"#J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH¦@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u0013J\u0016\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH¦@¢\u0006\u0002\u0010\u001fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "", "isLoggedIn", "", "()Z", "guestSwid", "", "getGuestSwid", "()Ljava/lang/String;", "trustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "getTrustLevel", "()Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "initialize", "", "identityListener", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager$IdentityListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuest", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "forceRefresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "serverUpdate", "launchIdentityFlow", "Lcom/disney/wdpro/profile_ui/identity/events/IdentityEvent;", "eventData", "Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;", "(Lcom/disney/wdpro/profile_ui/utils/NewRelicLogger$EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "launchReauth", "IdentityVersion", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface IdentityClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0004X\u0084T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityClient$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "", "getLocale", "(Lcom/disney/wdpro/commons/i18n/a;)Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "identityVersion", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;", "newRelicLogger", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "getIdentityClient", "(Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;Landroid/content/Context;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/profile_ui/utils/ProfileIdentityNewRelicLogger;Lcom/disney/wdpro/service/business/AgeBandManager;Lkotlinx/coroutines/l0;)Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "SPANISH", "Ljava/lang/String;", "SPANISH_LATIN_AMERICA", Companion.IDENTITY_CLIENT_NOT_INITIALIZED, "", "isDebugEnabled", "Z", "()Z", "setDebugEnabled", "(Z)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        protected static final String IDENTITY_CLIENT_NOT_INITIALIZED = "IDENTITY_CLIENT_NOT_INITIALIZED";

        @NotNull
        private static final String SPANISH = "es";

        @NotNull
        private static final String SPANISH_LATIN_AMERICA = "es-LA";
        private static boolean isDebugEnabled;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IdentityVersion.values().length];
                try {
                    iArr[IdentityVersion.V4.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IdentityVersion.V5.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final IdentityClient getIdentityClient(@NotNull IdentityVersion identityVersion, @NotNull Context context, @NotNull com.disney.wdpro.commons.i18n.a disneyLocale, @NotNull ProfileEnvironment profileEnvironment, @NotNull ProfileIdentityNewRelicLogger newRelicLogger, @NotNull AgeBandManager ageBandManager, @NotNull l0 coroutineDispatcher) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(identityVersion, "identityVersion");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
            Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
            Intrinsics.checkNotNullParameter(newRelicLogger, "newRelicLogger");
            Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
            Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
            int i = WhenMappings.$EnumSwitchMapping$0[identityVersion.ordinal()];
            if (i == 1) {
                return new IdentityClientV4(context, disneyLocale, profileEnvironment, newRelicLogger, ageBandManager);
            }
            if (i == 2) {
                return new IdentityClientV5(context, disneyLocale, profileEnvironment, newRelicLogger, ageBandManager, coroutineDispatcher);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final String getLocale(@NotNull com.disney.wdpro.commons.i18n.a disneyLocale) {
            String str;
            Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
            if (Intrinsics.areEqual(disneyLocale.a(), SPANISH)) {
                str = SPANISH_LATIN_AMERICA;
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String strA = disneyLocale.a();
                String strC = disneyLocale.c();
                Intrinsics.checkNotNullExpressionValue(strC, "getRegion(...)");
                String upperCase = strC.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                str = String.format("%s-%s", Arrays.copyOf(new Object[]{strA, upperCase}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            disneyLocale.toString();
            return str;
        }

        public final boolean isDebugEnabled() {
            return isDebugEnabled;
        }

        public final void setDebugEnabled(boolean z) {
            isDebugEnabled = z;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.disney.wdpro.profile_ui.identity.IdentityClient$IdentityVersion, still in use, count: 1, list:
  (r0v1 com.disney.wdpro.profile_ui.identity.IdentityClient$IdentityVersion) from 0x002c: SPUT (r0v1 com.disney.wdpro.profile_ui.identity.IdentityClient$IdentityVersion) com.disney.wdpro.profile_ui.identity.IdentityClient.IdentityVersion.DEFAULT com.disney.wdpro.profile_ui.identity.IdentityClient$IdentityVersion
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/IdentityClient$IdentityVersion;", "", "description", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "V4", "V5", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IdentityVersion {
        V4("OneId (v4)"),
        V5("Identity (v5)");


        @NotNull
        private final String description;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @JvmField
        @NotNull
        public static final IdentityVersion DEFAULT = new IdentityVersion("Identity (v5)");

        static {
        }

        private IdentityVersion(String str) {
            super(str, i);
            this.description = str;
        }

        @NotNull
        public static EnumEntries<IdentityVersion> getEntries() {
            return $ENTRIES;
        }

        public static IdentityVersion valueOf(String str) {
            return (IdentityVersion) Enum.valueOf(IdentityVersion.class, str);
        }

        public static IdentityVersion[] values() {
            return (IdentityVersion[]) $VALUES.clone();
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }
    }

    static /* synthetic */ Object getGuest$default(IdentityClient identityClient, boolean z, Continuation continuation, int i, Object obj) throws IdentityException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuest");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return identityClient.getGuest(z, continuation);
    }

    static /* synthetic */ Object getToken$default(IdentityClient identityClient, boolean z, Continuation continuation, int i, Object obj) throws IdentityException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getToken");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return identityClient.getToken(z, continuation);
    }

    @Nullable
    Object getGuest(boolean z, @NotNull Continuation<? super IdentityGuest> continuation) throws IdentityException;

    @Nullable
    String getGuestSwid();

    @Nullable
    Object getToken(boolean z, @NotNull Continuation<? super IdentityToken> continuation) throws IdentityException;

    @NotNull
    TrustLevel getTrustLevel();

    @Nullable
    Object initialize(@NotNull IdentityManager.IdentityListener identityListener, @NotNull Continuation<? super Unit> continuation);

    boolean isLoggedIn();

    @Nullable
    Object launchIdentityFlow(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object launchProfile(@NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object launchReauth(@NotNull NewRelicLogger.EventData eventData, @NotNull Continuation<? super IdentityEvent> continuation) throws IdentityException;

    @Nullable
    Object logout(@NotNull Continuation<? super Unit> continuation) throws IdentityException;
}
