package pv;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.guest.mapper.i;
import com.disney.wdpro.hawkeye.domain.guest.mapper.k;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.domain.guest.usecase.l;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.Product;
import tu.j;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010$0\u00062\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lpv/a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/g;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/g;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/i;", "Lsu/x;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "e", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/i;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/e;", "hubGuestMapper", "Lcom/disney/wdpro/hawkeye/domain/avatar/d;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/e;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/c$a;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "b", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/a;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/mapper/k;", "profileInfoToGuestMapper", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "f", "(Lcom/disney/wdpro/hawkeye/domain/guest/mapper/k;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "a", "(Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final ModelMapper<Product, HawkeyeProduct> a(@NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new at.a(j.hawkeye_mb_fpo, crashHelper);
    }

    @NotNull
    public final ModelMapper<com.disney.wdpro.hawkeye.domain.guest.repository.c.a, HawkeyeAssignableGuestsInfo> b(@NotNull com.disney.wdpro.hawkeye.domain.guest.mapper.a mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<com.disney.wdpro.hawkeye.domain.avatar.d, List<HawkeyeHubGuest>> c(@NotNull com.disney.wdpro.hawkeye.domain.guest.mapper.e hubGuestMapper) {
        Intrinsics.checkNotNullParameter(hubGuestMapper, "hubGuestMapper");
        return hubGuestMapper;
    }

    @NotNull
    public final ModelMapper<MAAvatarDTO, HawkeyeAvatar> d(@NotNull com.disney.wdpro.hawkeye.domain.guest.mapper.g mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<Product, HawkeyeGuestProduct> e(@NotNull i mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<l, HawkeyeAssignableGuestsInfo.Guest> f(@NotNull k profileInfoToGuestMapper) {
        Intrinsics.checkNotNullParameter(profileInfoToGuestMapper, "profileInfoToGuestMapper");
        return profileInfoToGuestMapper;
    }
}
