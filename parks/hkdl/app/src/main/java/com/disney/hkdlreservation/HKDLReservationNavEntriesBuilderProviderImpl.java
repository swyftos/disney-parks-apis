package com.disney.hkdlreservation;

import android.content.Context;
import android.content.Intent;
import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;
import com.disney.wdpro.aligator.NavigationEntry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import p70.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProviderImpl;", "Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "<init>", "()V", "getReservationActivityNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", "", "getParkReservationActivityNavigationEntry", "getDiningActivityNavigationEntry", "getStandbyPassActivityNavigationEntry", "Companion", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLReservationNavEntriesBuilderProviderImpl implements HKDLReservationNavEntriesBuilderProvider {
    public static final int $stable = 0;

    @JvmField
    public static final d ANIMATIONS = new d();

    @Inject
    public HKDLReservationNavEntriesBuilderProviderImpl() {
    }

    @Override // com.disney.hkdlreservation.HKDLReservationNavEntriesBuilderProvider
    public NavigationEntry<?> getDiningActivityNavigationEntry(Context activity, String entryPt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        NavigationEntry<Intent> navigationEntryCreateNavigationEntry = ReservationHybridWebViewActivity.createNavigationEntry(activity, entryPt);
        Intrinsics.checkNotNullExpressionValue(navigationEntryCreateNavigationEntry, "createNavigationEntry(...)");
        return navigationEntryCreateNavigationEntry;
    }

    @Override // com.disney.hkdlreservation.HKDLReservationNavEntriesBuilderProvider
    public NavigationEntry<?> getParkReservationActivityNavigationEntry(Context activity, String entryPt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        NavigationEntry<Intent> navigationEntryCreateNavigationEntry = ReservationHybridWebViewActivity.createNavigationEntry(activity, entryPt);
        Intrinsics.checkNotNullExpressionValue(navigationEntryCreateNavigationEntry, "createNavigationEntry(...)");
        return navigationEntryCreateNavigationEntry;
    }

    @Override // com.disney.hkdlreservation.HKDLReservationNavEntriesBuilderProvider
    public NavigationEntry<?> getReservationActivityNavigationEntry(Context activity, String entryPt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        NavigationEntry<Intent> navigationEntryCreateNavigationEntry = ReservationHybridWebViewActivity.createNavigationEntry(activity, entryPt);
        Intrinsics.checkNotNullExpressionValue(navigationEntryCreateNavigationEntry, "createNavigationEntry(...)");
        return navigationEntryCreateNavigationEntry;
    }

    @Override // com.disney.hkdlreservation.HKDLReservationNavEntriesBuilderProvider
    public NavigationEntry<?> getStandbyPassActivityNavigationEntry(Context activity, String entryPt) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        NavigationEntry<Intent> navigationEntryCreateNavigationEntry = ReservationHybridWebViewActivity.createNavigationEntry(activity, entryPt);
        Intrinsics.checkNotNullExpressionValue(navigationEntryCreateNavigationEntry, "createNavigationEntry(...)");
        return navigationEntryCreateNavigationEntry;
    }
}
