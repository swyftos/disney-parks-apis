package com.disney.wdpro.ma.orion.ui.experiences.banner.views;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.orion.ui.databinding.OrionTipboardSmartBannerViewBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003!\"#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0013\u001a\u00020\u0002H\u0016J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J \u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardGenericBannerView;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerViewBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "norgie_down", "", "norgie_up", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerViewBinding;", "initViewBinding", "updateContainerStateUI", "", "containerState", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "plansState", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$GeniePlusSmartBannerState;", "purchaseBannerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "updateAccessibility", "state", "setUpView", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "ContainerState", "BannerConfig", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardSmartBannerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardSmartBannerView.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class OrionTipBoardSmartBannerView extends OrionTipBoardGenericBannerView<OrionTipboardSmartBannerViewBinding> {
    private static final int DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS = 50;

    @NotNull
    private static final String DEFAULT_BACKGROUND_START_COLOR = "#232E86";

    @NotNull
    private final AccessibilityManager accessibilityManager;

    @NotNull
    private final String norgie_down;

    @NotNull
    private final String norgie_up;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$ContainerState;", "", "isExpanded", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "Opened", "Closed", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ContainerState {
        Opened(true),
        Closed(false);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final boolean isExpanded;

        ContainerState(boolean z) {
            this.isExpanded = z;
        }

        @NotNull
        public static EnumEntries<ContainerState> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: isExpanded, reason: from getter */
        public final boolean getIsExpanded() {
            return this.isExpanded;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContainerState.values().length];
            try {
                iArr[ContainerState.Opened.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContainerState.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardSmartBannerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setUpView$lambda$0$2$1(OrionTipBoardSmartBannerView orionTipBoardSmartBannerView, BannerConfig bannerConfig, OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState geniePlusSmartBannerState) throws NoWhenBranchMatchedException {
        orionTipBoardSmartBannerView.getBinding().dropDownView.render(bannerConfig.getDropDownSmartBannerModel());
        bannerConfig.getDropDownSmartBannerModel().getOnContainerStateChange().invoke();
        TextWithAccessibility purchaseBannerText = bannerConfig.getPurchaseBannerText();
        if (purchaseBannerText != null) {
            orionTipBoardSmartBannerView.updateContainerStateUI((ContainerState) bannerConfig.getDropDownSmartBannerModel().getOnGetContainerState().invoke(), geniePlusSmartBannerState, purchaseBannerText);
        }
        return Unit.INSTANCE;
    }

    private final void updateAccessibility(final ContainerState containerState, OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState state, TextWithAccessibility purchaseBannerText) {
        ConstraintLayout constraintLayout = getBinding().clSmartBannerPurchased;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clSmartBannerPurchased");
        constraintLayout.setContentDescription(purchaseBannerText.getAccessibilityText());
        r0.n0(constraintLayout, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView.updateAccessibility.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (containerState.getIsExpanded()) {
                    info.b(j.a.x);
                    info.h0(j.a.w);
                } else {
                    info.b(j.a.w);
                    info.h0(j.a.x);
                }
            }
        });
        AccessibilityManagerExtensionsKt.announceMessage$default(this.accessibilityManager, purchaseBannerText.getAccessibilityText(), 0, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateContainerStateUI(ContainerState containerState, OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState plansState, TextWithAccessibility purchaseBannerText) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[containerState.ordinal()];
        if (i == 1) {
            getBinding().tvDropDownIcon.setText(this.norgie_up);
            getBinding().dropDownView.setVisibility(0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getBinding().tvDropDownIcon.setText(this.norgie_down);
            getBinding().dropDownView.setVisibility(8);
        }
        if (plansState != null) {
            updateAccessibility(containerState, plansState, purchaseBannerText);
        }
    }

    @NotNull
    public final OrionTipboardSmartBannerViewBinding getBinding() {
        return get_binding();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUpView(@NotNull final BannerConfig config) throws NoWhenBranchMatchedException {
        final OrionTipBoardSmartBannerDrawerView.GeniePlusSmartBannerState geniePlusState;
        Intrinsics.checkNotNullParameter(config, "config");
        getBinding().tvDropDownIcon.setText(this.norgie_down);
        getBinding().tvDropDownIcon.setVisibility(0);
        TextView textView = getBinding().tvPurchaseBanner;
        TextWithAccessibility purchaseBannerText = config.getPurchaseBannerText();
        textView.setText(purchaseBannerText != null ? purchaseBannerText.getText() : null);
        String displayTime = config.getDisplayTime();
        if (displayTime != null) {
            getBinding().tvPurchaseBannerTime.setText(displayTime);
            getBinding().tvPurchaseBannerTime.setVisibility(0);
        } else {
            getBinding().tvPurchaseBannerTime.setVisibility(8);
        }
        getBinding().ivGeniePlus.configure(config.getAssetViewConfiguration());
        getBinding().ivGeniePlus.drawAsset(config.getGenieAsset());
        getBinding().dropDownView.initialize(config.getPurchaseAnotherAction());
        OrionTipBoardSmartBannerDrawerView.DrawerConfig dropDownSmartBannerModel = config.getDropDownSmartBannerModel();
        if (dropDownSmartBannerModel == null || (geniePlusState = dropDownSmartBannerModel.getGeniePlusState()) == null) {
            return;
        }
        ConstraintLayout constraintLayout = getBinding().clSmartBannerPurchased;
        String backgroundStartColor = config.getBackgroundStartColor();
        if (backgroundStartColor == null) {
            backgroundStartColor = DEFAULT_BACKGROUND_START_COLOR;
        }
        constraintLayout.setBackgroundColor(Color.parseColor(backgroundStartColor));
        getBinding().dropDownView.render(config.getDropDownSmartBannerModel());
        TextWithAccessibility purchaseBannerText2 = config.getPurchaseBannerText();
        if (purchaseBannerText2 != null) {
            updateContainerStateUI((ContainerState) config.getDropDownSmartBannerModel().getOnGetContainerState().invoke(), geniePlusState, purchaseBannerText2);
        }
        ConstraintLayout constraintLayout2 = getBinding().clSmartBannerPurchased;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "clSmartBannerPurchased");
        ViewExtensionsKt.setOnDebouncedClickListener(constraintLayout2, DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.banner.views.b
            public final Object invoke() {
                return OrionTipBoardSmartBannerView.setUpView$lambda$0$2$1(this.a, config, geniePlusState);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardSmartBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardGenericBannerView
    @NotNull
    public OrionTipboardSmartBannerViewBinding initViewBinding() {
        OrionTipboardSmartBannerViewBinding orionTipboardSmartBannerViewBindingInflate = OrionTipboardSmartBannerViewBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(orionTipboardSmartBannerViewBindingInflate, "inflate(...)");
        return orionTipboardSmartBannerViewBindingInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardSmartBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.icon_norgie_opened);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.norgie_down = string;
        String string2 = context.getString(R.string.icon_norgie_up);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.norgie_up = string2;
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
    }

    public /* synthetic */ OrionTipBoardSmartBannerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0000J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003Js\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u00102\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 ¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "", "assetViewConfiguration", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "purchaseBannerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "genieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dropDownSmartBannerModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$DrawerConfig;", "displayTime", "", "purchaseAnotherAction", "Lkotlin/Function0;", "", "backgroundStartColor", "backgroundEndColor", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$DrawerConfig;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "getAssetViewConfiguration", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "getPurchaseBannerText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getGenieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getDropDownSmartBannerModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerDrawerView$DrawerConfig;", "getDisplayTime", "()Ljava/lang/String;", "getPurchaseAnotherAction", "()Lkotlin/jvm/functions/Function0;", "getBackgroundStartColor", "getBackgroundEndColor", "isTheSameAs", "", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BannerConfig {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetView.MAAssetViewConfig assetViewConfiguration;

        @Nullable
        private final String backgroundEndColor;

        @Nullable
        private final String backgroundStartColor;

        @Nullable
        private final String displayTime;

        @Nullable
        private final OrionTipBoardSmartBannerDrawerView.DrawerConfig dropDownSmartBannerModel;

        @NotNull
        private final MAAssetType genieAsset;

        @NotNull
        private final Function0<Unit> purchaseAnotherAction;

        @Nullable
        private final TextWithAccessibility purchaseBannerText;

        @NotNull
        private final MAAssetTypeRendererFactory rendererFactory;

        public BannerConfig(@NotNull MAAssetView.MAAssetViewConfig mAAssetViewConfig, @Nullable TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @Nullable OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig, @Nullable String str, @NotNull Function0<Unit> function0, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(mAAssetViewConfig, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(mAAssetType, "genieAsset");
            Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(function0, "purchaseAnotherAction");
            this.assetViewConfiguration = mAAssetViewConfig;
            this.purchaseBannerText = textWithAccessibility;
            this.genieAsset = mAAssetType;
            this.rendererFactory = mAAssetTypeRendererFactory;
            this.dropDownSmartBannerModel = drawerConfig;
            this.displayTime = str;
            this.purchaseAnotherAction = function0;
            this.backgroundStartColor = str2;
            this.backgroundEndColor = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerConfig copy$default(BannerConfig bannerConfig, MAAssetView.MAAssetViewConfig mAAssetViewConfig, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig, String str, Function0 function0, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetViewConfig = bannerConfig.assetViewConfiguration;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = bannerConfig.purchaseBannerText;
            }
            if ((i & 4) != 0) {
                mAAssetType = bannerConfig.genieAsset;
            }
            if ((i & 8) != 0) {
                mAAssetTypeRendererFactory = bannerConfig.rendererFactory;
            }
            if ((i & 16) != 0) {
                drawerConfig = bannerConfig.dropDownSmartBannerModel;
            }
            if ((i & 32) != 0) {
                str = bannerConfig.displayTime;
            }
            if ((i & 64) != 0) {
                function0 = bannerConfig.purchaseAnotherAction;
            }
            if ((i & 128) != 0) {
                str2 = bannerConfig.backgroundStartColor;
            }
            if ((i & 256) != 0) {
                str3 = bannerConfig.backgroundEndColor;
            }
            String str4 = str2;
            String str5 = str3;
            String str6 = str;
            Function0 function1 = function0;
            OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig2 = drawerConfig;
            MAAssetType mAAssetType2 = mAAssetType;
            return bannerConfig.copy(mAAssetViewConfig, textWithAccessibility, mAAssetType2, mAAssetTypeRendererFactory, drawerConfig2, str6, function1, str4, str5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getPurchaseBannerText() {
            return this.purchaseBannerText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionTipBoardSmartBannerDrawerView.DrawerConfig getDropDownSmartBannerModel() {
            return this.dropDownSmartBannerModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDisplayTime() {
            return this.displayTime;
        }

        @NotNull
        public final Function0<Unit> component7() {
            return this.purchaseAnotherAction;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getBackgroundStartColor() {
            return this.backgroundStartColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBackgroundEndColor() {
            return this.backgroundEndColor;
        }

        @NotNull
        public final BannerConfig copy(@NotNull MAAssetView.MAAssetViewConfig assetViewConfiguration, @Nullable TextWithAccessibility purchaseBannerText, @NotNull MAAssetType genieAsset, @NotNull MAAssetTypeRendererFactory rendererFactory, @Nullable OrionTipBoardSmartBannerDrawerView.DrawerConfig dropDownSmartBannerModel, @Nullable String displayTime, @NotNull Function0<Unit> purchaseAnotherAction, @Nullable String backgroundStartColor, @Nullable String backgroundEndColor) {
            Intrinsics.checkNotNullParameter(assetViewConfiguration, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(genieAsset, "genieAsset");
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(purchaseAnotherAction, "purchaseAnotherAction");
            return new BannerConfig(assetViewConfiguration, purchaseBannerText, genieAsset, rendererFactory, dropDownSmartBannerModel, displayTime, purchaseAnotherAction, backgroundStartColor, backgroundEndColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerConfig)) {
                return false;
            }
            BannerConfig bannerConfig = (BannerConfig) other;
            return Intrinsics.areEqual(this.assetViewConfiguration, bannerConfig.assetViewConfiguration) && Intrinsics.areEqual(this.purchaseBannerText, bannerConfig.purchaseBannerText) && Intrinsics.areEqual(this.genieAsset, bannerConfig.genieAsset) && Intrinsics.areEqual(this.rendererFactory, bannerConfig.rendererFactory) && Intrinsics.areEqual(this.dropDownSmartBannerModel, bannerConfig.dropDownSmartBannerModel) && Intrinsics.areEqual(this.displayTime, bannerConfig.displayTime) && Intrinsics.areEqual(this.purchaseAnotherAction, bannerConfig.purchaseAnotherAction) && Intrinsics.areEqual(this.backgroundStartColor, bannerConfig.backgroundStartColor) && Intrinsics.areEqual(this.backgroundEndColor, bannerConfig.backgroundEndColor);
        }

        @NotNull
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
        }

        @Nullable
        public final String getBackgroundEndColor() {
            return this.backgroundEndColor;
        }

        @Nullable
        public final String getBackgroundStartColor() {
            return this.backgroundStartColor;
        }

        @Nullable
        public final String getDisplayTime() {
            return this.displayTime;
        }

        @Nullable
        public final OrionTipBoardSmartBannerDrawerView.DrawerConfig getDropDownSmartBannerModel() {
            return this.dropDownSmartBannerModel;
        }

        @NotNull
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @NotNull
        public final Function0<Unit> getPurchaseAnotherAction() {
            return this.purchaseAnotherAction;
        }

        @Nullable
        public final TextWithAccessibility getPurchaseBannerText() {
            return this.purchaseBannerText;
        }

        @NotNull
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        public int hashCode() {
            int iHashCode = this.assetViewConfiguration.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.purchaseBannerText;
            int iHashCode2 = (((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.genieAsset.hashCode()) * 31) + this.rendererFactory.hashCode()) * 31;
            OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig = this.dropDownSmartBannerModel;
            int iHashCode3 = (iHashCode2 + (drawerConfig == null ? 0 : drawerConfig.hashCode())) * 31;
            String str = this.displayTime;
            int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.purchaseAnotherAction.hashCode()) * 31;
            String str2 = this.backgroundStartColor;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.backgroundEndColor;
            return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
        }

        public final boolean isTheSameAs(@Nullable BannerConfig other) {
            TextWithAccessibility textWithAccessibility;
            TextWithAccessibility textWithAccessibility2 = this.purchaseBannerText;
            if (Intrinsics.areEqual(textWithAccessibility2 != null ? textWithAccessibility2.getText() : null, (other == null || (textWithAccessibility = other.purchaseBannerText) == null) ? null : textWithAccessibility.getText())) {
                return Intrinsics.areEqual(this.displayTime, other != null ? other.displayTime : null);
            }
            return false;
        }

        @NotNull
        public String toString() {
            return "BannerConfig(assetViewConfiguration=" + this.assetViewConfiguration + ", purchaseBannerText=" + this.purchaseBannerText + ", genieAsset=" + this.genieAsset + ", rendererFactory=" + this.rendererFactory + ", dropDownSmartBannerModel=" + this.dropDownSmartBannerModel + ", displayTime=" + this.displayTime + ", purchaseAnotherAction=" + this.purchaseAnotherAction + ", backgroundStartColor=" + this.backgroundStartColor + ", backgroundEndColor=" + this.backgroundEndColor + ")";
        }

        public /* synthetic */ BannerConfig(MAAssetView.MAAssetViewConfig mAAssetViewConfig, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionTipBoardSmartBannerDrawerView.DrawerConfig drawerConfig, String str, Function0 function0, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetViewConfig, (i & 2) != 0 ? null : textWithAccessibility, mAAssetType, mAAssetTypeRendererFactory, (i & 16) != 0 ? null : drawerConfig, (i & 32) != 0 ? null : str, function0, str2, str3);
        }
    }
}
