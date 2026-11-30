package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import android.text.SpannableString;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.result.Result;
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
import qv.HawkeyeUiThemeCategory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001bB\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u001b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0019j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n`\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionSpecTransformer", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$c;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$c;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$d;", "e", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$d;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$a;", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$a;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$b;", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$b;)Ljava/util/List;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "screenState", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeChangeThemeViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeChangeThemeViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,220:1\n1878#2,3:221\n*S KotlinDebug\n*F\n+ 1 HawkeyeChangeThemeViewTypeFactory.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/HawkeyeChangeThemeViewTypeFactory\n*L\n105#1:221,3\n*E\n"})
public final class k {
    public static final int $stable = 8;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "", "Lmr/b;", "screenContent", "<init>", "(Lmr/b;)V", "Lmr/b;", "getScreenContent", "()Lmr/b;", "c", "b", "d", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 8;

        @NotNull
        private final mr.b screenContent;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "Lmr/b;", "screenContent", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "<init>", "(Lmr/b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmr/b;", "b", "()Lmr/b;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BandUpdated extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final mr.b screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BandUpdated(@NotNull mr.b bVar, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(bVar, null);
                Intrinsics.checkNotNullParameter(bVar, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                this.screenContent = bVar;
                this.existingViewTypes = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.existingViewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public mr.b getScreenContent() {
                return this.screenContent;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BandUpdated)) {
                    return false;
                }
                BandUpdated bandUpdated = (BandUpdated) other;
                return Intrinsics.areEqual(this.screenContent, bandUpdated.screenContent) && Intrinsics.areEqual(this.existingViewTypes, bandUpdated.existingViewTypes);
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "BandUpdated(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "Lmr/b;", "screenContent", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "Lkotlin/Function0;", "", "ctaListener", "<init>", "(Lmr/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmr/b;", "c", "()Lmr/b;", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplaySaveCta extends a {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> ctaListener;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final mr.b screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplaySaveCta(@NotNull mr.b bVar, @NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull Function0<Unit> function0) {
                super(bVar, null);
                Intrinsics.checkNotNullParameter(bVar, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                Intrinsics.checkNotNullParameter(function0, "ctaListener");
                this.screenContent = bVar;
                this.existingViewTypes = list;
                this.ctaListener = function0;
            }

            @NotNull
            public final Function0<Unit> a() {
                return this.ctaListener;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> b() {
                return this.existingViewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public mr.b getScreenContent() {
                return this.screenContent;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplaySaveCta)) {
                    return false;
                }
                DisplaySaveCta displaySaveCta = (DisplaySaveCta) other;
                return Intrinsics.areEqual(this.screenContent, displaySaveCta.screenContent) && Intrinsics.areEqual(this.existingViewTypes, displaySaveCta.existingViewTypes) && Intrinsics.areEqual(this.ctaListener, displaySaveCta.ctaListener);
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode()) * 31) + this.ctaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "DisplaySaveCta(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ", ctaListener=" + this.ctaListener + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k$a$c, reason: from toString */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "Lmr/b;", "screenContent", "", "Lqv/a;", "themeCategories", "Lkotlin/Function0;", "", "ctaListener", "<init>", "(Lmr/b;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmr/b;", "b", "()Lmr/b;", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ThemesRetrieved extends a {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> ctaListener;

            @NotNull
            private final mr.b screenContent;

            @NotNull
            private final List<HawkeyeUiThemeCategory> themeCategories;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ThemesRetrieved(@NotNull mr.b bVar, @NotNull List<HawkeyeUiThemeCategory> list, @NotNull Function0<Unit> function0) {
                super(bVar, null);
                Intrinsics.checkNotNullParameter(bVar, "screenContent");
                Intrinsics.checkNotNullParameter(list, "themeCategories");
                Intrinsics.checkNotNullParameter(function0, "ctaListener");
                this.screenContent = bVar;
                this.themeCategories = list;
                this.ctaListener = function0;
            }

            @NotNull
            public final Function0<Unit> a() {
                return this.ctaListener;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public mr.b getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final List<HawkeyeUiThemeCategory> c() {
                return this.themeCategories;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ThemesRetrieved)) {
                    return false;
                }
                ThemesRetrieved themesRetrieved = (ThemesRetrieved) other;
                return Intrinsics.areEqual(this.screenContent, themesRetrieved.screenContent) && Intrinsics.areEqual(this.themeCategories, themesRetrieved.themeCategories) && Intrinsics.areEqual(this.ctaListener, themesRetrieved.ctaListener);
            }

            public int hashCode() {
                return (((this.screenContent.hashCode() * 31) + this.themeCategories.hashCode()) * 31) + this.ctaListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "ThemesRetrieved(screenContent=" + this.screenContent + ", themeCategories=" + this.themeCategories + ", ctaListener=" + this.ctaListener + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.k$a$d, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a$d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/k$a;", "Lmr/b;", "screenContent", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "existingViewTypes", "<init>", "(Lmr/b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmr/b;", "b", "()Lmr/b;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdatingBand extends a {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> existingViewTypes;

            @NotNull
            private final mr.b screenContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdatingBand(@NotNull mr.b bVar, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(bVar, null);
                Intrinsics.checkNotNullParameter(bVar, "screenContent");
                Intrinsics.checkNotNullParameter(list, "existingViewTypes");
                this.screenContent = bVar;
                this.existingViewTypes = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.existingViewTypes;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public mr.b getScreenContent() {
                return this.screenContent;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdatingBand)) {
                    return false;
                }
                UpdatingBand updatingBand = (UpdatingBand) other;
                return Intrinsics.areEqual(this.screenContent, updatingBand.screenContent) && Intrinsics.areEqual(this.existingViewTypes, updatingBand.existingViewTypes);
            }

            public int hashCode() {
                return (this.screenContent.hashCode() * 31) + this.existingViewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "UpdatingBand(screenContent=" + this.screenContent + ", existingViewTypes=" + this.existingViewTypes + ")";
            }
        }

        public /* synthetic */ a(mr.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar);
        }

        private a(mr.b bVar) {
            this.screenContent = bVar;
        }
    }

    @Inject
    public k(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionSpecTransformer");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.dimensionSpecTransformer = mADimensionSpecTransformer;
    }

    private final List<MADiffUtilAdapterItem> b(a.BandUpdated bandUpdated) {
        List<MADiffUtilAdapterItem> mutableList = CollectionsKt.toMutableList(bandUpdated.a());
        com.disney.wdpro.hawkeye.ui.common.adapter.a.c cVar = (com.disney.wdpro.hawkeye.ui.common.adapter.a.c) CollectionsKt.lastOrNull(CollectionsKt.filterIsInstance(mutableList, com.disney.wdpro.hawkeye.ui.common.adapter.a.c.class));
        if (cVar != null) {
            mutableList.remove(cVar);
        }
        MAIconWithTextCompoundView.Config config = new MAIconWithTextCompoundView.Config(new MATextStyleConfig(bandUpdated.getScreenContent().a().d(), Integer.valueOf(q.TWDCFont_Heavy_B3_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(18.0f), new MADimensionSpec.MADimensionInDp(18.0f)), bandUpdated.getScreenContent().a().c()));
        int i = gu.i.margin_normal;
        mutableList.add(new com.disney.wdpro.hawkeye.ui.common.adapter.a.c(config, 0, new ViewMargins(i, gu.i.hawkeye_theme_band_status_margin_top, i, gu.i.hawkeye_theme_band_status_margin_bottom), 2, (DefaultConstructorMarker) null));
        return mutableList;
    }

    private final List<MADiffUtilAdapterItem> c(a.DisplaySaveCta displaySaveCta) {
        List<MADiffUtilAdapterItem> mutableList = CollectionsKt.toMutableList(displaySaveCta.b());
        com.disney.wdpro.hawkeye.ui.common.adapter.a.c cVar = (com.disney.wdpro.hawkeye.ui.common.adapter.a.c) CollectionsKt.lastOrNull(CollectionsKt.filterIsInstance(mutableList, com.disney.wdpro.hawkeye.ui.common.adapter.a.c.class));
        if (cVar != null) {
            mutableList.remove(cVar);
            TextWithAccessibility textWithAccessibilityB = displaySaveCta.getScreenContent().b();
            int i = gu.i.margin_xxxlarge;
            Function0<Unit> function0A = displaySaveCta.a();
            int i2 = gu.i.margin_normal;
            int i3 = gu.i.margin_xxlarge;
            mutableList.add(new MAHyperionButtonDelegateAdapter.Model(textWithAccessibilityB, i, function0A, (HyperionButton.b) null, new ViewMargins(i2, i3, i2, i3), false, 40, (DefaultConstructorMarker) null));
        }
        return mutableList;
    }

    private final List<MADiffUtilAdapterItem> d(a.ThemesRetrieved themesRetrieved) {
        ArrayList arrayList = new ArrayList();
        String text = themesRetrieved.getScreenContent().d().getText();
        int i = q.HawkeyeChangeThemeModalTitleText;
        int i2 = gu.i.margin_normal;
        int i3 = gu.i.margin_large;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, (Float) null, i, 4, new ViewMargins(i2, i3, i2, i3), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionInDp(4.0f), MAAccessibleViewType.Header.INSTANCE, 482, (DefaultConstructorMarker) null));
        int i4 = gu.i.ma_0dp;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i4, i4, i4, i4), Integer.valueOf(gu.h.hawkeye_bg_divider), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
        String text2 = themesRetrieved.getScreenContent().c().getText();
        int i5 = q.TWDCFont_Light_B3_HawkeyeSlate900;
        int i6 = gu.i.margin_normal;
        int i7 = gu.i.margin_large;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, (Float) null, i5, 0, new ViewMargins(i6, i7, i6, i7), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionInDp(4.0f), (MAAccessibleViewType) null, 1514, (DefaultConstructorMarker) null));
        int i8 = gu.i.margin_normal;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i8, gu.i.ma_0dp, i8, i8), Integer.valueOf(gu.h.hawkeye_bg_divider), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
        int i9 = 0;
        for (Object obj : themesRetrieved.c()) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HawkeyeUiThemeCategory hawkeyeUiThemeCategory = (HawkeyeUiThemeCategory) obj;
            arrayList.add(new com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.adapter.a.HawkeyeThemeSelectionViewType(new HawkeyeColorThemesListView.HawkeyeThemesListDataModel(hawkeyeUiThemeCategory.getCategoryName(), hawkeyeUiThemeCategory.c())));
            if (i9 != themesRetrieved.c().size() - 1) {
                int i11 = gu.i.margin_normal;
                arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i11, gu.i.margin_xxlarge, i11, i11), Integer.valueOf(gu.h.hawkeye_bg_divider), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
            }
            i9 = i10;
        }
        TextWithAccessibility textWithAccessibilityB = themesRetrieved.getScreenContent().b();
        int i12 = gu.i.hawkeye_theme_save_selection_cta_height;
        Function0<Unit> function0A = themesRetrieved.a();
        int i13 = gu.i.margin_normal;
        int i14 = gu.i.margin_xxlarge;
        arrayList.add(new MAHyperionButtonDelegateAdapter.Model(textWithAccessibilityB, i12, function0A, (HyperionButton.b) null, new ViewMargins(i13, i14, i13, i14), false, 40, (DefaultConstructorMarker) null));
        return arrayList;
    }

    private final List<MADiffUtilAdapterItem> e(a.UpdatingBand updatingBand) {
        List<MADiffUtilAdapterItem> mutableList = CollectionsKt.toMutableList(updatingBand.a());
        MAHyperionButtonDelegateAdapter.Model model = (MAHyperionButtonDelegateAdapter.Model) CollectionsKt.lastOrNull(CollectionsKt.filterIsInstance(mutableList, MAHyperionButtonDelegateAdapter.Model.class));
        if (model != null) {
            mutableList.remove(model);
        }
        MAIconWithTextCompoundView.Config config = new MAIconWithTextCompoundView.Config(new MATextStyleConfig(updatingBand.getScreenContent().e(), Integer.valueOf(q.TWDCFont_Heavy_B3_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(this.dimensionSpecTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionSpecTransformer, new MASize(new MADimensionSpec.MADimensionInDp(18.0f), new MADimensionSpec.MADimensionInDp(18.0f)), new MAAssetType.MALottieAsset.MALocalLottieAsset(o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP)));
        int i = gu.i.margin_normal;
        mutableList.add(new com.disney.wdpro.hawkeye.ui.common.adapter.a.c(config, 0, new ViewMargins(i, gu.i.hawkeye_theme_band_status_margin_top, i, gu.i.hawkeye_theme_band_status_margin_bottom), 2, (DefaultConstructorMarker) null));
        return mutableList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<List<MADiffUtilAdapterItem>> a(@NotNull a screenState) throws NoWhenBranchMatchedException {
        List<MADiffUtilAdapterItem> listC;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        try {
            if (screenState instanceof a.ThemesRetrieved) {
                listC = d((a.ThemesRetrieved) screenState);
            } else if (screenState instanceof a.UpdatingBand) {
                listC = e((a.UpdatingBand) screenState);
            } else if (screenState instanceof a.BandUpdated) {
                listC = b((a.BandUpdated) screenState);
            } else {
                if (!(screenState instanceof a.DisplaySaveCta)) {
                    throw new NoWhenBranchMatchedException();
                }
                listC = c((a.DisplaySaveCta) screenState);
            }
            return new Result.Success(listC);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
