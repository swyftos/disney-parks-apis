package com.disney.wdpro.myplanrevamp.utlis;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u0018JF\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0012H\u0082@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u001fH\u0082@¢\u0006\u0002\u0010 J,\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0012H\u0082@¢\u0006\u0002\u0010#J$\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010&J&\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J(\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0012H\u0002J\"\u0010,\u001a\u0004\u0018\u00010\u00052\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\b\u0002\u0010.\u001a\u00020/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u00060"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/MyPlanReminderAdaptationFactory;", "", "<init>", "()V", "SERVICE_YEAR_DAY_MONTH", "", "TIME_FORMATTER", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Ljava/time/format/DateTimeFormatter;", "fetchRecentShowTimeById", "context", "Landroid/content/Context;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityId", "planDateStr", "buildMyPlanReminderList", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "planData", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "(Landroid/content/Context;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/myplanrevamp/model/Plan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchWishItemReminderList", "entFacilityList", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "(Landroid/content/Context;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPurchaseItemReminderList", "groupedPurchaseItems", "", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEntertainmentFinderItemsByFacilityIds", "facilityIds", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findFacetsByFacilityId", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCacheReminderByFacilityId", "Lcom/disney/wdpro/facilityui/model/ReminderState$ReminderItem;", "filterPurchaseItemMap", "purchasePlanItems", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "getNextShowTime", "showTimes", "currentTime", "Ljava/time/LocalTime;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanReminderAdaptationFactory {
    private static final String SERVICE_YEAR_DAY_MONTH = "yyyy-MM-dd";
    public static final MyPlanReminderAdaptationFactory INSTANCE = new MyPlanReminderAdaptationFactory();
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("H:mm");

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$buildMyPlanReminderList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory", f = "MyPlanReminderAdaptationFactory.kt", l = {EACTags.DYNAMIC_INTERNAL_AUTHENTIFICATION, EACTags.DYNAMIC_EXTERNAL_AUTHENTIFICATION, 67}, m = "buildMyPlanReminderList")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPlanReminderAdaptationFactory.this.buildMyPlanReminderList(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$fetchEntertainmentFinderItemsByFacilityIds$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$fetchEntertainmentFinderItemsByFacilityIds$2", f = "MyPlanReminderAdaptationFactory.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $facilityIds;
        final /* synthetic */ FacilityUIManager $facilityUIManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FacilityUIManager facilityUIManager, List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$facilityUIManager = facilityUIManager;
            this.$facilityIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$facilityUIManager, this.$facilityIds, continuation);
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
            List<FinderItem> finderItemsByIds = this.$facilityUIManager.getFinderItemsByIds(this.$facilityIds);
            if (finderItemsByIds == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : finderItemsByIds) {
                if (((FinderItem) obj2).getType() == Facility.FacilityDataType.ENTERTAINMENT) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$fetchPurchaseItemReminderList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory", f = "MyPlanReminderAdaptationFactory.kt", l = {129, 138}, m = "fetchPurchaseItemReminderList")
    static final class C04061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C04061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPlanReminderAdaptationFactory.this.fetchPurchaseItemReminderList(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$fetchWishItemReminderList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$fetchWishItemReminderList$2", f = "MyPlanReminderAdaptationFactory.kt", l = {95}, m = "invokeSuspend")
    static final class C04072 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<FinderItem> $entFacilityList;
        final /* synthetic */ FacilityUIManager $facilityUIManager;
        final /* synthetic */ String $planDateStr;
        final /* synthetic */ Time $time;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C04072(List<? extends FinderItem> list, FacilityUIManager facilityUIManager, String str, Context context, Time time, Continuation continuation) {
            super(2, continuation);
            this.$entFacilityList = list;
            this.$facilityUIManager = facilityUIManager;
            this.$planDateStr = str;
            this.$context = context;
            this.$time = time;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04072(this.$entFacilityList, this.$facilityUIManager, this.$planDateStr, this.$context, this.$time, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0042  */
        /* JADX WARN: Code duplicated, block: B:13:0x0074 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0097  */
        /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:0x0091 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0072 -> B:14:0x0075). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0091
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory.C04072.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$findFacetsByFacilityId$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$findFacetsByFacilityId$2", f = "MyPlanReminderAdaptationFactory.kt", l = {}, m = "invokeSuspend")
    static final class C04082 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ FacilityUIManager $facilityUIManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04082(FacilityUIManager facilityUIManager, String str, Continuation continuation) {
            super(2, continuation);
            this.$facilityUIManager = facilityUIManager;
            this.$facilityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04082(this.$facilityUIManager, this.$facilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List<FacilityFacet> listFindFacetsByFacilityId = this.$facilityUIManager.findFacetsByFacilityId(this.$facilityId);
                return listFindFacetsByFacilityId == null ? CollectionsKt.emptyList() : listFindFacetsByFacilityId;
            } catch (IllegalStateException e) {
                ExceptionHandler.normal(e).handleException();
                return CollectionsKt.emptyList();
            }
        }
    }

    private MyPlanReminderAdaptationFactory() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildMyPlanReminderList$lambda$6(Context context, Time time, MyPlanReminderModel item) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = MyPlanFacilityAdapterUtils.INSTANCE.getCacheReminderState(context, time).getReminders().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ReminderState.ReminderItem) next).getFacilityId(), item.getFacilityId()));
        ReminderState.ReminderItem reminderItem = (ReminderState.ReminderItem) next;
        return (reminderItem == null || reminderItem.getJPushScheduleIds().isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildMyPlanReminderList$lambda$7(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ReminderState.ReminderItem> fetchCacheReminderByFacilityId(Context context, Time time, String facilityId) {
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(context, FinderReminderUtil.INSTANCE.reminderStateKey(time), null, ReminderState.class);
        if (reminderState == null) {
            return CollectionsKt.emptyList();
        }
        List<ReminderState.ReminderItem> reminders = reminderState.getReminders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reminders) {
            if (Intrinsics.areEqual(((ReminderState.ReminderItem) obj).getFacilityId(), facilityId)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchEntertainmentFinderItemsByFacilityIds(FacilityUIManager facilityUIManager, List<String> list, Continuation continuation) {
        List<String> list2 = list;
        return (list2 == null || list2.isEmpty()) ? CollectionsKt.emptyList() : BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(facilityUIManager, list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:1: B:35:0x00dd->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0149 -> B:53:0x014c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchPurchaseItemReminderList(com.disney.wdpro.facilityui.manager.FacilityUIManager r13, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory.fetchPurchaseItemReminderList(com.disney.wdpro.facilityui.manager.FacilityUIManager, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchWishItemReminderList(Context context, Time time, FacilityUIManager facilityUIManager, String str, List<? extends FinderItem> list, Continuation continuation) {
        List<? extends FinderItem> list2 = list;
        return (list2 == null || list2.isEmpty() || TextUtils.isEmpty(str)) ? CollectionsKt.emptyList() : BuildersKt.withContext(Dispatchers.getIO(), new C04072(list, facilityUIManager, str, context, time, null), continuation);
    }

    private final Map<String, List<String>> filterPurchaseItemMap(List<PlanItem> purchasePlanItems) {
        LocalTime localTimeNow = LocalTime.now();
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(HarmonyConstantsKt.TIME_BRIEF);
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasePlanItems) {
            PlanItem planItem = (PlanItem) obj;
            if ((planItem.isWishItem() || !Intrinsics.areEqual(planItem.getCheckIn(), Boolean.FALSE) || TextUtils.isEmpty(planItem.getShowtime())) ? false : LocalTime.parse(planItem.getShowtime(), dateTimeFormatterOfPattern).isAfter(localTimeNow)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            String facilityId = ((PlanItem) obj2).getFacilityId();
            Object arrayList2 = linkedHashMap.get(facilityId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(facilityId, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String showtime = ((PlanItem) it.next()).getShowtime();
                if (showtime != null) {
                    arrayList3.add(showtime);
                }
            }
            linkedHashMap2.put(key, arrayList3);
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findFacetsByFacilityId(FacilityUIManager facilityUIManager, String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04082(facilityUIManager, str, null), continuation);
    }

    private final String getNextShowTime(List<String> showTimes, LocalTime currentTime) {
        try {
            List<String> list = showTimes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LocalTime.parse((String) it.next(), TIME_FORMATTER));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((LocalTime) obj).compareTo(currentTime) > 0) {
                    arrayList2.add(obj);
                }
            }
            LocalTime localTime = (LocalTime) CollectionsKt.minOrNull(arrayList2);
            if (localTime != null) {
                return localTime.format(TIME_FORMATTER);
            }
            return null;
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    static /* synthetic */ String getNextShowTime$default(MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory, List list, LocalTime localTime, int i, Object obj) {
        if ((i & 2) != 0) {
            localTime = LocalTime.now();
        }
        return myPlanReminderAdaptationFactory.getNextShowTime(list, localTime);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object buildMyPlanReminderList(Context context, Time time, FacilityUIManager facilityUIManager, Plan plan, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        List<PlanItem> planItems;
        Plan plan2;
        MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory;
        Context context2;
        Time time2;
        FacilityUIManager facilityUIManager2;
        List list;
        Object objFetchPurchaseItemReminderList;
        List list2;
        final Time time3;
        final Context context3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objFetchEntertainmentFinderItemsByFacilityIds = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchEntertainmentFinderItemsByFacilityIds);
            if (plan == null || (planItems = plan.getPlanItems()) == null || planItems.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List<PlanItem> planItems2 = plan.getPlanItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : planItems2) {
                PlanItem planItem = (PlanItem) obj;
                if (planItem.isWishItem() && Intrinsics.areEqual(planItem.getCheckIn(), Boxing.boxBoolean(false))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((PlanItem) it.next()).getFacilityId());
            }
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = context;
            anonymousClass2.L$2 = time;
            anonymousClass2.L$3 = facilityUIManager;
            anonymousClass2.L$4 = plan;
            anonymousClass2.label = 1;
            objFetchEntertainmentFinderItemsByFacilityIds = fetchEntertainmentFinderItemsByFacilityIds(facilityUIManager, arrayList2, anonymousClass2);
            if (objFetchEntertainmentFinderItemsByFacilityIds != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            plan = (Plan) anonymousClass2.L$4;
            facilityUIManager = (FacilityUIManager) anonymousClass2.L$3;
            time = (Time) anonymousClass2.L$2;
            context = (Context) anonymousClass2.L$1;
            this = (MyPlanReminderAdaptationFactory) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objFetchEntertainmentFinderItemsByFacilityIds);
        } else {
            if (i2 == 2) {
                plan2 = (Plan) anonymousClass2.L$4;
                facilityUIManager2 = (FacilityUIManager) anonymousClass2.L$3;
                time2 = (Time) anonymousClass2.L$2;
                context2 = (Context) anonymousClass2.L$1;
                myPlanReminderAdaptationFactory = (MyPlanReminderAdaptationFactory) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objFetchEntertainmentFinderItemsByFacilityIds);
                list = (List) objFetchEntertainmentFinderItemsByFacilityIds;
                Map<String, List<String>> mapFilterPurchaseItemMap = myPlanReminderAdaptationFactory.filterPurchaseItemMap(plan2.getPlanItems());
                anonymousClass2.L$0 = context2;
                anonymousClass2.L$1 = time2;
                anonymousClass2.L$2 = list;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.label = 3;
                objFetchPurchaseItemReminderList = myPlanReminderAdaptationFactory.fetchPurchaseItemReminderList(facilityUIManager2, mapFilterPurchaseItemMap, anonymousClass2);
                if (objFetchPurchaseItemReminderList != coroutine_suspended) {
                    objFetchEntertainmentFinderItemsByFacilityIds = objFetchPurchaseItemReminderList;
                    list2 = list;
                    time3 = time2;
                    context3 = context2;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) anonymousClass2.L$2;
            time3 = (Time) anonymousClass2.L$1;
            context3 = (Context) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objFetchEntertainmentFinderItemsByFacilityIds);
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(list2);
        arrayList3.addAll((List) objFetchEntertainmentFinderItemsByFacilityIds);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(MyPlanReminderAdaptationFactory.buildMyPlanReminderList$lambda$6(context3, time3, (MyPlanReminderModel) obj2));
            }
        };
        arrayList3.removeIf(new Predicate() { // from class: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return MyPlanReminderAdaptationFactory.buildMyPlanReminderList$lambda$7(function1, obj2);
            }
        });
        return arrayList3;
        MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory2 = this;
        Time time4 = time;
        FacilityUIManager facilityUIManager3 = facilityUIManager;
        String planDate = plan.getPlanDate();
        anonymousClass2.L$0 = myPlanReminderAdaptationFactory2;
        anonymousClass2.L$1 = context;
        anonymousClass2.L$2 = time4;
        anonymousClass2.L$3 = facilityUIManager3;
        anonymousClass2.L$4 = plan;
        anonymousClass2.label = 2;
        Context context4 = context;
        objFetchEntertainmentFinderItemsByFacilityIds = myPlanReminderAdaptationFactory2.fetchWishItemReminderList(context4, time4, facilityUIManager3, planDate, (List) objFetchEntertainmentFinderItemsByFacilityIds, anonymousClass2);
        if (objFetchEntertainmentFinderItemsByFacilityIds != coroutine_suspended) {
            plan2 = plan;
            myPlanReminderAdaptationFactory = myPlanReminderAdaptationFactory2;
            context2 = context4;
            time2 = time4;
            facilityUIManager2 = facilityUIManager3;
            list = (List) objFetchEntertainmentFinderItemsByFacilityIds;
            Map<String, List<String>> mapFilterPurchaseItemMap2 = myPlanReminderAdaptationFactory.filterPurchaseItemMap(plan2.getPlanItems());
            anonymousClass2.L$0 = context2;
            anonymousClass2.L$1 = time2;
            anonymousClass2.L$2 = list;
            anonymousClass2.L$3 = null;
            anonymousClass2.L$4 = null;
            anonymousClass2.label = 3;
            objFetchPurchaseItemReminderList = myPlanReminderAdaptationFactory.fetchPurchaseItemReminderList(facilityUIManager2, mapFilterPurchaseItemMap2, anonymousClass2);
            if (objFetchPurchaseItemReminderList != coroutine_suspended) {
                objFetchEntertainmentFinderItemsByFacilityIds = objFetchPurchaseItemReminderList;
                list2 = list;
                time3 = time2;
                context3 = context2;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.addAll(list2);
                arrayList4.addAll((List) objFetchEntertainmentFinderItemsByFacilityIds);
                final Function1 function2 = new Function1() { // from class: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(MyPlanReminderAdaptationFactory.buildMyPlanReminderList$lambda$6(context3, time3, (MyPlanReminderModel) obj2));
                    }
                };
                arrayList4.removeIf(new Predicate() { // from class: com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return MyPlanReminderAdaptationFactory.buildMyPlanReminderList$lambda$7(function2, obj2);
                    }
                });
                return arrayList4;
            }
        }
        return coroutine_suspended;
    }

    public final String fetchRecentShowTimeById(Context context, Time time, String facilityId, String planDateStr) {
        List<ReminderState.ReminderItem> reminders;
        Object next;
        List<String> showTimes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (planDateStr == null || planDateStr.length() == 0) {
            return null;
        }
        LocalDate localDate = LocalDate.parse(planDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(context, FinderReminderUtil.INSTANCE.reminderStateKey(time), null, ReminderState.class);
        if (reminderState == null || (reminders = reminderState.getReminders()) == null) {
            return null;
        }
        Iterator<T> it = reminders.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ReminderState.ReminderItem reminderItem = (ReminderState.ReminderItem) next;
            boolean zIsEqual = localDate.isEqual(reminderItem.getReminderDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            if (StringsKt.equals(reminderItem.getFacilityId(), facilityId, true) && zIsEqual) {
                break;
            }
        }
        ReminderState.ReminderItem reminderItem2 = (ReminderState.ReminderItem) next;
        if (reminderItem2 == null || (showTimes = reminderItem2.getShowTimes()) == null) {
            return null;
        }
        return getNextShowTime$default(INSTANCE, showTimes, null, 2, null);
    }
}
