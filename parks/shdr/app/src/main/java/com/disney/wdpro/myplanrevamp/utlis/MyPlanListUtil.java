package com.disney.wdpro.myplanrevamp.utlis;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.model.DLRFacilityType;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.park.finder.BaymaxDeepLinkHandler;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderConfiguration;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.acp.model.VirtualMultipleAAP;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanListUtil;", "", "<init>", "()V", "VIRTUAL_MULTIPLE_AAP", "", "hasEarlyEntryItem", "", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "findFirstNonEarlyEntryIndex", "", "buildFacilityForVirtualAAPId", "Lcom/disney/wdpro/facilityui/model/FacilityFinderItem;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getParameterValueFromDeepLink", "deepLink", BaymaxDeepLinkHandler.MAIN_DEEP_PARAMETER, "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanListUtil {
    public static final MyPlanListUtil INSTANCE = new MyPlanListUtil();
    public static final String VIRTUAL_MULTIPLE_AAP = "virtualFacilityIdForMultipleChoiceAAP";

    private MyPlanListUtil() {
    }

    public final FacilityFinderItem buildFacilityForVirtualAAPId(ACPUtils acpUtils) {
        String virtualAAPName;
        String virtualAAPIcon;
        String mapListAAPDescriptionText;
        VirtualMultipleAAP virtualMultipleAAP;
        VirtualMultipleAAP virtualMultipleAAP2;
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Facility.Builder builderId = new Facility.Builder().id(VIRTUAL_MULTIPLE_AAP);
        MyPlanListPage myPlanListPage = acpUtils.getMyPlanListPage();
        String str = "";
        if (myPlanListPage == null || (virtualMultipleAAP2 = myPlanListPage.getVirtualMultipleAAP()) == null || (virtualAAPName = virtualMultipleAAP2.getVirtualAAPName()) == null) {
            virtualAAPName = "";
        }
        Facility.Builder builderName = builderId.name(virtualAAPName);
        MyPlanListPage myPlanListPage2 = acpUtils.getMyPlanListPage();
        if (myPlanListPage2 == null || (virtualMultipleAAP = myPlanListPage2.getVirtualMultipleAAP()) == null || (virtualAAPIcon = virtualMultipleAAP.getVirtualAAPIcon()) == null) {
            virtualAAPIcon = "";
        }
        Facility.Builder builderListImageUrl = builderName.listImageUrl(virtualAAPIcon);
        FinderConfiguration finderConfiguration = acpUtils.getFinderConfiguration();
        if (finderConfiguration != null && (mapListAAPDescriptionText = finderConfiguration.getMapListAAPDescriptionText()) != null) {
            str = mapListAAPDescriptionText;
        }
        return new FacilityFinderItem(builderListImageUrl.description(str).type(Facility.FacilityDataType.UNKNONW).build(), DLRFacilityType.ATTRACTION_DLP);
    }

    public final int findFirstNonEarlyEntryIndex(List<PlanItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<PlanItem> it = items.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!it.next().isEarlyEntry()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final String getParameterValueFromDeepLink(String deepLink, String parameter) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) deepLink, parameter + "=", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return null;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) deepLink, '&', iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 != -1) {
            String strSubstring = deepLink.substring(iIndexOf$default + parameter.length() + 1, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = deepLink.substring(iIndexOf$default + parameter.length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final boolean hasEarlyEntryItem(List<PlanItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return false;
        }
        Iterator<PlanItem> it = items.iterator();
        while (it.hasNext()) {
            if (it.next().isEarlyEntry()) {
                return true;
            }
        }
        return false;
    }
}
