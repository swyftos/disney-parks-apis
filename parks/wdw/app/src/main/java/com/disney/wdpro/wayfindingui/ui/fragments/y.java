package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.input.FloatLabelTextField;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class y extends com.disney.wdpro.commons.f {
    private static final String IS_MULTIPLE_LOCATIONS = "isMultipleLocations";
    private static final String SAVE_INSTANCE_DESTINATION_FACILITY = "destinationFacility";
    private static final String SAVE_INSTANCE_ORIGIN_FACILITY = "originFacility";
    private static final int SEARCH_DELAY = 250;
    private FloatLabelTextField destinationDisneyEditText;
    private EditText destinationEditText;
    private TextWatcher fromWatcher;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private boolean isMultipleLocations;
    private FloatLabelTextField originDisneyEditText;
    private EditText originEditText;
    private ImageView routePoints;
    private e searchListener;
    private ImageView swapPoints;
    private TextWatcher toWatcher;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y.this.R0();
            y.this.y0();
        }
    }

    class b implements View.OnFocusChangeListener {
        b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                if (z) {
                    y.this.x0(editText);
                    return;
                }
                y yVar = y.this;
                yVar.C0(editText, !yVar.w0());
                if (y.this.w0()) {
                    y yVar2 = y.this;
                    yVar2.D0(yVar2.originDisneyEditText, r90.i.cb_select_start);
                    y.this.searchListener.f0();
                }
            }
        }
    }

    class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (view instanceof EditText) {
                EditText editText = (EditText) view;
                if (z) {
                    y.this.x0(editText);
                    return;
                }
                y yVar = y.this;
                yVar.C0(editText, !yVar.v0());
                if (y.this.v0()) {
                    y yVar2 = y.this;
                    yVar2.D0(yVar2.destinationDisneyEditText, r90.i.cb_select_destination);
                    y.this.searchListener.f0();
                }
            }
        }
    }

    private enum d {
        ORIGIN,
        DESTINATION
    }

    public interface e extends com.disney.wdpro.wayfindingui.ui.activities.a {
        void A(boolean z);

        void I0(String str);

        void J();

        void U(boolean z);

        void V();

        void Z(boolean z, int i);

        void d0();

        void f0();

        void r0();

        void u();
    }

    private class f implements TextWatcher {
        private EditText editText;
        private FloatLabelTextField floatLabelTextField;
        private d location;

        f(FloatLabelTextField floatLabelTextField, EditText editText, d dVar) {
            this.floatLabelTextField = floatLabelTextField;
            this.editText = editText;
            this.location = dVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                if (this.location == d.ORIGIN) {
                    y.this.searchListener.x0(null);
                } else {
                    y.this.searchListener.o(null);
                }
                y.this.searchListener.A(!y.this.z0());
                y.this.C0(this.editText, false);
                y.this.D0(this.floatLabelTextField, 0);
            }
            this.floatLabelTextField.showLabelWithAnimationOff();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    private class g implements TextWatcher {
        EditText editText;
        boolean isOrigin;
        long lastChange = 0;

        class a implements Runnable {
            final /* synthetic */ String val$text;

            a(String str) {
                this.val$text = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.searchListener.I0(this.val$text);
            }
        }

        public g(EditText editText, boolean z) {
            this.editText = editText;
            this.isOrigin = z;
        }

        private void b() {
            if (this.isOrigin) {
                y.this.searchListener.x0(null);
            } else {
                y.this.searchListener.o(null);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strB;
            if (com.disney.wdpro.wayfindingui.utils.p.b(this.editText).length() <= 2) {
                return;
            }
            y.this.searchListener.Z(false, 0);
            y.this.searchListener.J();
            if (!this.isOrigin) {
                y.this.searchListener.U(false);
            }
            b();
            y.this.C0(this.editText, false);
            y.this.searchListener.u();
            boolean z = System.currentTimeMillis() - this.lastChange >= 250;
            y.this.searchListener.A(y.this.P0());
            if (!z || (strB = com.disney.wdpro.wayfindingui.utils.p.b(this.editText)) == null || strB.length() <= 2) {
                return;
            }
            new Handler().postDelayed(new a(strB), 250L);
            this.lastChange = System.currentTimeMillis();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    private void B0(EditText editText, String str, TextWatcher textWatcher) {
        if (editText != null) {
            editText.removeTextChangedListener(textWatcher);
            editText.setText(str);
            editText.addTextChangedListener(textWatcher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(EditText editText, boolean z) {
        if (z) {
            editText.setTextColor(androidx.core.content.a.getColor(requireActivity(), r90.c.text_blue));
        } else {
            editText.setTextColor(androidx.core.content.a.getColor(requireActivity(), r90.c.text_dark_blue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(FloatLabelTextField floatLabelTextField, int i) {
        if (i != 0) {
            floatLabelTextField.setErrorMessage(this.glueTextUtil.c(getResources().getString(i)));
            floatLabelTextField.showNotValid(true);
        }
    }

    private void E0(Facility facility, boolean z) {
        if (z) {
            this.searchListener.x0(facility);
        } else {
            this.searchListener.o(facility);
        }
        B0(z ? this.originEditText : this.destinationEditText, facility.getName(), z ? this.fromWatcher : this.toWatcher);
        if (z) {
            this.originDisneyEditText.setEnabled(true);
        } else {
            this.destinationDisneyEditText.setEnabled(true);
        }
        C0(z ? this.originEditText : this.destinationEditText, true);
        D0(z ? this.originDisneyEditText : this.destinationDisneyEditText, 0);
    }

    private void K0(boolean z) {
        C0(this.originEditText, false);
        C0(this.destinationEditText, false);
        this.fromWatcher = new g(this.originEditText, true);
        this.toWatcher = new g(this.destinationEditText, false);
        this.originEditText.addTextChangedListener(this.fromWatcher);
        this.destinationEditText.addTextChangedListener(this.toWatcher);
        this.originEditText.setHint(this.glueTextUtil.c(getString(r90.i.cb_walt_disney_world_location_origin)));
        this.destinationEditText.setHint(this.glueTextUtil.c(getString(r90.i.cb_walt_disney_world_location_destination)));
        this.originDisneyEditText.showLabelWithAnimationOff();
        this.destinationDisneyEditText.showLabelWithAnimationOff();
        this.originDisneyEditText.showLabelOnClearButton();
        this.destinationDisneyEditText.showLabelOnClearButton();
        EditText editText = this.originEditText;
        editText.addTextChangedListener(new f(this.originDisneyEditText, editText, d.ORIGIN));
        EditText editText2 = this.destinationEditText;
        editText2.addTextChangedListener(new f(this.destinationDisneyEditText, editText2, d.DESTINATION));
        this.swapPoints.setOnClickListener(new a());
        this.originEditText.setOnFocusChangeListener(new b());
        this.destinationEditText.setOnFocusChangeListener(new c());
        if (!w0()) {
            B0(this.originEditText, this.searchListener.e0().getName(), this.fromWatcher);
        }
        if (!v0()) {
            B0(this.destinationEditText, this.searchListener.l().getName(), this.toWatcher);
        }
        if (z) {
            C0(this.originEditText, true);
            C0(this.destinationEditText, true);
        }
    }

    private void O0() {
        if (this.isMultipleLocations) {
            this.destinationEditText.setInputType(1);
            this.originDisneyEditText.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0() {
        String strB = com.disney.wdpro.wayfindingui.utils.p.b(this.originEditText);
        String strB2 = com.disney.wdpro.wayfindingui.utils.p.b(this.destinationEditText);
        if (strB.isEmpty() && strB2.isEmpty()) {
            return;
        }
        Facility facilityE0 = this.searchListener.e0();
        Facility facilityL = this.searchListener.l();
        B0(this.destinationEditText, strB, this.toWatcher);
        B0(this.originEditText, strB2, this.fromWatcher);
        this.searchListener.o(facilityE0);
        this.searchListener.x0(facilityL);
        C0(this.destinationEditText, !v0());
        C0(this.originEditText, !w0());
        D0(this.originDisneyEditText, w0() ? r90.i.cb_select_start : 0);
        D0(this.destinationDisneyEditText, v0() ? r90.i.cb_select_destination : 0);
        if (this.destinationEditText.hasFocus()) {
            this.originEditText.requestFocus();
            EditText editText = this.originEditText;
            editText.setSelection(editText.getText().length());
        } else if (this.originEditText.hasFocus()) {
            this.destinationEditText.requestFocus();
            EditText editText2 = this.destinationEditText;
            editText2.setSelection(editText2.getText().length());
        }
        if (!strB.isEmpty()) {
            this.originDisneyEditText.setClearButtonEnable(true);
        }
        if (strB2.isEmpty()) {
            return;
        }
        this.destinationDisneyEditText.setClearButtonEnable(true);
    }

    private boolean u0() {
        String strB = com.disney.wdpro.wayfindingui.utils.p.b(this.destinationEditText.hasFocus() ? this.destinationEditText : this.originEditText);
        return strB.isEmpty() || com.disney.wdpro.wayfindingui.utils.g.b(requireActivity(), strB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v0() {
        return this.searchListener.l() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w0() {
        return this.searchListener.e0() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(EditText editText) {
        String strB = com.disney.wdpro.wayfindingui.utils.p.b(editText);
        this.searchListener.V();
        if (this.glueTextUtil.c(getResources().getString(r90.i.cb_current_location)).equalsIgnoreCase(strB)) {
            return;
        }
        C0(editText, false);
        if (w0() || v0()) {
            if (strB.length() > 2) {
                this.searchListener.I0(strB);
            } else if (strB.isEmpty()) {
                this.searchListener.r0();
            } else {
                this.searchListener.u();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z0() {
        return com.disney.wdpro.wayfindingui.utils.g.a(requireActivity(), this.searchListener.e0(), this.glueTextUtil) || com.disney.wdpro.wayfindingui.utils.g.a(requireActivity(), this.searchListener.l(), this.glueTextUtil);
    }

    public void A0(Facility facility) {
        E0(facility, false);
    }

    public boolean F0(boolean z, boolean z2) {
        EditText editText = z ? this.originEditText : this.destinationEditText;
        if (!z2) {
            editText.requestFocus();
            return true;
        }
        if (com.disney.wdpro.wayfindingui.utils.p.b(editText).isEmpty()) {
            return false;
        }
        editText.requestFocus();
        return true;
    }

    public void G0(Facility facility) {
        E0(facility, true);
    }

    public void L0(Facility facility) {
        boolean zF0;
        boolean zIsFocused = this.originEditText.isFocused();
        com.disney.wdpro.wayfindingui.utils.a.f(((com.disney.wdpro.commons.f) this).analyticsHelper, zIsFocused, com.disney.wdpro.wayfindingui.utils.p.b(zIsFocused ? this.originEditText : this.destinationEditText), facility);
        if (zIsFocused) {
            G0(facility);
            zF0 = F0(true, true);
        } else {
            A0(facility);
            Q0(true);
            zF0 = F0(false, true);
        }
        if (zF0) {
            com.disney.wdpro.wayfindingui.utils.h.b(requireActivity(), true);
        }
        O0();
    }

    public void M0() {
        this.isMultipleLocations = true;
        Q0(false);
        this.destinationEditText.setInputType(1);
        this.destinationEditText.requestFocus();
        com.disney.wdpro.support.util.v.i(this.destinationEditText);
        C0(this.destinationEditText, false);
        D0(this.destinationDisneyEditText, 0);
    }

    public boolean P0() {
        return !z0() && u0();
    }

    public void Q0(boolean z) {
        this.originDisneyEditText.setVisibility(z ? 0 : 8);
        this.swapPoints.setVisibility(z ? 0 : 8);
        this.routePoints.setVisibility(z ? 0 : 8);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        this.searchListener = (e) context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            Facility serializable = bundle.getSerializable(SAVE_INSTANCE_DESTINATION_FACILITY);
            Facility serializable2 = bundle.getSerializable(SAVE_INSTANCE_ORIGIN_FACILITY);
            this.isMultipleLocations = bundle.getBoolean(IS_MULTIPLE_LOCATIONS, false);
            this.searchListener.o(serializable);
            this.searchListener.x0(serializable2);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.search_module, viewGroup, false);
        this.swapPoints = (ImageView) viewInflate.findViewById(r90.f.img_swappoints);
        this.routePoints = (ImageView) viewInflate.findViewById(r90.f.img_routepoints);
        this.originDisneyEditText = viewInflate.findViewById(r90.f.search_from);
        this.destinationDisneyEditText = viewInflate.findViewById(r90.f.search_to);
        this.originEditText = this.originDisneyEditText.getEditText();
        this.destinationEditText = this.destinationDisneyEditText.getEditText();
        this.originDisneyEditText.setLabel(this.glueTextUtil.c(getString(r90.i.cb_endeca_from)));
        this.destinationDisneyEditText.setLabel(this.glueTextUtil.c(getString(r90.i.cb_endeca_to)));
        this.swapPoints.setContentDescription(this.glueTextUtil.c(getString(r90.i.cb_accessibility_swap_fields)));
        K0(bundle != null);
        return viewInflate;
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (v0()) {
            bundle.putSerializable(SAVE_INSTANCE_DESTINATION_FACILITY, this.searchListener.l());
        }
        if (!w0()) {
            bundle.putSerializable(SAVE_INSTANCE_ORIGIN_FACILITY, this.searchListener.e0());
        }
        bundle.putBoolean(IS_MULTIPLE_LOCATIONS, this.isMultipleLocations);
        super.onSaveInstanceState(bundle);
    }

    public void t0() {
        this.originDisneyEditText.clearFocus();
        this.destinationEditText.clearFocus();
    }

    public void y0() {
        if (com.disney.wdpro.wayfindingui.utils.p.b(this.destinationEditText).isEmpty()) {
            return;
        }
        this.searchListener.d0();
    }
}
