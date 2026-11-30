package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.ma.das.services.auth.AuthenticationManagerSwidProvider;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.google.common.base.p;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H!¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/di/DasGuestAuthModule;", "", "<init>", "()V", "optionalDestinationGuestAuth", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "optionalDestinationGuestAuth$ma_das_services_release", "Companion", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public abstract class DasGuestAuthModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/services/di/DasGuestAuthModule$Companion;", "", "<init>", "()V", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "override", "Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;", "default", "providesGuestAuth$ma_das_services_release", "(Lcom/google/common/base/p;Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;)Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "providesGuestAuth", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @DasGuestAuth
        @NotNull
        @Singleton
        public final DisneyMagicAccessAuthProvider providesGuestAuth$ma_das_services_release(@DasDestinationGuestAuth @NotNull p<DisneyMagicAccessAuthProvider> override, @NotNull AuthenticationManagerSwidProvider authenticationManagerSwidProvider) {
            Intrinsics.checkNotNullParameter(override, "override");
            Intrinsics.checkNotNullParameter(authenticationManagerSwidProvider, "default");
            if (!override.d()) {
                return authenticationManagerSwidProvider;
            }
            DisneyMagicAccessAuthProvider disneyMagicAccessAuthProviderC = override.c();
            Intrinsics.checkNotNullExpressionValue(disneyMagicAccessAuthProviderC, "get(...)");
            return disneyMagicAccessAuthProviderC;
        }

        private Companion() {
        }
    }

    @DasDestinationGuestAuth
    @NotNull
    public abstract DisneyMagicAccessAuthProvider optionalDestinationGuestAuth$ma_das_services_release();
}
