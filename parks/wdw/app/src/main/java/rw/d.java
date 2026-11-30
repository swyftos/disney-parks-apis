package rw;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJE\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lrw/d;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;", "guestRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/squareup/otto/StickyEventBus;", "ottoBus", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "dispatchers", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "mapper", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/a;", "b", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/a;", "dlrNoCacheGuestRepository", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/a;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/f;", "d", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.f a(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.a dlrNoCacheGuestRepository) {
        Intrinsics.checkNotNullParameter(dlrNoCacheGuestRepository, "dlrNoCacheGuestRepository");
        return dlrNoCacheGuestRepository;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.a b(@NotNull AuthenticationManager authenticationManager, @NotNull StickyEventBus ottoBus, @NotNull ProfileManager profileManager, @NotNull MADispatchers dispatchers, @NotNull ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> mapper) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(ottoBus, "ottoBus");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new com.disney.wdpro.hawkeye.domain.guest.repository.a(ottoBus, profileManager, authenticationManager, dispatchers, mapper);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.g c(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.f guestRepository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(guestRepository, "guestRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.h(guestRepository, maDispatchers);
    }

    @NotNull
    public final ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> d(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new com.disney.wdpro.hawkeye.domain.guest.mapper.m(authenticationManager);
    }
}
