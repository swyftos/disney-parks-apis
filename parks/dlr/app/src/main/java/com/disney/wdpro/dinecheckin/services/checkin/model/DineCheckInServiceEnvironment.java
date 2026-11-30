package com.disney.wdpro.dinecheckin.services.checkin.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineCheckInServiceEnvironment;", "", "getDineSelfCheckInServiceUrl", "", "getDestinationCode", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineCheckInServiceEnvironment {
    @NotNull
    String getDestinationCode();

    @NotNull
    String getDineSelfCheckInServiceUrl();
}
