package com.disney.wdpro.facilityui.business;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.AdapterKeys;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.o2;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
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

    private String r(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        if (iVar == null) {
            return "";
        }
        String strK = iVar.k(xVar);
        return com.google.common.base.y.b(strK) ? "" : String.format(this.glueTextUtil.c(this.context.getString(o2.cb_finder_wait_times_text)), strK);
    }

    private boolean s(gp.x xVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (gVar == null) {
            return false;
        }
        Schedule.ScheduleType scheduleTypeB = gVar.b(xVar.getId());
        return scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING;
    }

    @Override // com.disney.wdpro.facilityui.business.t, com.disney.wdpro.facilityui.business.x
    public CharSequence a(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.getBaseFacilityDataType().ordinal()]) {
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
            case AdapterKeys.KEY_REVIEW_SERVICE_YOUR_WAY /* 9 */:
                String strQ = q(xVar, gVar);
                String string = super.a(xVar, list, iVar, gVar).toString();
                if (strQ.toString().isEmpty()) {
                    return "";
                }
                return string + ((Object) strQ);
        }
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence b(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        if (iVar == null) {
            return s(xVar, gVar);
        }
        if (!iVar.p()) {
            return true;
        }
        WaitTimeInfo waitTimeInfoJ = iVar.j(xVar);
        if (waitTimeInfoJ == null || waitTimeInfoJ.isComingSoon() || waitTimeInfoJ.isDown()) {
            return false;
        }
        return waitTimeInfoJ.isOperating() || waitTimeInfoJ.isDisplayable();
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence f(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        String strK = iVar.k(xVar);
        String strC = "";
        if (!com.google.common.base.y.b(strK)) {
            int i = a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.getBaseFacilityDataType().ordinal()];
            if (i == 1 || i == 2) {
                try {
                    strC = this.glueTextUtil.c(this.context.getString(o2.cb_finder_estimated_times_text));
                } catch (NullPointerException unused) {
                }
                strC = String.format(com.google.common.base.y.e(strC), strK);
            } else {
                strC = r(xVar, iVar);
            }
        }
        return new SpannableStringBuilder(v4.b.a(strC, 0));
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public CharSequence g(gp.x xVar, List<FacilityFacet> list, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar) {
        return xVar.getType() == Facility.FacilityDataType.DINING ? this.diningFacetStrategy.a(list) : a(xVar, list, iVar, gVar);
    }
}
