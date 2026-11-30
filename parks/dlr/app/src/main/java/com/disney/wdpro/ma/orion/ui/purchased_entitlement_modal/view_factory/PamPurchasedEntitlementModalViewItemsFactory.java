package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.DomainLightningLaneBundleDisplay;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.LightningLanePurchasedBannerDisplay;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.PamPurchasedEntitlementHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifiableProductData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyConfigData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementBookingGroupDomain;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PurchasedBundleBannerData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 (2\u00020\u0001:\u0003&'(B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000eJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J*\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory;", "", "itemsFactory", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactory;", "containerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "paddingFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementItemsFactory;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;)V", "getCtaViewItems", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "model", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementModalData;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "getHeaderViewItem", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementHeaderDelegateAdapter$PamPurchasedEntitlementHeaderViewType;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "startDate", "Ljava/time/LocalDate;", "operationalDateToday", "", "getViewItems", "modalData", "getBookedStatusRowViewItems", "getHeaderConfig", "textWithAccessibility", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "importantForAccessibility", "", "background", "Landroid/graphics/drawable/Drawable;", "PamPurchasedEntitlementModalData", "PamPurchasedEntitlementCtaHandlers", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1563#2:176\n1634#2,3:177\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementModalViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory\n*L\n127#1:176\n127#1:177,3\n*E\n"})
public final class PamPurchasedEntitlementModalViewItemsFactory {

    @NotNull
    private static final String NEW_LINE = "\n";

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @NotNull
    private final PamPurchasedEntitlementItemsFactory itemsFactory;

    @NotNull
    private final MAPaddingFactory paddingFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "", "<init>", "()V", "GeniePlusBundleCtaHandlers", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers$GeniePlusBundleCtaHandlers;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PamPurchasedEntitlementCtaHandlers {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÄ\u0001\u00126\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010#\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J$\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u0014HÆ\u0003JØ\u0001\u0010,\u001a\u00020\u000028\b\u0002\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u0014HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001RA\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR,\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u0014¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers$GeniePlusBundleCtaHandlers;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "modifyHandler", "Lkotlin/Function2;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;", "Lkotlin/ParameterName;", "name", "config", "", "productId", "", "purchaseAnotherHandler", "Lkotlin/Function0;", "audioTalesHandler", "photoPassLensesHandler", "photoPassPhotosHandler", "redeemHandler", "showExperienceHandler", "showPartyHandler", "changeDateParkHandler", "Lkotlin/Function1;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getModifyHandler", "()Lkotlin/jvm/functions/Function2;", "getPurchaseAnotherHandler", "()Lkotlin/jvm/functions/Function0;", "getAudioTalesHandler", "getPhotoPassLensesHandler", "getPhotoPassPhotosHandler", "getRedeemHandler", "getShowExperienceHandler", "getShowPartyHandler", "getChangeDateParkHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusBundleCtaHandlers extends PamPurchasedEntitlementCtaHandlers {
            public static final int $stable = 0;

            @NotNull
            private final Function0<Unit> audioTalesHandler;

            @NotNull
            private final Function1<ModifyConfigData, Unit> changeDateParkHandler;

            @NotNull
            private final Function2<ModifyConfigData, String, Unit> modifyHandler;

            @NotNull
            private final Function0<Unit> photoPassLensesHandler;

            @NotNull
            private final Function0<Unit> photoPassPhotosHandler;

            @NotNull
            private final Function0<Unit> purchaseAnotherHandler;

            @NotNull
            private final Function0<Unit> redeemHandler;

            @NotNull
            private final Function0<Unit> showExperienceHandler;

            @NotNull
            private final Function0<Unit> showPartyHandler;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public GeniePlusBundleCtaHandlers(@NotNull Function2<? super ModifyConfigData, ? super String, Unit> function2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5, @NotNull Function0<Unit> function6, @NotNull Function0<Unit> function7, @NotNull Function1<? super ModifyConfigData, Unit> function8) {
                super(null);
                Intrinsics.checkNotNullParameter(function2, "modifyHandler");
                Intrinsics.checkNotNullParameter(function0, "purchaseAnotherHandler");
                Intrinsics.checkNotNullParameter(function1, "audioTalesHandler");
                Intrinsics.checkNotNullParameter(function3, "photoPassLensesHandler");
                Intrinsics.checkNotNullParameter(function4, "photoPassPhotosHandler");
                Intrinsics.checkNotNullParameter(function5, "redeemHandler");
                Intrinsics.checkNotNullParameter(function6, "showExperienceHandler");
                Intrinsics.checkNotNullParameter(function7, "showPartyHandler");
                Intrinsics.checkNotNullParameter(function8, "changeDateParkHandler");
                this.modifyHandler = function2;
                this.purchaseAnotherHandler = function0;
                this.audioTalesHandler = function1;
                this.photoPassLensesHandler = function3;
                this.photoPassPhotosHandler = function4;
                this.redeemHandler = function5;
                this.showExperienceHandler = function6;
                this.showPartyHandler = function7;
                this.changeDateParkHandler = function8;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeniePlusBundleCtaHandlers copy$default(GeniePlusBundleCtaHandlers geniePlusBundleCtaHandlers, Function2 function2, Function0 function0, Function0 function1, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function1 function8, int i, Object obj) {
                if ((i & 1) != 0) {
                    function2 = geniePlusBundleCtaHandlers.modifyHandler;
                }
                if ((i & 2) != 0) {
                    function0 = geniePlusBundleCtaHandlers.purchaseAnotherHandler;
                }
                if ((i & 4) != 0) {
                    function1 = geniePlusBundleCtaHandlers.audioTalesHandler;
                }
                if ((i & 8) != 0) {
                    function3 = geniePlusBundleCtaHandlers.photoPassLensesHandler;
                }
                if ((i & 16) != 0) {
                    function4 = geniePlusBundleCtaHandlers.photoPassPhotosHandler;
                }
                if ((i & 32) != 0) {
                    function5 = geniePlusBundleCtaHandlers.redeemHandler;
                }
                if ((i & 64) != 0) {
                    function6 = geniePlusBundleCtaHandlers.showExperienceHandler;
                }
                if ((i & 128) != 0) {
                    function7 = geniePlusBundleCtaHandlers.showPartyHandler;
                }
                if ((i & 256) != 0) {
                    function8 = geniePlusBundleCtaHandlers.changeDateParkHandler;
                }
                Function0 function9 = function7;
                Function1 function10 = function8;
                Function0 function11 = function5;
                Function0 function12 = function6;
                Function0 function13 = function4;
                Function0 function14 = function1;
                return geniePlusBundleCtaHandlers.copy(function2, function0, function14, function3, function13, function11, function12, function9, function10);
            }

            @NotNull
            public final Function2<ModifyConfigData, String, Unit> component1() {
                return this.modifyHandler;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.purchaseAnotherHandler;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.audioTalesHandler;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.photoPassLensesHandler;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.photoPassPhotosHandler;
            }

            @NotNull
            public final Function0<Unit> component6() {
                return this.redeemHandler;
            }

            @NotNull
            public final Function0<Unit> component7() {
                return this.showExperienceHandler;
            }

            @NotNull
            public final Function0<Unit> component8() {
                return this.showPartyHandler;
            }

            @NotNull
            public final Function1<ModifyConfigData, Unit> component9() {
                return this.changeDateParkHandler;
            }

            @NotNull
            public final GeniePlusBundleCtaHandlers copy(@NotNull Function2<? super ModifyConfigData, ? super String, Unit> modifyHandler, @NotNull Function0<Unit> purchaseAnotherHandler, @NotNull Function0<Unit> audioTalesHandler, @NotNull Function0<Unit> photoPassLensesHandler, @NotNull Function0<Unit> photoPassPhotosHandler, @NotNull Function0<Unit> redeemHandler, @NotNull Function0<Unit> showExperienceHandler, @NotNull Function0<Unit> showPartyHandler, @NotNull Function1<? super ModifyConfigData, Unit> changeDateParkHandler) {
                Intrinsics.checkNotNullParameter(modifyHandler, "modifyHandler");
                Intrinsics.checkNotNullParameter(purchaseAnotherHandler, "purchaseAnotherHandler");
                Intrinsics.checkNotNullParameter(audioTalesHandler, "audioTalesHandler");
                Intrinsics.checkNotNullParameter(photoPassLensesHandler, "photoPassLensesHandler");
                Intrinsics.checkNotNullParameter(photoPassPhotosHandler, "photoPassPhotosHandler");
                Intrinsics.checkNotNullParameter(redeemHandler, "redeemHandler");
                Intrinsics.checkNotNullParameter(showExperienceHandler, "showExperienceHandler");
                Intrinsics.checkNotNullParameter(showPartyHandler, "showPartyHandler");
                Intrinsics.checkNotNullParameter(changeDateParkHandler, "changeDateParkHandler");
                return new GeniePlusBundleCtaHandlers(modifyHandler, purchaseAnotherHandler, audioTalesHandler, photoPassLensesHandler, photoPassPhotosHandler, redeemHandler, showExperienceHandler, showPartyHandler, changeDateParkHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlusBundleCtaHandlers)) {
                    return false;
                }
                GeniePlusBundleCtaHandlers geniePlusBundleCtaHandlers = (GeniePlusBundleCtaHandlers) other;
                return Intrinsics.areEqual(this.modifyHandler, geniePlusBundleCtaHandlers.modifyHandler) && Intrinsics.areEqual(this.purchaseAnotherHandler, geniePlusBundleCtaHandlers.purchaseAnotherHandler) && Intrinsics.areEqual(this.audioTalesHandler, geniePlusBundleCtaHandlers.audioTalesHandler) && Intrinsics.areEqual(this.photoPassLensesHandler, geniePlusBundleCtaHandlers.photoPassLensesHandler) && Intrinsics.areEqual(this.photoPassPhotosHandler, geniePlusBundleCtaHandlers.photoPassPhotosHandler) && Intrinsics.areEqual(this.redeemHandler, geniePlusBundleCtaHandlers.redeemHandler) && Intrinsics.areEqual(this.showExperienceHandler, geniePlusBundleCtaHandlers.showExperienceHandler) && Intrinsics.areEqual(this.showPartyHandler, geniePlusBundleCtaHandlers.showPartyHandler) && Intrinsics.areEqual(this.changeDateParkHandler, geniePlusBundleCtaHandlers.changeDateParkHandler);
            }

            @NotNull
            public final Function0<Unit> getAudioTalesHandler() {
                return this.audioTalesHandler;
            }

            @NotNull
            public final Function1<ModifyConfigData, Unit> getChangeDateParkHandler() {
                return this.changeDateParkHandler;
            }

            @NotNull
            public final Function2<ModifyConfigData, String, Unit> getModifyHandler() {
                return this.modifyHandler;
            }

            @NotNull
            public final Function0<Unit> getPhotoPassLensesHandler() {
                return this.photoPassLensesHandler;
            }

            @NotNull
            public final Function0<Unit> getPhotoPassPhotosHandler() {
                return this.photoPassPhotosHandler;
            }

            @NotNull
            public final Function0<Unit> getPurchaseAnotherHandler() {
                return this.purchaseAnotherHandler;
            }

            @NotNull
            public final Function0<Unit> getRedeemHandler() {
                return this.redeemHandler;
            }

            @NotNull
            public final Function0<Unit> getShowExperienceHandler() {
                return this.showExperienceHandler;
            }

            @NotNull
            public final Function0<Unit> getShowPartyHandler() {
                return this.showPartyHandler;
            }

            public int hashCode() {
                return (((((((((((((((this.modifyHandler.hashCode() * 31) + this.purchaseAnotherHandler.hashCode()) * 31) + this.audioTalesHandler.hashCode()) * 31) + this.photoPassLensesHandler.hashCode()) * 31) + this.photoPassPhotosHandler.hashCode()) * 31) + this.redeemHandler.hashCode()) * 31) + this.showExperienceHandler.hashCode()) * 31) + this.showPartyHandler.hashCode()) * 31) + this.changeDateParkHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusBundleCtaHandlers(modifyHandler=" + this.modifyHandler + ", purchaseAnotherHandler=" + this.purchaseAnotherHandler + ", audioTalesHandler=" + this.audioTalesHandler + ", photoPassLensesHandler=" + this.photoPassLensesHandler + ", photoPassPhotosHandler=" + this.photoPassPhotosHandler + ", redeemHandler=" + this.redeemHandler + ", showExperienceHandler=" + this.showExperienceHandler + ", showPartyHandler=" + this.showPartyHandler + ", changeDateParkHandler=" + this.changeDateParkHandler + ")";
            }
        }

        public /* synthetic */ PamPurchasedEntitlementCtaHandlers(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PamPurchasedEntitlementCtaHandlers() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.values().length];
            try {
                iArr[DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.BOOK_LL_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState.BOOK_LL_AFTER_REDEEMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PamPurchasedEntitlementModalViewItemsFactory(@NotNull PamPurchasedEntitlementItemsFactory pamPurchasedEntitlementItemsFactory, @NotNull MAContainerConfigFactory mAContainerConfigFactory, @NotNull MAPaddingFactory mAPaddingFactory) {
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementItemsFactory, "itemsFactory");
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        this.itemsFactory = pamPurchasedEntitlementItemsFactory;
        this.containerConfigFactory = mAContainerConfigFactory;
        this.paddingFactory = mAPaddingFactory;
    }

    private final List<MADiffUtilAdapterItem> getBookedStatusRowViewItems(PamPurchasedEntitlementModalScreenContent content, PamPurchasedEntitlementModalData modalData) {
        PamPurchasedEntitlementModalBookedStatusGroup canBookNow;
        String title;
        String titleAccessibility;
        PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup;
        String title2;
        String titleAccessibility2;
        String subTitle;
        PamPurchasedEntitlementItemsFactory pamPurchasedEntitlementItemsFactory = this.itemsFactory;
        List<PamPurchasedEntitlementBookingGroupDomain> bookingStatusGroups = modalData.getBookingStatusGroups();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bookingStatusGroups, 10));
        for (PamPurchasedEntitlementBookingGroupDomain pamPurchasedEntitlementBookingGroupDomain : bookingStatusGroups) {
            DomainLightningLaneBundleDisplay.DomainBundleStackDisplayState type = pamPurchasedEntitlementBookingGroupDomain.getType();
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            String str = "";
            if (i != 1) {
                if (i != 2) {
                    pamPurchasedEntitlementModalBookedStatusGroup = PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable.INSTANCE;
                } else {
                    PurchasedBundleBannerData purchasedBundleBannerData = pamPurchasedEntitlementBookingGroupDomain.getPurchasedBundleBannerData();
                    if (purchasedBundleBannerData == null || (title2 = purchasedBundleBannerData.getTitle()) == null) {
                        title2 = "";
                    }
                    PurchasedBundleBannerData purchasedBundleBannerData2 = pamPurchasedEntitlementBookingGroupDomain.getPurchasedBundleBannerData();
                    if (purchasedBundleBannerData2 == null || (titleAccessibility2 = purchasedBundleBannerData2.getTitleAccessibility()) == null) {
                        titleAccessibility2 = "";
                    }
                    TextWithAccessibility textWithAccessibility = new TextWithAccessibility(title2, titleAccessibility2);
                    List<MAAssetType> guestAvatars = pamPurchasedEntitlementBookingGroupDomain.getGuestAvatars();
                    PurchasedBundleBannerData purchasedBundleBannerData3 = pamPurchasedEntitlementBookingGroupDomain.getPurchasedBundleBannerData();
                    if (purchasedBundleBannerData3 != null && (subTitle = purchasedBundleBannerData3.getSubTitle()) != null) {
                        str = subTitle;
                    }
                    canBookNow = new PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter(textWithAccessibility, guestAvatars, new TextWithAccessibility(str, (String) null, 2, (DefaultConstructorMarker) null));
                }
                arrayList.add(pamPurchasedEntitlementModalBookedStatusGroup);
            } else {
                PurchasedBundleBannerData purchasedBundleBannerData4 = pamPurchasedEntitlementBookingGroupDomain.getPurchasedBundleBannerData();
                if (purchasedBundleBannerData4 == null || (title = purchasedBundleBannerData4.getTitle()) == null) {
                    title = "";
                }
                PurchasedBundleBannerData purchasedBundleBannerData5 = pamPurchasedEntitlementBookingGroupDomain.getPurchasedBundleBannerData();
                if (purchasedBundleBannerData5 != null && (titleAccessibility = purchasedBundleBannerData5.getTitleAccessibility()) != null) {
                    str = titleAccessibility;
                }
                canBookNow = new PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow(new TextWithAccessibility(title, str), pamPurchasedEntitlementBookingGroupDomain.getGuestAvatars());
            }
            pamPurchasedEntitlementModalBookedStatusGroup = canBookNow;
            arrayList.add(pamPurchasedEntitlementModalBookedStatusGroup);
        }
        return pamPurchasedEntitlementItemsFactory.getBookedStatusItems(content, arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<MADiffUtilAdapterItem> getCtaViewItems(PamPurchasedEntitlementModalData model, PamPurchasedEntitlementModalScreenContent content) throws NoWhenBranchMatchedException {
        if (!(model.getCtaHandlers() instanceof PamPurchasedEntitlementCtaHandlers.GeniePlusBundleCtaHandlers)) {
            throw new NoWhenBranchMatchedException();
        }
        PamPurchasedEntitlementItemsFactory pamPurchasedEntitlementItemsFactory = this.itemsFactory;
        PamPurchasedEntitlementCtaHandlers ctaHandlers = model.getCtaHandlers();
        LightningLaneBundleData bundleData = model.getBundleData();
        List<LightningLanePurchasedBannerDisplay.DomainExternalBenefits> externalBenefitList = bundleData != null ? bundleData.getExternalBenefitList() : null;
        LightningLaneBundleData bundleData2 = model.getBundleData();
        List<ModifiableProductData> modifiableProducts = bundleData2 != null ? bundleData2.getModifiableProducts() : null;
        LightningLaneBundleData bundleData3 = model.getBundleData();
        ModifyState modifyState = bundleData3 != null ? bundleData3.getModifyState() : null;
        LightningLaneBundleData bundleData4 = model.getBundleData();
        return pamPurchasedEntitlementItemsFactory.getCtaViewItems(content, ctaHandlers, externalBenefitList, modifiableProducts, modifyState, bundleData4 != null ? bundleData4.getOnboardedGuestIds() : null);
    }

    private final MAContainerConfig getHeaderConfig(TextWithAccessibility textWithAccessibility, MAPadding padding, int importantForAccessibility, Drawable background) {
        MAContainerConfigFactory mAContainerConfigFactory = this.containerConfigFactory;
        if (background == null) {
            background = new ColorDrawable(-1);
        }
        return MAContainerConfigFactory.create$default(mAContainerConfigFactory, textWithAccessibility, padding, importantForAccessibility, false, background, 8, (Object) null);
    }

    private final PamPurchasedEntitlementHeaderDelegateAdapter.PamPurchasedEntitlementHeaderViewType getHeaderViewItem(MAContainerConfig containerConfig, TextWithAccessibility title, LocalDate startDate, String operationalDateToday) {
        return new PamPurchasedEntitlementHeaderDelegateAdapter.PamPurchasedEntitlementHeaderViewType(containerConfig, title, startDate, operationalDateToday, null, 16, null);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewItems(@NotNull PamPurchasedEntitlementModalScreenContent content, @NotNull PamPurchasedEntitlementModalData modalData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(modalData, "modalData");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getHeaderViewItem(getHeaderConfig(new TextWithAccessibility(modalData.getTitle().getAccessibilityText() + NEW_LINE + modalData.getStartDate(), (String) null, 2, (DefaultConstructorMarker) null), this.paddingFactory.getDefaultPadding(), 1, new ColorDrawable(-1)), modalData.getTitle(), modalData.getStartDate(), modalData.getOperationalDateToday()));
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null));
        arrayList.addAll(ListExtensionsKt.intersperse(getBookedStatusRowViewItems(content, modalData), new MAHorzLineDelegateAdapter.MAHorzLineViewType(MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 14, (DefaultConstructorMarker) null)));
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null));
        arrayList.addAll(ListExtensionsKt.intersperse(getCtaViewItems(modalData, content), new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, (Integer) null, (MADimensionSpec) null, 15, (DefaultConstructorMarker) null)));
        return arrayList;
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementModalData;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaHandlers", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "startDate", "Ljava/time/LocalDate;", "bookingStatusGroups", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementBookingGroupDomain;", "bundleData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "operationalDateToday", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;Ljava/time/LocalDate;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;Ljava/lang/String;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaHandlers", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalViewItemsFactory$PamPurchasedEntitlementCtaHandlers;", "getStartDate", "()Ljava/time/LocalDate;", "getBookingStatusGroups", "()Ljava/util/List;", "getBundleData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "getOperationalDateToday", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementModalData {
        public static final int $stable = 8;

        @NotNull
        private final List<PamPurchasedEntitlementBookingGroupDomain> bookingStatusGroups;

        @Nullable
        private final LightningLaneBundleData bundleData;

        @NotNull
        private final PamPurchasedEntitlementCtaHandlers ctaHandlers;

        @NotNull
        private final String operationalDateToday;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final TextWithAccessibility title;

        public PamPurchasedEntitlementModalData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull PamPurchasedEntitlementCtaHandlers pamPurchasedEntitlementCtaHandlers, @Nullable LocalDate localDate, @NotNull List<PamPurchasedEntitlementBookingGroupDomain> list, @Nullable LightningLaneBundleData lightningLaneBundleData, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementCtaHandlers, "ctaHandlers");
            Intrinsics.checkNotNullParameter(list, "bookingStatusGroups");
            Intrinsics.checkNotNullParameter(str, "operationalDateToday");
            this.title = textWithAccessibility;
            this.ctaHandlers = pamPurchasedEntitlementCtaHandlers;
            this.startDate = localDate;
            this.bookingStatusGroups = list;
            this.bundleData = lightningLaneBundleData;
            this.operationalDateToday = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PamPurchasedEntitlementModalData copy$default(PamPurchasedEntitlementModalData pamPurchasedEntitlementModalData, TextWithAccessibility textWithAccessibility, PamPurchasedEntitlementCtaHandlers pamPurchasedEntitlementCtaHandlers, LocalDate localDate, List list, LightningLaneBundleData lightningLaneBundleData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedEntitlementModalData.title;
            }
            if ((i & 2) != 0) {
                pamPurchasedEntitlementCtaHandlers = pamPurchasedEntitlementModalData.ctaHandlers;
            }
            if ((i & 4) != 0) {
                localDate = pamPurchasedEntitlementModalData.startDate;
            }
            if ((i & 8) != 0) {
                list = pamPurchasedEntitlementModalData.bookingStatusGroups;
            }
            if ((i & 16) != 0) {
                lightningLaneBundleData = pamPurchasedEntitlementModalData.bundleData;
            }
            if ((i & 32) != 0) {
                str = pamPurchasedEntitlementModalData.operationalDateToday;
            }
            LightningLaneBundleData lightningLaneBundleData2 = lightningLaneBundleData;
            String str2 = str;
            return pamPurchasedEntitlementModalData.copy(textWithAccessibility, pamPurchasedEntitlementCtaHandlers, localDate, list, lightningLaneBundleData2, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PamPurchasedEntitlementCtaHandlers getCtaHandlers() {
            return this.ctaHandlers;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final List<PamPurchasedEntitlementBookingGroupDomain> component4() {
            return this.bookingStatusGroups;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LightningLaneBundleData getBundleData() {
            return this.bundleData;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @NotNull
        public final PamPurchasedEntitlementModalData copy(@NotNull TextWithAccessibility title, @NotNull PamPurchasedEntitlementCtaHandlers ctaHandlers, @Nullable LocalDate startDate, @NotNull List<PamPurchasedEntitlementBookingGroupDomain> bookingStatusGroups, @Nullable LightningLaneBundleData bundleData, @NotNull String operationalDateToday) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(ctaHandlers, "ctaHandlers");
            Intrinsics.checkNotNullParameter(bookingStatusGroups, "bookingStatusGroups");
            Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
            return new PamPurchasedEntitlementModalData(title, ctaHandlers, startDate, bookingStatusGroups, bundleData, operationalDateToday);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedEntitlementModalData)) {
                return false;
            }
            PamPurchasedEntitlementModalData pamPurchasedEntitlementModalData = (PamPurchasedEntitlementModalData) other;
            return Intrinsics.areEqual(this.title, pamPurchasedEntitlementModalData.title) && Intrinsics.areEqual(this.ctaHandlers, pamPurchasedEntitlementModalData.ctaHandlers) && Intrinsics.areEqual(this.startDate, pamPurchasedEntitlementModalData.startDate) && Intrinsics.areEqual(this.bookingStatusGroups, pamPurchasedEntitlementModalData.bookingStatusGroups) && Intrinsics.areEqual(this.bundleData, pamPurchasedEntitlementModalData.bundleData) && Intrinsics.areEqual(this.operationalDateToday, pamPurchasedEntitlementModalData.operationalDateToday);
        }

        @NotNull
        public final List<PamPurchasedEntitlementBookingGroupDomain> getBookingStatusGroups() {
            return this.bookingStatusGroups;
        }

        @Nullable
        public final LightningLaneBundleData getBundleData() {
            return this.bundleData;
        }

        @NotNull
        public final PamPurchasedEntitlementCtaHandlers getCtaHandlers() {
            return this.ctaHandlers;
        }

        @NotNull
        public final String getOperationalDateToday() {
            return this.operationalDateToday;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.title.hashCode() * 31) + this.ctaHandlers.hashCode()) * 31;
            LocalDate localDate = this.startDate;
            int iHashCode2 = (((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.bookingStatusGroups.hashCode()) * 31;
            LightningLaneBundleData lightningLaneBundleData = this.bundleData;
            return ((iHashCode2 + (lightningLaneBundleData != null ? lightningLaneBundleData.hashCode() : 0)) * 31) + this.operationalDateToday.hashCode();
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementModalData(title=" + this.title + ", ctaHandlers=" + this.ctaHandlers + ", startDate=" + this.startDate + ", bookingStatusGroups=" + this.bookingStatusGroups + ", bundleData=" + this.bundleData + ", operationalDateToday=" + this.operationalDateToday + ")";
        }

        public /* synthetic */ PamPurchasedEntitlementModalData(TextWithAccessibility textWithAccessibility, PamPurchasedEntitlementCtaHandlers pamPurchasedEntitlementCtaHandlers, LocalDate localDate, List list, LightningLaneBundleData lightningLaneBundleData, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, pamPurchasedEntitlementCtaHandlers, localDate, list, lightningLaneBundleData, (i & 32) != 0 ? "" : str);
        }
    }
}
