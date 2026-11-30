package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.base.s;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class k extends j {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (k.this.j0()) {
                UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) k.this).authenticationManager.getUserData();
                if (userMinimumProfile != null && !userMinimumProfile.isAdult()) {
                    k.this.k0(s60.h.my_reservation_unable_to_link_age, s60.h.my_reservation_unable_to_link_age_desc);
                    return;
                }
                ((com.disney.wdpro.commons.f) k.this).analyticsHelper.e("RetrieveReservation", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
                k.this.showProgress();
                k kVar = k.this;
                kVar.reservationsManager.a(kVar.lastName.getText().toString(), k.this.confirmationNumber.getText().toString().toUpperCase().trim());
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
                $SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface c extends j.d {
        void L0(com.disney.wdpro.reservations_linking_ui.model.m mVar);
    }

    public static k m0() {
        return new k();
    }

    private void p0(com.disney.wdpro.reservations_linking_ui.manager.d.c cVar) {
        com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d enumC0013d = cVar.type;
        if (enumC0013d == null) {
            k0(s60.h.common_we_are_sorry, s60.h.common_error_message);
            return;
        }
        if (enumC0013d == null) {
            k0(s60.h.error_reservation_not_found_title, s60.h.error_reservation_not_found_text);
            return;
        }
        int i = b.$SwitchMap$com$disney$wdpro$reservations_linking_ui$manager$ReservationsManager$ClaimErrorTypes[enumC0013d.ordinal()];
        if (i != 1) {
            if (i != 2) {
                l0(com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_reservation_services_title)), com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_reservation_services_text)));
                return;
            } else {
                k0(s60.h.error_reservation_not_found_title, s60.h.error_reservation_not_found_text);
                return;
            }
        }
        String strA = com.disney.wdpro.commons.utils.m.a(getString(s60.h.my_reservation_resort_already_linked));
        String str = cVar.assignedTo;
        l0(com.disney.wdpro.commons.utils.m.a(getString(s60.h.error_reservation_already_claimed_title)), String.format(strA, str != null ? w60.b.c(str) : ""));
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/claim/resort/error/alreadyconverted", j.class.getSimpleName(), new Map.Entry[0]);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public String getScreenTitle() {
        return com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_resort_reservation_title));
    }

    @Subscribe
    public void o0(com.disney.wdpro.reservations_linking_ui.manager.d.c cVar) {
        hideProgress();
        if (!cVar.isSuccess()) {
            p0(cVar);
        } else {
            ((c) this.linkReservationListener).L0(new com.disney.wdpro.reservations_linking_ui.model.m(cVar.profile, ((com.disney.wdpro.reservations_linking_ui.model.l) cVar.getPayload()).b(), this.lastName.getText().toString().trim()));
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("tools/claim/resort/landing", getClass().getSimpleName(), ((com.disney.wdpro.commons.f) this).analyticsHelper.r());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof c, context.toString() + " must implement LinkResortReservationListener");
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.title.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_resort_main_text)));
        com.disney.wdpro.reservations_linking_ui.util.f.h(this.mainText, this.mainTextMessage, this.phoneNumber, ((com.disney.wdpro.commons.f) this).analyticsHelper, getActivity(), "Call", t1.m("Link.category", "ResortClaim"));
        this.lastName.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(s60.f.max_length_resort_last_name))});
        this.btnCheckReservation.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_button_text)));
        this.btnCheckReservation.setOnClickListener(new a());
        return viewOnCreateView;
    }
}
