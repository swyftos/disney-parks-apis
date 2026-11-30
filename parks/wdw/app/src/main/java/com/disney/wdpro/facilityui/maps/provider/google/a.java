package com.disney.wdpro.facilityui.maps.provider.google;

import com.google.android.gms.maps.model.Marker;
import kotlin.Metadata;
import ld0.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J!\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "Lld0/b;", "T", "Lmd0/a;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x0;", "onClusterCompletedListener", "", "c", "(Lcom/disney/wdpro/facilityui/maps/provider/google/x0;)V", "Lcom/google/android/gms/maps/model/Marker;", "marker", "j", "(Lcom/google/android/gms/maps/model/Marker;)Lld0/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a<T extends ld0.b> extends md0.a<T> {
    void c(@Nullable x0<T> onClusterCompletedListener);

    @NotNull
    T j(@NotNull Marker marker);
}
