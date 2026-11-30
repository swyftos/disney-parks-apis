package com.disney.wdpro.mmdp.common.analytics.product;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000\u001a\"\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u001a\u0014\u0010\u0006\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"joinProductStrings", "", "", "Lcom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductString;", "PASS_PROVISION_PER_GUEST_SIZE", "", "getProductString", "themeList", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "provisionedPasses", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAnalyticsProductStringFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAnalyticsProductStringFunctions.kt\ncom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductStringFunctionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1563#2:37\n1634#2,2:38\n295#2,2:40\n1636#2:42\n1563#2:43\n1634#2,3:44\n*S KotlinDebug\n*F\n+ 1 MmdpAnalyticsProductStringFunctions.kt\ncom/disney/wdpro/mmdp/common/analytics/product/MmdpAnalyticsProductStringFunctionsKt\n*L\n16#1:37\n16#1:38,2\n17#1:40,2\n16#1:42\n27#1:43\n27#1:44,3\n*E\n"})
public final class MmdpAnalyticsProductStringFunctionsKt {
    public static final int PASS_PROVISION_PER_GUEST_SIZE = 1;

    @NotNull
    public static final String getProductString(@NotNull List<MmdpPassTheme> list, @NotNull List<MmdpDigitalPassInformation> list2) {
        Object next;
        String assetId;
        Intrinsics.checkNotNullParameter(list, "themeList");
        Intrinsics.checkNotNullParameter(list2, "provisionedPasses");
        List<MmdpDigitalPassInformation> list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (MmdpDigitalPassInformation mmdpDigitalPassInformation : list3) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((MmdpPassTheme) next).getThemeId(), mmdpDigitalPassInformation.getThemeId()));
            MmdpPassTheme mmdpPassTheme = (MmdpPassTheme) next;
            if (mmdpPassTheme == null || (assetId = mmdpPassTheme.getAssetId()) == null) {
                assetId = "";
            }
            arrayList.add(MmdpAnalyticsProductString.Companion.createProductString$default(MmdpAnalyticsProductString.INSTANCE, MmdpAnalyticsConstants.VALUE_ENROLL_LINK_CATEGORY, assetId, 1, null, null, 24, null));
        }
        return joinProductStrings(arrayList);
    }

    @NotNull
    public static final String joinProductStrings(@NotNull List<MmdpAnalyticsProductString> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt.joinToString$default(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public static final String getProductString(@NotNull List<MmdpAnalyticsPass> list) {
        Intrinsics.checkNotNullParameter(list, "provisionedPasses");
        List<MmdpAnalyticsPass> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(MmdpAnalyticsProductString.Companion.createProductString$default(MmdpAnalyticsProductString.INSTANCE, MmdpAnalyticsConstants.VALUE_ENROLL_LINK_CATEGORY, ((MmdpAnalyticsPass) it.next()).getAnalyticsAssetId(), 1, null, null, 24, null));
        }
        return joinProductStrings(arrayList);
    }
}
