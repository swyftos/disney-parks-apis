package com.disney.wdpro.eservices_ui.resort.mvp.view;

import android.os.Bundle;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.google.common.collect.v0;
import com.google.common.collect.z0;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00022\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00022\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortDetailMapView;", "", "", "boundsContainsLatitudeLongitude", "()V", "Lcom/google/common/collect/v0;", "Lgp/x;", "facilities", "refreshBoundsByOneFacilityWithoutGuestLocation", "(Lcom/google/common/collect/v0;)V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "refreshBoundsBySeveralFacilities", "(Lcom/disney/wdpro/commons/utils/q;)V", "Lcom/google/common/collect/z0;", "Lcom/disney/wdpro/commons/utils/p;", "groupedFacilities", "setFacilities", "(Lcom/google/common/collect/z0;)V", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "arguments", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortDetailMapView {
    void boundsContainsLatitudeLongitude();

    @Nullable
    Bundle getArguments();

    void refreshBoundsByOneFacilityWithoutGuestLocation(@Nullable v0<x> facilities);

    void refreshBoundsBySeveralFacilities(@Nullable q bounds);

    void setFacilities(@Nullable z0<p, x> groupedFacilities);
}
