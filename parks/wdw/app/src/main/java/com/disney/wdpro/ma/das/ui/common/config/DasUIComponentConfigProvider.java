package com.disney.wdpro.ma.das.ui.common.config;

import android.content.Context;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J(\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", _UrlKt.FRAGMENT_ENCODE_SET, "context", "Landroid/content/Context;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "paddingFactory", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPaddingFactory;)V", "padding8Dp", _UrlKt.FRAGMENT_ENCODE_SET, "getDisplayedTextConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "displayedText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textStyle", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "getMessageTextConfig", "dasAdmissionTypes", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "getMessageConfig", "message", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasUIComponentConfigProvider {
    public static final int $stable = 8;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
    private final int padding8Dp;

    @NotNull
    private final MAPaddingFactory paddingFactory;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasGuestModel.AdmissionType.values().length];
            try {
                iArr[DasGuestModel.AdmissionType.SPECIAL_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DasUIComponentConfigProvider(@NotNull Context context, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAPaddingFactory mAPaddingFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(mAPaddingFactory, "paddingFactory");
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.paddingFactory = mAPaddingFactory;
        this.padding8Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.padding_small);
    }

    private final MATextStyleConfig getMessageConfig(String message) {
        if (message.length() > 0) {
            return new MATextStyleConfig(new TextWithAccessibility(message, (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R.style.DasPartySelectionGuestText), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null);
        }
        return null;
    }

    @NotNull
    public final MATextStyleConfig getDisplayedTextConfig(@NotNull TextWithAccessibility displayedText, int textStyle, @Nullable DasGuestModel.AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return new MATextStyleConfig(displayedText, Integer.valueOf(textStyle), (admissionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[admissionType.ordinal()]) == 1 ? new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, this.paddingFactory.getPadding(this.padding8Dp, 0, 0, 0)) : null);
    }

    @Nullable
    public final MATextStyleConfig getMessageTextConfig(@Nullable DasGuestModel.AdmissionType admissionType, @Nullable Map<String, DasCommonScreenContent.DasAdmissionType> dasAdmissionTypes) {
        String message;
        if (admissionType == null || dasAdmissionTypes == null) {
            return null;
        }
        DasCommonScreenContent.DasAdmissionType dasAdmissionType = dasAdmissionTypes.get(admissionType.name());
        if (dasAdmissionType == null || (message = dasAdmissionType.getMessage()) == null) {
            message = _UrlKt.FRAGMENT_ENCODE_SET;
        }
        return getMessageConfig(message);
    }
}
