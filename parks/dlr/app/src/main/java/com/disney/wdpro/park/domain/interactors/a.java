package com.disney.wdpro.park.domain.interactors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/domain/interactors/a;", "Lcom/disney/wdpro/park/domain/interactors/b;", "Lcom/disney/wdpro/park/domain/interactors/c;", "updateGuestGoogleMapPreferenceInteractor", "Lz70/b;", "mapFeatureToggle", "<init>", "(Lcom/disney/wdpro/park/domain/interactors/c;Lz70/b;)V", "", "isEnabled", "", "a", "(Z)V", "Lcom/disney/wdpro/park/domain/interactors/c;", "Lz70/b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements b {
    public static final int $stable = 8;

    @NotNull
    private z70.b mapFeatureToggle;

    @NotNull
    private final c updateGuestGoogleMapPreferenceInteractor;

    public a(@NotNull c cVar, @NotNull z70.b bVar) {
        Intrinsics.checkNotNullParameter(cVar, "updateGuestGoogleMapPreferenceInteractor");
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        this.updateGuestGoogleMapPreferenceInteractor = cVar;
        this.mapFeatureToggle = bVar;
    }

    @Override // com.disney.wdpro.park.domain.interactors.b
    public void a(boolean isEnabled) {
        this.updateGuestGoogleMapPreferenceInteractor.a(isEnabled);
        this.mapFeatureToggle.b(isEnabled);
    }
}
