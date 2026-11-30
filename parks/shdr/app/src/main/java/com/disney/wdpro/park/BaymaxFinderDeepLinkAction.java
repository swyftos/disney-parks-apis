package com.disney.wdpro.park;

import android.net.Uri;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facilityui.model.FinderMapType;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.myplanrevamp.model.MyPlanType;
import com.disney.wdpro.myplanrevamp.model.TicketAndPassEntryType;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&JM\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/BaymaxFinderDeepLinkAction;", "Lcom/disney/wdpro/commons/navigation/NavigationExecutor;", "showFinderCategory", "", "locationId", "", "mapType", "Lcom/disney/wdpro/facilityui/model/FinderMapType;", "category", "showSearch", "searchTerm", "showTabScreenByUri", "deepLinkUri", "Landroid/net/Uri;", "showMyPlanTab", "myPlanType", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "ticketAndPassEntry", "Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "ticketAndPassVid", "isShowFacialPassEntry", "", "deepLinkEvent", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;", "hybridUrl", "(Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/myplanrevamp/model/MyPlanDeepLinkEvent;Landroid/net/Uri;Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaymaxFinderDeepLinkAction extends NavigationExecutor {
    void showFinderCategory(FinderMapType mapType, String category);

    void showFinderCategory(String locationId, FinderMapType mapType, String category);

    void showMyPlanTab(MyPlanType myPlanType, TicketAndPassEntryType ticketAndPassEntry, String ticketAndPassVid, Boolean isShowFacialPassEntry, MyPlanDeepLinkEvent deepLinkEvent, Uri deepLinkUri, String hybridUrl);

    void showSearch(String searchTerm);

    void showTabScreenByUri(Uri deepLinkUri);
}
