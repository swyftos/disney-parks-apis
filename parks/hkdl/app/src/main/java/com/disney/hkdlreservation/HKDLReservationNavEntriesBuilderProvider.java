package com.disney.hkdlreservation;

import android.content.Context;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "", "getReservationActivityNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", "", "getParkReservationActivityNavigationEntry", "getDiningActivityNavigationEntry", "getStandbyPassActivityNavigationEntry", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLReservationNavEntriesBuilderProvider {
    NavigationEntry<?> getDiningActivityNavigationEntry(Context activity, String entryPt);

    NavigationEntry<?> getParkReservationActivityNavigationEntry(Context activity, String entryPt);

    NavigationEntry<?> getReservationActivityNavigationEntry(Context activity, String entryPt);

    NavigationEntry<?> getStandbyPassActivityNavigationEntry(Context activity, String entryPt);
}
