package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.content.Context;
import com.disney.wdpro.fnb.commons.util.h;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/LocationServicesStateUseCase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preciseLocationEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "checkIfLocationServicesChanged", "checkIfLocationServicesChangedNoUpdate", "getLocationServicesState", "Lkotlin/Pair;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationServicesStateUseCaseImpl implements LocationServicesStateUseCase {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private boolean preciseLocationEnabled;

    @Inject
    public LocationServicesStateUseCaseImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.preciseLocationEnabled = h.c(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    private final Pair<Boolean, Boolean> getLocationServicesState() {
        return new Pair<>(Boolean.valueOf(h.c(this.context, "android.permission.ACCESS_COARSE_LOCATION")), Boolean.valueOf(h.c(this.context, "android.permission.ACCESS_FINE_LOCATION")));
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCase
    public boolean checkIfLocationServicesChanged() {
        boolean zBooleanValue = ((Boolean) getLocationServicesState().component2()).booleanValue();
        boolean z = !this.preciseLocationEnabled && zBooleanValue;
        this.preciseLocationEnabled = zBooleanValue;
        return z;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationServicesStateUseCase
    public boolean checkIfLocationServicesChangedNoUpdate() {
        return !this.preciseLocationEnabled && ((Boolean) getLocationServicesState().component2()).booleanValue();
    }
}
