package com.disney.wdpro.ma.das.cms.dynamicdata.legal;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.RawLegalDetailsContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/legal/DasLegalDetailsScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent;", "<init>", "()V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasLegalDetailsScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasLegalDetailsScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/legal/DasLegalDetailsScreenContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1617#2,9:23\n1869#2:32\n1870#2:34\n1626#2:35\n1#3:33\n*S KotlinDebug\n*F\n+ 1 DasLegalDetailsScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/legal/DasLegalDetailsScreenContentMapper\n*L\n13#1:23,9\n13#1:32\n13#1:34\n13#1:35\n13#1:33\n*E\n"})
public final class DasLegalDetailsScreenContentMapper implements ModelMapper<RawLegalDetailsContent, MALegalDetailsScreenContent> {
    @NotNull
    public MALegalDetailsScreenContent map(@NotNull RawLegalDetailsContent input) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(input, "input");
        String title = input.getTitle();
        if (title == null) {
            title = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(title, (String) null, 2, (DefaultConstructorMarker) null);
        List<RawLegalDetailsContent.RawLegalCopy> copy = input.getCopy();
        if (copy != null) {
            listEmptyList = new ArrayList();
            for (RawLegalDetailsContent.RawLegalCopy rawLegalCopy : copy) {
                String heading = rawLegalCopy.getHeading();
                String paragraph = rawLegalCopy.getParagraph();
                MALegalDetailsScreenContent.MALegalItem mALegalItem = paragraph == null ? null : new MALegalDetailsScreenContent.MALegalItem(heading, paragraph);
                if (mALegalItem != null) {
                    listEmptyList.add(mALegalItem);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new MALegalDetailsScreenContent(textWithAccessibility, listEmptyList);
    }
}
