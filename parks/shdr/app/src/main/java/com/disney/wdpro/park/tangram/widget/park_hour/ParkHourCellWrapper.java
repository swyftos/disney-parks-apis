package com.disney.wdpro.park.tangram.widget.park_hour;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.park.ParkLibComponent;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.SHDRTime;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram_ui.park_hour.cell.BaseParkHourCellWrapper;
import com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001cH\u0002J\u001a\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00172\b\u0010%\u001a\u0004\u0018\u00010&H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/tangram/widget/park_hour/ParkHourCellWrapper;", "Lcom/disney/wdpro/tangram_ui/park_hour/cell/BaseParkHourCellWrapper;", "<init>", "()V", "time", "Lcom/disney/wdpro/support/util/SHDRTime;", "getTime", "()Lcom/disney/wdpro/support/util/SHDRTime;", "setTime", "(Lcom/disney/wdpro/support/util/SHDRTime;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "getScheduleDAO", "()Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "setScheduleDAO", "(Lcom/disney/wdpro/facility/dao/ScheduleDAO;)V", "themeParks", "", "Lcom/disney/wdpro/facilityui/model/ParkHourEntry;", "initWrapperView", "", "wrapperView", "Lcom/disney/wdpro/tangram_ui/park_hour/view/ParkHourView;", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initParkHour", "view", "canGetSchedules", "", "getScheduleByFacilityId", "Lcom/disney/wdpro/facility/model/Schedule;", "facilityId", "", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParkHourCellWrapper extends BaseParkHourCellWrapper {
    private static final long DELAY_TIME = 2000;
    private static final int MAX_RETRY_TIME = 10;
    private static final String TAG_24_HOUR_FORMAT_KEY = "HH:mm";

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public ScheduleDAO scheduleDAO;
    private List<? extends ParkHourEntry> themeParks;

    @Inject
    public SHDRTime time;

    /* JADX INFO: renamed from: com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper$initParkHour$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper$initParkHour$1", f = "ParkHourCellWrapper.kt", l = {EACTags.DYNAMIC_INTERNAL_AUTHENTIFICATION}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ParkHourView $view;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ParkHourView parkHourView, Continuation continuation) {
            super(2, continuation);
            this.$view = parkHourView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ParkHourCellWrapper.this.new AnonymousClass1(this.$view, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x003f  */
        /* JADX WARN: Code duplicated, block: B:12:0x0045  */
        /* JADX WARN: Code duplicated, block: B:15:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0060  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005b -> B:16:0x005e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0060
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L28
                if (r1 != r2) goto L1f
                int r1 = r9.I$1
                int r3 = r9.I$0
                java.lang.Object r4 = r9.L$2
                com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView r4 = (com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView) r4
                java.lang.Object r5 = r9.L$1
                com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper r5 = (com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper) r5
                java.lang.Object r6 = r9.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5e
            L1f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L28:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
                com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper r1 = com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper.this
                com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView r3 = r9.$view
                r4 = 10
                r5 = 0
                r6 = r5
                r5 = r1
                r1 = r6
                r6 = r4
                r4 = r3
                r3 = r6
                r6 = r10
            L3d:
                if (r1 >= r3) goto L60
                boolean r10 = com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper.access$canGetSchedules(r5, r4)
                if (r10 == 0) goto L49
                r10 = 0
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r6, r10, r2, r10)
            L49:
                r9.L$0 = r6
                r9.L$1 = r5
                r9.L$2 = r4
                r9.I$0 = r3
                r9.I$1 = r1
                r9.label = r2
                r7 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r9)
                if (r10 != r0) goto L5e
                return r0
            L5e:
                int r1 = r1 + r2
                goto L3d
            L60:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canGetSchedules(ParkHourView view) {
        Schedule schedule;
        List<? extends ParkHourEntry> list = this.themeParks;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeParks");
            list = null;
        }
        List<Schedule> scheduleByFacilityId = getScheduleByFacilityId(list.get(0).getFacilityId());
        if (scheduleByFacilityId != null && scheduleByFacilityId.isEmpty()) {
            StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setParkHourData(null, null, false, statusCopyUtils.getCloseCopy(context, null, getAcpUtils()));
            return false;
        }
        if (scheduleByFacilityId != null && (schedule = scheduleByFacilityId.get(0)) != null) {
            if (schedule.getStartDate() == 0 || schedule.getEndDate() == 0) {
                return false;
            }
            SimpleDateFormat simpleDateFormatCreateFormatter = getTime().createFormatter("HH:mm");
            String str = simpleDateFormatCreateFormatter.format(new Date(schedule.getStartDate()));
            String str2 = simpleDateFormatCreateFormatter.format(new Date(schedule.getEndDate()));
            StatusCopyUtils statusCopyUtils2 = StatusCopyUtils.INSTANCE;
            boolean zIsScheduleOpen = statusCopyUtils2.isScheduleOpen(schedule.getType());
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setParkHourData(str, str2, zIsScheduleOpen, statusCopyUtils2.getCloseCopy(context2, schedule.getType(), getAcpUtils()));
        }
        return true;
    }

    private final List<Schedule> getScheduleByFacilityId(String facilityId) {
        return getScheduleDAO().findByFacilityIdAndDate(facilityId, getTime().getServiceDateFormatter().format(Time.getNow()));
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ScheduleDAO getScheduleDAO() {
        ScheduleDAO scheduleDAO = this.scheduleDAO;
        if (scheduleDAO != null) {
            return scheduleDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scheduleDAO");
        return null;
    }

    public final SHDRTime getTime() {
        SHDRTime sHDRTime = this.time;
        if (sHDRTime != null) {
            return sHDRTime;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.park_hour.cell.BaseParkHourCellWrapper
    public void initParkHour(ParkHourView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(view, null), 3, null);
    }

    @Override // com.disney.wdpro.tangram_ui.park_hour.cell.BaseParkHourCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(ParkHourView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Object applicationContext = wrapperView.getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ParkLibComponent parkLibComponent = ((ParkLibComponentProvider) applicationContext).getParkLibComponent();
        parkLibComponent.inject(this);
        this.themeParks = parkLibComponent.getParkHourEntryList();
        super.initWrapperView(wrapperView, cardData);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setScheduleDAO(ScheduleDAO scheduleDAO) {
        Intrinsics.checkNotNullParameter(scheduleDAO, "<set-?>");
        this.scheduleDAO = scheduleDAO;
    }

    public final void setTime(SHDRTime sHDRTime) {
        Intrinsics.checkNotNullParameter(sHDRTime, "<set-?>");
        this.time = sHDRTime;
    }
}
