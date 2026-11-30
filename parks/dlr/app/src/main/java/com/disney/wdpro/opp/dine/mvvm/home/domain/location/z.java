package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.domain.use_case.FreezeArrivalTimeWindowUseCaseKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;", "Lkotlin/Pair;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toFreezeData", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;)Lkotlin/Pair;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isNowBrickSelected", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/z;)Z", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class z {
    public static final boolean isNowBrickSelected(@Nullable com.disney.wdpro.fnb.commons.compose.ui.components.location.z zVar) {
        return (zVar instanceof com.disney.wdpro.fnb.commons.compose.ui.components.location.z.d) || (zVar instanceof com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b);
    }

    @NotNull
    public static final Pair<String, String> toFreezeData(@NotNull com.disney.wdpro.fnb.commons.compose.ui.components.location.z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        if (zVar instanceof com.disney.wdpro.fnb.commons.compose.ui.components.location.z.d) {
            com.disney.wdpro.fnb.commons.compose.ui.components.location.z.d dVar = (com.disney.wdpro.fnb.commons.compose.ui.components.location.z.d) zVar;
            return new Pair<>(dVar.c(), dVar.b());
        }
        if (zVar instanceof com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b) {
            com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b bVar = (com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b) zVar;
            return new Pair<>(bVar.f(), bVar.e());
        }
        boolean z = zVar instanceof com.disney.wdpro.fnb.commons.compose.ui.components.location.z.c;
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (!z) {
            return new Pair<>(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        }
        com.disney.wdpro.fnb.commons.compose.ui.components.location.z.c cVar = (com.disney.wdpro.fnb.commons.compose.ui.components.location.z.c) zVar;
        String strC = cVar.c();
        if (strC != null) {
            str = strC;
        }
        return new Pair<>(str, cVar.b());
    }
}
