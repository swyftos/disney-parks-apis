package com.go.disney.disneycruise.more.data;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.FeaturedListItemCtaSectionRM;
import com.go.disney.disneycruise.common.adapter.ListItemCtaRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MoreDataManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J(\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/more/data/MoreDataManager;", "", "getListItems", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "buildRoutingUrl", "", "path", "generateContextDescription", "text", "position", "", "total", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "generateListRecyclerView", "itemCtalist", "Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "featuredItemCtaList", "Lcom/go/disney/disneycruise/common/adapter/FeaturedListItemCtaRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMoreDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreDataManager.kt\ncom/go/disney/disneycruise/more/data/MoreDataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1863#2,2:80\n1863#2,2:82\n*S KotlinDebug\n*F\n+ 1 MoreDataManager.kt\ncom/go/disney/disneycruise/more/data/MoreDataManager\n*L\n56#1:80,2\n66#1:82,2\n*E\n"})
public interface MoreDataManager {
    List<RecyclerViewType> getListItems();

    default String buildRoutingUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return "dcl://" + path;
    }

    default String generateContextDescription(String text, int position, int total, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        return resourceProvider.getString(R$string.more_screen_ctas_content_description, Arrays.copyOf(new Object[]{text, Integer.valueOf(position), Integer.valueOf(total)}, 3));
    }

    default List<RecyclerViewType> generateListRecyclerView(List<ListItemCtaRM> itemCtalist, List<FeaturedListItemCtaRM> featuredItemCtaList, ResourceProvider resourceProvider) {
        int i;
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        ArrayList arrayList = new ArrayList();
        int size = (featuredItemCtaList != null ? featuredItemCtaList.size() : 0) + (itemCtalist != null ? itemCtalist.size() : 0);
        if (featuredItemCtaList != null) {
            i = 1;
            for (FeaturedListItemCtaRM featuredListItemCtaRM : featuredItemCtaList) {
                String contentDescription = featuredListItemCtaRM.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = featuredListItemCtaRM.getTitle();
                }
                featuredListItemCtaRM.setContentDescription(generateContextDescription(contentDescription, i, size, resourceProvider));
                i++;
            }
            arrayList.add(new FeaturedListItemCtaSectionRM(featuredItemCtaList));
        } else {
            i = 1;
        }
        if (itemCtalist != null) {
            for (ListItemCtaRM listItemCtaRM : itemCtalist) {
                String contentDescription2 = listItemCtaRM.getContentDescription();
                if (contentDescription2 == null) {
                    contentDescription2 = listItemCtaRM.getTitle();
                }
                listItemCtaRM.setContentDescription(generateContextDescription(contentDescription2, i, size, resourceProvider));
                i++;
                arrayList.add(listItemCtaRM);
                arrayList.add(new ListItemDividerRM(false, null, null, null, null, 31, null));
            }
        }
        return arrayList;
    }
}
