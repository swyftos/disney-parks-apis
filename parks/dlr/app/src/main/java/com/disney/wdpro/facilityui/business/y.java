package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class y extends t {
    private static final String EMPTY_STRING = "";
    private final y0 facilityConfig;
    private final LiveConfigurations liveConfigurations;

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
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.RECREATION_ACTIVITY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.TOURS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.EVENTS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Inject
    public y(Context context, com.disney.wdpro.commons.x xVar, o oVar, y0 y0Var, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        super(context, xVar, oVar);
        this.glueTextUtil = lVar;
        this.facilityConfig = y0Var;
        this.liveConfigurations = liveConfigurations;
    }

    private String r(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        if (iVar == null) {
            return "";
        }
        String strJ = iVar.j(xVar);
        return com.google.common.base.y.b(strJ) ? "" : String.format(this.glueTextUtil.c(this.context.getString(n2.cb_finder_wait_times_text)), strJ);
    }

    private boolean s(ro.x xVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (gVar == null) {
            return false;
        }
        Schedule.ScheduleType scheduleTypeB = gVar.b(xVar.getId());
        return scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence b(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        String strJ = iVar.j(xVar);
        String strC = "";
        if (!com.google.common.base.y.b(strJ)) {
            int i = a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.d0().ordinal()];
            if (i == 1 || i == 2) {
                try {
                    strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_estimated_times_text));
                } catch (NullPointerException unused) {
                }
                strC = String.format(com.google.common.base.y.e(strC), strJ);
            } else {
                strC = r(xVar, iVar);
            }
        }
        return new SpannableStringBuilder(v4.b.a(strC, 0));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence c(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(ro.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (iVar == null) {
            return s(xVar, gVar);
        }
        if (!iVar.n()) {
            return true;
        }
        WaitTimeInfo waitTimeInfoI = iVar.i(xVar);
        if (waitTimeInfoI == null || waitTimeInfoI.isComingSoon() || waitTimeInfoI.isDown()) {
            return false;
        }
        return waitTimeInfoI.isOperating() || waitTimeInfoI.isDisplayable();
    }

    @Override // com.disney.wdpro.facilityui.business.t, com.disney.wdpro.facilityui.business.x
    public CharSequence e(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.d0().ordinal()]) {
            case 1:
                return this.diningFacetStrategy.b(list);
            case 2:
            default:
                return "";
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return q(xVar, gVar);
            case 9:
                String strQ = q(xVar, gVar);
                String string = super.e(xVar, list, iVar, gVar).toString();
                if (strQ.toString().isEmpty()) {
                    return "";
                }
                return string + ((Object) strQ);
        }
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence f(ro.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return xVar.getType() == Facility.FacilityDataType.DINING ? this.diningFacetStrategy.a(list) : e(xVar, list, iVar, gVar);
    }
}
