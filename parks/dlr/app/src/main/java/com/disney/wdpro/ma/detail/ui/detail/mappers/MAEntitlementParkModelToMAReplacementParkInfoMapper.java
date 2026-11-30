package com.disney.wdpro.ma.detail.ui.detail.mappers;

import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsFragment;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0086\u0002¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;", "", "<init>", "()V", "invoke", "", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsFragment$MAReplacementParkInfo;", "parkModel", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAEntitlementParkModelToMAReplacementParkInfoMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAEntitlementParkModelToMAReplacementParkInfoMapper.kt\ncom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1642#2,10:19\n1915#2:29\n1642#2,10:30\n1915#2:40\n1916#2:42\n1652#2:43\n1642#2,10:44\n1915#2:54\n1916#2:56\n1652#2:57\n1916#2:59\n1652#2:60\n1#3:41\n1#3:55\n1#3:58\n*S KotlinDebug\n*F\n+ 1 MAEntitlementParkModelToMAReplacementParkInfoMapper.kt\ncom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper\n*L\n10#1:19,10\n10#1:29\n13#1:30,10\n13#1:40\n13#1:42\n13#1:43\n14#1:44,10\n14#1:54\n14#1:56\n14#1:57\n10#1:59\n10#1:60\n13#1:41\n14#1:55\n10#1:58\n*E\n"})
public final class MAEntitlementParkModelToMAReplacementParkInfoMapper {
    @Inject
    public MAEntitlementParkModelToMAReplacementParkInfoMapper() {
    }

    @NotNull
    public final List<MAReplacementOptionsFragment.MAReplacementParkInfo> invoke(@NotNull List<EntitlementParkModel> parkModel) {
        List listEmptyList;
        List listEmptyList2;
        MAReplacementOptionsFragment.MAReplacementParkInfo mAReplacementParkInfo;
        Intrinsics.checkNotNullParameter(parkModel, "parkModel");
        ArrayList arrayList = new ArrayList();
        for (EntitlementParkModel entitlementParkModel : parkModel) {
            String id = entitlementParkModel.getId();
            if (id == null) {
                mAReplacementParkInfo = null;
            } else {
                List<String> includedExperienceIds = entitlementParkModel.getIncludedExperienceIds();
                if (includedExperienceIds != null) {
                    listEmptyList = new ArrayList();
                    for (String str : includedExperienceIds) {
                        if (str != null) {
                            listEmptyList.add(str);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<String> excludedExperienceIds = entitlementParkModel.getExcludedExperienceIds();
                if (excludedExperienceIds != null) {
                    listEmptyList2 = new ArrayList();
                    for (String str2 : excludedExperienceIds) {
                        if (str2 != null) {
                            listEmptyList2.add(str2);
                        }
                    }
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                mAReplacementParkInfo = new MAReplacementOptionsFragment.MAReplacementParkInfo(id, listEmptyList, listEmptyList2);
            }
            if (mAReplacementParkInfo != null) {
                arrayList.add(mAReplacementParkInfo);
            }
        }
        return arrayList;
    }
}
