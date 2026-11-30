package com.disney.wdpro.myplanrevamp.model;

import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u001bB)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "Ljava/io/Serializable;", "", "id", "", "title", "", "analyticsStateData", "analyticsActionData", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "()I", "getAnalyticsStateData", "getAnalyticsActionData", "ALL", MyPlanConstants.DSP, MyPlanConstants.DPA, MyPlanConstants.AAP, "Early_Entry", "TICKET_AND_PASSES", MyPlanConstants.HOTEL, "MAGIC_PASS", "COUPON", "DEFAULT", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum MyPlanType implements Serializable {
    ALL("all", R.string.my_plan_all_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_ALL, MyPlanAnalyticsConstants.ACTION_TAP_All),
    DSP("dsp", R.string.my_plan_dsp_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_FP_AND_DPA, MyPlanAnalyticsConstants.ACTION_TAP_FP_AND_DPA),
    DPA("dpa", R.string.my_plan_dpa_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_FP_AND_DPA, MyPlanAnalyticsConstants.ACTION_TAP_FP_AND_DPA),
    AAP("aap", R.string.my_plan_aap_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_FP_AND_DPA, MyPlanAnalyticsConstants.ACTION_TAP_FP_AND_DPA),
    Early_Entry("earlyEntry", R.string.my_plan_early_entry_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_EPEP, MyPlanAnalyticsConstants.ACTION_TAP_EPEP),
    TICKET_AND_PASSES("ticketAndPass", R.string.my_plan_ticket_and_passes_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_TICKETS_AND_PASSES, MyPlanAnalyticsConstants.ACTION_TAP_TICKET_AND_PASS),
    HOTEL("hotel", R.string.my_plan_hotel_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_HOTEL, MyPlanAnalyticsConstants.ACTION_TPA_HOTEL),
    MAGIC_PASS("magicPass", R.string.my_plan_magic_pass_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_MP, MyPlanAnalyticsConstants.ACTION_TAP_MP),
    COUPON("coupons", R.string.my_plan_coupon_title, MyPlanAnalyticsConstants.STATE_MY_PLANS_COUPON, MyPlanAnalyticsConstants.ACTION_TAP_COUPON),
    DEFAULT(MapController.DEFAULT_LAYER_TAG, 0, "default_tab", "default_tab");

    private final String analyticsActionData;
    private final String analyticsStateData;
    private final String id;
    private final int title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashMap<String, MyPlanType> LOOK_UP = Maps.newHashMap();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006RP\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/MyPlanType$Companion;", "", "<init>", "()V", "LOOK_UP", "Ljava/util/HashMap;", "", "kotlin.jvm.PlatformType", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanType;", "Ljava/util/HashMap;", "valueFor", "status", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyPlanType valueFor(String status) {
            return ((MyPlanType) MyPlanType.LOOK_UP.get(status)) != null ? (MyPlanType) MyPlanType.LOOK_UP.get(status) : MyPlanType.DEFAULT;
        }
    }

    static {
        Iterator it = EnumSet.allOf(MyPlanType.class).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MyPlanType myPlanType = (MyPlanType) it.next();
            Preconditions.checkState(LOOK_UP.put(myPlanType.id, myPlanType) == null, "MyPlanType needs to be unique", new Object[0]);
        }
    }

    MyPlanType(String str, int i, String str2, String str3) {
        this.id = str;
        this.title = i;
        this.analyticsStateData = str2;
        this.analyticsActionData = str3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getAnalyticsActionData() {
        return this.analyticsActionData;
    }

    public final String getAnalyticsStateData() {
        return this.analyticsStateData;
    }

    public final String getId() {
        return this.id;
    }

    public final int getTitle() {
        return this.title;
    }
}
