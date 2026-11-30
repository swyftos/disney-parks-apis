package xw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ww.HawkeyeMediaTypeTab;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lxw/b;", "Lcom/google/android/material/tabs/d$b;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactoryProvider", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "tabPlaceHolder", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "position", "", "onConfigureTab", "(Lcom/google/android/material/tabs/TabLayout$f;I)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "", "Lww/e;", "tabDataList", "Ljava/util/List;", "getTabDataList", "()Ljava/util/List;", "a", "(Ljava/util/List;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements d.b {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADrawableFactoryProvider drawableFactoryProvider;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private List<HawkeyeMediaTypeTab> tabDataList;

    @NotNull
    private final MAAssetType tabPlaceHolder;

    @Inject
    public b(@NotNull o oVar, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADrawableFactoryProvider mADrawableFactoryProvider, @NotNull MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADrawableFactoryProvider, "drawableFactoryProvider");
        Intrinsics.checkNotNullParameter(mAAssetType, "tabPlaceHolder");
        this.crashHelper = oVar;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.drawableFactoryProvider = mADrawableFactoryProvider;
        this.tabPlaceHolder = mAAssetType;
        this.tabDataList = CollectionsKt.emptyList();
    }

    public final void a(@NotNull List<HawkeyeMediaTypeTab> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tabDataList = list;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.disney.wdpro.hawkeye.ui.hub.manage.tab.HawkeyeMediaTypeTabView] */
    public void onConfigureTab(@NotNull TabLayout.f tab, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(tab, "tab");
        HawkeyeMediaTypeTab hawkeyeMediaTypeTab = (HawkeyeMediaTypeTab) CollectionsKt.getOrNull(this.tabDataList, position);
        if (hawkeyeMediaTypeTab == null) {
            return;
        }
        HawkeyeMediaTypeTabView.Config config = new HawkeyeMediaTypeTabView.Config(hawkeyeMediaTypeTab, new HawkeyeMediaTypeTabView.Config.PlaceholderConfig(this.tabPlaceHolder, this.rendererFactory, this.drawableFactoryProvider));
        tab.n(hawkeyeMediaTypeTab.getTabTitle().getAccessibilityText());
        tab.i.setPadding(0, 0, 0, 0);
        Context context = tab.i.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? hawkeyeMediaTypeTabView = new HawkeyeMediaTypeTabView(context, null, 0, 6, null);
        hawkeyeMediaTypeTabView.setCrashHelper(this.crashHelper);
        hawkeyeMediaTypeTabView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        hawkeyeMediaTypeTabView.e(config);
        tab.p((View) hawkeyeMediaTypeTabView);
        tab.i.setVisibility(hawkeyeMediaTypeTab.getAvailable() ? 0 : 8);
    }
}
