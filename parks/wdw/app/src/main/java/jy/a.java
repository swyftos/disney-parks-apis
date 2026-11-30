package jy;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\"\u001a\u00020!2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0001¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljy/a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/e;", "guestProductRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/a;", "b", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/e;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "repository", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "e", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/c;", "repo", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/c;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/h;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/h;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/e;", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "profileInformationToGuestMapper", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;", "c", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.e a(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.h repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.a b(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.e guestProductRepository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(guestProductRepository, "guestProductRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.b(guestProductRepository, maDispatchers);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.d c(@NotNull MADispatchers maDispatchers, @NotNull StickyEventBus stickyEventBus, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest> profileInformationToGuestMapper) {
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileInformationToGuestMapper, "profileInformationToGuestMapper");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.c(stickyEventBus, profileManager, authenticationManager, maDispatchers, profileInformationToGuestMapper);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.b d(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.c repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.e e(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.b repository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.f(repository, maDispatchers);
    }
}
