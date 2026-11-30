package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010E\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010F\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010J\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0011\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\u0011\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015HÆ\u0003J\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015HÆ\u0003Jì\u0001\u0010O\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00152\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\u0010HÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010(\u001a\u0004\b+\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\"\u00109\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00106\"\u0004\b<\u0010=¨\u0006V"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/Plan;", "Ljava/io/Serializable;", "id", "", "name", "planDate", "planDateText", "itemQuantityDescription", "editable", "", "onDay", "canDeletePlan", "canChangeDate", "serverTime", "planVersion", "ticketQuantity", "", "upsellRequestDelaySeconds", "commonConfiguration", "Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;", "planItems", "", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "premierItems", "Lcom/disney/wdpro/myplanrevamp/model/PremierItem;", "earlyEntryItems", "Lcom/disney/wdpro/myplanrevamp/model/EarlyEntryItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getName", "getPlanDate", "setPlanDate", "getPlanDateText", "getItemQuantityDescription", "getEditable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOnDay", "getCanDeletePlan", "getCanChangeDate", "getServerTime", "getPlanVersion", "setPlanVersion", "getTicketQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUpsellRequestDelaySeconds", "getCommonConfiguration", "()Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;", "getPlanItems", "()Ljava/util/List;", "getPremierItems", "getEarlyEntryItems", "facilityReminderList", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "getFacilityReminderList", "setFacilityReminderList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/myplanrevamp/model/Plan;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Plan implements Serializable {
    private final Boolean canChangeDate;
    private final Boolean canDeletePlan;
    private final CommonConfiguration commonConfiguration;
    private final List<EarlyEntryItem> earlyEntryItems;
    private final Boolean editable;
    private List<MyPlanReminderModel> facilityReminderList;
    private String id;
    private final String itemQuantityDescription;
    private final String name;
    private final Boolean onDay;
    private String planDate;
    private final String planDateText;
    private final List<PlanItem> planItems;
    private String planVersion;
    private final List<PremierItem> premierItems;
    private final String serverTime;
    private final Integer ticketQuantity;
    private final Integer upsellRequestDelaySeconds;

    public Plan() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public Plan(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str6, String str7, Integer num, Integer num2, CommonConfiguration commonConfiguration, List<PlanItem> list, List<PremierItem> list2, List<EarlyEntryItem> list3) {
        this.id = str;
        this.name = str2;
        this.planDate = str3;
        this.planDateText = str4;
        this.itemQuantityDescription = str5;
        this.editable = bool;
        this.onDay = bool2;
        this.canDeletePlan = bool3;
        this.canChangeDate = bool4;
        this.serverTime = str6;
        this.planVersion = str7;
        this.ticketQuantity = num;
        this.upsellRequestDelaySeconds = num2;
        this.commonConfiguration = commonConfiguration;
        this.planItems = list;
        this.premierItems = list2;
        this.earlyEntryItems = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Plan(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str6, String str7, Integer num, Integer num2, CommonConfiguration commonConfiguration, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num3 = 0;
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? Boolean.FALSE : bool, (i & 64) != 0 ? Boolean.FALSE : bool2, (i & 128) != 0 ? null : bool3, (i & 256) != 0 ? null : bool4, (i & 512) != 0 ? "" : str6, (i & 1024) == 0 ? str7 : "", (i & 2048) != 0 ? num3 : num, (i & 4096) == 0 ? num2 : 0, (i & 8192) == 0 ? commonConfiguration : null, (i & 16384) != 0 ? CollectionsKt.emptyList() : list, (i & 32768) != 0 ? CollectionsKt.emptyList() : list2, (i & 65536) != 0 ? CollectionsKt.emptyList() : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Plan copy$default(Plan plan, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str6, String str7, Integer num, Integer num2, CommonConfiguration commonConfiguration, List list, List list2, List list3, int i, Object obj) {
        List list4;
        List list5;
        String str8 = (i & 1) != 0 ? plan.id : str;
        String str9 = (i & 2) != 0 ? plan.name : str2;
        String str10 = (i & 4) != 0 ? plan.planDate : str3;
        String str11 = (i & 8) != 0 ? plan.planDateText : str4;
        String str12 = (i & 16) != 0 ? plan.itemQuantityDescription : str5;
        Boolean bool5 = (i & 32) != 0 ? plan.editable : bool;
        Boolean bool6 = (i & 64) != 0 ? plan.onDay : bool2;
        Boolean bool7 = (i & 128) != 0 ? plan.canDeletePlan : bool3;
        Boolean bool8 = (i & 256) != 0 ? plan.canChangeDate : bool4;
        String str13 = (i & 512) != 0 ? plan.serverTime : str6;
        String str14 = (i & 1024) != 0 ? plan.planVersion : str7;
        Integer num3 = (i & 2048) != 0 ? plan.ticketQuantity : num;
        Integer num4 = (i & 4096) != 0 ? plan.upsellRequestDelaySeconds : num2;
        CommonConfiguration commonConfiguration2 = (i & 8192) != 0 ? plan.commonConfiguration : commonConfiguration;
        String str15 = str8;
        List list6 = (i & 16384) != 0 ? plan.planItems : list;
        List list7 = (i & 32768) != 0 ? plan.premierItems : list2;
        if ((i & 65536) != 0) {
            list5 = list7;
            list4 = plan.earlyEntryItems;
        } else {
            list4 = list3;
            list5 = list7;
        }
        return plan.copy(str15, str9, str10, str11, str12, bool5, bool6, bool7, bool8, str13, str14, num3, num4, commonConfiguration2, list6, list5, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getServerTime() {
        return this.serverTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPlanVersion() {
        return this.planVersion;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getTicketQuantity() {
        return this.ticketQuantity;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getUpsellRequestDelaySeconds() {
        return this.upsellRequestDelaySeconds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CommonConfiguration getCommonConfiguration() {
        return this.commonConfiguration;
    }

    public final List<PlanItem> component15() {
        return this.planItems;
    }

    public final List<PremierItem> component16() {
        return this.premierItems;
    }

    public final List<EarlyEntryItem> component17() {
        return this.earlyEntryItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanDate() {
        return this.planDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlanDateText() {
        return this.planDateText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEditable() {
        return this.editable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getOnDay() {
        return this.onDay;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final Plan copy(String id, String name, String planDate, String planDateText, String itemQuantityDescription, Boolean editable, Boolean onDay, Boolean canDeletePlan, Boolean canChangeDate, String serverTime, String planVersion, Integer ticketQuantity, Integer upsellRequestDelaySeconds, CommonConfiguration commonConfiguration, List<PlanItem> planItems, List<PremierItem> premierItems, List<EarlyEntryItem> earlyEntryItems) {
        return new Plan(id, name, planDate, planDateText, itemQuantityDescription, editable, onDay, canDeletePlan, canChangeDate, serverTime, planVersion, ticketQuantity, upsellRequestDelaySeconds, commonConfiguration, planItems, premierItems, earlyEntryItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) other;
        return Intrinsics.areEqual(this.id, plan.id) && Intrinsics.areEqual(this.name, plan.name) && Intrinsics.areEqual(this.planDate, plan.planDate) && Intrinsics.areEqual(this.planDateText, plan.planDateText) && Intrinsics.areEqual(this.itemQuantityDescription, plan.itemQuantityDescription) && Intrinsics.areEqual(this.editable, plan.editable) && Intrinsics.areEqual(this.onDay, plan.onDay) && Intrinsics.areEqual(this.canDeletePlan, plan.canDeletePlan) && Intrinsics.areEqual(this.canChangeDate, plan.canChangeDate) && Intrinsics.areEqual(this.serverTime, plan.serverTime) && Intrinsics.areEqual(this.planVersion, plan.planVersion) && Intrinsics.areEqual(this.ticketQuantity, plan.ticketQuantity) && Intrinsics.areEqual(this.upsellRequestDelaySeconds, plan.upsellRequestDelaySeconds) && Intrinsics.areEqual(this.commonConfiguration, plan.commonConfiguration) && Intrinsics.areEqual(this.planItems, plan.planItems) && Intrinsics.areEqual(this.premierItems, plan.premierItems) && Intrinsics.areEqual(this.earlyEntryItems, plan.earlyEntryItems);
    }

    public final Boolean getCanChangeDate() {
        return this.canChangeDate;
    }

    public final Boolean getCanDeletePlan() {
        return this.canDeletePlan;
    }

    public final CommonConfiguration getCommonConfiguration() {
        return this.commonConfiguration;
    }

    public final List<EarlyEntryItem> getEarlyEntryItems() {
        return this.earlyEntryItems;
    }

    public final Boolean getEditable() {
        return this.editable;
    }

    public final List<MyPlanReminderModel> getFacilityReminderList() {
        return this.facilityReminderList;
    }

    public final String getId() {
        return this.id;
    }

    public final String getItemQuantityDescription() {
        return this.itemQuantityDescription;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getOnDay() {
        return this.onDay;
    }

    public final String getPlanDate() {
        return this.planDate;
    }

    public final String getPlanDateText() {
        return this.planDateText;
    }

    public final List<PlanItem> getPlanItems() {
        return this.planItems;
    }

    public final String getPlanVersion() {
        return this.planVersion;
    }

    public final List<PremierItem> getPremierItems() {
        return this.premierItems;
    }

    public final String getServerTime() {
        return this.serverTime;
    }

    public final Integer getTicketQuantity() {
        return this.ticketQuantity;
    }

    public final Integer getUpsellRequestDelaySeconds() {
        return this.upsellRequestDelaySeconds;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.planDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.planDateText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemQuantityDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.editable;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.onDay;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canDeletePlan;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.canChangeDate;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str6 = this.serverTime;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.planVersion;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.ticketQuantity;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.upsellRequestDelaySeconds;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CommonConfiguration commonConfiguration = this.commonConfiguration;
        int iHashCode14 = (iHashCode13 + (commonConfiguration == null ? 0 : commonConfiguration.hashCode())) * 31;
        List<PlanItem> list = this.planItems;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        List<PremierItem> list2 = this.premierItems;
        int iHashCode16 = (iHashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<EarlyEntryItem> list3 = this.earlyEntryItems;
        return iHashCode16 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setFacilityReminderList(List<MyPlanReminderModel> list) {
        this.facilityReminderList = list;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPlanDate(String str) {
        this.planDate = str;
    }

    public final void setPlanVersion(String str) {
        this.planVersion = str;
    }

    public String toString() {
        return "Plan(id=" + this.id + ", name=" + this.name + ", planDate=" + this.planDate + ", planDateText=" + this.planDateText + ", itemQuantityDescription=" + this.itemQuantityDescription + ", editable=" + this.editable + ", onDay=" + this.onDay + ", canDeletePlan=" + this.canDeletePlan + ", canChangeDate=" + this.canChangeDate + ", serverTime=" + this.serverTime + ", planVersion=" + this.planVersion + ", ticketQuantity=" + this.ticketQuantity + ", upsellRequestDelaySeconds=" + this.upsellRequestDelaySeconds + ", commonConfiguration=" + this.commonConfiguration + ", planItems=" + this.planItems + ", premierItems=" + this.premierItems + ", earlyEntryItems=" + this.earlyEntryItems + ")";
    }
}
