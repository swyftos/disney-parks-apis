package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.dash.dao.s0;
import com.disney.wdpro.dash.dash_secure.k;
import com.disney.wdpro.dash.dash_secure.x;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/dashboard/utils/g;", "Lcom/disney/wdpro/dash/dash_secure/x;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "Lcom/disney/wdpro/dash/dao/s0;", "themeableHeaderDao", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/park/dashboard/utils/d;", "channelHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/dash/dao/s0;Ljava/util/Optional;Lcom/disney/wdpro/park/dashboard/utils/d;Lcom/disney/wdpro/commons/utils/a;)V", "model", "", "l", "(Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)Z", "data", "k", "Lcom/disney/wdpro/dash/dao/s0;", "Lcom/disney/wdpro/park/dashboard/utils/d;", "Lcom/disney/wdpro/commons/utils/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends x<ThemeableHeaderDataDTO> {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final d channelHelper;

    @NotNull
    private final s0 themeableHeaderDao;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public g(@NotNull s0 s0Var, @NotNull Optional<k> optional, @NotNull d dVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        super(s0Var, optional, dVar, "ThemeableHeader");
        Intrinsics.checkNotNullParameter(s0Var, "themeableHeaderDao");
        Intrinsics.checkNotNullParameter(optional, "dashSecureManager");
        Intrinsics.checkNotNullParameter(dVar, "channelHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.themeableHeaderDao = s0Var;
        this.channelHelper = dVar;
        this.appVersionUtils = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean isDocumentExpired(@Nullable ThemeableHeaderDataDTO data) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public boolean shouldShowModule(@Nullable ThemeableHeaderDataDTO model) {
        com.disney.wdpro.dash.g gVarA;
        ThemeableHeaderDataDTO themeableHeaderDataDTO;
        boolean z = false;
        if (model != null) {
            if (this.appVersionUtils.c(model.getMinAppVersion(), model.getMaxAppVersion()) && (gVarA = this.themeableHeaderDao.a()) != null && (themeableHeaderDataDTO = (ThemeableHeaderDataDTO) CollectionsKt.firstOrNull(gVarA)) != null && this.appVersionUtils.c(themeableHeaderDataDTO.getMinAppVersion(), themeableHeaderDataDTO.getMaxAppVersion())) {
                z = true;
            }
            this.channelHelper.isValidDTO(z);
            String.valueOf(z);
        }
        return z;
    }
}
