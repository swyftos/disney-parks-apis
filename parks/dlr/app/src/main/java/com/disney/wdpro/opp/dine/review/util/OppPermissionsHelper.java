package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import jm.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/util/OppPermissionsHelper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Ljm/f;", "permission", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isPermissionGranted", "(Ljm/f;)Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OppPermissionsHelper {
    boolean isPermissionGranted(@NotNull f permission);
}
