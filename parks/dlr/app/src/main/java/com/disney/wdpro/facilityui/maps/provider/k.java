package com.disney.wdpro.facilityui.maps.provider;

import co.MapPinModel;
import com.disney.wdpro.commons.utils.p;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.collect.w0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\f\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00042\u0014\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/k;", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "", "follow", "", "followUser", "(Z)V", "Lcom/google/common/collect/w0;", "Lcom/disney/wdpro/commons/utils/p;", "Lco/o;", "mapItems", "clearPinCacheBeforeUpdate", "c", "(Lcom/google/common/collect/w0;Z)V", "Lcom/disney/wdpro/facilityui/activities/k;", "Lpo/c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "(Lcom/disney/wdpro/facilityui/activities/k;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface k extends b {
    void a(@Nullable com.disney.wdpro.facilityui.activities.k<po.c<MapPinModel>> listener);

    void c(@NotNull w0<p, MapPinModel> mapItems, boolean clearPinCacheBeforeUpdate);

    void followUser(boolean follow);
}
