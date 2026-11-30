package com.disney.wdpro.myplanrevamp.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.myplanrevamp.model.AddingMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.AllPlanListResponse;
import com.disney.wdpro.myplanrevamp.model.BaseResponse;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateResponse;
import com.disney.wdpro.myplanrevamp.model.CreateMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.EditPlanNameResponse;
import com.disney.wdpro.myplanrevamp.model.HistoryPlanDetailResponse;
import com.disney.wdpro.myplanrevamp.model.InterestedFacility;
import com.disney.wdpro.myplanrevamp.model.InterestedFacilityGroup;
import com.disney.wdpro.myplanrevamp.model.InterestedFacilityResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanCalendarResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanChangeDateResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanDetailResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanTicketListResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpcomingResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpsellResponse;
import com.disney.wdpro.myplanrevamp.model.RedeemInfo;
import com.disney.wdpro.myplanrevamp.model.TemplateDetailResponse;
import com.disney.wdpro.myplanrevamp.model.TemplateListResponse;
import com.disney.wdpro.myplanrevamp.model.UniQrcodeListResponse;
import com.disney.wdpro.myplanrevamp.model.body.AddingMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.CreateMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.MyPlanDetailRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.UniQrcodeListRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001:\u0016IJKLMNOPQRSTUVWXYZ[\\]^J\b\u0010\u0002\u001a\u00020\u0003H'J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'J\b\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'J>\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H'J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H'J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H'J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H'J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH'J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H'J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H'J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0011H'J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007H'J\u0010\u00101\u001a\u0002022\u0006\u0010\u0006\u001a\u00020\u0007H'J\b\u00103\u001a\u000204H'J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0007H'J\u0010\u00108\u001a\u0002092\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010:\u001a\u00020;2\u0006\u0010\u0006\u001a\u00020\u0007H'JP\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u001a\u0010?\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010@j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`A2\u001a\u0010B\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010@j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`AH'J\b\u0010C\u001a\u00020DH'J\u0010\u0010E\u001a\u00020F2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010G\u001a\u00020H2\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006_"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "", "getUpcomingPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanUpcomingEvent;", "getQueryPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanQueryEvent;", "planId", "", "planDate", "getCalendar", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCalendarEvent;", "getPlanTicketList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanTicketListEvent;", "postEditPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanEditPlanEvent;", "planVersion", "sortedItems", "", "deleteItems", "postPlanCheckIn", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCheckInEvent;", "cardId", "postPlanChangeDate", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanChangeDateEvent;", "newPlanDate", "callInterestedFacilityService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanInterestedFacilityEvent;", "dateStr", "callCreateMyPlanService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCreateEvent;", "createMyPlanBody", "Lcom/disney/wdpro/myplanrevamp/model/body/CreateMyPlanRequestBody;", "callAddingMyPlanService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AddingMyPlanEvent;", "addingMyPlanRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/AddingMyPlanRequestBody;", "callMyPlanDetailService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanDetailEvent;", "detailRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanDetailRequestBody;", "getUniQrcodeList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UniQrcodeListEvent;", "requestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/UniQrcodeListRequest;", "dynamicQrCodeInfoList", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "callEditPlanName", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$EditPlanNameEvent;", "newPlanName", "callDeletePlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeletePlanEvent;", "callTemplateListService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateListEvent;", "callTemplateDetailService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateDetailEvent;", "planTemplate", "getMyPlanUpsell", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UpsellEvent;", "closeUpsell", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CloseUpsellEvent;", "copyTemplate", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CopyTemplateEvent;", "startDate", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "getAllPlanList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AllPlanListEvent;", "getHistoryPlanDetail", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$HistoryPlanDetailEvent;", "deleteHistoryPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeleteHistoryPlanEvent;", "MyPlanUpcomingEvent", "MyPlanQueryEvent", "MyPlanCalendarEvent", "MyPlanTicketListEvent", "MyPlanEditPlanEvent", "MyPlanCheckInEvent", "MyPlanChangeDateEvent", "MyPlanInterestedFacilityEvent", "MyPlanCreateEvent", "AddingMyPlanEvent", "MyPlanDetailEvent", "UniQrcodeListEvent", "EditPlanNameEvent", "DeletePlanEvent", "TemplateListEvent", "TemplateDetailEvent", "UpsellEvent", "CloseUpsellEvent", "CopyTemplateEvent", "AllPlanListEvent", "HistoryPlanDetailEvent", "DeleteHistoryPlanEvent", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanViewAssemble {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AddingMyPlanEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/AddingMyPlanResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AddingMyPlanEvent extends ResponseEvent<AddingMyPlanResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AllPlanListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/AllPlanListResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AllPlanListEvent extends ResponseEvent<AllPlanListResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CloseUpsellEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Ljava/lang/Void;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CloseUpsellEvent extends ResponseEvent<Void> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CopyTemplateEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/CopyTemplateResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CopyTemplateEvent extends ResponseEvent<CopyTemplateResponse> {
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MyPlanEditPlanEvent postEditPlan$default(MyPlanViewAssemble myPlanViewAssemble, String str, String str2, String str3, List list, List list2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postEditPlan");
            }
            if ((i & 16) != 0) {
                list2 = CollectionsKt.emptyList();
            }
            return myPlanViewAssemble.postEditPlan(str, str2, str3, list, list2);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeleteHistoryPlanEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/BaseResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DeleteHistoryPlanEvent extends ResponseEvent<BaseResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeletePlanEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/BaseResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DeletePlanEvent extends ResponseEvent<BaseResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$EditPlanNameEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/EditPlanNameResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EditPlanNameEvent extends ResponseEvent<EditPlanNameResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$HistoryPlanDetailEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/HistoryPlanDetailResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HistoryPlanDetailEvent extends ResponseEvent<HistoryPlanDetailResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCalendarEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanCalendarResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanCalendarEvent extends ResponseEvent<MyPlanCalendarResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanChangeDateEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanChangeDateResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanChangeDateEvent extends ResponseEvent<MyPlanChangeDateResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCheckInEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanCheckInResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanCheckInEvent extends ResponseEvent<MyPlanCheckInResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCreateEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/CreateMyPlanResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanCreateEvent extends ResponseEvent<CreateMyPlanResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanDetailEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanDetailResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanDetailEvent extends ResponseEvent<MyPlanDetailResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanEditPlanEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanEditResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanEditPlanEvent extends ResponseEvent<MyPlanEditResponse> {
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanInterestedFacilityEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityResponse;", "<init>", "()V", "getGroups", "", "Lcom/disney/wdpro/myplanrevamp/model/InterestedFacilityGroup;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanInterestedFacilityEvent extends ResponseEvent<InterestedFacilityResponse> {
        public final List<InterestedFacilityGroup> getGroups() {
            if (isSuccess()) {
                InterestedFacilityResponse payload = getPayload();
                if ((payload != null ? payload.getData() : null) != null) {
                    InterestedFacilityResponse payload2 = getPayload();
                    Intrinsics.checkNotNull(payload2);
                    InterestedFacility data = payload2.getData();
                    Intrinsics.checkNotNull(data);
                    return data.getGroups();
                }
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanQueryEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpcomingResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanQueryEvent extends ResponseEvent<MyPlanUpcomingResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanTicketListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanTicketListResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanTicketListEvent extends ResponseEvent<MyPlanTicketListResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanUpcomingEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpcomingResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MyPlanUpcomingEvent extends ResponseEvent<MyPlanUpcomingResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateDetailEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/TemplateDetailResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TemplateDetailEvent extends ResponseEvent<TemplateDetailResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/TemplateListResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TemplateListEvent extends ResponseEvent<TemplateListResponse> {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UniQrcodeListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/UniQrcodeListResponse;", "<init>", "()V", "allQRCodeInfoList", "", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "getAllQRCodeInfoList", "()Ljava/util/List;", "setAllQRCodeInfoList", "(Ljava/util/List;)V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UniQrcodeListEvent extends ResponseEvent<UniQrcodeListResponse> {
        private List<RedeemInfo> allQRCodeInfoList;

        public final List<RedeemInfo> getAllQRCodeInfoList() {
            return this.allQRCodeInfoList;
        }

        public final void setAllQRCodeInfoList(List<RedeemInfo> list) {
            this.allQRCodeInfoList = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UpsellEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanUpsellResponse;", "<init>", "()V", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UpsellEvent extends ResponseEvent<MyPlanUpsellResponse> {
    }

    @UIEvent
    AddingMyPlanEvent callAddingMyPlanService(AddingMyPlanRequestBody addingMyPlanRequestBody);

    @UIEvent
    MyPlanCreateEvent callCreateMyPlanService(CreateMyPlanRequestBody createMyPlanBody);

    @UIEvent
    DeletePlanEvent callDeletePlan(String planId);

    @UIEvent
    EditPlanNameEvent callEditPlanName(String planId, String newPlanName);

    @UIEvent
    MyPlanInterestedFacilityEvent callInterestedFacilityService(String dateStr);

    @UIEvent
    MyPlanDetailEvent callMyPlanDetailService(MyPlanDetailRequestBody detailRequestBody);

    @UIEvent
    TemplateDetailEvent callTemplateDetailService(String planTemplate);

    @UIEvent
    TemplateListEvent callTemplateListService();

    @UIEvent
    CloseUpsellEvent closeUpsell(String planId);

    @UIEvent
    CopyTemplateEvent copyTemplate(String startDate, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems);

    @UIEvent
    DeleteHistoryPlanEvent deleteHistoryPlan(String planId);

    @UIEvent
    AllPlanListEvent getAllPlanList();

    @UIEvent
    MyPlanCalendarEvent getCalendar();

    @UIEvent
    HistoryPlanDetailEvent getHistoryPlanDetail(String planId);

    @UIEvent
    UpsellEvent getMyPlanUpsell(String planId);

    @UIEvent
    MyPlanTicketListEvent getPlanTicketList(String planId, String planDate);

    @UIEvent
    MyPlanQueryEvent getQueryPlan(String planId, String planDate);

    @UIEvent
    UniQrcodeListEvent getUniQrcodeList(UniQrcodeListRequest requestBody, List<RedeemInfo> dynamicQrCodeInfoList);

    @UIEvent
    MyPlanUpcomingEvent getUpcomingPlan();

    @UIEvent
    MyPlanEditPlanEvent postEditPlan(String planId, String planVersion, String planDate, List<String> sortedItems, List<String> deleteItems);

    @UIEvent
    MyPlanChangeDateEvent postPlanChangeDate(String planId, String newPlanDate);

    @UIEvent
    MyPlanCheckInEvent postPlanCheckIn(String planId, String planVersion, String planDate, String cardId);
}
