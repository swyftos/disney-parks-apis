package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends t {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType = iArr;
            try {
                iArr[Facility.FacilityDataType.DINING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.DINING_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SHOPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SPAS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.RECREATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.EVENTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.TOURS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    @Inject
    public m(Context context, com.disney.wdpro.commons.x xVar, o oVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, xVar, oVar);
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.business.t, com.disney.wdpro.facilityui.business.x
    public CharSequence a(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.getBaseFacilityDataType().ordinal()]) {
            case 1:
            case 2:
                return this.diningFacetStrategy.b(list);
            case 3:
            case 4:
            case 5:
            case 6:
                return q(xVar, gVar);
            case 7:
            case 8:
                String string = super.a(xVar, list, iVar, gVar).toString();
                CharSequence charSequenceM = m(xVar, gVar);
                if (charSequenceM.toString().isEmpty()) {
                    return "";
                }
                return string + ((Object) charSequenceM);
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence b(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return true;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence g(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.getBaseFacilityDataType().ordinal()]) {
            case 1:
            case 2:
                return this.diningFacetStrategy.a(list);
            case 3:
            case 4:
            case 5:
            case 6:
                return k(xVar, q(xVar, gVar), gVar);
            case 7:
            case 8:
                return k(xVar, m(xVar, gVar).toString(), gVar);
            default:
                return "";
        }
    }
}
