package v60;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.reservations_linking_ui.adapters.d;
import com.disney.wdpro.reservations_linking_ui.adapters.j;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import com.disney.wdpro.reservations_linking_ui.view.anim.b;
import s60.h;

/* JADX INFO: loaded from: classes26.dex */
public class a<T extends PartyMemberModel> extends j<T> {
    private boolean disable;
    private int maxDineSize;

    public a(Context context, d.InterfaceC0008d interfaceC0008d, b bVar, LinearLayoutManager linearLayoutManager) {
        super(context, interfaceC0008d, bVar, linearLayoutManager);
        this.items.remove(this.selectAllViewType);
    }

    private void F0(boolean z) {
        if (this.unselectedPartyMembers.j()) {
            return;
        }
        for (int i = 0; i < this.unselectedPartyMembers.f().size(); i++) {
            ((PartyMemberModel) this.unselectedPartyMembers.f().get(i)).n(z);
        }
        notifyItemRangeChanged(this.items.indexOf(this.unselectedPartyMembers), this.items.indexOf(this.unselectedPartyMembers.g()));
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j
    protected int C0() {
        return h.dine_reservation_change_party_unselected_section_title;
    }

    public void E0(int i) {
        this.maxDineSize = i;
        this.selectedPartyMembersSection.v(i, h.dine_reservation_change_party_selected_section_add, h.dine_reservation_change_party_selected_section_full);
        if (this.selectedPartyMembersSection.f().size() == i) {
            this.disable = true;
            F0(true);
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void e0(PartyMemberModel partyMemberModel) {
        super.e0(partyMemberModel);
        if (!this.disable || this.selectedPartyMembersSection.f().size() > this.maxDineSize) {
            return;
        }
        this.disable = false;
        F0(false);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int j0() {
        return h.dine_reservation_change_party_selected_section_title;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int n0() {
        return 0;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int p0() {
        return 0;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int r0() {
        return h.dine_reservation_change_party_selected_section_title;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.j, com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void updateList() {
        this.items.clear();
        if (!this.selectedPartyMembersSection.j()) {
            this.items.add(this.selectedPartyMembersSection);
            this.items.addAll(this.selectedPartyMembersSection.f());
        }
        if (!this.unselectedPartyMembers.j()) {
            this.items.add(this.unselectedPartyMembers);
            this.items.addAll(this.unselectedPartyMembers.f());
        }
        this.items.add(this.addAGuestViewType);
        if (this.selectedPartyMembersSection.f().size() == this.maxDineSize) {
            this.disable = true;
            F0(true);
        }
    }
}
