package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.ClickableConfig;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.CtaTextStyle;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerCTAComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerFooterModel;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u000f\u0010\u0011\u0012B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;", "listener", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Listener;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Listener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "Listener", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerCTADelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {

    @Nullable
    private final Listener listener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = R.id.orion_tipboard_genie_plus_banner_cta_delegate_adapter;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionTipBoardSmartBannerCTADelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Listener;", "", "onMessageClicked", "", OrionDeepLinkConstants.ID_KEY, "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onMessageClicked(int id);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "input", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionTipBoardSmartBannerCTADelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardSmartBannerCTADelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$ViewHolder\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,68:1\n1282#2,6:69\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardSmartBannerCTADelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$ViewHolder\n*L\n39#1:69,6\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardSmartBannerCTADelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardSmartBannerCTADelegateAdapter orionTipBoardSmartBannerCTADelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardSmartBannerCTADelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, final OrionTipBoardSmartBannerCTADelegateAdapter orionTipBoardSmartBannerCTADelegateAdapter, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(758506570, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardSmartBannerCTADelegateAdapter.kt:38)");
                }
                boolean zP = mVar.P(orionTipBoardSmartBannerCTADelegateAdapter);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.b
                        public final Object invoke(Object obj) {
                            return OrionTipBoardSmartBannerCTADelegateAdapter.ViewHolder.bind$lambda$0$0$0(orionTipBoardSmartBannerCTADelegateAdapter, ((Integer) obj).intValue());
                        }
                    };
                    mVar.G(objN);
                }
                OrionTipBoardSmartBannerCTAComposableKt.OrionTipBoardSmartBannerCTAComposable(model, (Function1) objN, mVar, 0);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0$0(OrionTipBoardSmartBannerCTADelegateAdapter orionTipBoardSmartBannerCTADelegateAdapter, int i) {
            Listener listener = orionTipBoardSmartBannerCTADelegateAdapter.listener;
            if (listener != null) {
                listener.onMessageClicked(i);
            }
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull final Model input) {
            Intrinsics.checkNotNullParameter(input, "input");
            ComposeView composeView = this.composeView;
            final OrionTipBoardSmartBannerCTADelegateAdapter orionTipBoardSmartBannerCTADelegateAdapter = this.this$0;
            composeView.setContent(v.c(758506570, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerCTADelegateAdapter.ViewHolder.bind$lambda$0(input, orionTipBoardSmartBannerCTADelegateAdapter, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OrionTipBoardSmartBannerCTADelegateAdapter() {
        Listener listener = null;
        this(listener, 1, listener);
    }

    public OrionTipBoardSmartBannerCTADelegateAdapter(@Nullable Listener listener) {
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m256onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* synthetic */ OrionTipBoardSmartBannerCTADelegateAdapter(Listener listener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : listener);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0001H\u0016J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0001H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jm\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00104\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020)HÖ\u0001J\t\u00107\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "nextAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "clickableConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/ClickableConfig;", "spanContent1", "", "spanContent2", "textStyle", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "isOperationalDay", "", "operationalDayContent", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "annotatedStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/ClickableConfig;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;ZLcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;)V", "getNextAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getClickableConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/ClickableConfig;", "getSpanContent1", "()Ljava/lang/String;", "getSpanContent2", "getTextStyle", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/CtaTextStyle;", "()Z", "getOperationalDayContent", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "getAnnotatedStringHelper", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/common/OrionAnnotatedStringHelper;", "compareContentTo", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final OrionAnnotatedStringHelper annotatedStringHelper;

        @Nullable
        private final ClickableConfig clickableConfig;
        private final boolean isOperationalDay;

        @Nullable
        private final MAAssetType nextAsset;

        @NotNull
        private final OrionTipBoardSmartBannerFooterModel operationalDayContent;

        @Nullable
        private final String spanContent1;

        @Nullable
        private final String spanContent2;

        @NotNull
        private final TextWithAccessibility text;

        @NotNull
        private final CtaTextStyle textStyle;

        public Model(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @Nullable ClickableConfig clickableConfig, @Nullable String str, @Nullable String str2, @NotNull CtaTextStyle ctaTextStyle, boolean z, @NotNull OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, @Nullable OrionAnnotatedStringHelper orionAnnotatedStringHelper) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            Intrinsics.checkNotNullParameter(ctaTextStyle, "textStyle");
            Intrinsics.checkNotNullParameter(orionTipBoardSmartBannerFooterModel, "operationalDayContent");
            this.nextAsset = mAAssetType;
            this.text = textWithAccessibility;
            this.clickableConfig = clickableConfig;
            this.spanContent1 = str;
            this.spanContent2 = str2;
            this.textStyle = ctaTextStyle;
            this.isOperationalDay = z;
            this.operationalDayContent = orionTipBoardSmartBannerFooterModel;
            this.annotatedStringHelper = orionAnnotatedStringHelper;
        }

        public static /* synthetic */ Model copy$default(Model model, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ClickableConfig clickableConfig, String str, String str2, CtaTextStyle ctaTextStyle, boolean z, OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = model.nextAsset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = model.text;
            }
            if ((i & 4) != 0) {
                clickableConfig = model.clickableConfig;
            }
            if ((i & 8) != 0) {
                str = model.spanContent1;
            }
            if ((i & 16) != 0) {
                str2 = model.spanContent2;
            }
            if ((i & 32) != 0) {
                ctaTextStyle = model.textStyle;
            }
            if ((i & 64) != 0) {
                z = model.isOperationalDay;
            }
            if ((i & 128) != 0) {
                orionTipBoardSmartBannerFooterModel = model.operationalDayContent;
            }
            if ((i & 256) != 0) {
                orionAnnotatedStringHelper = model.annotatedStringHelper;
            }
            OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel2 = orionTipBoardSmartBannerFooterModel;
            OrionAnnotatedStringHelper orionAnnotatedStringHelper2 = orionAnnotatedStringHelper;
            CtaTextStyle ctaTextStyle2 = ctaTextStyle;
            boolean z2 = z;
            String str3 = str2;
            ClickableConfig clickableConfig2 = clickableConfig;
            return model.copy(mAAssetType, textWithAccessibility, clickableConfig2, str, str3, ctaTextStyle2, z2, orionTipBoardSmartBannerFooterModel2, orionAnnotatedStringHelper2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getNextAsset() {
            return this.nextAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ClickableConfig getClickableConfig() {
            return this.clickableConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSpanContent1() {
            return this.spanContent1;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSpanContent2() {
            return this.spanContent2;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CtaTextStyle getTextStyle() {
            return this.textStyle;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsOperationalDay() {
            return this.isOperationalDay;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OrionTipBoardSmartBannerFooterModel getOperationalDayContent() {
            return this.operationalDayContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        @NotNull
        public final Model copy(@Nullable MAAssetType nextAsset, @NotNull TextWithAccessibility text, @Nullable ClickableConfig clickableConfig, @Nullable String spanContent1, @Nullable String spanContent2, @NotNull CtaTextStyle textStyle, boolean isOperationalDay, @NotNull OrionTipBoardSmartBannerFooterModel operationalDayContent, @Nullable OrionAnnotatedStringHelper annotatedStringHelper) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(textStyle, "textStyle");
            Intrinsics.checkNotNullParameter(operationalDayContent, "operationalDayContent");
            return new Model(nextAsset, text, clickableConfig, spanContent1, spanContent2, textStyle, isOperationalDay, operationalDayContent, annotatedStringHelper);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.nextAsset, model.nextAsset) && Intrinsics.areEqual(this.text, model.text) && Intrinsics.areEqual(this.clickableConfig, model.clickableConfig) && Intrinsics.areEqual(this.spanContent1, model.spanContent1) && Intrinsics.areEqual(this.spanContent2, model.spanContent2) && Intrinsics.areEqual(this.textStyle, model.textStyle) && this.isOperationalDay == model.isOperationalDay && Intrinsics.areEqual(this.operationalDayContent, model.operationalDayContent) && Intrinsics.areEqual(this.annotatedStringHelper, model.annotatedStringHelper);
        }

        @Nullable
        public final OrionAnnotatedStringHelper getAnnotatedStringHelper() {
            return this.annotatedStringHelper;
        }

        @Nullable
        public final ClickableConfig getClickableConfig() {
            return this.clickableConfig;
        }

        @Nullable
        public final MAAssetType getNextAsset() {
            return this.nextAsset;
        }

        @NotNull
        public final OrionTipBoardSmartBannerFooterModel getOperationalDayContent() {
            return this.operationalDayContent;
        }

        @Nullable
        public final String getSpanContent1() {
            return this.spanContent1;
        }

        @Nullable
        public final String getSpanContent2() {
            return this.spanContent2;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final CtaTextStyle getTextStyle() {
            return this.textStyle;
        }

        public int getViewType() {
            return OrionTipBoardSmartBannerCTADelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.nextAsset;
            int iHashCode = (((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.text.hashCode()) * 31;
            ClickableConfig clickableConfig = this.clickableConfig;
            int iHashCode2 = (iHashCode + (clickableConfig == null ? 0 : clickableConfig.hashCode())) * 31;
            String str = this.spanContent1;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.spanContent2;
            int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.textStyle.hashCode()) * 31) + Boolean.hashCode(this.isOperationalDay)) * 31) + this.operationalDayContent.hashCode()) * 31;
            OrionAnnotatedStringHelper orionAnnotatedStringHelper = this.annotatedStringHelper;
            return iHashCode4 + (orionAnnotatedStringHelper != null ? orionAnnotatedStringHelper.hashCode() : 0);
        }

        public final boolean isOperationalDay() {
            return this.isOperationalDay;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.text, ((Model) other).text);
        }

        @NotNull
        public String toString() {
            return "Model(nextAsset=" + this.nextAsset + ", text=" + this.text + ", clickableConfig=" + this.clickableConfig + ", spanContent1=" + this.spanContent1 + ", spanContent2=" + this.spanContent2 + ", textStyle=" + this.textStyle + ", isOperationalDay=" + this.isOperationalDay + ", operationalDayContent=" + this.operationalDayContent + ", annotatedStringHelper=" + this.annotatedStringHelper + ")";
        }

        public /* synthetic */ Model(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ClickableConfig clickableConfig, String str, String str2, CtaTextStyle ctaTextStyle, boolean z, OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, OrionAnnotatedStringHelper orionAnnotatedStringHelper, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : mAAssetType, textWithAccessibility, (i & 4) != 0 ? null : clickableConfig, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, ctaTextStyle, (i & 64) != 0 ? false : z, orionTipBoardSmartBannerFooterModel, (i & 256) != 0 ? null : orionAnnotatedStringHelper);
        }
    }
}
