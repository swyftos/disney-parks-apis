package com.disney.wdpro.service.business;

import com.disney.wdpro.service.model.AgeBand;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/AgeBandManager;", "", "validate", "Lcom/disney/wdpro/service/model/AgeBand;", "ageBand", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AgeBandManager {
    @NotNull
    AgeBand validate(@Nullable AgeBand ageBand);
}
