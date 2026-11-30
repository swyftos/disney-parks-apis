package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.dto.Link;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.DirectToRoomAdapterPresenter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DirectToRoomAdapter$DirectToRoomAdapterViewHolder$showHelperDetails$1$adapter$1 extends FunctionReferenceImpl implements Function1<Link, Unit> {
    DirectToRoomAdapter$DirectToRoomAdapterViewHolder$showHelperDetails$1$adapter$1(Object obj) {
        super(1, obj, DirectToRoomAdapterPresenter.class, "onAncillaryLinkTap", "onAncillaryLinkTap(Lcom/disney/wdpro/eservices_ui/resort/dto/Link;)Lkotlin/Unit;", 0);
    }

    public final Unit invoke(Link link) {
        Intrinsics.checkNotNullParameter(link, "p0");
        return ((DirectToRoomAdapterPresenter) ((CallableReference) this).receiver).onAncillaryLinkTap(link);
    }
}
