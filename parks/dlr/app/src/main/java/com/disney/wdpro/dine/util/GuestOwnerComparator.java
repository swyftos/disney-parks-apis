package com.disney.wdpro.dine.util;

import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/util/GuestOwnerComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "guest1", "guest2", "isFake", "", "compareRealNames", "compareFakeNames", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestOwnerComparator implements Comparator<Guest> {
    private final int compareFakeNames(Guest guest1, Guest guest2) {
        String lastName = guest1.getLastName();
        Intrinsics.checkNotNullExpressionValue(lastName, "getLastName(...)");
        int i = Integer.parseInt(lastName);
        String lastName2 = guest2.getLastName();
        Intrinsics.checkNotNullExpressionValue(lastName2, "getLastName(...)");
        return i < Integer.parseInt(lastName2) ? -1 : 1;
    }

    private final int compareRealNames(Guest guest1, Guest guest2) {
        if (guest1.getFirstName() == null || guest2.getFirstName() == null || guest1.getLastName() == null || guest2.getLastName() == null) {
            return 0;
        }
        if (Intrinsics.areEqual(guest1.getLastName(), guest2.getLastName())) {
            String firstName = guest1.getFirstName();
            String firstName2 = guest2.getFirstName();
            Intrinsics.checkNotNullExpressionValue(firstName2, "getFirstName(...)");
            return firstName.compareTo(firstName2) < 0 ? -1 : 1;
        }
        String lastName = guest1.getLastName();
        String lastName2 = guest2.getLastName();
        Intrinsics.checkNotNullExpressionValue(lastName2, "getLastName(...)");
        return lastName.compareTo(lastName2) < 0 ? -1 : 1;
    }

    private final boolean isFake(Guest guest) {
        String lastName;
        return ((guest == null || (lastName = guest.getLastName()) == null) ? null : StringsKt.toIntOrNull(lastName)) != null;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Guest guest1, @NotNull Guest guest2) {
        Intrinsics.checkNotNullParameter(guest1, "guest1");
        Intrinsics.checkNotNullParameter(guest2, "guest2");
        if (guest1.isOwner() && guest2.isOwner()) {
            return compareRealNames(guest1, guest2);
        }
        if (guest1.isOwner()) {
            return -1;
        }
        if (guest2.isOwner()) {
            return 1;
        }
        if (isFake(guest1) && !isFake(guest2)) {
            return 1;
        }
        if (!isFake(guest1) && isFake(guest2)) {
            return -1;
        }
        if (isFake(guest1) && isFake(guest2)) {
            return compareFakeNames(guest1, guest2);
        }
        if (isFake(guest1) || isFake(guest2)) {
            return 0;
        }
        return compareRealNames(guest1, guest2);
    }
}
