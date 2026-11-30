package com.disney.id.android.core.biometrics;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "PAGE_SIGN_IN", "SSO_EXCHANGE", "SKIP_PROMPT", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum BiometricSignInRoute {
    PAGE_SIGN_IN,
    SSO_EXCHANGE,
    SKIP_PROMPT;

    public static final boolean SSO_EXCHANGE_ENABLED = false;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricSignInRoute$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "SSO_EXCHANGE_ENABLED", C4Constants.LogDomain.DEFAULT, "from", "Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;", "isReauth", "hasStoredPassword", "ssoExchangeEnabled", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ BiometricSignInRoute from$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.from(z, z2, z3);
        }

        @NotNull
        public final BiometricSignInRoute from(boolean isReauth, boolean hasStoredPassword, boolean ssoExchangeEnabled) {
            if (hasStoredPassword) {
                return BiometricSignInRoute.PAGE_SIGN_IN;
            }
            return (!ssoExchangeEnabled || isReauth) ? BiometricSignInRoute.SKIP_PROMPT : BiometricSignInRoute.SSO_EXCHANGE;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<BiometricSignInRoute> getEntries() {
        return $ENTRIES;
    }
}
