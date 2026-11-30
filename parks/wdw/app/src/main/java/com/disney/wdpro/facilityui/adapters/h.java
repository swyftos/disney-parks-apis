package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.m2;
import gp.x;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class h extends e {
    protected y0 facilityConfig;
    protected boolean isFinder;
    private final bn.b navigator;
    private final boolean shouldDisplayCTAs;

    public h(Context context, u uVar, v vVar, y0 y0Var, boolean z, LiveConfigurations liveConfigurations, l lVar) {
        super(context, uVar, vVar, y0Var, liveConfigurations, lVar);
        this.isFinder = true;
        this.facilityConfig = y0Var;
        this.shouldDisplayCTAs = z;
        p0(0);
        if (context instanceof bn.b) {
            this.navigator = (bn.b) context;
            return;
        }
        throw new IllegalStateException("Activity must extends " + bn.b.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t0(PinBubbleCTAFacilityConfig pinBubbleCTAFacilityConfig, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            pinBubbleCTAFacilityConfig.g();
            this.navigator.navigate("", pinBubbleCTAFacilityConfig.e());
        }
        return true;
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    /* JADX INFO: renamed from: k0 */
    public void onBindViewHolder(f fVar, int i) {
        Map<String, List<Facility.FacilityDataType>> availabilityTypesMap;
        Map<String, String> mapStrings;
        super.onBindViewHolder(fVar, i);
        x xVar = g0().get(i);
        try {
            availabilityTypesMap = this.liveConfigurations.getFinderConfiguration().getConfig().getAvailabilityTypesMap();
            try {
                mapStrings = this.liveConfigurations.getFinderConfiguration().getStrings().getMapStrings();
            } catch (NullPointerException unused) {
                mapStrings = null;
            }
        } catch (NullPointerException unused2) {
            availabilityTypesMap = null;
        }
        if (fVar.waitTime.getVisibility() != 0 || mapStrings == null || availabilityTypesMap == null || !xVar.isFacilityTypeContains(availabilityTypesMap.get(FinderConfigurationModel.BASE_PARTY_KEY))) {
            d.r(fVar.partySize, null);
        } else {
            d.r(fVar.partySize, mapStrings.get(FinderConfigurationModel.BASE_PARTY_KEY));
        }
        final PinBubbleCTAFacilityConfig pinBubbleCTAFacilityConfigC = this.facilityConfig.c(xVar, this.isFinder, j0());
        if (pinBubbleCTAFacilityConfigC == null || !this.shouldDisplayCTAs) {
            fVar.buttonContainer.setVisibility(8);
            fVar.divider.setVisibility(8);
            fVar.hyperionButton.setVisibility(8);
        } else {
            fVar.buttonLabel.setText(pinBubbleCTAFacilityConfigC.getLabel());
            fVar.buttonLabel.setCompoundDrawablesWithIntrinsicBounds(pinBubbleCTAFacilityConfigC.getIcon(), (Drawable) null, (Drawable) null, (Drawable) null);
            fVar.buttonContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.adapters.g
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.a.t0(pinBubbleCTAFacilityConfigC, view, motionEvent);
                }
            });
            fVar.buttonContainer.setVisibility(0);
            fVar.hyperionButton.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    /* JADX INFO: renamed from: l0 */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(m2.cell_map_item, viewGroup, false));
    }
}
