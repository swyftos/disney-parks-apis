package com.disney.wdpro.virtualqueue.couchbase.dto;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.CommonData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ConfirmationData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.CreatePartyData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.DashboardData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.DetailData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ErrorBannersData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.FilterData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.HowToVisitData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.HubData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.LeaveQueueData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.MyLinesData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.NonAttractionData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.NsfData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.PositionData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.RedeemData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ReviewDetailsData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.SelectQueueData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.TipboardData;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010P\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001a\u0010V\u001a\u00020WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001a\u0010b\u001a\u00020cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010h\u001a\u00020iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010n\u001a\u00020oX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u0010t\u001a\u00020uX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006z"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/VirtualQueueDocument;", "", "<init>", "()V", "lastUpdate", "", "getLastUpdate", "()Ljava/lang/String;", "setLastUpdate", "(Ljava/lang/String;)V", APIConstants.JsonKeys.NAME, "getName", "setName", CommonData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData;", "getCommon", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData;", "setCommon", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CommonData;)V", ConfirmationData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData;", "getConfirmation", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData;", "setConfirmation", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ConfirmationData;)V", CreatePartyData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData;", "getCreateParty", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData;", "setCreateParty", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CreatePartyData;)V", DashboardData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DashboardData;", "getDashboard", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DashboardData;", "setDashboard", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DashboardData;)V", DetailData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DetailData;", "getDetail", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DetailData;", "setDetail", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DetailData;)V", ErrorBannersData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ErrorBannersData;", "getErrorBanners", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ErrorBannersData;", "setErrorBanners", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ErrorBannersData;)V", APIConstants.UrlParams.FILTERS, "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "getFilters", "()Ljava/util/List;", "setFilters", "(Ljava/util/List;)V", HowToVisitData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HowToVisitData;", "getHowToVisit", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HowToVisitData;", "setHowToVisit", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HowToVisitData;)V", LeaveQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/LeaveQueueData;", "getLeaveQueue", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/LeaveQueueData;", "setLeaveQueue", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/LeaveQueueData;)V", MyLinesData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData;", "getMyLines", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData;", "setMyLines", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/MyLinesData;)V", NonAttractionData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NonAttractionData;", "getNonAttractionEvent", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NonAttractionData;", "setNonAttractionEvent", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NonAttractionData;)V", NsfData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NsfData;", "getNsf", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NsfData;", "setNsf", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/NsfData;)V", "position", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData;", "getPosition", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData;", "setPosition", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/PositionData;)V", "redeem", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/RedeemData;", "getRedeem", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/RedeemData;", "setRedeem", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/RedeemData;)V", ReviewDetailsData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData;", "getReviewDetails", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData;", "setReviewDetails", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData;)V", SelectQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData;", "getSelectQueue", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData;", "setSelectQueue", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/SelectQueueData;)V", "hub", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HubData;", "getHub", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HubData;", "setHub", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/HubData;)V", TipboardData.KEY, "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/TipboardData;", "getTipboard", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/TipboardData;", "setTipboard", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/TipboardData;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class VirtualQueueDocument {
    public static final int $stable = 8;
    private String lastUpdate = "";
    private String name = "";
    private CommonData common = new CommonData();
    private ConfirmationData confirmation = new ConfirmationData();
    private CreatePartyData createParty = new CreatePartyData();
    private DashboardData dashboard = new DashboardData();
    private DetailData detail = new DetailData();
    private ErrorBannersData errorBanners = new ErrorBannersData();
    private List<FilterData> filters = CollectionsKt.emptyList();
    private HowToVisitData howToVisit = new HowToVisitData();
    private LeaveQueueData leaveQueue = new LeaveQueueData();
    private MyLinesData myLines = new MyLinesData();
    private NonAttractionData nonAttractionEvent = new NonAttractionData();
    private NsfData nsf = new NsfData();
    private PositionData position = new PositionData();
    private RedeemData redeem = new RedeemData();
    private ReviewDetailsData reviewDetails = new ReviewDetailsData();
    private SelectQueueData selectQueue = new SelectQueueData();
    private HubData hub = new HubData();
    private TipboardData tipboard = new TipboardData();

    public final CommonData getCommon() {
        return this.common;
    }

    public final ConfirmationData getConfirmation() {
        return this.confirmation;
    }

    public final CreatePartyData getCreateParty() {
        return this.createParty;
    }

    public final DashboardData getDashboard() {
        return this.dashboard;
    }

    public final DetailData getDetail() {
        return this.detail;
    }

    public final ErrorBannersData getErrorBanners() {
        return this.errorBanners;
    }

    public final List<FilterData> getFilters() {
        return this.filters;
    }

    public final HowToVisitData getHowToVisit() {
        return this.howToVisit;
    }

    public final HubData getHub() {
        return this.hub;
    }

    public final String getLastUpdate() {
        return this.lastUpdate;
    }

    public final LeaveQueueData getLeaveQueue() {
        return this.leaveQueue;
    }

    public final MyLinesData getMyLines() {
        return this.myLines;
    }

    public final String getName() {
        return this.name;
    }

    public final NonAttractionData getNonAttractionEvent() {
        return this.nonAttractionEvent;
    }

    public final NsfData getNsf() {
        return this.nsf;
    }

    public final PositionData getPosition() {
        return this.position;
    }

    public final RedeemData getRedeem() {
        return this.redeem;
    }

    public final ReviewDetailsData getReviewDetails() {
        return this.reviewDetails;
    }

    public final SelectQueueData getSelectQueue() {
        return this.selectQueue;
    }

    public final TipboardData getTipboard() {
        return this.tipboard;
    }

    public final void setCommon(CommonData commonData) {
        Intrinsics.checkNotNullParameter(commonData, "<set-?>");
        this.common = commonData;
    }

    public final void setConfirmation(ConfirmationData confirmationData) {
        Intrinsics.checkNotNullParameter(confirmationData, "<set-?>");
        this.confirmation = confirmationData;
    }

    public final void setCreateParty(CreatePartyData createPartyData) {
        Intrinsics.checkNotNullParameter(createPartyData, "<set-?>");
        this.createParty = createPartyData;
    }

    public final void setDashboard(DashboardData dashboardData) {
        Intrinsics.checkNotNullParameter(dashboardData, "<set-?>");
        this.dashboard = dashboardData;
    }

    public final void setDetail(DetailData detailData) {
        Intrinsics.checkNotNullParameter(detailData, "<set-?>");
        this.detail = detailData;
    }

    public final void setErrorBanners(ErrorBannersData errorBannersData) {
        Intrinsics.checkNotNullParameter(errorBannersData, "<set-?>");
        this.errorBanners = errorBannersData;
    }

    public final void setFilters(List<FilterData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.filters = list;
    }

    public final void setHowToVisit(HowToVisitData howToVisitData) {
        Intrinsics.checkNotNullParameter(howToVisitData, "<set-?>");
        this.howToVisit = howToVisitData;
    }

    public final void setHub(HubData hubData) {
        Intrinsics.checkNotNullParameter(hubData, "<set-?>");
        this.hub = hubData;
    }

    public final void setLastUpdate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastUpdate = str;
    }

    public final void setLeaveQueue(LeaveQueueData leaveQueueData) {
        Intrinsics.checkNotNullParameter(leaveQueueData, "<set-?>");
        this.leaveQueue = leaveQueueData;
    }

    public final void setMyLines(MyLinesData myLinesData) {
        Intrinsics.checkNotNullParameter(myLinesData, "<set-?>");
        this.myLines = myLinesData;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNonAttractionEvent(NonAttractionData nonAttractionData) {
        Intrinsics.checkNotNullParameter(nonAttractionData, "<set-?>");
        this.nonAttractionEvent = nonAttractionData;
    }

    public final void setNsf(NsfData nsfData) {
        Intrinsics.checkNotNullParameter(nsfData, "<set-?>");
        this.nsf = nsfData;
    }

    public final void setPosition(PositionData positionData) {
        Intrinsics.checkNotNullParameter(positionData, "<set-?>");
        this.position = positionData;
    }

    public final void setRedeem(RedeemData redeemData) {
        Intrinsics.checkNotNullParameter(redeemData, "<set-?>");
        this.redeem = redeemData;
    }

    public final void setReviewDetails(ReviewDetailsData reviewDetailsData) {
        Intrinsics.checkNotNullParameter(reviewDetailsData, "<set-?>");
        this.reviewDetails = reviewDetailsData;
    }

    public final void setSelectQueue(SelectQueueData selectQueueData) {
        Intrinsics.checkNotNullParameter(selectQueueData, "<set-?>");
        this.selectQueue = selectQueueData;
    }

    public final void setTipboard(TipboardData tipboardData) {
        Intrinsics.checkNotNullParameter(tipboardData, "<set-?>");
        this.tipboard = tipboardData;
    }
}
