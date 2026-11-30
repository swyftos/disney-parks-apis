package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.dto.Link;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class DirectToRoomAncillaryLinksAdapter_Factory implements jm0.e<DirectToRoomAncillaryLinksAdapter> {
    private final jm0.j<List<Link>> linksProvider;
    private final jm0.j<Function1<? super Link, Unit>> onLinkTapProvider;

    private DirectToRoomAncillaryLinksAdapter_Factory(jm0.j<List<Link>> jVar, jm0.j<Function1<? super Link, Unit>> jVar2) {
        this.linksProvider = jVar;
        this.onLinkTapProvider = jVar2;
    }

    public static DirectToRoomAncillaryLinksAdapter_Factory create(jm0.j<List<Link>> jVar, jm0.j<Function1<? super Link, Unit>> jVar2) {
        return new DirectToRoomAncillaryLinksAdapter_Factory(jVar, jVar2);
    }

    public static DirectToRoomAncillaryLinksAdapter newInstance(List<Link> list, Function1<? super Link, Unit> function1) {
        return new DirectToRoomAncillaryLinksAdapter(list, function1);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DirectToRoomAncillaryLinksAdapter m371get() {
        return newInstance((List) this.linksProvider.get(), (Function1) this.onLinkTapProvider.get());
    }
}
