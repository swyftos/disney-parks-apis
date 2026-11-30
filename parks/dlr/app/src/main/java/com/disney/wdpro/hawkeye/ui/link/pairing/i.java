package com.disney.wdpro.hawkeye.ui.link.pairing;

import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.support.views.HyperionButton;
import gu.o;
import gu.q;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/i;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetTypeRendererFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionSpecTransformer", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;", "state", "Lgr/a;", "content", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;Lgr/a;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePairingScreenFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingScreenFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingScreenFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1563#2:306\n1634#2,3:307\n1563#2:310\n1634#2,3:311\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingScreenFactory.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingScreenFactory\n*L\n61#1:306\n61#1:307,3\n146#1:310\n146#1:311,3\n*E\n"})
public final class i {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetTypeRendererFactory assetTypeRendererFactory;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;", "", "<init>", "()V", "c", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.i$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingComplete extends a {
            public static final int $stable = 0;

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingComplete(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                this.id = str;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PairingComplete) && Intrinsics.areEqual(this.id, ((PairingComplete) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairingComplete(id=" + this.id + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.i$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$b;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingInProgress extends a {
            public static final int $stable = 0;

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingInProgress(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                this.id = str;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PairingInProgress) && Intrinsics.areEqual(this.id, ((PairingInProgress) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairingInProgress(id=" + this.id + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.i$a$c, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a$c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i$a;", "", "id", "Lkotlin/Function0;", "", "ctaListener", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScanningForBand extends a {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> ctaListener;

            @NotNull
            private final String id;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScanningForBand(@NotNull String str, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(function0, "ctaListener");
                this.id = str;
                this.ctaListener = function0;
            }

            @NotNull
            public final Function0<Unit> a() {
                return this.ctaListener;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScanningForBand)) {
                    return false;
                }
                ScanningForBand scanningForBand = (ScanningForBand) other;
                return Intrinsics.areEqual(this.id, scanningForBand.id) && Intrinsics.areEqual(this.ctaListener, scanningForBand.ctaListener);
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.ctaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScanningForBand(id=" + this.id + ", ctaListener=" + this.ctaListener + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Inject
    public i(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "assetTypeRendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionSpecTransformer");
        this.assetTypeRendererFactory = mAAssetTypeRendererFactory;
        this.dimensionSpecTransformer = mADimensionSpecTransformer;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<MADiffUtilAdapterItem> a(@NotNull a state, @NotNull gr.a content) throws NoWhenBranchMatchedException {
        Float fValueOf = Float.valueOf(18.0f);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(state instanceof a.ScanningForBand)) {
            if (state instanceof a.PairingInProgress) {
                com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig iconWithMarginsConfig = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(TextWithAccessibility.Companion.toAccessibilityText((String) null, (String) null), Integer.valueOf(q.TWDCFont_Heavy_C1_N), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(56.0f), new MADimensionSpec.MADimensionInDp(56.0f)), new MAAssetType.MALottieAsset.MALocalLottieAsset(o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP))));
                com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model model = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model(content.c(), content.b(), content.a());
                String text = content.j().getText();
                int i = q.TWDCFont_Heavy_H5_HawkeyeSlate900;
                int i2 = gu.i.margin_normal;
                MADiffUtilAdapterItem displayMessageViewType = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, fValueOf, i, 4, new ViewMargins(i2, gu.i.ma_30dp, i2, gu.i.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null);
                List listListOf = CollectionsKt.listOf(iconWithMarginsConfig);
                int i3 = gu.i.margin_xxlarge;
                return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{model, displayMessageViewType, new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(listListOf, new ViewMargins(i3, gu.i.margin_xlarge, i3, gu.i.zero_dimen), 17)});
            }
            if (!(state instanceof a.PairingComplete)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig iconWithMarginsConfig2 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(TextWithAccessibility.Companion.toAccessibilityText((String) null, (String) null), Integer.valueOf(q.TWDCFont_Heavy_C1_N), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(48.0f), new MADimensionSpec.MADimensionInDp(48.0f)), content.h().c())));
            com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model model2 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model(content.c(), content.b(), null, 4, null);
            String text2 = content.h().d().getText();
            int i4 = q.TWDCFont_Heavy_H5_HawkeyeSlate900;
            int i5 = gu.i.margin_normal;
            MADiffUtilAdapterItem displayMessageViewType2 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, fValueOf, i4, 4, new ViewMargins(i5, gu.i.ma_30dp, i5, gu.i.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null);
            List listListOf2 = CollectionsKt.listOf(iconWithMarginsConfig2);
            int i6 = gu.i.margin_xxlarge;
            return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{model2, displayMessageViewType2, new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(listListOf2, new ViewMargins(i6, gu.i.margin_xlarge, i6, gu.i.zero_dimen), 17)});
        }
        String text3 = content.m().getText();
        int i7 = q.TWDCFont_Heavy_H5_HawkeyeSlate900;
        int i8 = gu.i.margin_normal;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType3 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text3, fValueOf, i7, 4, new ViewMargins(i8, gu.i.ma_30dp, i8, gu.i.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE, 992, (DefaultConstructorMarker) null);
        List<wq.e> listL = content.l();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listL, 10));
        for (wq.e eVar : listL) {
            arrayList.add(new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(eVar.d(), Integer.valueOf(q.TWDCFont_Light_B2_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(12.0f), (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(24.0f), new MADimensionSpec.MADimensionInDp(24.0f)), eVar.c()))));
            displayMessageViewType3 = displayMessageViewType3;
        }
        MADisplayMessageDelegateAdapter.DisplayMessageViewType displayMessageViewType4 = displayMessageViewType3;
        a.ScanningForBand scanningForBand = (a.ScanningForBand) state;
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig iconWithMarginsConfig3 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(content.d(scanningForBand.getId()), Integer.valueOf(q.TWDCFont_Heavy_C1_N), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(5.0f), (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(18.0f), new MADimensionSpec.MADimensionInDp(18.0f)), content.n())));
        int i9 = gu.i.margin_normal;
        MADiffUtilAdapterItem mAHorzLineViewType = new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i9, gu.i.ma_30dp, i9, gu.i.zero_dimen), (Integer) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null);
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig iconWithMarginsConfig4 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(TextWithAccessibility.copy$default(content.e().d(), "", (String) null, 2, (Object) null), Integer.valueOf(q.TWDCFont_Heavy_C1_N), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null, (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(146.0f), new MADimensionSpec.MADimensionInDp(36.0f)), content.e().c())));
        String text4 = content.f().getText();
        Float fValueOf2 = Float.valueOf(14.0f);
        int i10 = q.TWDCFont_Light_B3_HawkeyeSlate900;
        int i11 = gu.i.margin_normal;
        MADiffUtilAdapterItem displayMessageViewType5 = new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text4, fValueOf2, i10, 2, new ViewMargins(i11, i11, i11, gu.i.zero_dimen), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null);
        List<wq.e> listG = content.g();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        for (wq.e eVar2 : listG) {
            arrayList2.add(new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.IconWithMarginsConfig(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(eVar2.d(), Integer.valueOf(q.TWDCFont_Heavy_B3_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(12.0f), (MADimensionSpec) null))), new MAAssetTypeConfig(this.assetTypeRendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(24.0f), new MADimensionSpec.MADimensionInDp(24.0f)), eVar2.c()))));
            scanningForBand = scanningForBand;
            iconWithMarginsConfig3 = iconWithMarginsConfig3;
        }
        TextWithAccessibility textWithAccessibilityO = content.o();
        int i12 = gu.i.hawkeye_theme_save_selection_cta_height;
        Function0<Unit> function0A = scanningForBand.a();
        int i13 = gu.i.margin_normal;
        int i14 = gu.i.margin_xxlarge;
        MADiffUtilAdapterItem model3 = new MAHyperionButtonDelegateAdapter.Model(textWithAccessibilityO, i12, function0A, (HyperionButton.b) null, new ViewMargins(i13, i14, i13, i14), false, 40, (DefaultConstructorMarker) null);
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model model4 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b.Model(content.c(), content.b(), content.a());
        int i15 = gu.i.margin_xxlarge;
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model model5 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(arrayList, new ViewMargins(i15, gu.i.margin_normal, i15, gu.i.zero_dimen), 0, 4, null);
        List listListOf3 = CollectionsKt.listOf(iconWithMarginsConfig3);
        int i16 = gu.i.margin_xxlarge;
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model model6 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(listListOf3, new ViewMargins(i16, gu.i.margin_xlarge, i16, gu.i.zero_dimen), 17);
        List listListOf4 = CollectionsKt.listOf(iconWithMarginsConfig4);
        int i17 = gu.i.margin_xxlarge;
        com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model model7 = new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(listListOf4, new ViewMargins(i17, gu.i.margin_xsmall, i17, gu.i.zero_dimen), 17);
        int i18 = gu.i.margin_xxlarge;
        return CollectionsKt.listOf(new MADiffUtilAdapterItem[]{model4, displayMessageViewType4, model5, model6, mAHorzLineViewType, model7, displayMessageViewType5, new com.disney.wdpro.hawkeye.ui.link.pairing.adapter.a.Model(arrayList2, new ViewMargins(i18, gu.i.margin_normal, i18, gu.i.zero_dimen), 0, 4, null), model3});
    }
}
