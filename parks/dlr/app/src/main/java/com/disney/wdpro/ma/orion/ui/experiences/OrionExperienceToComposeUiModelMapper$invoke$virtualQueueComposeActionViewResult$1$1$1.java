package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionExperienceToComposeUiModelMapper$invoke$virtualQueueComposeActionViewResult$1$1$1 extends FunctionReferenceImpl implements Function1<OrionVirtualQueue, Unit> {
    OrionExperienceToComposeUiModelMapper$invoke$virtualQueueComposeActionViewResult$1$1$1(Object obj) {
        super(1, obj, OrionExperienceToComposeUiModelMapper.class, "navigateToVirtualQueue", "navigateToVirtualQueue(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OrionVirtualQueue) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OrionVirtualQueue orionVirtualQueue) {
        Intrinsics.checkNotNullParameter(orionVirtualQueue, "p0");
        ((OrionExperienceToComposeUiModelMapper) ((CallableReference) this).receiver).navigateToVirtualQueue(orionVirtualQueue);
    }
}
