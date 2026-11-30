package fy;

import android.text.SpannableString;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import gu.i;
import gu.q;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wq.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lfy/b;", "Lfy/a;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;Lcom/disney/wdpro/commons/n;)V", "Lzr/a;", "content", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "b", "(Lzr/a;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "c", "(Lzr/a;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "e", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "d", "", "f", "()Z", "a", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "Lcom/disney/wdpro/commons/n;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeScanTabViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScanTabViewItemsFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/items/HawkeyeScanTabViewItemsFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1563#2:134\n1634#2,3:135\n*S KotlinDebug\n*F\n+ 1 HawkeyeScanTabViewItemsFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/scan/items/HawkeyeScanTabViewItemsFactoryImpl\n*L\n100#1:134\n100#1:135,3\n*E\n"})
public final class b implements a {
    public static final int $stable = 8;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final MADefaultAssetTypeRendererFactory rendererFactory;

    @Inject
    public b(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(mADefaultAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.rendererFactory = mADefaultAssetTypeRendererFactory;
        this.parkAppConfiguration = nVar;
    }

    private final MADiffUtilAdapterItem b(zr.a content) {
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(content.b().getText(), (Float) null, q.HawkeyeScanTabFPODisclaimer, 0, (ViewMargins) null, (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionInDp(4.0f), MAAccessibleViewType.Standard.INSTANCE, 506, (DefaultConstructorMarker) null);
    }

    private final List<MADiffUtilAdapterItem> c(zr.a content) {
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{new MATitleWithMessageDelegateAdapter.Model(new MATextStyleConfig(content.j(), Integer.valueOf(q.TWDCFont_Heavy_B1_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(content.i(), Integer.valueOf(q.TWDCFont_Light_B3_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATitleWithMessageDelegateAdapter.AccessibilityConfig(false, true)), new com.disney.wdpro.hawkeye.ui.link.scan.adapter.a.Model(content.k())});
    }

    private final MADiffUtilAdapterItem d(zr.a content) {
        List<e> listL = content.l();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listL, 10));
        for (e eVar : listL) {
            arrayList.add(new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(eVar.d(), Integer.valueOf(q.TWDCFont_Light_B3_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionRes(i.margin_medium), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionTransformer, new MASize(new MADimensionSpec.MADimensionRes(i.hawkeye_scanner_scannable_item_icon_size), new MADimensionSpec.MADimensionRes(i.hawkeye_scanner_scannable_item_icon_size)), eVar.c()))));
        }
        int i = i.margin_normal;
        int i2 = i.margin_small;
        return new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(arrayList, new ViewMargins(i, i2, i, i2), 0, 4, null);
    }

    private final MADiffUtilAdapterItem e(TextWithAccessibility title) {
        String text = title.getText();
        String accessibilityText = title.getAccessibilityText();
        MADisplayMessageDelegateAdapter.MessageType messageType = MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING;
        return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, Float.valueOf(18.0f), q.TWDCFont_Heavy_H5_HawkeyeSlate900, 0, (ViewMargins) null, messageType, accessibilityText, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE, 920, (DefaultConstructorMarker) null);
    }

    private final boolean f() {
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), "DLR");
    }

    @Override // fy.a
    @NotNull
    public List<MADiffUtilAdapterItem> a(@NotNull zr.a content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ArrayList arrayList = new ArrayList();
        arrayList.add(e(content.m()));
        arrayList.add(d(content));
        if (f()) {
            arrayList.add(b(content));
        }
        CollectionsKt.addAll(arrayList, c(content));
        return arrayList;
    }
}
