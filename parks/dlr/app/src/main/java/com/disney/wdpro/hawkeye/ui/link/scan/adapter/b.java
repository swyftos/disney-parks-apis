package com.disney.wdpro.hawkeye.ui.link.scan.adapter;

import androidx.recyclerview.widget.h;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/b;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a;", "hawkeyeIconsWithDescriptionsDelegateAdapter", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/a;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public b(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a aVar) {
        super(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(mAAssetTypeRendererFactory)), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(a.INSTANCE.a()), new a(mAAssetTypeRendererFactory)), TuplesKt.to(Integer.valueOf(com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.VIEW_TYPE), aVar), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null))}), (h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(aVar, "hawkeyeIconsWithDescriptionsDelegateAdapter");
    }
}
