package com.disney.wdpro.hawkeye.ui.di;

import android.annotation.SuppressLint;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Map;
import java.util.UUID;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.ClaimableProduct;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/di/d;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/validator/b;", "magicBandValidator", "Lcom/disney/wdpro/hawkeye/ui/validator/a;", "c", "(Lcom/disney/wdpro/hawkeye/ui/validator/b;)Lcom/disney/wdpro/hawkeye/ui/validator/a;", "magicbandLinkingValidator", "Ly80/d;", "d", "(Lcom/disney/wdpro/hawkeye/ui/validator/a;)Ly80/d;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "b", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;)Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "Lcom/disney/wdpro/hawkeye/domain/link/repository/b;", "repo", "Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "e", "(Lcom/disney/wdpro/hawkeye/domain/link/repository/b;)Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "Lss/a;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/d;", "Lts/a;", "a", "(Lss/a;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 0;

    @NotNull
    private static final String HAWKEYE_SHARED_PREFERENCES = "hawkeye-preferences";

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\n\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/disney/wdpro/hawkeye/ui/di/d$b", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "", "", "getMAHeaderMap", "()Ljava/util/Map;", "_conversationId$delegate", "Lkotlin/Lazy;", "c", "()Ljava/lang/String;", "_conversationId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements MAHeaderProvider {
        final /* synthetic */ AuthenticationManager $authenticationManager;
        final /* synthetic */ n $parkAppConfiguration;

        /* JADX INFO: renamed from: _conversationId$delegate, reason: from kotlin metadata */
        private final Lazy _conversationId = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.di.e
            public final Object invoke() {
                return d.b.b();
            }
        });

        b(n nVar, AuthenticationManager authenticationManager) {
            this.$parkAppConfiguration = nVar;
            this.$authenticationManager = authenticationManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String b() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private final String c() {
            return (String) this._conversationId.getValue();
        }

        @SuppressLint({"VisibleForTests"})
        public Map<String, String> getMAHeaderMap() {
            String strF = this.$parkAppConfiguration.f();
            if (strF == null) {
                strF = "";
            }
            Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("x-client-id", "EA_ANDROID_UI"), TuplesKt.to("x-client-version", strF), TuplesKt.to("x-correlation-id", UUID.randomUUID().toString()), TuplesKt.to("x-conversation-id", c())});
            String userSwid = this.$authenticationManager.getUserSwid();
            if (userSwid != null) {
                mapMutableMapOf.put("x-user-id", userSwid);
            }
            return mapMutableMapOf;
        }
    }

    @Singleton
    @NotNull
    public final ModelMapper<ClaimableProduct, ts.a> a(@NotNull ss.a mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final MAHeaderProvider b(@NotNull AuthenticationManager authenticationManager, @NotNull n parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return new b(parkAppConfiguration, authenticationManager);
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.ui.validator.a c(@NotNull com.disney.wdpro.hawkeye.ui.validator.b magicBandValidator) {
        Intrinsics.checkNotNullParameter(magicBandValidator, "magicBandValidator");
        return new com.disney.wdpro.hawkeye.ui.validator.a(magicBandValidator);
    }

    @Singleton
    @NotNull
    public final y80.d d(@NotNull com.disney.wdpro.hawkeye.ui.validator.a magicbandLinkingValidator) {
        Intrinsics.checkNotNullParameter(magicbandLinkingValidator, "magicbandLinkingValidator");
        return magicbandLinkingValidator;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.link.repository.a e(@NotNull com.disney.wdpro.hawkeye.domain.link.repository.b repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }
}
