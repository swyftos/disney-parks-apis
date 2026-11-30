package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.o2;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001a\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/facilityui/business/a0;", "Lcom/disney/wdpro/facilityui/business/x;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lgp/x;", "finderItem", "", "statusString", "", "i", "(Lgp/x;Ljava/lang/String;)Ljava/lang/CharSequence;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/g;", "schedules", "a", "(Lgp/x;Ljava/util/List;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Ljava/lang/CharSequence;", "b", "(Lgp/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Ljava/lang/CharSequence;", "g", "", "d", "(Lgp/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)Z", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "h", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 implements x {

    @NotNull
    private final Context context;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            try {
                iArr[Facility.FacilityDataType.DINING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityDataType.DINING_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a0(@NotNull Context context, @NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.context = context;
        this.liveConfigurations = liveConfigurations;
    }

    private final CharSequence i(gp.x finderItem, String statusString) {
        Facility.FacilityDataType type = finderItem != null ? finderItem.getType() : null;
        int i = type == null ? -1 : a.$EnumSwitchMapping$0[type.ordinal()];
        if (i != 1 && i != 2) {
            com.disney.wdpro.commons.utils.l lVarH = h();
            String string = this.context.getResources().getString(o2.cb_common_parking_at_capacity);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            statusString = lVarH.c(string);
        }
        CharSequence charSequenceB = com.disney.wdpro.facilityui.adapters.d.b(statusString, androidx.core.content.a.getColor(this.context, g2.text_orange));
        Intrinsics.checkNotNullExpressionValue(charSequenceB, "colorStringWith(...)");
        return charSequenceB;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence a(@Nullable gp.x finderItem, @Nullable List<FacilityFacet> facets, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        String strB;
        FinderConfigurationModel.FinderStrings strings;
        Map<String, String> detailStrings;
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strB = com.disney.wdpro.commons.utils.u.b(detailStrings, FinderConfigurationModel.CAPACITY_WALK_UP_KEY)) == null) {
            strB = "";
        }
        return i(finderItem, strB);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence b(@Nullable gp.x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        String strB;
        FinderConfigurationModel.FinderStrings strings;
        Map<String, String> detailStrings;
        FinderConfigurationModel finderConfiguration = this.liveConfigurations.getFinderConfiguration();
        if (finderConfiguration == null || (strings = finderConfiguration.getStrings()) == null || (detailStrings = strings.getDetailStrings()) == null || (strB = com.disney.wdpro.commons.utils.u.b(detailStrings, FinderConfigurationModel.CAPACITY_WALK_UP_KEY)) == null) {
            strB = "";
        }
        return i(finderItem, strB);
    }

    @Override // com.disney.wdpro.facilityui.business.x
    public boolean d(@NotNull gp.x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (waitTimes == null) {
            return false;
        }
        WaitTimeInfo waitTimeInfoI = waitTimes.i(finderItem.getId());
        Boolean boolValueOf = waitTimeInfoI != null ? Boolean.valueOf(waitTimeInfoI.isParkingLotAtCapacity()) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.disney.wdpro.facilityui.business.x
    @NotNull
    public CharSequence g(@Nullable gp.x finderItem, @Nullable List<FacilityFacet> facets, @Nullable com.disney.wdpro.facilityui.event.i waitTimes, @Nullable com.disney.wdpro.facilityui.event.g schedules) {
        return a(finderItem, facets, waitTimes, schedules);
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l h() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }
}
