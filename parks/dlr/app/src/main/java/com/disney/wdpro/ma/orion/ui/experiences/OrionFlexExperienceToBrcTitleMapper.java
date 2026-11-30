package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "", "<init>", "()V", "map", "", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "segmentsTitles", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexExperienceToBrcTitleMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexExperienceToBrcTitleMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n11879#2,9:19\n13805#2:28\n13806#2:30\n11888#2:31\n1#3:29\n*S KotlinDebug\n*F\n+ 1 OrionFlexExperienceToBrcTitleMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper\n*L\n10#1:19,9\n10#1:28\n10#1:30\n10#1:31\n10#1:29\n*E\n"})
public final class OrionFlexExperienceToBrcTitleMapper {
    public static final int $stable = 0;

    @Inject
    public OrionFlexExperienceToBrcTitleMapper() {
    }

    @NotNull
    public final String map(@Nullable OrionFlex flex, @NotNull Map<String, String> segmentsTitles) {
        Intrinsics.checkNotNullParameter(segmentsTitles, "segmentsTitles");
        if (flex == null) {
            return "";
        }
        String[] segments = flex.getSegments();
        ArrayList arrayList = new ArrayList();
        for (String str : segments) {
            String str2 = segmentsTitles.get(str);
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        String str3 = (String) CollectionsKt.firstOrNull(arrayList);
        return str3 == null ? "" : str3;
    }
}
