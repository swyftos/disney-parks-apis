package com.disney.wdpro.ma.orion.ui.review.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import java.util.ArrayList;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0086\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper;", "", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "invoke", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "input", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestModelToMAPartyGuestModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestModelToMAPartyGuestModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n1573#2:28\n1604#2,4:29\n*S KotlinDebug\n*F\n+ 1 OrionGuestModelToMAPartyGuestModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/review/common/OrionGuestModelToMAPartyGuestModelMapper\n*L\n18#1:28\n18#1:29,4\n*E\n"})
public final class OrionGuestModelToMAPartyGuestModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicData;

    @Inject
    public OrionGuestModelToMAPartyGuestModelMapper(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    @NotNull
    public final Set<MAPartyMemberAdapter.MAPartyGuestModel> invoke(@NotNull Set<OrionGuestModel> input) {
        String guestNameAccessibility;
        CommonContent common;
        CommonContent.YourPartySection yourPartySection;
        Intrinsics.checkNotNullParameter(input, "input");
        int size = input.size();
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (yourPartySection = common.getYourPartySection()) == null || (guestNameAccessibility = yourPartySection.getGuestNameAccessibility()) == null) {
            guestNameAccessibility = "{guestName}, {guestPosition} of {guestCount}";
        }
        String str = guestNameAccessibility;
        Set<OrionGuestModel> set = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
            arrayList.add(new MAPartyMemberAdapter.MAPartyGuestModel(orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "{guestName}", orionGuestModel.getDisplayedText(), false, 4, (Object) null), "{guestPosition}", String.valueOf(i2), false, 4, (Object) null), "{guestCount}", String.valueOf(size), false, 4, (Object) null), 0, 8, (DefaultConstructorMarker) null));
            i = i2;
        }
        return CollectionsKt.toSet(arrayList);
    }
}
