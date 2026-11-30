package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.x;
import com.google.common.base.s;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class i extends j {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.this.j0()) {
                com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) i.this).analyticsHelper;
                kVar.b("RetrieveReservation", kVar.r());
                i.this.showProgress();
                i iVar = i.this;
                iVar.reservationsManager.n(iVar.lastName.getText().toString(), i.this.confirmationNumber.getText().toString(), false);
            }
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes;

        static {
            int[] iArr = new int[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.values().length];
            $SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes = iArr;
            try {
                iArr[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_NO_LONGER_CLAIMABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_DINE_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ALREADY_LINKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c extends j.d {
        void w(com.disney.wdpro.reservations_linking_ui.model.d dVar);
    }

    public static i m0() {
        return new i();
    }

    private void p0(com.disney.wdpro.reservations_linking_ui.manager.d.a aVar) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/dining/claim/error", getClass().getSimpleName(), new Map.Entry[0]);
        com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d enumC0013d = aVar.type;
        if (enumC0013d == null) {
            k0(s60.h.error_reservation_not_found_title, s60.h.error_reservation_not_found_text);
            return;
        }
        int i = b.$SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes[enumC0013d.ordinal()];
        if (i == 1) {
            k0(s60.h.error_reservation_service_expired_title, s60.h.error_reservation_service_expired_value);
            return;
        }
        if (i == 2) {
            k0(s60.h.error_reservation_not_found_title, s60.h.error_reservation_not_found_text);
        } else if (i != 3) {
            l0(com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_reservation_services_title)), com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_reservation_services_text)));
        } else {
            k0(s60.h.error_reservation_already_claimed_title, s60.h.error_reservation_already_claimed_text);
        }
    }

    private void q0(com.disney.wdpro.reservations_linking_ui.model.l lVar) {
        com.disney.wdpro.reservations_linking_ui.model.f fVarA = lVar.a();
        String strValueOf = String.valueOf(fVarA.j().a());
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String simpleName = getClass().getSimpleName();
        Map.Entry entryM = t1.m("&&products", "Dine;" + fVarA.a().split(";")[0] + ";" + strValueOf + ";0.00");
        Map.Entry entryM2 = t1.m("store", "Dining");
        Map.Entry entryM3 = t1.m("search.partysize", strValueOf);
        x xVar = this.time;
        kVar.i("tools/dining/claim/reviewconfirm", simpleName, new Map.Entry[]{entryM, entryM2, entryM3, t1.m("search.window", String.valueOf(xVar.f(xVar.w(), fVarA.n()))), t1.m("search.date", this.time.h(fVarA.n(), "yyyy/MM/dd")), t1.m("search.time", this.time.D().format(fVarA.n())), t1.m("page.detailname", fVarA.b()), t1.m("onesourceid", fVarA.a().split(";")[0])});
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public String getScreenTitle() {
        return com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_dine_reservation_title));
    }

    @Subscribe
    public void o0(com.disney.wdpro.reservations_linking_ui.manager.d.a aVar) {
        if (!aVar.isSuccess()) {
            hideProgress();
            p0(aVar);
        } else {
            q0((com.disney.wdpro.reservations_linking_ui.model.l) aVar.getPayload());
            ((c) this.linkReservationListener).w(new com.disney.wdpro.reservations_linking_ui.model.d(((com.disney.wdpro.reservations_linking_ui.model.l) aVar.getPayload()).a(), this.confirmationNumber.getText()));
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof c, context.toString() + " must implement LinkDineReservationListener");
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.title.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_dine_main_text)));
        this.confirmationNumber.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(s60.f.max_length_dining_confirmation_num))});
        this.lastName.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(s60.f.max_length_dining_last_name))});
        this.btnCheckReservation.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_reservation_button_text)));
        this.btnCheckReservation.setOnClickListener(new a());
        return viewOnCreateView;
    }
}
