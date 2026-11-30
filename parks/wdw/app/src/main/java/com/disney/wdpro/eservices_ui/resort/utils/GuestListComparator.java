package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import java.util.Comparator;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/GuestListComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "<init>", "()V", "compare", "", "guest1", "guest2", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestListComparator implements Comparator<TravelPartyMember> {
    private static final int EQUAL_GUESTS = 0;
    private static final int GUEST_1_FIRST = -1;
    private static final int GUEST_2_FIRST = 1;

    @Override // java.util.Comparator
    public int compare(@Nullable TravelPartyMember guest1, @Nullable TravelPartyMember guest2) {
        if (guest1 == null && guest2 == null) {
            return 0;
        }
        if (guest1 == null) {
            return 1;
        }
        if (guest2 == null) {
            return -1;
        }
        return guest1.compareTo(guest2);
    }
}
