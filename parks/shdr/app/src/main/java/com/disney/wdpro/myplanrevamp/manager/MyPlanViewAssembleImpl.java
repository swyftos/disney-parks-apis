package com.disney.wdpro.myplanrevamp.manager;

import android.content.Context;
import com.disney.wdpro.commons.environment.BaseEnvironment;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.myplanrevamp.model.AddingMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.AllPlanListResponse;
import com.disney.wdpro.myplanrevamp.model.BaseResponse;
import com.disney.wdpro.myplanrevamp.model.CloseUpsellRequestBody;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateRequestBody;
import com.disney.wdpro.myplanrevamp.model.CopyTemplateResponse;
import com.disney.wdpro.myplanrevamp.model.CreateMyPlanResponse;
import com.disney.wdpro.myplanrevamp.model.EditPlanNameResponse;
import com.disney.wdpro.myplanrevamp.model.HistoryPlanDetailResponse;
import com.disney.wdpro.myplanrevamp.model.InterestedFacilityResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanCalendarResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanChangeDateRequestBody;
import com.disney.wdpro.myplanrevamp.model.MyPlanChangeDateResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInRequestBody;
import com.disney.wdpro.myplanrevamp.model.MyPlanCheckInResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanDetailResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditRequestBody;
import com.disney.wdpro.myplanrevamp.model.MyPlanEditResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanTicketListResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpcomingResponse;
import com.disney.wdpro.myplanrevamp.model.MyPlanUpsellResponse;
import com.disney.wdpro.myplanrevamp.model.RedeemInfo;
import com.disney.wdpro.myplanrevamp.model.TemplateDetailResponse;
import com.disney.wdpro.myplanrevamp.model.TemplateListResponse;
import com.disney.wdpro.myplanrevamp.model.UniQrcodeListResponse;
import com.disney.wdpro.myplanrevamp.model.body.AddingMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.Addition;
import com.disney.wdpro.myplanrevamp.model.body.CreateMyPlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.CreatePlanGroupBody;
import com.disney.wdpro.myplanrevamp.model.body.DeletePlanRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.EditPlanNameRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.MyPlanDetailRequestBody;
import com.disney.wdpro.myplanrevamp.model.body.UniQrcodeListRequest;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GeneralSetting;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.interceptors.SHDRAliyunTigerTallyRequestInterceptor;
import com.disney.wdpro.support.interceptors.SHDRDataAbusePreventionInterceptor;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0016J\b\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020/2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0016J<\u00100\u001a\u0002012\u0006\u0010*\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\r042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\r04H\u0016J(\u00106\u001a\u0002072\u0006\u0010*\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0016J\u0018\u00109\u001a\u00020:2\u0006\u0010*\u001a\u00020\r2\u0006\u0010;\u001a\u00020\rH\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\rH\u0016J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0016J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0016J\u001e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020P04H\u0016J\u0018\u0010Q\u001a\u00020R2\u0006\u0010*\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0016J\u0010\u0010T\u001a\u00020U2\u0006\u0010*\u001a\u00020\rH\u0016J\b\u0010V\u001a\u00020WH\u0016J\u0010\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\rH\u0016J\u0010\u0010[\u001a\u00020\\2\u0006\u0010*\u001a\u00020\rH\u0016J\u0010\u0010]\u001a\u00020^2\u0006\u0010*\u001a\u00020\rH\u0016JP\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u001a\u0010b\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010cj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`d2\u001a\u0010e\u001a\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010cj\n\u0012\u0004\u0012\u00020\r\u0018\u0001`dH\u0016J\b\u0010f\u001a\u00020gH\u0016J\u0010\u0010h\u001a\u00020i2\u0006\u0010*\u001a\u00020\rH\u0016J\u0010\u0010j\u001a\u00020k2\u0006\u0010*\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssembleImpl;", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/commons/environment/BaseEnvironment;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/commons/environment/BaseEnvironment;Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "upcomingPlanPath", "", "queryPlanPath", "editPlanPath", "checkInPlanPath", "calendarPath", "ticketListPath", "myPlanDetailPath", "interestedFacilityPath", "myPlanCreatePath", "myPlanChangeDatePath", "myPlanAddingPath", "uniQrCoderPath", "editPlanNamePath", "deletePlanPath", "templateListPath", "templateDetailPath", "upsellPath", "closeUpsellPath", "copyTemplatePath", "allPlanListPath", "historyPlanDetailPath", "deleteHistoryPlanPath", "PLAN_ID", "PLAN_DATE", "PLAN_TEMPLATE", "getUpcomingPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanUpcomingEvent;", "getQueryPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanQueryEvent;", "planId", "planDate", "getCalendar", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCalendarEvent;", "getPlanTicketList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanTicketListEvent;", "postEditPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanEditPlanEvent;", "planVersion", "sortedItems", "", "deleteItems", "postPlanCheckIn", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCheckInEvent;", "cardId", "postPlanChangeDate", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanChangeDateEvent;", "newPlanDate", "callInterestedFacilityService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanInterestedFacilityEvent;", "dateStr", "callCreateMyPlanService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanCreateEvent;", "createMyPlanBody", "Lcom/disney/wdpro/myplanrevamp/model/body/CreateMyPlanRequestBody;", "callAddingMyPlanService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AddingMyPlanEvent;", "addingMyPlanRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/AddingMyPlanRequestBody;", "callMyPlanDetailService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$MyPlanDetailEvent;", "detailRequestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/MyPlanDetailRequestBody;", "getUniQrcodeList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UniQrcodeListEvent;", "requestBody", "Lcom/disney/wdpro/myplanrevamp/model/body/UniQrcodeListRequest;", "allQRCodeInfoList", "Lcom/disney/wdpro/myplanrevamp/model/RedeemInfo;", "callEditPlanName", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$EditPlanNameEvent;", "newPlanName", "callDeletePlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeletePlanEvent;", "callTemplateListService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateListEvent;", "callTemplateDetailService", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateDetailEvent;", "planTemplate", "getMyPlanUpsell", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$UpsellEvent;", "closeUpsell", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CloseUpsellEvent;", "copyTemplate", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$CopyTemplateEvent;", "startDate", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "getAllPlanList", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AllPlanListEvent;", "getHistoryPlanDetail", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$HistoryPlanDetailEvent;", "deleteHistoryPlan", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$DeleteHistoryPlanEvent;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanViewAssembleImpl implements MyPlanViewAssemble {
    private final String PLAN_DATE;
    private final String PLAN_ID;
    private final String PLAN_TEMPLATE;
    private final ACPUtils acpUtils;
    private final String allPlanListPath;
    private final String calendarPath;
    private final String checkInPlanPath;
    private final String closeUpsellPath;
    private final Context context;
    private final String copyTemplatePath;
    private final String deleteHistoryPlanPath;
    private final String deletePlanPath;
    private final String editPlanNamePath;
    private final String editPlanPath;
    private final BaseEnvironment environment;
    private final String historyPlanDetailPath;
    private final OAuthApiClient httpApiClient;
    private final String interestedFacilityPath;
    private final String myPlanAddingPath;
    private final String myPlanChangeDatePath;
    private final String myPlanCreatePath;
    private final String myPlanDetailPath;
    private final String queryPlanPath;
    private final String templateDetailPath;
    private final String templateListPath;
    private final String ticketListPath;
    private final String uniQrCoderPath;
    private final String upcomingPlanPath;
    private final String upsellPath;

    @Inject
    public MyPlanViewAssembleImpl(OAuthApiClient httpApiClient, BaseEnvironment environment, Context context, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.httpApiClient = httpApiClient;
        this.environment = environment;
        this.context = context;
        this.acpUtils = acpUtils;
        this.upcomingPlanPath = "/myplan-vas/upcoming-plan";
        this.queryPlanPath = "/myplan-vas/plan-query";
        this.editPlanPath = "/myplan-service/plan-edit";
        this.checkInPlanPath = "/myplan-service/plan-check-in";
        this.calendarPath = "/myplan-vas/calendar";
        this.ticketListPath = SHDRDataAbusePreventionInterceptor.VERIFY_SIGNATURE_TICKET_LIST_PATH;
        this.myPlanDetailPath = "/myplan-vas/plan-detail";
        this.interestedFacilityPath = "/resource-assembler-platform/api/v1/assemble/group/list";
        this.myPlanCreatePath = "/myplan-service/plan-create";
        this.myPlanChangeDatePath = "/myplan-service/plan-change-date";
        this.myPlanAddingPath = "/myplan-service/plan-adding-list";
        this.uniQrCoderPath = "/uniqr-core-service/uniqr-code/batch/generation";
        this.editPlanNamePath = "/myplan-service/plan-rename";
        this.deletePlanPath = "/myplan-service/plan-delete";
        this.templateListPath = "/app-admin-service/api/myplan/v1/template-list";
        this.templateDetailPath = "/app-admin-service/api/myplan/v1/template-detail";
        this.upsellPath = "/myplan-vas/plan-upsell";
        this.closeUpsellPath = "/myplan-service/upsell-close";
        this.copyTemplatePath = "/myplan-service/plan-copy-template";
        this.allPlanListPath = "/myplan-vas/all-plan-list";
        this.historyPlanDetailPath = "/myplan-vas/history-plan-detail";
        this.deleteHistoryPlanPath = "/myplan-service/history-plan-delete";
        this.PLAN_ID = "planId";
        this.PLAN_DATE = "planDate";
        this.PLAN_TEMPLATE = "planTemplate";
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.AddingMyPlanEvent callAddingMyPlanService(AddingMyPlanRequestBody addingMyPlanRequestBody) {
        Intrinsics.checkNotNullParameter(addingMyPlanRequestBody, "addingMyPlanRequestBody");
        MyPlanViewAssemble.AddingMyPlanEvent addingMyPlanEvent = new MyPlanViewAssemble.AddingMyPlanEvent();
        try {
            addingMyPlanEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.myPlanAddingPath, AddingMyPlanResponse.class).withGuestAuthentication().withBody(addingMyPlanRequestBody).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return addingMyPlanEvent;
        } catch (Exception e) {
            addingMyPlanEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return addingMyPlanEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanCreateEvent callCreateMyPlanService(CreateMyPlanRequestBody createMyPlanBody) {
        Intrinsics.checkNotNullParameter(createMyPlanBody, "createMyPlanBody");
        MyPlanViewAssemble.MyPlanCreateEvent myPlanCreateEvent = new MyPlanViewAssemble.MyPlanCreateEvent();
        try {
            myPlanCreateEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.myPlanCreatePath, CreateMyPlanResponse.class).withGuestAuthentication().withBody(createMyPlanBody).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return myPlanCreateEvent;
        } catch (Exception e) {
            myPlanCreateEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanCreateEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.DeletePlanEvent callDeletePlan(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.DeletePlanEvent deletePlanEvent = new MyPlanViewAssemble.DeletePlanEvent();
        try {
            deletePlanEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.deletePlanPath, BaseResponse.class).withGuestAuthentication().withBody(new DeletePlanRequestBody(planId)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return deletePlanEvent;
        } catch (Exception e) {
            deletePlanEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return deletePlanEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.EditPlanNameEvent callEditPlanName(String planId, String newPlanName) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanName, "newPlanName");
        MyPlanViewAssemble.EditPlanNameEvent editPlanNameEvent = new MyPlanViewAssemble.EditPlanNameEvent();
        try {
            editPlanNameEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.editPlanNamePath, EditPlanNameResponse.class).withGuestAuthentication().withBody(new EditPlanNameRequestBody(planId, newPlanName)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return editPlanNameEvent;
        } catch (Exception e) {
            editPlanNameEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return editPlanNameEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanInterestedFacilityEvent callInterestedFacilityService(String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        MyPlanViewAssemble.MyPlanInterestedFacilityEvent myPlanInterestedFacilityEvent = new MyPlanViewAssemble.MyPlanInterestedFacilityEvent();
        try {
            myPlanInterestedFacilityEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.interestedFacilityPath, InterestedFacilityResponse.class).withPublicAuthentication().withHeader("client", "APP").withHeader("businessType", "MYPLAN").withBody(new CreatePlanGroupBody("0", "", new Addition(dateStr))).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return myPlanInterestedFacilityEvent;
        } catch (Exception e) {
            myPlanInterestedFacilityEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanInterestedFacilityEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanDetailEvent callMyPlanDetailService(MyPlanDetailRequestBody detailRequestBody) {
        Intrinsics.checkNotNullParameter(detailRequestBody, "detailRequestBody");
        MyPlanViewAssemble.MyPlanDetailEvent myPlanDetailEvent = new MyPlanViewAssemble.MyPlanDetailEvent();
        try {
            myPlanDetailEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.myPlanDetailPath, MyPlanDetailResponse.class).withGuestAuthentication().withBody(detailRequestBody).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return myPlanDetailEvent;
        } catch (Exception e) {
            myPlanDetailEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanDetailEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.TemplateDetailEvent callTemplateDetailService(String planTemplate) {
        Intrinsics.checkNotNullParameter(planTemplate, "planTemplate");
        MyPlanViewAssemble.TemplateDetailEvent templateDetailEvent = new MyPlanViewAssemble.TemplateDetailEvent();
        try {
            templateDetailEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.templateDetailPath, TemplateDetailResponse.class).withGuestAuthentication().withParam(this.PLAN_TEMPLATE, planTemplate).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return templateDetailEvent;
        } catch (Exception e) {
            templateDetailEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return templateDetailEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.TemplateListEvent callTemplateListService() {
        MyPlanViewAssemble.TemplateListEvent templateListEvent = new MyPlanViewAssemble.TemplateListEvent();
        try {
            templateListEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.templateListPath, TemplateListResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute());
            return templateListEvent;
        } catch (Exception e) {
            templateListEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return templateListEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.CloseUpsellEvent closeUpsell(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.CloseUpsellEvent closeUpsellEvent = new MyPlanViewAssemble.CloseUpsellEvent();
        try {
            this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.closeUpsellPath, Object.class).withGuestAuthentication().withBody(new CloseUpsellRequestBody(planId)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute();
            closeUpsellEvent.setResult(true);
            return closeUpsellEvent;
        } catch (Exception e) {
            closeUpsellEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return closeUpsellEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.CopyTemplateEvent copyTemplate(String startDate, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.CopyTemplateEvent copyTemplateEvent = new MyPlanViewAssemble.CopyTemplateEvent();
        try {
            copyTemplateEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.copyTemplatePath, CopyTemplateResponse.class).withGuestAuthentication().withBody(new CopyTemplateRequestBody(startDate, planId, firstDayItems, secondDayItems)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return copyTemplateEvent;
        } catch (Exception e) {
            copyTemplateEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return copyTemplateEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.DeleteHistoryPlanEvent deleteHistoryPlan(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.DeleteHistoryPlanEvent deleteHistoryPlanEvent = new MyPlanViewAssemble.DeleteHistoryPlanEvent();
        try {
            deleteHistoryPlanEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.deleteHistoryPlanPath, BaseResponse.class).withGuestAuthentication().withBody(new DeletePlanRequestBody(planId)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return deleteHistoryPlanEvent;
        } catch (Exception e) {
            deleteHistoryPlanEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return deleteHistoryPlanEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.AllPlanListEvent getAllPlanList() {
        MyPlanViewAssemble.AllPlanListEvent allPlanListEvent = new MyPlanViewAssemble.AllPlanListEvent();
        try {
            allPlanListEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.allPlanListPath, AllPlanListResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return allPlanListEvent;
        } catch (Exception e) {
            allPlanListEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return allPlanListEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanCalendarEvent getCalendar() {
        MyPlanViewAssemble.MyPlanCalendarEvent myPlanCalendarEvent = new MyPlanViewAssemble.MyPlanCalendarEvent();
        try {
            myPlanCalendarEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.calendarPath, MyPlanCalendarResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanCalendarEvent;
        } catch (Exception e) {
            myPlanCalendarEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanCalendarEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.HistoryPlanDetailEvent getHistoryPlanDetail(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.HistoryPlanDetailEvent historyPlanDetailEvent = new MyPlanViewAssemble.HistoryPlanDetailEvent();
        try {
            historyPlanDetailEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.historyPlanDetailPath, HistoryPlanDetailResponse.class).withGuestAuthentication().withParam(this.PLAN_ID, planId).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return historyPlanDetailEvent;
        } catch (Exception e) {
            historyPlanDetailEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return historyPlanDetailEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.UpsellEvent getMyPlanUpsell(String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        MyPlanViewAssemble.UpsellEvent upsellEvent = new MyPlanViewAssemble.UpsellEvent();
        try {
            upsellEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.upsellPath, MyPlanUpsellResponse.class).withGuestAuthentication().withParam(this.PLAN_ID, planId).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return upsellEvent;
        } catch (Exception e) {
            upsellEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return upsellEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanTicketListEvent getPlanTicketList(String planId, String planDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        MyPlanViewAssemble.MyPlanTicketListEvent myPlanTicketListEvent = new MyPlanViewAssemble.MyPlanTicketListEvent();
        Context context = this.context;
        String serviceBaseUrl = this.environment.getServiceBaseUrl();
        Intrinsics.checkNotNullExpressionValue(serviceBaseUrl, "getServiceBaseUrl(...)");
        SHDRDataAbusePreventionInterceptor sHDRDataAbusePreventionInterceptor = new SHDRDataAbusePreventionInterceptor(context, serviceBaseUrl);
        try {
            myPlanTicketListEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.ticketListPath, MyPlanTicketListResponse.class).withGuestAuthentication().withParam(this.PLAN_ID, planId).withParam(this.PLAN_DATE, planDate).withRequestInterceptor(sHDRDataAbusePreventionInterceptor).withResponseInterceptor(sHDRDataAbusePreventionInterceptor).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanTicketListEvent;
        } catch (Exception e) {
            myPlanTicketListEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanTicketListEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanQueryEvent getQueryPlan(String planId, String planDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        MyPlanViewAssemble.MyPlanQueryEvent myPlanQueryEvent = new MyPlanViewAssemble.MyPlanQueryEvent();
        try {
            myPlanQueryEvent.setResult(this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.queryPlanPath, MyPlanUpcomingResponse.class).withGuestAuthentication().withParam(this.PLAN_ID, planId).withParam(this.PLAN_DATE, planDate).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanQueryEvent;
        } catch (Exception e) {
            myPlanQueryEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanQueryEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.UniQrcodeListEvent getUniQrcodeList(UniQrcodeListRequest requestBody, List<RedeemInfo> allQRCodeInfoList) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(allQRCodeInfoList, "allQRCodeInfoList");
        MyPlanViewAssemble.UniQrcodeListEvent uniQrcodeListEvent = new MyPlanViewAssemble.UniQrcodeListEvent();
        uniQrcodeListEvent.setAllQRCodeInfoList(allQRCodeInfoList);
        try {
            uniQrcodeListEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.uniQrCoderPath, UniQrcodeListResponse.class).withGuestAuthentication().withBody(requestBody).acceptsJson().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute());
            return uniQrcodeListEvent;
        } catch (Exception e) {
            uniQrcodeListEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return uniQrcodeListEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanUpcomingEvent getUpcomingPlan() {
        MyPlanViewAssemble.MyPlanUpcomingEvent myPlanUpcomingEvent = new MyPlanViewAssemble.MyPlanUpcomingEvent();
        HttpApiClient.RequestBuilder jsonContentType = this.httpApiClient.get(this.environment.getServiceBaseUrl() + this.upcomingPlanPath, MyPlanUpcomingResponse.class).withGuestAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
        GeneralSetting generalSetting = this.acpUtils.getGeneralSetting();
        if (generalSetting != null ? Intrinsics.areEqual(generalSetting.getAliTigerTallySignatureToggle(), Boolean.TRUE) : false) {
            jsonContentType.withRequestInterceptor(new SHDRAliyunTigerTallyRequestInterceptor(this.environment.getServiceBaseUrl() + this.upcomingPlanPath));
        }
        try {
            myPlanUpcomingEvent.setResult(jsonContentType.execute().getPayload());
            return myPlanUpcomingEvent;
        } catch (Exception e) {
            myPlanUpcomingEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanUpcomingEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanEditPlanEvent postEditPlan(String planId, String planVersion, String planDate, List<String> sortedItems, List<String> deleteItems) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(sortedItems, "sortedItems");
        Intrinsics.checkNotNullParameter(deleteItems, "deleteItems");
        MyPlanViewAssemble.MyPlanEditPlanEvent myPlanEditPlanEvent = new MyPlanViewAssemble.MyPlanEditPlanEvent();
        try {
            myPlanEditPlanEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.editPlanPath, MyPlanEditResponse.class).withGuestAuthentication().withBody(new MyPlanEditRequestBody(planId, planVersion, planDate, sortedItems, deleteItems)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanEditPlanEvent;
        } catch (Exception e) {
            myPlanEditPlanEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanEditPlanEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanChangeDateEvent postPlanChangeDate(String planId, String newPlanDate) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(newPlanDate, "newPlanDate");
        MyPlanViewAssemble.MyPlanChangeDateEvent myPlanChangeDateEvent = new MyPlanViewAssemble.MyPlanChangeDateEvent();
        try {
            myPlanChangeDateEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.myPlanChangeDatePath, MyPlanChangeDateResponse.class).withGuestAuthentication().withBody(new MyPlanChangeDateRequestBody(planId, newPlanDate)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanChangeDateEvent;
        } catch (Exception e) {
            myPlanChangeDateEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanChangeDateEvent;
        }
    }

    @Override // com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble
    public MyPlanViewAssemble.MyPlanCheckInEvent postPlanCheckIn(String planId, String planVersion, String planDate, String cardId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(planVersion, "planVersion");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        MyPlanViewAssemble.MyPlanCheckInEvent myPlanCheckInEvent = new MyPlanViewAssemble.MyPlanCheckInEvent();
        try {
            myPlanCheckInEvent.setResult(this.httpApiClient.post(this.environment.getServiceBaseUrl() + this.checkInPlanPath, MyPlanCheckInResponse.class).withGuestAuthentication().withBody(new MyPlanCheckInRequestBody(planId, planVersion, planDate, cardId)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload());
            return myPlanCheckInEvent;
        } catch (Exception e) {
            myPlanCheckInEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return myPlanCheckInEvent;
        }
    }
}
