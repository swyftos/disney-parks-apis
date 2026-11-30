package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.google.common.base.s;
import com.google.common.base.y;
import java.util.ArrayList;
import u60.o;
import u60.p;

/* JADX INFO: loaded from: classes26.dex */
public abstract class j extends com.disney.wdpro.commons.f {
    protected Button btnCheckReservation;
    protected FloatLabelTextField confirmationNumber;
    protected FloatLabelTextField lastName;
    protected d linkReservationListener;
    private View loaderContainer;
    protected TextView mainText;
    protected String mainTextMessage;
    protected String phoneNumber;
    protected com.disney.wdpro.reservations_linking_ui.manager.d reservationsManager;
    protected x time;
    protected TextView title;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            String string;
            boolean z = (y.b(j.this.confirmationNumber.getText()) || y.b(j.this.lastName.getText())) ? false : true;
            j.this.btnCheckReservation.setEnabled(z);
            if (z) {
                string = null;
            } else {
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(j.this.getContext());
                dVar.m(j.this.btnCheckReservation.getText().toString());
                dVar.i(s60.h.link_reservation_button_explanation);
                string = dVar.toString();
            }
            j.this.btnCheckReservation.setContentDescription(string);
        }
    }

    class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j.this.loaderContainer.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class c implements Animation.AnimationListener {
        c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j.this.loaderContainer.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public interface d {
        void c(String str);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected abstract String getScreenTitle();

    protected void hideProgress() {
        Button button = this.btnCheckReservation;
        com.disney.wdpro.reservations_linking_ui.util.k.e(button, button.getHeight(), new c());
    }

    protected boolean j0() {
        return new com.disney.wdpro.reservations_linking_ui.model.rules.f(new ArrayList()).a(this.confirmationNumber.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.e(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_confirmation_is_required)))).a(this.lastName.getEditText(), com.disney.wdpro.reservations_linking_ui.model.rules.e.e(com.disney.wdpro.commons.utils.m.a(getString(s60.h.common_last_name_is_required)))).c();
    }

    protected void k0(int i, int i2) {
        l0(com.disney.wdpro.commons.utils.m.a(getString(i)), com.disney.wdpro.commons.utils.m.a(getString(i2)));
    }

    protected void l0(String str, String str2) {
        Banner.showBanner(new Banner.b(str2, getClass().getSimpleName(), getActivity()).g().C(str), getFragmentManager(), getClass().getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof d, context.toString() + " must implement LinkReservationListener");
        this.linkReservationListener = (d) context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o oVarF = ((p) getActivity().getApplication()).f();
        this.time = oVarF.getTime();
        this.reservationsManager = oVarF.e();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(s60.g.fragment_link_reservation, viewGroup, false);
        this.mainText = (TextView) viewInflate.findViewById(s60.e.link_main_text);
        this.title = (TextView) viewInflate.findViewById(s60.e.link_title);
        this.confirmationNumber = viewInflate.findViewById(s60.e.confirmation_dine_or_resort_number);
        this.lastName = viewInflate.findViewById(s60.e.confirmation_dine_or_resort_last_name);
        this.phoneNumber = getString(s60.h.link_call_for_assistance_phone);
        String str = String.format(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_call_for_assistance)), this.phoneNumber);
        this.mainTextMessage = str;
        this.mainText.setText(str);
        this.loaderContainer = viewInflate.findViewById(s60.e.loading_link_dine_or_resort);
        ((TextView) viewInflate.findViewById(s60.e.loader_check_text)).setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.loader_check)));
        this.btnCheckReservation = (Button) viewInflate.findViewById(s60.e.link_dine_or_resort_button);
        a aVar = new a();
        this.lastName.getEditText().addTextChangedListener(aVar);
        this.confirmationNumber.getEditText().addTextChangedListener(aVar);
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData();
        if (y.b(this.lastName.getText().toString()) && userMinimumProfile != null) {
            this.lastName.setText(userMinimumProfile.getLastName());
        }
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        this.linkReservationListener.c(getScreenTitle());
    }

    protected void showProgress() {
        Button button = this.btnCheckReservation;
        com.disney.wdpro.reservations_linking_ui.util.k.b(button, button.getHeight(), new b());
    }
}
