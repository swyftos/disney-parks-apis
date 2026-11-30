package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.ma.das.services.auth.AuthenticationManagerSwidProvider;
import com.google.common.base.m;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/services/di/DasGuestAuthModule;", "", "<init>", "()V", "Lnx/b;", "optionalDestinationGuestAuth$ma_das_services_release", "()Lnx/b;", "optionalDestinationGuestAuth", "Companion", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasGuestAuthModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/services/di/DasGuestAuthModule$Companion;", "", "<init>", "()V", "Lcom/google/common/base/m;", "Lnx/b;", "override", "Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;", "default", "providesGuestAuth$ma_das_services_release", "(Lcom/google/common/base/m;Lcom/disney/wdpro/ma/das/services/auth/AuthenticationManagerSwidProvider;)Lnx/b;", "providesGuestAuth", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Singleton
        @JvmStatic
        @DasGuestAuth
        public final b providesGuestAuth$ma_das_services_release(@DasDestinationGuestAuth m<b> override, AuthenticationManagerSwidProvider authenticationManagerSwidProvider) {
            Intrinsics.checkNotNullParameter(override, "override");
            Intrinsics.checkNotNullParameter(authenticationManagerSwidProvider, "default");
            if (!override.d()) {
                return authenticationManagerSwidProvider;
            }
            Object objC = override.c();
            Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
            return (b) objC;
        }

        private Companion() {
        }
    }

    @DasDestinationGuestAuth
    public abstract b optionalDestinationGuestAuth$ma_das_services_release();
}
