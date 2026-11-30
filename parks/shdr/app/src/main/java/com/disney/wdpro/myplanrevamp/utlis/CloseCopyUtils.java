package com.disney.wdpro.myplanrevamp.utlis;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.myplanrevamp.model.AddInterestedFinderItemModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfoUtil;
import com.google.common.collect.ArrayListMultimap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ:\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017JD\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001fJ:\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\"J \u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010&\u001a\u00020\u0005H\u0002¨\u0006'"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/CloseCopyUtils;", "", "<init>", "()V", "getPreArrivalCloseCopy", "", "context", "Landroid/content/Context;", "statusType", "Lcom/disney/wdpro/facilityui/util/StatusType;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getOnDayCloseCopy", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facets", "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "sortEntitiesByClosedFacilityBottom", "", "Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "selectedDateStr", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "facilityList", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/facility/dao/ScheduleDAO;Lcom/disney/wdpro/support/acp/ACPUtils;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCloseCopyForFacilityId", "facilityId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/dao/ScheduleDAO;Lcom/disney/wdpro/support/acp/ACPUtils;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCloseCopyForScheduleType", "scheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "getCurrentDate", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CloseCopyUtils {
    public static final CloseCopyUtils INSTANCE = new CloseCopyUtils();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StatusType.values().length];
            try {
                iArr[StatusType.REFURBISHMENT_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StatusType.WEATHER_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StatusType.OTHER_EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StatusType.PRIVATE_EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StatusType.CAST_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StatusType.EVENT_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StatusType.SEASON_EVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StatusType.SCHEDULE_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Schedule.ScheduleType.values().length];
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_CAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_SEASON.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_SCHEDULE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils$getCloseCopyForFacilityId$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils$getCloseCopyForFacilityId$2", f = "CloseCopyUtils.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ACPUtils $acpUtils;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $facilityId;
        final /* synthetic */ ScheduleDAO $scheduleDAO;
        final /* synthetic */ String $selectedDateStr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScheduleDAO scheduleDAO, String str, String str2, Context context, ACPUtils aCPUtils, Continuation continuation) {
            super(2, continuation);
            this.$scheduleDAO = scheduleDAO;
            this.$facilityId = str;
            this.$selectedDateStr = str2;
            this.$context = context;
            this.$acpUtils = aCPUtils;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$scheduleDAO, this.$facilityId, this.$selectedDateStr, this.$context, this.$acpUtils, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<Schedule> listFindByFacilityIdAndDate = this.$scheduleDAO.findByFacilityIdAndDate(this.$facilityId, this.$selectedDateStr);
            Intrinsics.checkNotNullExpressionValue(listFindByFacilityIdAndDate, "findByFacilityIdAndDate(...)");
            SchedulesEvent schedulesEvent = new SchedulesEvent(this.$facilityId, listFindByFacilityIdAndDate);
            DateInfoUtil dateInfoUtil = DateInfoUtil.INSTANCE;
            String str = this.$selectedDateStr;
            Intrinsics.checkNotNull(str);
            Schedule.ScheduleType facilityScheduleType = schedulesEvent.getFacilityScheduleType(this.$facilityId, dateInfoUtil.stringToDate(str));
            if (!PropertyUtil.isScheduleClose(facilityScheduleType)) {
                return "";
            }
            CloseCopyUtils closeCopyUtils = CloseCopyUtils.INSTANCE;
            Context context = this.$context;
            Intrinsics.checkNotNull(facilityScheduleType);
            return closeCopyUtils.getCloseCopyForScheduleType(context, facilityScheduleType, this.$acpUtils);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils$sortEntitiesByClosedFacilityBottom$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils$sortEntitiesByClosedFacilityBottom$2", f = "CloseCopyUtils.kt", l = {}, m = "invokeSuspend")
    static final class C04052 extends SuspendLambda implements Function2 {
        final /* synthetic */ ACPUtils $acpUtils;
        final /* synthetic */ Context $context;
        final /* synthetic */ List<AddInterestedFinderItemModel> $facilityList;
        final /* synthetic */ ScheduleDAO $scheduleDAO;
        final /* synthetic */ String $selectedDateStr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04052(List<AddInterestedFinderItemModel> list, ScheduleDAO scheduleDAO, String str, Context context, ACPUtils aCPUtils, Continuation continuation) {
            super(2, continuation);
            this.$facilityList = list;
            this.$scheduleDAO = scheduleDAO;
            this.$selectedDateStr = str;
            this.$context = context;
            this.$acpUtils = aCPUtils;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04052(this.$facilityList, this.$scheduleDAO, this.$selectedDateStr, this.$context, this.$acpUtils, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<AddInterestedFinderItemModel> list = this.$facilityList;
            final ScheduleDAO scheduleDAO = this.$scheduleDAO;
            final String str = this.$selectedDateStr;
            final Context context = this.$context;
            final ACPUtils aCPUtils = this.$acpUtils;
            return CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils$sortEntitiesByClosedFacilityBottom$2$invokeSuspend$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int i;
                    AddInterestedFinderItemModel addInterestedFinderItemModel = (AddInterestedFinderItemModel) t;
                    String id = addInterestedFinderItemModel.getFinderItem().getId();
                    List<Schedule> listFindByFacilityIdAndDate = scheduleDAO.findByFacilityIdAndDate(id, str);
                    Intrinsics.checkNotNullExpressionValue(listFindByFacilityIdAndDate, "findByFacilityIdAndDate(...)");
                    SchedulesEvent schedulesEvent = new SchedulesEvent(id, listFindByFacilityIdAndDate);
                    DateInfoUtil dateInfoUtil = DateInfoUtil.INSTANCE;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    Schedule.ScheduleType facilityScheduleType = schedulesEvent.getFacilityScheduleType(id, dateInfoUtil.stringToDate(str2));
                    int i2 = 0;
                    if (PropertyUtil.isScheduleClose(facilityScheduleType)) {
                        CloseCopyUtils closeCopyUtils = CloseCopyUtils.INSTANCE;
                        Context context2 = context;
                        Intrinsics.checkNotNull(facilityScheduleType);
                        addInterestedFinderItemModel.setCloseCopy(closeCopyUtils.getCloseCopyForScheduleType(context2, facilityScheduleType, aCPUtils));
                        i = 1;
                    } else {
                        i = 0;
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    AddInterestedFinderItemModel addInterestedFinderItemModel2 = (AddInterestedFinderItemModel) t2;
                    String id2 = addInterestedFinderItemModel2.getFinderItem().getId();
                    List<Schedule> listFindByFacilityIdAndDate2 = scheduleDAO.findByFacilityIdAndDate(id2, str);
                    Intrinsics.checkNotNullExpressionValue(listFindByFacilityIdAndDate2, "findByFacilityIdAndDate(...)");
                    SchedulesEvent schedulesEvent2 = new SchedulesEvent(id2, listFindByFacilityIdAndDate2);
                    String str3 = str;
                    Intrinsics.checkNotNull(str3);
                    Schedule.ScheduleType facilityScheduleType2 = schedulesEvent2.getFacilityScheduleType(id2, dateInfoUtil.stringToDate(str3));
                    if (PropertyUtil.isScheduleClose(facilityScheduleType2)) {
                        CloseCopyUtils closeCopyUtils2 = CloseCopyUtils.INSTANCE;
                        Context context3 = context;
                        Intrinsics.checkNotNull(facilityScheduleType2);
                        addInterestedFinderItemModel2.setCloseCopy(closeCopyUtils2.getCloseCopyForScheduleType(context3, facilityScheduleType2, aCPUtils));
                        i2 = 1;
                    }
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
                }
            });
        }
    }

    private CloseCopyUtils() {
    }

    public static /* synthetic */ Object getCloseCopyForFacilityId$default(CloseCopyUtils closeCopyUtils, Context context, String str, String str2, ScheduleDAO scheduleDAO, ACPUtils aCPUtils, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = closeCopyUtils.getCurrentDate();
        }
        return closeCopyUtils.getCloseCopyForFacilityId(context, str, str2, scheduleDAO, aCPUtils, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCloseCopyForScheduleType(Context context, Schedule.ScheduleType scheduleType, ACPUtils acpUtils) {
        switch (WhenMappings.$EnumSwitchMapping$1[scheduleType.ordinal()]) {
            case 1:
                StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
                String string = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return statusCopyUtils.getNoticeCopy(string, StatusType.CAST_EVENT, acpUtils);
            case 2:
                StatusCopyUtils statusCopyUtils2 = StatusCopyUtils.INSTANCE;
                String string2 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return statusCopyUtils2.getNoticeCopy(string2, StatusType.EVENT_EVENT, acpUtils);
            case 3:
                StatusCopyUtils statusCopyUtils3 = StatusCopyUtils.INSTANCE;
                String string3 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return statusCopyUtils3.getNoticeCopy(string3, StatusType.OTHER_EVENT, acpUtils);
            case 4:
                StatusCopyUtils statusCopyUtils4 = StatusCopyUtils.INSTANCE;
                String string4 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return statusCopyUtils4.getNoticeCopy(string4, StatusType.SEASON_EVENT, acpUtils);
            case 5:
                StatusCopyUtils statusCopyUtils5 = StatusCopyUtils.INSTANCE;
                String string5 = context.getResources().getString(R.string.closed_for_refurbishment);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return statusCopyUtils5.getNoticeCopy(string5, StatusType.REFURBISHMENT_EVENT, acpUtils);
            case 6:
                StatusCopyUtils statusCopyUtils6 = StatusCopyUtils.INSTANCE;
                String string6 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return statusCopyUtils6.getNoticeCopy(string6, StatusType.WEATHER_EVENT, acpUtils);
            case 7:
                StatusCopyUtils statusCopyUtils7 = StatusCopyUtils.INSTANCE;
                String string7 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return statusCopyUtils7.getNoticeCopy(string7, StatusType.SCHEDULE_EVENT, acpUtils);
            case 8:
                StatusCopyUtils statusCopyUtils8 = StatusCopyUtils.INSTANCE;
                String string8 = context.getResources().getString(R.string.temporarily_closed);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return statusCopyUtils8.getNoticeCopy(string8, StatusType.PRIVATE_EVENT, acpUtils);
            default:
                String string9 = context.getResources().getString(R.string.closed);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
        }
    }

    private final String getCurrentDate() {
        String str = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Object getCloseCopyForFacilityId(Context context, String str, String str2, ScheduleDAO scheduleDAO, ACPUtils aCPUtils, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(scheduleDAO, str, str2, context, aCPUtils, null), continuation);
    }

    public final String getOnDayCloseCopy(FacilityStatusRule facilityStatusRule, FinderItem item, ArrayListMultimap<String, FacilityFacet> facets, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent) {
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(facets, "facets");
        Intrinsics.checkNotNullParameter(waitTimesEvent, "waitTimesEvent");
        Intrinsics.checkNotNullParameter(schedulesEvent, "schedulesEvent");
        return facilityStatusRule.getListStatus(item, facets.get((Object) item.getId()), waitTimesEvent, schedulesEvent).toString();
    }

    public final String getPreArrivalCloseCopy(Context context, StatusType statusType, ACPUtils acpUtils) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        switch (WhenMappings.$EnumSwitchMapping$0[statusType.ordinal()]) {
            case 1:
                string = context.getResources().getString(R.string.closed_for_refurbishment);
                break;
            case 2:
                string = context.getResources().getString(R.string.closed_for_inclement_weather);
                break;
            case 3:
                string = context.getResources().getString(R.string.temporarily_closed);
                break;
            case 4:
                string = context.getResources().getString(R.string.closed_for_private_event);
                break;
            case 5:
                string = context.getResources().getString(R.string.temporarily_closed);
                break;
            case 6:
                string = context.getResources().getString(R.string.temporarily_closed);
                break;
            case 7:
                string = context.getResources().getString(R.string.temporarily_closed);
                break;
            case 8:
                string = context.getResources().getString(R.string.temporarily_closed);
                break;
            default:
                string = context.getResources().getString(R.string.closed);
                break;
        }
        Intrinsics.checkNotNull(string);
        return StatusCopyUtils.INSTANCE.getNoticeCopy(string, statusType, acpUtils);
    }

    public final Object sortEntitiesByClosedFacilityBottom(Context context, String str, ScheduleDAO scheduleDAO, ACPUtils aCPUtils, List<AddInterestedFinderItemModel> list, Continuation continuation) {
        return TextUtils.isEmpty(str) ? list : BuildersKt.withContext(Dispatchers.getIO(), new C04052(list, scheduleDAO, str, context, aCPUtils, null), continuation);
    }
}
