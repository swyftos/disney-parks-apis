package com.disney.wdpro.apcommerce.util.mocks;

import com.disney.wdpro.android.mdx.fragments.cag_mep.w;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class MockUpgradeGuestSelectionTicket {
    public static List<SelectableGuestItem> mockOtherTickets() {
        ArrayList arrayListI = q1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Calborah", "Hopps").build(), w.TICKET_NUMBER, null, w.TICKET_NUMBER).setChecked(false).setEnabled(false).setValueApplied("$105 value applied").build());
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Khurshid", "Jeffrey").build(), w.TICKET_NUMBER, null, w.TICKET_NUMBER).setChecked(false).setEnabled(false).setValueApplied("$105 value applied").build());
        return arrayListI;
    }

    public static List<SelectableGuestItem> mockSelected(String str) {
        ArrayList arrayListI = q1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Judy", "Hopps").build(), w.TICKET_NUMBER, str, w.TICKET_NUMBER).setChecked(true).setEnabled(true).setValueApplied("$105 value applied").build());
        return arrayListI;
    }

    public static List<SelectableGuestItem> mockUnselected() {
        ArrayList arrayListI = q1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Jill", "Hopps").build(), w.TICKET_NUMBER, null, w.TICKET_NUMBER).setChecked(false).setEnabled(true).setValueApplied("$105 value applied").build());
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Donnell", "Wo").build(), w.TICKET_NUMBER, null, w.TICKET_NUMBER).setChecked(false).setEnabled(true).setValueApplied("$105 value applied").build());
        return arrayListI;
    }
}
