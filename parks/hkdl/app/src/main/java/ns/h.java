package ns;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import au.x;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.fragments.PinBubbleCTAFacilityConfig;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;
import java.util.Map;
import ls.l2;
import qs.u;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h extends e {
    protected y0 facilityConfig;
    protected boolean isFinder;
    private final vo.b navigator;
    private final boolean shouldDisplayCTAs;

    /* JADX WARN: Multi-variable type inference failed */
    public h(Context context, u uVar, v vVar, y0 y0Var, boolean z, LiveConfigurations liveConfigurations, l lVar) {
        super(context, uVar, vVar, y0Var, liveConfigurations, lVar);
        this.isFinder = true;
        this.facilityConfig = y0Var;
        this.shouldDisplayCTAs = z;
        W(0);
        if (context instanceof vo.b) {
            this.navigator = (vo.b) context;
            return;
        }
        throw new IllegalStateException("Activity must extends " + vo.b.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a0(PinBubbleCTAFacilityConfig pinBubbleCTAFacilityConfig, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            pinBubbleCTAFacilityConfig.g();
            this.navigator.navigate("", pinBubbleCTAFacilityConfig.e());
        }
        return true;
    }

    @Override // ns.e
    /* JADX INFO: renamed from: R */
    public void onBindViewHolder(f fVar, int i) {
        Map<String, List<Facility.FacilityDataType>> availabilityTypesMap;
        Map<String, String> mapStrings;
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
        if (fVar.waitTime.getVisibility() != 0 || mapStrings == null || availabilityTypesMap == null || !xVar.N1(availabilityTypesMap.get(FinderConfigurationModel.BASE_PARTY_KEY))) {
            d.r(fVar.partySize, null);
        } else {
            d.r(fVar.partySize, mapStrings.get(FinderConfigurationModel.BASE_PARTY_KEY));
        }
        final PinBubbleCTAFacilityConfig pinBubbleCTAFacilityConfigF = this.facilityConfig.f(xVar, this.isFinder, Q());
        if (pinBubbleCTAFacilityConfigF == null || !this.shouldDisplayCTAs) {
            fVar.buttonContainer.setVisibility(8);
            fVar.divider.setVisibility(8);
            fVar.hyperionButton.setVisibility(8);
        } else {
            fVar.buttonLabel.setText(pinBubbleCTAFacilityConfigF.getLabel());
            fVar.buttonLabel.setCompoundDrawablesWithIntrinsicBounds(pinBubbleCTAFacilityConfigF.getIcon(), (Drawable) null, (Drawable) null, (Drawable) null);
            fVar.buttonContainer.setOnTouchListener(new View.OnTouchListener() { // from class: ns.g
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.a.a0(pinBubbleCTAFacilityConfigF, view, motionEvent);
                }
            });
            fVar.buttonContainer.setVisibility(0);
            fVar.hyperionButton.setVisibility(0);
        }
    }

    @Override // ns.e
    /* JADX INFO: renamed from: S */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(l2.cell_map_item, viewGroup, false));
    }
}
