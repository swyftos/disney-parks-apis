package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardParkPickerModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardParkPickerComposeDelegateAdapter;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MAGradientDrawableSpec;
import java.time.format.DateTimeFormatter;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkUiModelToParkPickerAdapterModelMapper;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicData", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactoryProvider", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "parkUiModel", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "content", "Lkotlin/Function0;", "", "refreshAction", "changeParkSelection", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$OrionTipBoardParkPickerComposeDelegateAdapterModel;", "getPickerDelegateAdapterModel", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardParkPickerComposeDelegateAdapter$OrionTipBoardParkPickerComposeDelegateAdapterModel;", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionParkUiModelToParkPickerAdapterModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkUiModelToParkPickerAdapterModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionParkUiModelToParkPickerAdapterModelMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class OrionParkUiModelToParkPickerAdapterModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final MADrawableFactoryProvider drawableFactoryProvider;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Inject
    public OrionParkUiModelToParkPickerAdapterModelMapper(@NotNull Context context, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull com.disney.wdpro.commons.x xVar, @NotNull MADrawableFactoryProvider mADrawableFactoryProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mADrawableFactoryProvider, "drawableFactoryProvider");
        this.context = context;
        this.dynamicData = magicAccessDynamicData;
        this.time = xVar;
        this.drawableFactoryProvider = mADrawableFactoryProvider;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel getPickerDelegateAdapterModel(@NotNull OrionParkUiModel parkUiModel, @NotNull OrionTipBoardScreenContent content, @NotNull Function0<Unit> refreshAction, @NotNull Function0<Unit> changeParkSelection) throws NoWhenBranchMatchedException {
        String operationalDateToday;
        int iIntValue;
        List colors;
        CommonContent common;
        Intrinsics.checkNotNullParameter(parkUiModel, "parkUiModel");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(refreshAction, "refreshAction");
        Intrinsics.checkNotNullParameter(changeParkSelection, "changeParkSelection");
        String parkName = parkUiModel.getParkName();
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
            operationalDateToday = "Today";
        }
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatter.ofPattern("MMMM d"));
        OrionTipBoardScreenContent.ParksThemeConfigContent parksThemeConfigContent = (OrionTipBoardScreenContent.ParksThemeConfigContent) content.getParksThemeConfig().get(parkUiModel.getParkId());
        MADrawableSpec parkSectionHeaderBackgroundDrawableSpec = parksThemeConfigContent != null ? parksThemeConfigContent.getParkSectionHeaderBackgroundDrawableSpec() : null;
        Drawable drawableCreate = parkSectionHeaderBackgroundDrawableSpec != null ? this.drawableFactoryProvider.create(parkSectionHeaderBackgroundDrawableSpec) : null;
        MAGradientDrawableSpec mAGradientDrawableSpec = parkSectionHeaderBackgroundDrawableSpec instanceof MAGradientDrawableSpec ? (MAGradientDrawableSpec) parkSectionHeaderBackgroundDrawableSpec : null;
        MAColorType mAColorType = (mAGradientDrawableSpec == null || (colors = mAGradientDrawableSpec.getColors()) == null) ? null : (MAColorType) CollectionsKt.getOrNull(colors, 0);
        Result colorInt = mAColorType != null ? mAColorType.toColorInt(this.context) : null;
        if (colorInt instanceof Result.Failure) {
            iIntValue = R.color.white;
        } else if (colorInt instanceof Result.Success) {
            Object data = ((Result.Success) colorInt).getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) data).intValue();
        } else {
            if (colorInt != null) {
                throw new NoWhenBranchMatchedException();
            }
            iIntValue = R.color.white;
        }
        return new OrionTipBoardParkPickerComposeDelegateAdapter.OrionTipBoardParkPickerComposeDelegateAdapterModel(new OrionTipBoardParkPickerModel(drawableCreate, iIntValue, new MAAssetType.MAImageAsset(parkUiModel.getParkAsset(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(parkName, (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(operationalDateToday + ", " + str, (String) null, 2, (DefaultConstructorMarker) null), content.getChangeLocationCta(), refreshAction, changeParkSelection), DpPxHelperExtensionsKt.getDimensionPixelSize(this.context, R.dimen.orion_thin_divider_1dp));
    }
}
