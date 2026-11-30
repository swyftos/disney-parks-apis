package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRFastPassBookStatus;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestPhoto;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmOfferState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.mobile.auth.gatewayauth.Constant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010;\u001a\u00020<2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020AH\u0002J\f\u0010B\u001a\u00020\u001d*\u00020CH\u0002J\u0018\u0010D\u001a\u00020>2\u0006\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020,H\u0002J\u0006\u0010G\u001a\u00020>J \u0010H\u001a\u00020<2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020AH\u0002J \u0010M\u001a\u00020<2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020AH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002040\u001f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRReviewAndConfirmViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/app/Application;", "time", "Lcom/disney/wdpro/commons/Time;", "standbyPassManager", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "getArguments", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "setArguments", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;)V", "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "getOfferState", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "setOfferState", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;)V", "_guestsInfo", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$GuestInfo;", "guestsInfo", "Landroidx/lifecycle/LiveData;", "getGuestsInfo", "()Landroidx/lifecycle/LiveData;", "_noticeInfo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$NoticeInfo;", "noticeInfo", "getNoticeInfo", "_showPhoto", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestPhoto;", "showPhoto", "getShowPhoto", "_showSuccessDialog", "", "showSuccessDialog", "getShowSuccessDialog", "_loadingDialog", "", "loadingDialog", "getLoadingDialog", "_showErrorBanner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "showErrorBanner", "getShowErrorBanner", "commonAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "init", "", "initRefresh", "Lkotlinx/coroutines/Job;", "createMonthDayTodayStr", RtspHeaders.DATE, "Ljava/util/Date;", "toReviewAndConfirmGuestInfo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "onClickShowPhoto", "id", "name", "onClickBookOffer", "trackBookSuccess", "facility", "Lcom/disney/wdpro/facility/model/Facility;", Constant.START_TIME, "endTime", "trackBookOfferClick", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRReviewAndConfirmViewModel extends ViewModel {
    private final MutableLiveData _guestsInfo;
    private final SingleLiveEvent<Boolean> _loadingDialog;
    private final MutableLiveData _noticeInfo;
    private final SingleLiveEvent<SHDRErrorBanner> _showErrorBanner;
    private final SingleLiveEvent<SHDRGuestPhoto> _showPhoto;
    private final SingleLiveEvent<String> _showSuccessDialog;
    private final ACPUtils acpUtils;
    public SHDRReviewAndConfirmArguments arguments;
    private final SHDRDspExpansionAcpUtils.Common commonAcp;
    private final Application context;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final LiveData guestsInfo;
    private final LiveData loadingDialog;
    private final LiveData noticeInfo;
    public SHDRReviewAndConfirmOfferState offerState;
    private final LiveData showErrorBanner;
    private final LiveData showPhoto;
    private final LiveData showSuccessDialog;
    private final SHDRStandByPassManager standbyPassManager;
    private final Time time;
    private final SHDRSBPTrackingHelper trackingHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$initRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$initRefresh$1", f = "SHDRReviewAndConfirmViewModel.kt", l = {90, 91, 93}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRReviewAndConfirmViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x015a  */
        /* JADX WARN: Code duplicated, block: B:46:0x0184  */
        /* JADX WARN: Code duplicated, block: B:49:0x0193  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List listEmptyList;
            List list;
            Facility facility;
            List list2;
            Facility facility2;
            String strCreateMonthDayTodayStr;
            Object tagsById;
            Facility facility3;
            Facility facility4;
            String str;
            Facility facility5;
            String name;
            List list3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<SHDRGuestInfo> guestsWithConflict = SHDRReviewAndConfirmViewModel.this.getArguments().getGuestsWithConflict();
                if (guestsWithConflict != null) {
                    List<SHDRGuestInfo> list4 = guestsWithConflict;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SHDRGuestInfo) it.next()).getId());
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<SHDRGuestInfo> guests = SHDRReviewAndConfirmViewModel.this.getArguments().getGuests();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : guests) {
                    if (!listEmptyList.contains(((SHDRGuestInfo) obj2).getId())) {
                        arrayList2.add(obj2);
                    }
                }
                SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel = SHDRReviewAndConfirmViewModel.this;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(sHDRReviewAndConfirmViewModel.toReviewAndConfirmGuestInfo((SHDRGuestInfo) it2.next()));
                }
                SHDRReviewAndConfirmViewModel.this._guestsInfo.setValue(arrayList3);
                SHDRStandByPassManager sHDRStandByPassManager = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                String dspFacilityDbId = SHDRReviewAndConfirmViewModel.this.getArguments().getDspFacilityDbId();
                this.L$0 = listEmptyList;
                this.label = 1;
                Object facilityById = sHDRStandByPassManager.getFacilityById(dspFacilityDbId, this);
                if (facilityById != coroutine_suspended) {
                    list = listEmptyList;
                    obj = facilityById;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    facility = (Facility) this.L$1;
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    facility2 = (Facility) obj;
                    SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel2 = SHDRReviewAndConfirmViewModel.this;
                    Date time = sHDRReviewAndConfirmViewModel2.time.getCalendar().getTime();
                    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                    strCreateMonthDayTodayStr = sHDRReviewAndConfirmViewModel2.createMonthDayTodayStr(time);
                    SHDRStandByPassManager sHDRStandByPassManager2 = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                    String dspFacilityDbId2 = SHDRReviewAndConfirmViewModel.this.getArguments().getDspFacilityDbId();
                    this.L$0 = list2;
                    this.L$1 = facility;
                    this.L$2 = facility2;
                    this.L$3 = strCreateMonthDayTodayStr;
                    this.label = 3;
                    tagsById = sHDRStandByPassManager2.getTagsById(dspFacilityDbId2, this);
                    if (tagsById != coroutine_suspended) {
                        facility3 = facility2;
                        obj = tagsById;
                        facility4 = facility;
                        str = strCreateMonthDayTodayStr;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) this.L$3;
                Facility facility6 = (Facility) this.L$2;
                facility4 = (Facility) this.L$1;
                list2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str2;
                facility3 = facility6;
            }
            List list5 = (List) obj;
            String strValueOf = String.valueOf(SHDRReviewAndConfirmViewModel.this.getArguments().getGuests().size() - list2.size());
            facility5 = facility4;
            String detailImageUrl = facility5.getDetailImageUrl();
            if (facility3 != null || (name = facility3.getName()) == null) {
                name = facility5.getName();
            }
            Intrinsics.checkNotNull(name);
            list3 = list5;
            if (list3.isEmpty()) {
                list3 = null;
            }
            SHDRReviewAndConfirmViewModel.this._noticeInfo.setValue(new SHDRReviewAndConfirmItem.NoticeInfo(str, detailImageUrl, name, list3, SHDRReviewAndConfirmViewModel.this.getArguments().getOfferState(), SHDRReviewAndConfirmViewModel.this.context.getResources().getString(R.string.review_and_confirm_guest_number_of, strValueOf)));
            return Unit.INSTANCE;
            Facility facility7 = (Facility) obj;
            SHDRStandByPassManager sHDRStandByPassManager3 = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
            String originalExperienceId = SHDRReviewAndConfirmViewModel.this.getArguments().getOriginalExperienceId();
            this.L$0 = list;
            this.L$1 = facility7;
            this.label = 2;
            Object dPAFacilityByDSPId = sHDRStandByPassManager3.getDPAFacilityByDSPId(originalExperienceId, this);
            if (dPAFacilityByDSPId != coroutine_suspended) {
                List list6 = list;
                facility = facility7;
                obj = dPAFacilityByDSPId;
                list2 = list6;
                facility2 = (Facility) obj;
                SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel3 = SHDRReviewAndConfirmViewModel.this;
                Date time2 = sHDRReviewAndConfirmViewModel3.time.getCalendar().getTime();
                Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
                strCreateMonthDayTodayStr = sHDRReviewAndConfirmViewModel3.createMonthDayTodayStr(time2);
                SHDRStandByPassManager sHDRStandByPassManager4 = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                String dspFacilityDbId3 = SHDRReviewAndConfirmViewModel.this.getArguments().getDspFacilityDbId();
                this.L$0 = list2;
                this.L$1 = facility;
                this.L$2 = facility2;
                this.L$3 = strCreateMonthDayTodayStr;
                this.label = 3;
                tagsById = sHDRStandByPassManager4.getTagsById(dspFacilityDbId3, this);
                if (tagsById != coroutine_suspended) {
                    facility3 = facility2;
                    obj = tagsById;
                    facility4 = facility;
                    str = strCreateMonthDayTodayStr;
                    List list7 = (List) obj;
                    String strValueOf2 = String.valueOf(SHDRReviewAndConfirmViewModel.this.getArguments().getGuests().size() - list2.size());
                    facility5 = facility4;
                    String detailImageUrl2 = facility5.getDetailImageUrl();
                    if (facility3 != null) {
                        name = facility5.getName();
                    } else {
                        name = facility5.getName();
                    }
                    Intrinsics.checkNotNull(name);
                    list3 = list7;
                    if (list3.isEmpty()) {
                        list3 = null;
                    }
                    SHDRReviewAndConfirmViewModel.this._noticeInfo.setValue(new SHDRReviewAndConfirmItem.NoticeInfo(str, detailImageUrl2, name, list3, SHDRReviewAndConfirmViewModel.this.getArguments().getOfferState(), SHDRReviewAndConfirmViewModel.this.context.getResources().getString(R.string.review_and_confirm_guest_number_of, strValueOf2)));
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$onClickBookOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$onClickBookOffer$1", f = "SHDRReviewAndConfirmViewModel.kt", l = {145, 148}, m = "invokeSuspend")
    static final class C03431 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C03431(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRReviewAndConfirmViewModel.this.new C03431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x016b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Triple triple;
            Date date;
            String str;
            Date date2;
            Date date3;
            ArrayList arrayList;
            Facility facility;
            Date date4;
            DLRFastPassBookStatus dLRFastPassBookStatus;
            String formattedString;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SHDRReviewAndConfirmOfferState offerState = SHDRReviewAndConfirmViewModel.this.getOfferState();
                    if (offerState instanceof SHDRReviewAndConfirmOfferState.Normal) {
                        triple = new Triple(((SHDRReviewAndConfirmOfferState.Normal) offerState).getStartDateTime(), ((SHDRReviewAndConfirmOfferState.Normal) offerState).getEndDateTime(), ((SHDRReviewAndConfirmOfferState.Normal) offerState).getOfferId());
                    } else {
                        if (!(offerState instanceof SHDRReviewAndConfirmOfferState.NextSelection)) {
                            Unit unit = Unit.INSTANCE;
                            SHDRReviewAndConfirmViewModel.this._loadingDialog.setValue(Boxing.boxBoolean(false));
                            return unit;
                        }
                        triple = new Triple(((SHDRReviewAndConfirmOfferState.NextSelection) offerState).getStartDateTime(), ((SHDRReviewAndConfirmOfferState.NextSelection) offerState).getEndDateTime(), ((SHDRReviewAndConfirmOfferState.NextSelection) offerState).getOfferId());
                    }
                    Date date5 = (Date) triple.component1();
                    date = (Date) triple.component2();
                    str = (String) triple.component3();
                    SHDRStandByPassManager sHDRStandByPassManager = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                    String dspFacilityDbId = SHDRReviewAndConfirmViewModel.this.getArguments().getDspFacilityDbId();
                    this.L$0 = date5;
                    this.L$1 = date;
                    this.L$2 = str;
                    this.label = 1;
                    Object facilityById = sHDRStandByPassManager.getFacilityById(dspFacilityDbId, this);
                    if (facilityById != coroutine_suspended) {
                        date2 = date5;
                        obj = facilityById;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    str = (String) this.L$2;
                    date = (Date) this.L$1;
                    date2 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    facility = (Facility) this.L$2;
                    date3 = (Date) this.L$1;
                    date4 = (Date) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                dLRFastPassBookStatus = (DLRFastPassBookStatus) obj;
                if (dLRFastPassBookStatus.getEligibleSelectionTime() == null && !dLRFastPassBookStatus.getEligibleSelectionTime().equals(dLRFastPassBookStatus.getCategoryEndTime()) && (dLRFastPassBookStatus.getEligibleSelectionTime() == null || dLRFastPassBookStatus.getCategoryEndTime() == null || !dLRFastPassBookStatus.getEligibleSelectionTime().after(dLRFastPassBookStatus.getCategoryEndTime()))) {
                    Date eligibleSelectionTime = dLRFastPassBookStatus.getEligibleSelectionTime();
                    Intrinsics.checkNotNullExpressionValue(eligibleSelectionTime, "getEligibleSelectionTime(...)");
                    formattedString = SHDRDSPExtensUtilsKt.toFormattedString(eligibleSelectionTime, SHDRReviewAndConfirmViewModel.this.context, SHDRReviewAndConfirmViewModel.this.time);
                } else {
                    formattedString = "";
                }
                SHDRReviewAndConfirmViewModel.this._showSuccessDialog.setValue(formattedString);
                SHDRReviewAndConfirmViewModel.this.trackBookSuccess(facility, date4, date3);
                return Unit.INSTANCE;
                Date date6 = date;
                String str2 = str;
                date3 = date6;
                Facility facility2 = (Facility) obj;
                SHDRReviewAndConfirmViewModel.this.trackBookOfferClick(facility2, date2, date3);
                SHDRReviewAndConfirmViewModel.this._loadingDialog.setValue(Boxing.boxBoolean(true));
                SHDRStandByPassManager sHDRStandByPassManager2 = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                List<SHDRGuestInfo> guestsWithConflict = SHDRReviewAndConfirmViewModel.this.getArguments().getGuestsWithConflict();
                if (guestsWithConflict != null) {
                    List<SHDRGuestInfo> list = guestsWithConflict;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SHDRGuestInfo) it.next()).getId());
                    }
                } else {
                    arrayList = null;
                }
                this.L$0 = date2;
                this.L$1 = date3;
                this.L$2 = facility2;
                this.label = 2;
                Object objBookOffer = sHDRStandByPassManager2.bookOffer(str2, arrayList, this);
                if (objBookOffer != coroutine_suspended) {
                    facility = facility2;
                    obj = objBookOffer;
                    date4 = date2;
                    dLRFastPassBookStatus = (DLRFastPassBookStatus) obj;
                    if (dLRFastPassBookStatus.getEligibleSelectionTime() == null) {
                        formattedString = "";
                    } else {
                        formattedString = "";
                    }
                    SHDRReviewAndConfirmViewModel.this._showSuccessDialog.setValue(formattedString);
                    SHDRReviewAndConfirmViewModel.this.trackBookSuccess(facility, date4, date3);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (UnSuccessStatusException e) {
                if (e.getStatusCode() == 409) {
                    SingleLiveEvent singleLiveEvent = SHDRReviewAndConfirmViewModel.this._showErrorBanner;
                    String string = SHDRReviewAndConfirmViewModel.this.context.getString(R.string.dlr_fp_session_expired_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = SHDRReviewAndConfirmViewModel.this.context.getString(R.string.dlr_fp_session_expired_description);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    singleLiveEvent.setValue(new SHDRErrorBanner(string, string2, null, 4, null));
                }
            } finally {
                SHDRReviewAndConfirmViewModel.this._loadingDialog.setValue(Boxing.boxBoolean(false));
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$onClickShowPhoto$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$onClickShowPhoto$1", f = "SHDRReviewAndConfirmViewModel.kt", l = {132}, m = "invokeSuspend")
    static final class C03441 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03441(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
            this.$name = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRReviewAndConfirmViewModel.this.new C03441(this.$id, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRStandByPassManager sHDRStandByPassManager = SHDRReviewAndConfirmViewModel.this.standbyPassManager;
                String str = this.$id;
                this.label = 1;
                obj = sHDRStandByPassManager.getGuestImage(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SHDRReviewAndConfirmViewModel.this._showPhoto.setValue(new SHDRGuestPhoto((String) obj, SHDRDSPExtensUtilsKt.getDspDisplayName(SHDRReviewAndConfirmViewModel.this.context, this.$name, this.$id)));
            return Unit.INSTANCE;
        }
    }

    @Inject
    public SHDRReviewAndConfirmViewModel(Application context, Time time, SHDRStandByPassManager standbyPassManager, SHDRSBPTrackingHelper trackingHelper, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(standbyPassManager, "standbyPassManager");
        Intrinsics.checkNotNullParameter(trackingHelper, "trackingHelper");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.time = time;
        this.standbyPassManager = standbyPassManager;
        this.trackingHelper = trackingHelper;
        this.acpUtils = acpUtils;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._guestsInfo = mutableLiveData;
        this.guestsInfo = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._noticeInfo = mutableLiveData2;
        this.noticeInfo = mutableLiveData2;
        SingleLiveEvent<SHDRGuestPhoto> singleLiveEvent = new SingleLiveEvent<>();
        this._showPhoto = singleLiveEvent;
        this.showPhoto = singleLiveEvent;
        SingleLiveEvent<String> singleLiveEvent2 = new SingleLiveEvent<>();
        this._showSuccessDialog = singleLiveEvent2;
        this.showSuccessDialog = singleLiveEvent2;
        SingleLiveEvent<Boolean> singleLiveEvent3 = new SingleLiveEvent<>();
        this._loadingDialog = singleLiveEvent3;
        this.loadingDialog = singleLiveEvent3;
        SingleLiveEvent<SHDRErrorBanner> singleLiveEvent4 = new SingleLiveEvent<>();
        this._showErrorBanner = singleLiveEvent4;
        this.showErrorBanner = singleLiveEvent4;
        this.commonAcp = new SHDRDspExpansionAcpUtils.Common(acpUtils);
        this.coroutineExceptionHandler = new SHDRReviewAndConfirmViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String createMonthDayTodayStr(Date date) {
        String date2 = this.time.formatDate(date, this.context.getResources().getString(com.disney.wdpro.fastpassui.R.string.fp_month_day_time_format));
        String string = this.context.getResources().getString(com.disney.wdpro.fastpassui.R.string.fp_common_today_date_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(LanguageChangeManager.INSTANCE.getAppLanguage(this.context), "zh-cn")) {
            return date2 + " " + string;
        }
        return string + " " + date2;
    }

    private final Job initRefresh() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new AnonymousClass1(null), 2, null);
    }

    private final Job onClickShowPhoto(String id, String name) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03441(id, name, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SHDRReviewAndConfirmItem.GuestInfo toReviewAndConfirmGuestInfo(final SHDRGuestInfo sHDRGuestInfo) {
        return new SHDRReviewAndConfirmItem.GuestInfo(sHDRGuestInfo.getId(), sHDRGuestInfo.getImgUrl(), sHDRGuestInfo.isTicket(), sHDRGuestInfo.getName(), sHDRGuestInfo.getTicketOrPassName(), sHDRGuestInfo.getName().length() == 0, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRReviewAndConfirmViewModel.toReviewAndConfirmGuestInfo$lambda$1(this.f$0, sHDRGuestInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toReviewAndConfirmGuestInfo$lambda$1(SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel, SHDRGuestInfo sHDRGuestInfo) {
        sHDRReviewAndConfirmViewModel.onClickShowPhoto(sHDRGuestInfo.getId(), sHDRGuestInfo.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackBookOfferClick(Facility facility, Date startTime, Date endTime) {
        int size = getArguments().getGuests().size();
        List<SHDRGuestInfo> guestsWithConflict = getArguments().getGuestsWithConflict();
        int size2 = size - (guestsWithConflict != null ? guestsWithConflict.size() : 0);
        String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, startTime.getTime());
        String date24Hour2 = DateTimeUtil.formatDate24Hour(this.context, this.time, endTime.getTime());
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        String strValueOf = String.valueOf(size2);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String originalExperienceId = getArguments().getOriginalExperienceId();
        String type = facility.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sHDRSBPTrackingHelper.trackReviewAndConfirmBookClick(strValueOf, name, originalExperienceId, type, date24Hour + Constants.STRIP_LINE + date24Hour2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackBookSuccess(Facility facility, Date startTime, Date endTime) {
        int size = getArguments().getGuests().size();
        List<SHDRGuestInfo> guestsWithConflict = getArguments().getGuestsWithConflict();
        int size2 = size - (guestsWithConflict != null ? guestsWithConflict.size() : 0);
        String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, startTime.getTime());
        String date24Hour2 = DateTimeUtil.formatDate24Hour(this.context, this.time, endTime.getTime());
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        String strValueOf = String.valueOf(size2);
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String originalExperienceId = getArguments().getOriginalExperienceId();
        String type = facility.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sHDRSBPTrackingHelper.trackReviewAndConfirmBookSuccess(strValueOf, name, originalExperienceId, type, date24Hour + Constants.STRIP_LINE + date24Hour2);
    }

    public final SHDRReviewAndConfirmArguments getArguments() {
        SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments = this.arguments;
        if (sHDRReviewAndConfirmArguments != null) {
            return sHDRReviewAndConfirmArguments;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arguments");
        return null;
    }

    public final LiveData getGuestsInfo() {
        return this.guestsInfo;
    }

    public final LiveData getLoadingDialog() {
        return this.loadingDialog;
    }

    public final LiveData getNoticeInfo() {
        return this.noticeInfo;
    }

    public final SHDRReviewAndConfirmOfferState getOfferState() {
        SHDRReviewAndConfirmOfferState sHDRReviewAndConfirmOfferState = this.offerState;
        if (sHDRReviewAndConfirmOfferState != null) {
            return sHDRReviewAndConfirmOfferState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("offerState");
        return null;
    }

    public final LiveData getShowErrorBanner() {
        return this.showErrorBanner;
    }

    public final LiveData getShowPhoto() {
        return this.showPhoto;
    }

    public final LiveData getShowSuccessDialog() {
        return this.showSuccessDialog;
    }

    public final void init(SHDRReviewAndConfirmArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (this.arguments == null) {
            setArguments(arguments);
            setOfferState(arguments.getOfferState());
            initRefresh();
        }
    }

    public final Job onClickBookOffer() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03431(null), 2, null);
    }

    public final void setArguments(SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments) {
        Intrinsics.checkNotNullParameter(sHDRReviewAndConfirmArguments, "<set-?>");
        this.arguments = sHDRReviewAndConfirmArguments;
    }

    public final void setOfferState(SHDRReviewAndConfirmOfferState sHDRReviewAndConfirmOfferState) {
        Intrinsics.checkNotNullParameter(sHDRReviewAndConfirmOfferState, "<set-?>");
        this.offerState = sHDRReviewAndConfirmOfferState;
    }
}
