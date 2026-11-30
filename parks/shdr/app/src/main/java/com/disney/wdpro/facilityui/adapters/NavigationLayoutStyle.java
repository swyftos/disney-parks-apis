package com.disney.wdpro.facilityui.adapters;

import com.disney.wdpro.facilityui.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/NavigationLayoutStyle;", "", "myLocationStyle", "", "facilityStyle", "suggestionStyle", "<init>", "(Ljava/lang/String;IIII)V", "getMyLocationStyle", "()I", "getFacilityStyle", "getSuggestionStyle", "Select", "SelectList", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum NavigationLayoutStyle {
    Select(R.layout.navigation_select_my_location_item, R.layout.navigation_select_facility_item, R.layout.navigation_select_suggestion_item),
    SelectList(R.layout.navigation_select_my_location_item, R.layout.navigation_select_list_facility_item, R.layout.navigation_select_list_suggestion_item);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int facilityStyle;
    private final int myLocationStyle;
    private final int suggestionStyle;

    NavigationLayoutStyle(int i, int i2, int i3) {
        this.myLocationStyle = i;
        this.facilityStyle = i2;
        this.suggestionStyle = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getFacilityStyle() {
        return this.facilityStyle;
    }

    public final int getMyLocationStyle() {
        return this.myLocationStyle;
    }

    public final int getSuggestionStyle() {
        return this.suggestionStyle;
    }
}
