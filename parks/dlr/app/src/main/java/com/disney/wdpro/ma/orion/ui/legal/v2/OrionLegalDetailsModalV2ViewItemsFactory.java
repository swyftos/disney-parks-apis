package com.disney.wdpro.ma.orion.ui.legal.v2;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalItemContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalPolicyContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalItemContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionLegalPolicyContentV2;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalItemUiModel;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import j3.g3;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory;", "", "<init>", "()V", "createViewStateV2", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "legalPolicy", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionLegalPolicyContentV2;", "createViewStateV1", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalPolicyContent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsModalV2ViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsModalV2ViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n113#2:120\n113#2:124\n113#2:125\n113#2:126\n113#2:128\n113#2:133\n113#2:134\n1563#3:121\n1634#3,2:122\n1636#3:127\n1573#3:129\n1604#3,3:130\n1607#3:135\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsModalV2ViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewItemsFactory\n*L\n33#1:120\n49#1:124\n59#1:125\n69#1:126\n84#1:128\n100#1:133\n111#1:134\n39#1:121\n39#1:122,2\n39#1:127\n90#1:129\n90#1:130,3\n90#1:135\n*E\n"})
public final class OrionLegalDetailsModalV2ViewItemsFactory {
    public static final int $stable = 0;

    @Inject
    public OrionLegalDetailsModalV2ViewItemsFactory() {
    }

    public static /* synthetic */ OrionLegalPolicyUiModel createViewStateV2$default(OrionLegalDetailsModalV2ViewItemsFactory orionLegalDetailsModalV2ViewItemsFactory, TextWithAccessibility textWithAccessibility, OrionLegalPolicyContentV2 orionLegalPolicyContentV2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = null;
        }
        return orionLegalDetailsModalV2ViewItemsFactory.createViewStateV2(textWithAccessibility, orionLegalPolicyContentV2);
    }

    @NotNull
    public final OrionLegalPolicyUiModel createViewStateV1(@NotNull OrionLegalPolicyContent legalPolicy) {
        Intrinsics.checkNotNullParameter(legalPolicy, "legalPolicy");
        float f = 16;
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(legalPolicy.getScreenTitle(), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(h.h(f), h.h(f), h.h(f), h.h(f), (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList();
        List copy = legalPolicy.getCopy();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(copy, 10));
        int i = 0;
        for (Object obj : copy) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionLegalItemContent orionLegalItemContent = (OrionLegalItemContent) obj;
            TextWithAccessibility header = orionLegalItemContent.getHeader();
            if (header == null) {
                header = TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility = header;
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null);
            j.a aVar = j.b;
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility, aVar.f(), g3Var, new MAPadding(h.h(f), h.h(5), h.h(f), h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            TextWithAccessibility paragraph = orionLegalItemContent.getParagraph();
            if (paragraph == null) {
                paragraph = TextWithAccessibility.Companion.empty();
            }
            arrayList.add(new OrionLegalItemUiModel(mATextStyleConfig2, (MATextStyleConfig) null, new MATextStyleConfig(paragraph, aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null)));
            arrayList2.add(Unit.INSTANCE);
            i = i2;
        }
        return new OrionLegalPolicyUiModel(mATextStyleConfig, arrayList);
    }

    @NotNull
    public final OrionLegalPolicyUiModel createViewStateV2(@Nullable TextWithAccessibility productName, @NotNull OrionLegalPolicyContentV2 legalPolicy) {
        Intrinsics.checkNotNullParameter(legalPolicy, "legalPolicy");
        float f = 16;
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(legalPolicy.getScreenTitle(), 0, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(h.h(f), h.h(f), h.h(f), h.h(f), (DefaultConstructorMarker) null), 2, (DefaultConstructorMarker) null);
        ArrayList arrayList = new ArrayList();
        List<OrionGenieLegalItemContentV2> copy = legalPolicy.getCopy();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(copy, 10));
        for (OrionGenieLegalItemContentV2 orionGenieLegalItemContentV2 : copy) {
            TextWithAccessibility header = orionGenieLegalItemContentV2.getHeader();
            if (header == null) {
                header = TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility = header;
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null);
            j.a aVar = j.b;
            MATextStyleConfig mATextStyleConfig2 = new MATextStyleConfig(textWithAccessibility, aVar.f(), g3Var, new MAPadding(h.h(f), h.h(5), h.h(f), h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            MATextStyleConfig mATextStyleConfig3 = new MATextStyleConfig(productName == null ? TextWithAccessibility.Companion.empty() : productName, aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(h.h(f), h.h(0), h.h(f), h.h(f), (DefaultConstructorMarker) null), (DefaultConstructorMarker) null);
            TextWithAccessibility paragraph = orionGenieLegalItemContentV2.getParagraph();
            if (paragraph == null) {
                paragraph = TextWithAccessibility.Companion.empty();
            }
            arrayList.add(new OrionLegalItemUiModel(mATextStyleConfig2, mATextStyleConfig3, new MATextStyleConfig(paragraph, aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, (Integer) null, 24, (Object) null), new MAPadding(0.0f, 0.0f, h.h(f), h.h(f), 3, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null)));
            arrayList2.add(Unit.INSTANCE);
        }
        return new OrionLegalPolicyUiModel(mATextStyleConfig, arrayList);
    }
}
