package com.disney.wdpro.ma.orion.ui.experiences.banner.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionTipboardSmartBannerDropDownViewBinding;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerDrawerAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerMessageDelegateAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003&'(B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0002H\u0016J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardGenericBannerView;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerDropDownViewBinding;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "drawerContentRV", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerDrawerAdapter;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerDropDownViewBinding;", "initViewBinding", "initialize", "", "purchaseAnotherAction", "Lkotlin/Function0;", "updateWarningViewConfigIfAccessibilityIsOn", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "warningConfig", "render", "model", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$DrawerConfig;", "createGradientDrawable", "Landroid/graphics/drawable/GradientDrawable;", "startColor", "", "endColor", "initializeRecyclerView", "GeniePlusSmartBannerState", "DrawerConfig", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardSmartBannerDrawerView extends OrionTipBoardGenericBannerView<OrionTipboardSmartBannerDropDownViewBinding> implements MAViewAccessibilityExtensions {

    @NotNull
    private static final String DEFAULT_BACKGROUND_END_COLOR = "#8F2BCC";

    @NotNull
    private static final String DEFAULT_BACKGROUND_START_COLOR = "#232E86";
    private static final float PURCHASE_CLOSED_BUTTON_TEXT_SIZE = 12.0f;
    private static final float PURCHASE_STATE_BUTTON_TEXT_SIZE = 16.0f;

    @NotNull
    private final AccessibilityManager accessibilityManager;

    @Nullable
    private OrionTipBoardSmartBannerDrawerAdapter adapter;

    @NotNull
    private final RecyclerView drawerContentRV;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$DrawerConfig;", "", "geniePlusState", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "geniePlusRightCaretAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "onContainerStateChange", "Lkotlin/Function0;", "", "onGetContainerState", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "backgroundStartColor", "", "backgroundEndColor", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "getGeniePlusState", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "getGeniePlusRightCaretAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getOnContainerStateChange", "()Lkotlin/jvm/functions/Function0;", "getOnGetContainerState", "getBackgroundStartColor", "()Ljava/lang/String;", "getBackgroundEndColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DrawerConfig {
        public static final int $stable = 8;

        @Nullable
        private final String backgroundEndColor;

        @Nullable
        private final String backgroundStartColor;

        @NotNull
        private final MAAssetType geniePlusRightCaretAsset;

        @NotNull
        private final GeniePlusSmartBannerState geniePlusState;

        @NotNull
        private final Function0<Unit> onContainerStateChange;

        @NotNull
        private final Function0<OrionTipBoardSmartBannerView.ContainerState> onGetContainerState;

        /* JADX WARN: Multi-variable type inference failed */
        public DrawerConfig(@NotNull GeniePlusSmartBannerState geniePlusSmartBannerState, @NotNull MAAssetType mAAssetType, @NotNull Function0<Unit> function0, @NotNull Function0<? extends OrionTipBoardSmartBannerView.ContainerState> function1, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(geniePlusSmartBannerState, "geniePlusState");
            Intrinsics.checkNotNullParameter(mAAssetType, "geniePlusRightCaretAsset");
            Intrinsics.checkNotNullParameter(function0, "onContainerStateChange");
            Intrinsics.checkNotNullParameter(function1, "onGetContainerState");
            this.geniePlusState = geniePlusSmartBannerState;
            this.geniePlusRightCaretAsset = mAAssetType;
            this.onContainerStateChange = function0;
            this.onGetContainerState = function1;
            this.backgroundStartColor = str;
            this.backgroundEndColor = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DrawerConfig copy$default(DrawerConfig drawerConfig, GeniePlusSmartBannerState geniePlusSmartBannerState, MAAssetType mAAssetType, Function0 function0, Function0 function1, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                geniePlusSmartBannerState = drawerConfig.geniePlusState;
            }
            if ((i & 2) != 0) {
                mAAssetType = drawerConfig.geniePlusRightCaretAsset;
            }
            if ((i & 4) != 0) {
                function0 = drawerConfig.onContainerStateChange;
            }
            if ((i & 8) != 0) {
                function1 = drawerConfig.onGetContainerState;
            }
            if ((i & 16) != 0) {
                str = drawerConfig.backgroundStartColor;
            }
            if ((i & 32) != 0) {
                str2 = drawerConfig.backgroundEndColor;
            }
            String str3 = str;
            String str4 = str2;
            return drawerConfig.copy(geniePlusSmartBannerState, mAAssetType, function0, function1, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GeniePlusSmartBannerState getGeniePlusState() {
            return this.geniePlusState;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getGeniePlusRightCaretAsset() {
            return this.geniePlusRightCaretAsset;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onContainerStateChange;
        }

        @NotNull
        public final Function0<OrionTipBoardSmartBannerView.ContainerState> component4() {
            return this.onGetContainerState;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBackgroundStartColor() {
            return this.backgroundStartColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBackgroundEndColor() {
            return this.backgroundEndColor;
        }

        @NotNull
        public final DrawerConfig copy(@NotNull GeniePlusSmartBannerState geniePlusState, @NotNull MAAssetType geniePlusRightCaretAsset, @NotNull Function0<Unit> onContainerStateChange, @NotNull Function0<? extends OrionTipBoardSmartBannerView.ContainerState> onGetContainerState, @Nullable String backgroundStartColor, @Nullable String backgroundEndColor) {
            Intrinsics.checkNotNullParameter(geniePlusState, "geniePlusState");
            Intrinsics.checkNotNullParameter(geniePlusRightCaretAsset, "geniePlusRightCaretAsset");
            Intrinsics.checkNotNullParameter(onContainerStateChange, "onContainerStateChange");
            Intrinsics.checkNotNullParameter(onGetContainerState, "onGetContainerState");
            return new DrawerConfig(geniePlusState, geniePlusRightCaretAsset, onContainerStateChange, onGetContainerState, backgroundStartColor, backgroundEndColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawerConfig)) {
                return false;
            }
            DrawerConfig drawerConfig = (DrawerConfig) other;
            return Intrinsics.areEqual(this.geniePlusState, drawerConfig.geniePlusState) && Intrinsics.areEqual(this.geniePlusRightCaretAsset, drawerConfig.geniePlusRightCaretAsset) && Intrinsics.areEqual(this.onContainerStateChange, drawerConfig.onContainerStateChange) && Intrinsics.areEqual(this.onGetContainerState, drawerConfig.onGetContainerState) && Intrinsics.areEqual(this.backgroundStartColor, drawerConfig.backgroundStartColor) && Intrinsics.areEqual(this.backgroundEndColor, drawerConfig.backgroundEndColor);
        }

        @Nullable
        public final String getBackgroundEndColor() {
            return this.backgroundEndColor;
        }

        @Nullable
        public final String getBackgroundStartColor() {
            return this.backgroundStartColor;
        }

        @NotNull
        public final MAAssetType getGeniePlusRightCaretAsset() {
            return this.geniePlusRightCaretAsset;
        }

        @NotNull
        public final GeniePlusSmartBannerState getGeniePlusState() {
            return this.geniePlusState;
        }

        @NotNull
        public final Function0<Unit> getOnContainerStateChange() {
            return this.onContainerStateChange;
        }

        @NotNull
        public final Function0<OrionTipBoardSmartBannerView.ContainerState> getOnGetContainerState() {
            return this.onGetContainerState;
        }

        public int hashCode() {
            int iHashCode = ((((((this.geniePlusState.hashCode() * 31) + this.geniePlusRightCaretAsset.hashCode()) * 31) + this.onContainerStateChange.hashCode()) * 31) + this.onGetContainerState.hashCode()) * 31;
            String str = this.backgroundStartColor;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.backgroundEndColor;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DrawerConfig(geniePlusState=" + this.geniePlusState + ", geniePlusRightCaretAsset=" + this.geniePlusRightCaretAsset + ", onContainerStateChange=" + this.onContainerStateChange + ", onGetContainerState=" + this.onGetContainerState + ", backgroundStartColor=" + this.backgroundStartColor + ", backgroundEndColor=" + this.backgroundEndColor + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "", "<init>", "()V", "ContentRetrieved", "Failure", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState$Failure;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GeniePlusSmartBannerState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState$ContentRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "viewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getViewTypes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentRetrieved extends GeniePlusSmartBannerState {
            public static final int $stable = 8;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentRetrieved(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ContentRetrieved copy$default(ContentRetrieved contentRetrieved, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = contentRetrieved.viewTypes;
                }
                return contentRetrieved.copy(list);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.viewTypes;
            }

            @NotNull
            public final ContentRetrieved copy(@NotNull List<? extends MADiffUtilAdapterItem> viewTypes) {
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ContentRetrieved(viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentRetrieved) && Intrinsics.areEqual(this.viewTypes, ((ContentRetrieved) other).viewTypes);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentRetrieved(viewTypes=" + this.viewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState$Failure;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "DDMessageText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "warningViewConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "retryCTA", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lkotlin/jvm/functions/Function0;)V", "getDDMessageText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getWarningViewConfig", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getRetryCTA", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends GeniePlusSmartBannerState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility DDMessageText;

            @NotNull
            private final Function0<Unit> retryCTA;

            @NotNull
            private final MAWarningView.Config warningViewConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAWarningView.Config config, @NotNull Function0<Unit> function0) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "DDMessageText");
                Intrinsics.checkNotNullParameter(config, "warningViewConfig");
                Intrinsics.checkNotNullParameter(function0, "retryCTA");
                this.DDMessageText = textWithAccessibility;
                this.warningViewConfig = config;
                this.retryCTA = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Failure copy$default(Failure failure, TextWithAccessibility textWithAccessibility, MAWarningView.Config config, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = failure.DDMessageText;
                }
                if ((i & 2) != 0) {
                    config = failure.warningViewConfig;
                }
                if ((i & 4) != 0) {
                    function0 = failure.retryCTA;
                }
                return failure.copy(textWithAccessibility, config, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getDDMessageText() {
                return this.DDMessageText;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAWarningView.Config getWarningViewConfig() {
                return this.warningViewConfig;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.retryCTA;
            }

            @NotNull
            public final Failure copy(@NotNull TextWithAccessibility DDMessageText, @NotNull MAWarningView.Config warningViewConfig, @NotNull Function0<Unit> retryCTA) {
                Intrinsics.checkNotNullParameter(DDMessageText, "DDMessageText");
                Intrinsics.checkNotNullParameter(warningViewConfig, "warningViewConfig");
                Intrinsics.checkNotNullParameter(retryCTA, "retryCTA");
                return new Failure(DDMessageText, warningViewConfig, retryCTA);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.DDMessageText, failure.DDMessageText) && Intrinsics.areEqual(this.warningViewConfig, failure.warningViewConfig) && Intrinsics.areEqual(this.retryCTA, failure.retryCTA);
            }

            @NotNull
            public final TextWithAccessibility getDDMessageText() {
                return this.DDMessageText;
            }

            @NotNull
            public final Function0<Unit> getRetryCTA() {
                return this.retryCTA;
            }

            @NotNull
            public final MAWarningView.Config getWarningViewConfig() {
                return this.warningViewConfig;
            }

            public int hashCode() {
                return (((this.DDMessageText.hashCode() * 31) + this.warningViewConfig.hashCode()) * 31) + this.retryCTA.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(DDMessageText=" + this.DDMessageText + ", warningViewConfig=" + this.warningViewConfig + ", retryCTA=" + this.retryCTA + ")";
            }
        }

        public /* synthetic */ GeniePlusSmartBannerState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GeniePlusSmartBannerState() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardSmartBannerDrawerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final GradientDrawable createGradientDrawable(String startColor, String endColor) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(startColor), Color.parseColor(startColor), Color.parseColor(endColor)});
        gradientDrawable.setGradientType(0);
        gradientDrawable.setPadding(16, 0, 16, 16);
        return gradientDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeRecyclerView() {
        getBinding().rvSmartBannerDrawer.setAdapter(this.adapter);
        getBinding().rvSmartBannerDrawer.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    private final MAWarningView.Config updateWarningViewConfigIfAccessibilityIsOn(MAWarningView.Config warningConfig) {
        if (!AccessibilityManagerExtensionsKt.isScreenReaderOn(this.accessibilityManager)) {
            return warningConfig;
        }
        final MAWarningView.RetryAction retryAction = warningConfig.getRetryAction();
        return MAWarningView.Config.copy$default(warningConfig, (MAAssetType) null, 0, 0, (TextWithAccessibility) null, (MAAssetTypeRendererFactory) null, (ViewMargins) null, false, 0, false, retryAction != null ? MAWarningView.RetryAction.copy$default(retryAction, (TextWithAccessibility) null, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.views.a
            public final Object invoke() {
                return OrionTipBoardSmartBannerDrawerView.updateWarningViewConfigIfAccessibilityIsOn$lambda$0(retryAction);
            }
        }, 1, (Object) null) : null, 511, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateWarningViewConfigIfAccessibilityIsOn$lambda$0(MAWarningView.RetryAction retryAction) {
        retryAction.getRetryCTA().invoke();
        return Unit.INSTANCE;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final OrionTipboardSmartBannerDropDownViewBinding getBinding() {
        return get_binding();
    }

    public final void initialize(@NotNull final Function0<Unit> purchaseAnotherAction) {
        Intrinsics.checkNotNullParameter(purchaseAnotherAction, "purchaseAnotherAction");
        this.adapter = new OrionTipBoardSmartBannerDrawerAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(OrionTipBoardSmartBannerMessageDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionTipBoardSmartBannerMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(OrionTipBoardSmartBannerCTADelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionTipBoardSmartBannerCTADelegateAdapter(new OrionTipBoardSmartBannerCTADelegateAdapter.Listener() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerDrawerView$initialize$onMessageClickListener$1
            @Override // com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter.Listener
            public void onMessageClicked(int id) {
                if (id == R.id.orion_tipboard_genie_plus_banner_purchase_another_click_id) {
                    purchaseAnotherAction.invoke();
                }
            }
        })), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter())}));
        initializeRecyclerView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(@NotNull DrawerConfig model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        getBinding().flLoadingContainer.setVisibility(8);
        String backgroundStartColor = model.getBackgroundStartColor();
        if (backgroundStartColor == null) {
            backgroundStartColor = DEFAULT_BACKGROUND_START_COLOR;
        }
        String backgroundEndColor = model.getBackgroundEndColor();
        if (backgroundEndColor == null) {
            backgroundEndColor = DEFAULT_BACKGROUND_END_COLOR;
        }
        GradientDrawable gradientDrawableCreateGradientDrawable = createGradientDrawable(backgroundStartColor, backgroundEndColor);
        GeniePlusSmartBannerState geniePlusState = model.getGeniePlusState();
        if (!(geniePlusState instanceof GeniePlusSmartBannerState.ContentRetrieved)) {
            if (!(geniePlusState instanceof GeniePlusSmartBannerState.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            getBinding().flLoadingContainer.setVisibility(8);
            getBinding().loaderView.setVisibility(8);
            getBinding().rvSmartBannerDrawer.setVisibility(0);
            getBinding().warningView.setVisibility(0);
            getBinding().warningView.setConfig(updateWarningViewConfigIfAccessibilityIsOn(((GeniePlusSmartBannerState.Failure) geniePlusState).getWarningViewConfig()));
            return;
        }
        getBinding().rvSmartBannerDrawerContainer.setBackground(gradientDrawableCreateGradientDrawable);
        getBinding().flLoadingContainer.setVisibility(8);
        getBinding().loaderView.setVisibility(8);
        getBinding().rvSmartBannerDrawer.setVisibility(0);
        OrionTipBoardSmartBannerDrawerAdapter orionTipBoardSmartBannerDrawerAdapter = this.adapter;
        if (orionTipBoardSmartBannerDrawerAdapter != null) {
            orionTipBoardSmartBannerDrawerAdapter.submitList(((GeniePlusSmartBannerState.ContentRetrieved) geniePlusState).getViewTypes());
        }
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardSmartBannerDrawerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardGenericBannerView
    @NotNull
    public OrionTipboardSmartBannerDropDownViewBinding initViewBinding() {
        OrionTipboardSmartBannerDropDownViewBinding orionTipboardSmartBannerDropDownViewBindingInflate = OrionTipboardSmartBannerDropDownViewBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(orionTipboardSmartBannerDropDownViewBindingInflate, "inflate(...)");
        return orionTipboardSmartBannerDropDownViewBindingInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionTipBoardSmartBannerDrawerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        setImportantForAccessibility(2);
        RecyclerView recyclerView = getBinding().rvSmartBannerDrawer;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvSmartBannerDrawer");
        this.drawerContentRV = recyclerView;
    }

    public /* synthetic */ OrionTipBoardSmartBannerDrawerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
