package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class k0 extends t {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType = iArr;
            try {
                iArr[Facility.FacilityDataType.SHOPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.RECREATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.SPAS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.EVENTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.HOTELS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.DINING.ordinal()] = 6;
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
    public k0(Context context, com.disney.wdpro.commons.x xVar, o oVar, com.disney.wdpro.commons.utils.l lVar) {
        super(context, xVar, oVar);
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (iVar == null) {
            return false;
        }
        String id = xVar.getId();
        WaitTimeInfo waitTimeInfoH = iVar.h(id);
        Schedule.ScheduleType scheduleTypeB = gVar.b(id);
        if (waitTimeInfoH == null || !waitTimeInfoH.isTimesGuide()) {
            return false;
        }
        return scheduleTypeB == null || scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS;
    }

    @Override // com.disney.wdpro.facilityui.business.t, com.disney.wdpro.facilityui.business.x
    public CharSequence e(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return q(xVar, gVar);
            case 6:
                return this.diningFacetStrategy.b(list);
            case 7:
            case 8:
                return m(xVar, gVar);
            default:
                return "";
        }
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence f(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return e(xVar, list, iVar, gVar);
    }
}
