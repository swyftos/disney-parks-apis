package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.dto.DashboardDTO;
import java.util.Objects;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/e0;", "Lcom/disney/wdpro/dash/dash_secure/x;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "Lyn/e;", "repository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/dash/dash_secure/d0;", "channelHelper", "<init>", "(Lyn/e;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/d0;)V", "", DineCrashHelper.DINE_RESERVATION_TIME, "", "l", "(J)Z", "data", "m", "(Lcom/disney/wdpro/facility/dto/DashboardDTO;)Z", "k", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 extends x<DashboardDTO> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(@NotNull yn.e<DashboardDTO> eVar, @NotNull Optional<k> optional, @Nullable d0<DashboardDTO> d0Var) {
        super(eVar, optional, d0Var, "Dashboard");
        Intrinsics.checkNotNullParameter(eVar, "repository");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
    }

    private final boolean l(long time) {
        return time * 1000 < System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.dash.dash_secure.x
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean isDocumentExpired(@Nullable DashboardDTO data) {
        Long clExp;
        Objects.toString(data);
        return (data == null || (clExp = data.getClExp()) == null || !l(clExp.longValue())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.dash.dash_secure.x
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public boolean shouldShowModule(@Nullable DashboardDTO data) {
        return true;
    }
}
