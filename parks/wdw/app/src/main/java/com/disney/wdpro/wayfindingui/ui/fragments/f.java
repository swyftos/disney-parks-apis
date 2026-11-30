package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Collections;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes30.dex */
public class f extends com.disney.wdpro.commons.f {
    private View currentStepContainer;
    private TextView currentStepDestination;
    private TextView currentStepDestinationInstructions;
    private TextView currentStepIcon;
    private TextView currentStepInstruction;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private VistaRadialLoader loadingSpinner;
    private a mapFooterListener;
    private View reroutingView;

    public interface a {
        void Y();
    }

    public static f k0() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.mapFooterListener.Y();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void j0() {
        this.loadingSpinner.stop();
        this.reroutingView.setVisibility(8);
        this.currentStepContainer.setVisibility(0);
    }

    public void l0() {
        this.reroutingView.setVisibility(0);
        this.currentStepContainer.setVisibility(8);
        this.loadingSpinner.u();
    }

    public void m0(com.disney.wdpro.wayfinding.model.e eVar, boolean z) {
        com.disney.wdpro.wayfindingui.dataModels.b bVar;
        if (eVar.g().contains(this.glueTextUtil.c(getResources().getString(r90.i.cb_destination_check)))) {
            bVar = new com.disney.wdpro.wayfindingui.dataModels.b(eVar.h(), eVar.i(), eVar.g(), eVar.c(), com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(eVar.n().toString()), this.glueTextUtil.c(getResources().getString(r90.i.cb_destination_check)), this.glueTextUtil.c(getResources().getString(r90.i.cb_to_arrive_string)), getContext(), this.glueTextUtil);
        } else {
            Context context = getContext();
            Objects.requireNonNull(context);
            bVar = new com.disney.wdpro.wayfindingui.dataModels.b(eVar, context, this.glueTextUtil);
        }
        bVar.q(eVar.j());
        this.currentStepInstruction.setText(bVar.e());
        this.currentStepDestination.setText(bVar.f());
        if (bVar.d().isEmpty()) {
            this.currentStepDestinationInstructions.setVisibility(8);
        } else {
            this.currentStepDestinationInstructions.setText(bVar.d());
            this.currentStepDestinationInstructions.setVisibility(0);
        }
        if (!bVar.p()) {
            this.currentStepIcon.setText(bVar.k().getIconResource());
            return;
        }
        TextView textView = this.currentStepIcon;
        Context context2 = getContext();
        Objects.requireNonNull(context2);
        textView.setTextColor(androidx.core.content.a.getColor(context2, r90.c.dark_blue));
        if (bVar.l() == null || z) {
            this.currentStepIcon.setText(r90.i.icon_walking);
        } else {
            this.currentStepIcon.setText(bVar.l().getIconResource());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.mapFooterListener = (a) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement OnMapFooterListener");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.fragment_map_footer, viewGroup, false);
        this.reroutingView = viewInflate.findViewById(r90.f.rerouting_message_layout);
        this.currentStepContainer = viewInflate.findViewById(r90.f.step_info_container);
        this.currentStepDestination = (TextView) viewInflate.findViewById(r90.f.step_text);
        this.currentStepIcon = (TextView) viewInflate.findViewById(r90.f.step_icon);
        this.currentStepInstruction = (TextView) viewInflate.findViewById(r90.f.step_instruction);
        this.currentStepDestinationInstructions = (TextView) viewInflate.findViewById(r90.f.step_passBy);
        this.currentStepContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        this.loadingSpinner = viewInflate.findViewById(r90.f.rerouting_message_loader);
        this.loadingSpinner.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(this.glueTextUtil.c(getString(r90.i.cb_updating_route)), (String) null, (Integer) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("MapFooter", f.class.getCanonicalName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.PARTIAL, Collections.EMPTY_MAP));
        return viewInflate;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader = this.loadingSpinner;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        super.onDestroyView();
    }
}
