package com.disney.wdpro.ma.das.ui.booking.primary_selection.factory;

import android.view.ViewGroup;
import com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection.DasPrimarySelectionScreenContent;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.config.DasPrimarySelectionScreenConfig;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.hyperion.group.selection_rules.MADefaultRadioButtonSelectionRules;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0013\u001a\u00020\u0014J<\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory;", _UrlKt.FRAGMENT_ENCODE_SET, "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;)V", "getViewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContent;", "selectedGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "primaryGuestList", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "onCheckedChangeListener", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "createHyperionRadioIconButtonConfig", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioIconButtonConfig;", "guestId", "name", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "isChecked", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPrimarySelectionViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPrimarySelectionViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1563#2:101\n1634#2,3:102\n*S KotlinDebug\n*F\n+ 1 DasPrimarySelectionViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/factory/DasPrimarySelectionViewTypeFactory\n*L\n59#1:101\n59#1:102,3\n*E\n"})
public final class DasPrimarySelectionViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final DasPrimarySelectionScreenConfig screenConfig;

    @NotNull
    private final DasUIComponentConfigProvider uiComponentConfigProvider;

    @Inject
    public DasPrimarySelectionViewTypeFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull DasUIComponentConfigProvider dasUIComponentConfigProvider, @NotNull DasPrimarySelectionScreenConfig dasPrimarySelectionScreenConfig) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dasUIComponentConfigProvider, "uiComponentConfigProvider");
        Intrinsics.checkNotNullParameter(dasPrimarySelectionScreenConfig, "screenConfig");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.uiComponentConfigProvider = dasUIComponentConfigProvider;
        this.screenConfig = dasPrimarySelectionScreenConfig;
    }

    private final MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig createHyperionRadioIconButtonConfig(DasPrimarySelectionScreenContent screenContent, String guestId, String name, MAAssetType asset, DasGuestModel.AdmissionType admissionType, boolean isChecked) {
        return new MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig(guestId, this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null), R.style.DasPartyGuestName, admissionType), this.uiComponentConfigProvider.getMessageTextConfig(admissionType, screenContent.getDlrAdmissionTypes()), asset, new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null), new MADimensionSpec.MADimensionRes(this.screenConfig.getUsesAdmissionTypeIcons() ? R.dimen.ma_admission_icon_size : R.dimen.ma_character_avatar_size), isChecked, (MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig.Padding) null, 128, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ MAHyperionRadioGroup.MAHyperionRadioIconButtonConfig createHyperionRadioIconButtonConfig$default(DasPrimarySelectionViewTypeFactory dasPrimarySelectionViewTypeFactory, DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent, String str, String str2, MAAssetType mAAssetType, DasGuestModel.AdmissionType admissionType, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return dasPrimarySelectionViewTypeFactory.createHyperionRadioIconButtonConfig(dasPrimarySelectionScreenContent, str, str2, mAAssetType, admissionType, z);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull DasPrimarySelectionScreenContent screenContent, @Nullable String selectedGuestId, @NotNull List<DasGuestModel> primaryGuestList, @NotNull MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckedChangeListener) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(primaryGuestList, "primaryGuestList");
        Intrinsics.checkNotNullParameter(onCheckedChangeListener, "onCheckedChangeListener");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MATitleWithMessageDelegateAdapter.Model(new MATextStyleConfig(screenContent.getTitle(), Integer.valueOf(R.style.DasPrimaryGuestSelectionTitle), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(screenContent.getMessage(), Integer.valueOf(R.style.DasPrimaryGuestSelectionMessage), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), (MATitleWithMessageDelegateAdapter.AccessibilityConfig) null, 4, (DefaultConstructorMarker) null));
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.no_margin;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.das_horizontal_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null));
        List<DasGuestModel> list = primaryGuestList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DasGuestModel dasGuestModel : list) {
            DasPrimarySelectionViewTypeFactory dasPrimarySelectionViewTypeFactory = this;
            arrayList2.add(dasPrimarySelectionViewTypeFactory.createHyperionRadioIconButtonConfig(screenContent, dasGuestModel.getGuestId(), dasGuestModel.getDisplayedText(), dasGuestModel.getGuestImage(), dasGuestModel.getAdmissionType(), Intrinsics.areEqual(dasGuestModel.getGuestId(), selectedGuestId)));
            this = dasPrimarySelectionViewTypeFactory;
        }
        arrayList.add(new MARadioButtonGroupDelegateAdapter.Model(new MAHyperionRadioGroup.MAHyperionRadioGroupConfig(arrayList2, (MADefaultRadioButtonSelectionRules) null, (MAHyperionRadioGroupAccessibilityHelper) null, (ViewGroup.MarginLayoutParams) null, 14, (DefaultConstructorMarker) null), onCheckedChangeListener, false, 4, (DefaultConstructorMarker) null));
        return arrayList;
    }
}
