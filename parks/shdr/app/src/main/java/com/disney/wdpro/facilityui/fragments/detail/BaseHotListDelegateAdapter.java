package com.disney.wdpro.facilityui.fragments.detail;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005:\u0001\nJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/BaseHotListDelegateAdapter;", "VH", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "T", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "setHotListSmoothScrollToPosition", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "HotListTag", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BaseHotListDelegateAdapter<VH extends RecyclerView.ViewHolder, T extends RecyclerViewType> extends StickyHeaderDelegateAdapter<VH, T> {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/BaseHotListDelegateAdapter$HotListTag;", "", "<init>", "(Ljava/lang/String;I)V", "HOT_MERCHANDISE_TAG", "HOT_FOOD_TAG", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum HotListTag {
        HOT_MERCHANDISE_TAG,
        HOT_FOOD_TAG;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    void setHotListSmoothScrollToPosition(int position);
}
