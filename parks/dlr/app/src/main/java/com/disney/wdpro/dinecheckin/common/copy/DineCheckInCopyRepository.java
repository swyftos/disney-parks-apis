package com.disney.wdpro.dinecheckin.common.copy;

import com.disney.wdpro.dinecheckin.common.config.DineCheckInInfo;
import com.disney.wdpro.dinecheckin.common.copy.entity.DineCheckInCopy;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "", "getRemoteCopy", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy;", "getDineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInCopyRepository {
    @Nullable
    DineCheckInInfo.Config getDineCheckInConfiguration();

    @Nullable
    DineCheckInCopy getRemoteCopy();
}
