package qs;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.List;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class y extends t {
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
    public y(Context context, com.disney.wdpro.commons.x xVar, o oVar, y0 y0Var, LiveConfigurations liveConfigurations, bp.l lVar) {
        super(context, xVar, oVar);
        this.glueTextUtil = lVar;
        this.facilityConfig = y0Var;
        this.liveConfigurations = liveConfigurations;
    }

    private String r(au.x xVar, ws.i iVar) {
        if (iVar == null) {
            return "";
        }
        String strJ = iVar.j(xVar);
        return com.google.common.base.v.b(strJ) ? "" : String.format(this.glueTextUtil.c(this.context.getString(n2.cb_finder_wait_times_text)), strJ);
    }

    private boolean s(au.x xVar, ws.g gVar) {
        if (gVar == null) {
            return false;
        }
        Schedule.ScheduleType scheduleTypeB = gVar.b(xVar.getId());
        return scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING;
    }

    @Override // qs.x
    public CharSequence a(au.x xVar, ws.i iVar) {
        String strJ = iVar.j(xVar);
        String strC = "";
        if (!com.google.common.base.v.b(strJ)) {
            int i = a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.y0().ordinal()];
            if (i == 1 || i == 2) {
                try {
                    strC = this.glueTextUtil.c(this.context.getString(n2.cb_finder_estimated_times_text));
                } catch (NullPointerException unused) {
                }
                strC = String.format(com.google.common.base.v.e(strC), strJ);
            } else {
                strC = r(xVar, iVar);
            }
        }
        return new SpannableStringBuilder(r4.b.a(strC, 0));
    }

    @Override // qs.t, qs.x
    public CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        switch (a.$SwitchMap$com$disney$wdpro$facility$model$Facility$FacilityDataType[xVar.y0().ordinal()]) {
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
                String string = super.b(xVar, list, iVar, gVar).toString();
                if (strQ.toString().isEmpty()) {
                    return "";
                }
                return string + ((Object) strQ);
        }
    }

    @Override // qs.x
    public CharSequence c(au.x xVar, ws.i iVar, ws.g gVar) {
        return "";
    }

    @Override // qs.x
    public CharSequence d(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar) {
        return xVar.getType() == Facility.FacilityDataType.DINING ? this.diningFacetStrategy.a(list) : b(xVar, list, iVar, gVar);
    }

    @Override // qs.x
    public boolean e(au.x xVar, ws.i iVar, ws.g gVar) {
        if (iVar == null) {
            return s(xVar, gVar);
        }
        if (!iVar.m()) {
            return true;
        }
        WaitTimeInfo waitTimeInfoI = iVar.i(xVar);
        if (waitTimeInfoI == null || waitTimeInfoI.isComingSoon() || waitTimeInfoI.isDown()) {
            return false;
        }
        return waitTimeInfoI.isOperating() || waitTimeInfoI.isDisplayable();
    }
}
