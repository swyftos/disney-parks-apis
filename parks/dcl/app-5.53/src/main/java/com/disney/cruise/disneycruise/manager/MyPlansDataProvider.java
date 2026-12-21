package com.disney.cruise.disneycruise.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.List;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MyPlansDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0094@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H\u0082@¢\u0006\u0002\u0010\u0011J4\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MyPlansDataProvider;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "Lcom/disney/cruise/disneycruise/model/VoyageDay;", "mock", "", "onBoardBookableToggleEnabled", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(ZZLkotlinx/coroutines/CoroutineDispatcher;)V", "(Z)V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupPlans", "plans", "Lcom/disney/cruise/disneycruise/model/Plan;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addItineraryToVoyageDayMap", "", "mapVoyageDays", "Ljava/util/SortedMap;", "", "itineraryDate", "plan", "voyageDay", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyPlansDataProvider extends DatabaseHandler<List<? extends VoyageDay>> {
    private final boolean onBoardBookableToggleEnabled;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MyPlansDataProvider$groupPlans$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyPlansDataProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MyPlansDataProvider", f = "MyPlansDataProvider.kt", i = {0, 0, 0, 0}, l = {45}, m = "groupPlans", n = {"this", "mapVoyageDays", "plan", "nextItineraryDay"}, s = {"L$0", "L$1", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPlansDataProvider.this.groupPlans(null, this);
        }
    }

    public /* synthetic */ MyPlansDataProvider(boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlansDataProvider(boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher) {
        super(z, coroutineDispatcher);
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        this.onBoardBookableToggleEnabled = z2;
    }

    public MyPlansDataProvider(boolean z) {
        this(false, z, null, 4, null);
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super List<? extends VoyageDay>> continuation) {
        List<Plan> allMyPlans = DCLDatabaseManager.getInstance().getFrontDB().itineraryDao().getAllMyPlans(DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
        Intrinsics.checkNotNull(allMyPlans);
        return groupPlans(allMyPlans, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c9 -> B:29:0x00cc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object groupPlans(java.util.List<? extends com.disney.cruise.disneycruise.model.Plan> r10, kotlin.coroutines.Continuation<? super java.util.List<? extends com.disney.cruise.disneycruise.model.VoyageDay>> r11) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.cruise.disneycruise.manager.MyPlansDataProvider.groupPlans(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void addItineraryToVoyageDayMap(SortedMap<String, VoyageDay> mapVoyageDays, String itineraryDate, Plan plan, VoyageDay voyageDay) {
        if (!mapVoyageDays.containsKey(itineraryDate)) {
            voyageDay.addPlan(plan);
            voyageDay.setPortName(DCLDatabaseManager.getInstance().getFrontDB().portDao().getNameById(voyageDay.getPortId()));
            mapVoyageDays.put(itineraryDate, voyageDay);
        } else {
            VoyageDay voyageDay2 = mapVoyageDays.get(itineraryDate);
            if (voyageDay2 != null) {
                voyageDay2.addPlan(plan);
            }
        }
    }
}
