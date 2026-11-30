package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.l2;
import java.util.List;
import java.util.Map;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class h extends e {
    protected y0 facilityConfig;
    protected boolean isFinder;
    private final im.b navigator;
    private final boolean shouldDisplayCTAs;

    public h(Context context, u uVar, v vVar, y0 y0Var, boolean z, LiveConfigurations liveConfigurations, l lVar) {
        super(context, uVar, vVar, y0Var, liveConfigurations, lVar);
        this.isFinder = true;
        this.facilityConfig = y0Var;
        this.shouldDisplayCTAs = z;
        W(0);
        if (context instanceof im.b) {
            this.navigator = (im.b) context;
            return;
        }
        throw new IllegalStateException("Activity must extends " + im.b.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a0(PinBubbleCTAFacilityConfig pinBubbleCTAFacilityConfig, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            pinBubbleCTAFacilityConfig.g();
            this.navigator.navigate("", pinBubbleCTAFacilityConfig.e());
        }
        return true;
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    /* JADX INFO: renamed from: R */
    public void onBindViewHolder(f fVar, int i) {
        Map availabilityTypesMap;
        Map mapStrings;
        super.onBindViewHolder(fVar, i);
        x xVar = N().get(i);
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
        if (fVar.waitTime.getVisibility() != 0 || mapStrings == null || availabilityTypesMap == null || !xVar.H1((List) availabilityTypesMap.get("baseParty"))) {
            d.r(fVar.partySize, null);
        } else {
            d.r(fVar.partySize, (CharSequence) mapStrings.get("baseParty"));
        }
        final PinBubbleCTAFacilityConfig pinBubbleCTA = this.facilityConfig.getPinBubbleCTA(xVar, this.isFinder, Q());
        if (pinBubbleCTA == null || !this.shouldDisplayCTAs) {
            fVar.buttonContainer.setVisibility(8);
            fVar.divider.setVisibility(8);
            fVar.hyperionButton.setVisibility(8);
        } else {
            fVar.buttonLabel.setText(pinBubbleCTA.getLabel());
            fVar.buttonLabel.setCompoundDrawablesWithIntrinsicBounds(pinBubbleCTA.getIcon(), (Drawable) null, (Drawable) null, (Drawable) null);
            fVar.buttonContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.adapters.g
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.a.a0(pinBubbleCTA, view, motionEvent);
                }
            });
            fVar.buttonContainer.setVisibility(0);
            fVar.hyperionButton.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.facilityui.adapters.e
    /* JADX INFO: renamed from: S */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_map_item, viewGroup, false));
    }
}
