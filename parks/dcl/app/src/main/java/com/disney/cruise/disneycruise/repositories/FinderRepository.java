package com.disney.cruise.disneycruise.repositories;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.model.SelectedFilter;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import com.disney.cruise.disneycruise.utils.VoyageDateSelectedLiveData;
import com.disney.wdpro.support.filter.FilterItem;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FinderRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J4\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000b0\u00102\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\"J,\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000b0\u00102\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013J@\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000b0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010'J8\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000b0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020\u0013J<\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010'J4\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013J.\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\"J&\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013J*\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u00102\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u00100J\"\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b0\u00102\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000bJ4\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u000b0\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\"J,\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u000b0\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013J4\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u000b0\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\"J,\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u000b0\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0013J\u001a\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u000b0\u0010H\u0086@¢\u0006\u0002\u0010\u000eJ\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u000b0\u0010J\u001a\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u000b0\u0010H\u0086@¢\u0006\u0002\u0010\u000eJ\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u000b0\u0010JH\u0010=\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u00132\b\u0010@\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010AJ@\u0010B\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u00132\b\u0010@\u001a\u0004\u0018\u00010\u0013JH\u0010C\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u00132\b\u0010@\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010AJ@\u0010D\u001a\b\u0012\u0004\u0012\u00020*0\u00102\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u00132\b\u0010@\u001a\u0004\u0018\u00010\u0013J\u0006\u0010M\u001a\u00020\tJ\u0006\u0010N\u001a\u00020OR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000b0\u00108F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010E\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b8F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006Q"}, d2 = {"Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "databaseInstance", "Lcom/disney/cruise/disneycruise/db/DCLDatabaseManager;", "voyageDateSelectedLiveData", "Lcom/disney/cruise/disneycruise/utils/VoyageDateSelectedLiveData;", "filtersCache", "", "Lcom/disney/cruise/disneycruise/model/Filter;", "getFilterTabs", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVoyageByDate", "Landroidx/lifecycle/LiveData;", "Lcom/disney/cruise/disneycruise/model/VoyageDayPort;", "newVoyageDay", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshManagerLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getRefreshManagerLiveData", "()Landroidx/lifecycle/MutableLiveData;", "selectedFilters", "Lcom/disney/wdpro/support/filter/FilterItem;", "getSelectedFilters", "()Landroidx/lifecycle/LiveData;", "getFinderActivityScheduleListByTypes", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "activityListInput", "selectedDay", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinderActivityScheduleListByTypesBlocking", "getFinderFilteredActivityScheduleLiveData", "filtersId", "types", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinderFilteredActivityScheduleLiveDataBlocking", "getFilteredActivitiesFocusPositionLiveData", "", "getFilteredActivitiesFocusPositionLiveDataBlocking", "getActivitiesFocusPositionLiveData", "getActivitiesFocusPositionLiveDataBlocking", "getFinderVenueCategories", "subfilters", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinderVenueCategoriesBlocking", "getFinderVenueList", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "categories", "getFinderVenueListBlocking", "getFinderDiningVenueList", "getFinderDiningVenueListBlocking", "getAuthenticatedFilters", "Lcom/disney/cruise/disneycruise/model/SelectedFilter;", "getAuthenticatedFiltersBlocking", "getNotAuthenticatedFilters", "getNotAuthenticatedFiltersBlocking", "getActivityScheduleListCountWithFavorites", "ids", "dayDate", "nextDayDate", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivityScheduleListCountWithFavoritesBlocking", "getActivityScheduleListCount", "getActivityScheduleListCountBlocking", "isFilterActive", "()Z", "selectedFilterIds", "getSelectedFilterIds", "()Ljava/util/List;", "selectedDate", "getSelectedDate", "()Ljava/lang/String;", "getVoyageDateSelectedLiveData", "setSelectedDay", "", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nFinderRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderRepository.kt\ncom/disney/cruise/disneycruise/repositories/FinderRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"})
public final class FinderRepository {
    private final DCLDatabaseManager databaseInstance;
    private List<? extends Filter> filtersCache;
    private final CoroutineDispatcher ioDispatcher;
    private VoyageDateSelectedLiveData voyageDateSelectedLiveData;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository", f = "FinderRepository.kt", i = {0, 1, 2}, l = {53, 61, 63}, m = "getFilterTabs", n = {"this", "$this$getFilterTabs_u24lambda_u243", "$this$getFilterTabs_u24lambda_u243"}, s = {"L$0", "L$0", "L$0"})
    static final class C11711 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11711(Continuation<? super C11711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FinderRepository.this.getFilterTabs(this);
        }
    }

    @Inject
    public FinderRepository(CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.ioDispatcher = ioDispatcher;
        DCLDatabaseManager dCLDatabaseManager = DCLDatabaseManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(dCLDatabaseManager, "getInstance(...)");
        this.databaseInstance = dCLDatabaseManager;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[PHI: r2 r10 r11
  0x0094: PHI (r2v5 int) = (r2v4 int), (r2v7 int) binds: [B:30:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r10v5 int) = (r10v3 int), (r10v13 int) binds: [B:30:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r11v13 com.disney.cruise.disneycruise.repositories.FinderRepository) = 
  (r11v12 com.disney.cruise.disneycruise.repositories.FinderRepository)
  (r11v16 com.disney.cruise.disneycruise.repositories.FinderRepository)
 binds: [B:30:0x0091, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0091 -> B:32:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getFilterTabs(kotlin.coroutines.Continuation<? super java.util.List<? extends com.disney.cruise.disneycruise.model.Filter>> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.disney.cruise.disneycruise.repositories.FinderRepository.C11711
            if (r0 == 0) goto L13
            r0 = r11
            com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$1 r0 = (com.disney.cruise.disneycruise.repositories.FinderRepository.C11711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$1 r0 = new com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L52
            if (r2 == r6) goto L4a
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            java.lang.Object r10 = r0.L$0
            com.disney.cruise.disneycruise.repositories.FinderRepository r10 = (com.disney.cruise.disneycruise.repositories.FinderRepository) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb5
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            int r10 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r7 = r0.L$0
            com.disney.cruise.disneycruise.repositories.FinderRepository r7 = (com.disney.cruise.disneycruise.repositories.FinderRepository) r7
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r7
            goto L94
        L4a:
            java.lang.Object r10 = r0.L$0
            com.disney.cruise.disneycruise.repositories.FinderRepository r10 = (com.disney.cruise.disneycruise.repositories.FinderRepository) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L73
        L52:
            kotlin.ResultKt.throwOnFailure(r11)
            com.disney.cruise.disneycruise.db.DCLDatabaseManager r11 = r10.databaseInstance
            com.disney.cruise.disneycruise.db.DCLDatabase r11 = r11.getFrontDB()
            boolean r11 = r11.inTransaction()
            if (r11 != 0) goto L78
            kotlinx.coroutines.CoroutineDispatcher r11 = r10.ioDispatcher
            com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$2 r2 = new com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$2
            r2.<init>(r3)
            r0.L$0 = r10
            r0.label = r6
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r2, r0)
            if (r11 != r1) goto L73
            goto Lb1
        L73:
            java.util.List r11 = (java.util.List) r11
            r10.filtersCache = r11
            return r11
        L78:
            java.util.List<? extends com.disney.cruise.disneycruise.model.Filter> r11 = r10.filtersCache
            if (r11 != 0) goto Lc2
            r11 = 0
            r2 = r11
            r11 = r10
            r10 = r2
            r2 = r5
        L81:
            if (r10 >= r2) goto Lbd
            r0.L$0 = r11
            r0.I$0 = r2
            r0.I$1 = r10
            r0.label = r5
            r7 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r7 != r1) goto L94
            goto Lb1
        L94:
            com.disney.cruise.disneycruise.db.DCLDatabaseManager r7 = r11.databaseInstance
            com.disney.cruise.disneycruise.db.DCLDatabase r7 = r7.getFrontDB()
            boolean r7 = r7.inTransaction()
            if (r7 != 0) goto Lbb
            kotlinx.coroutines.CoroutineDispatcher r10 = r11.ioDispatcher
            com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$4$1$1 r2 = new com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$4$1$1
            r2.<init>(r11, r3)
            r0.L$0 = r11
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r10 != r1) goto Lb2
        Lb1:
            return r1
        Lb2:
            r9 = r11
            r11 = r10
            r10 = r9
        Lb5:
            r0 = r11
            java.util.List r0 = (java.util.List) r0
            r10.filtersCache = r0
            return r11
        Lbb:
            int r10 = r10 + r6
            goto L81
        Lbd:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            return r10
        Lc2:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.cruise.disneycruise.repositories.FinderRepository.getFilterTabs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/cruise/disneycruise/model/Filter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Filter>>, Object> {
        int label;

        C11722(Continuation<? super C11722> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11722(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Filter>> continuation) {
            return ((C11722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilterTabs$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11722.invokeSuspend$lambda$0(finderRepository);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List invokeSuspend$lambda$0(FinderRepository finderRepository) {
            return finderRepository.databaseInstance.getFrontDB().filterDao().getFilterTabs();
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getVoyageByDate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lcom/disney/cruise/disneycruise/model/VoyageDayPort;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getVoyageByDate$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<VoyageDayPort>>, Object> {
        final /* synthetic */ String $newVoyageDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11872(String str, Continuation<? super C11872> continuation) {
            super(2, continuation);
            this.$newVoyageDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11872(this.$newVoyageDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<VoyageDayPort>> continuation) {
            return ((C11872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final String str = this.$newVoyageDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getVoyageByDate$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11872.invokeSuspend$lambda$0(finderRepository, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, String str) {
            return finderRepository.databaseInstance.getFrontDB().voyageDayDao().getLiveDataVoyageByDate(str);
        }
    }

    public final Object getVoyageByDate(String str, Continuation<? super LiveData<VoyageDayPort>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11872(str, null), continuation);
    }

    public final MutableLiveData<Boolean> getRefreshManagerLiveData() {
        MutableLiveData<Boolean> contentRefreshLiveData = RefreshManager.getInstance().getContentRefreshLiveData();
        Intrinsics.checkNotNullExpressionValue(contentRefreshLiveData, "getContentRefreshLiveData(...)");
        return contentRefreshLiveData;
    }

    public final LiveData<List<FilterItem>> getSelectedFilters() {
        LiveData<List<FilterItem>> selectedFilters = FilterSession.getInstance().getSelectedFilters();
        Intrinsics.checkNotNullExpressionValue(selectedFilters, "getSelectedFilters(...)");
        return selectedFilters;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderActivityScheduleListByTypes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderActivityScheduleListByTypes$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>>, Object> {
        final /* synthetic */ List<String> $activityListInput;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11752(List<String> list, String str, Continuation<? super C11752> continuation) {
            super(2, continuation);
            this.$activityListInput = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11752(this.$activityListInput, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<ScheduleElement>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
            return ((C11752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$activityListInput;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderActivityScheduleListByTypes$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11752.invokeSuspend$lambda$0(finderRepository, list, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, String str) {
            Flow<List<ScheduleElement>> finderActivityScheduleListByTypes = finderRepository.databaseInstance.getFrontDB().finderDao().getFinderActivityScheduleListByTypes(list, str, DateUtils.addTimeToLocalDate(str, TimeUnit.DAYS.toMillis(1L)));
            Intrinsics.checkNotNullExpressionValue(finderActivityScheduleListByTypes, "getFinderActivityScheduleListByTypes(...)");
            return FlowLiveDataConversions.asLiveData$default(finderActivityScheduleListByTypes, null, 0L, 3, null);
        }
    }

    public final Object getFinderActivityScheduleListByTypes(List<String> list, String str, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11752(list, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderActivityScheduleListByTypesBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderActivityScheduleListByTypesBlocking$1", f = "FinderRepository.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C11761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>>, Object> {
        final /* synthetic */ List<String> $activityListInput;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11761(List<String> list, String str, Continuation<? super C11761> continuation) {
            super(2, continuation);
            this.$activityListInput = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11761(this.$activityListInput, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<ScheduleElement>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
            return ((C11761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$activityListInput;
            String str = this.$selectedDay;
            this.label = 1;
            Object finderActivityScheduleListByTypes = finderRepository.getFinderActivityScheduleListByTypes(list, str, this);
            return finderActivityScheduleListByTypes == coroutine_suspended ? coroutine_suspended : finderActivityScheduleListByTypes;
        }
    }

    public final LiveData<List<ScheduleElement>> getFinderActivityScheduleListByTypesBlocking(List<String> activityListInput, String selectedDay) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11761(activityListInput, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderFilteredActivityScheduleLiveData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderFilteredActivityScheduleLiveData$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>>, Object> {
        final /* synthetic */ List<String> $filtersId;
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11792(List<String> list, List<String> list2, String str, Continuation<? super C11792> continuation) {
            super(2, continuation);
            this.$filtersId = list;
            this.$types = list2;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11792(this.$filtersId, this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<ScheduleElement>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
            return ((C11792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final List<String> list = this.$filtersId;
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list2 = this.$types;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderFilteredActivityScheduleLiveData$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11792.invokeSuspend$lambda$0(list, finderRepository, list2, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(List list, FinderRepository finderRepository, List list2, String str) {
            if (list.contains("favorites;type=filter")) {
                Flow<List<ScheduleElement>> finderActivityScheduleListWithFavorites = finderRepository.databaseInstance.getFrontDB().finderDao().getFinderActivityScheduleListWithFavorites(list, list2, str, DateUtils.addTimeToLocalDate(str, TimeUnit.DAYS.toMillis(1L)));
                Intrinsics.checkNotNullExpressionValue(finderActivityScheduleListWithFavorites, "getFinderActivityScheduleListWithFavorites(...)");
                return FlowLiveDataConversions.asLiveData$default(finderActivityScheduleListWithFavorites, null, 0L, 3, null);
            }
            Flow<List<ScheduleElement>> finderActivityScheduleList = finderRepository.databaseInstance.getFrontDB().finderDao().getFinderActivityScheduleList(list, list2, str, DateUtils.addTimeToLocalDate(str, TimeUnit.DAYS.toMillis(1L)));
            Intrinsics.checkNotNullExpressionValue(finderActivityScheduleList, "getFinderActivityScheduleList(...)");
            return FlowLiveDataConversions.asLiveData$default(finderActivityScheduleList, null, 0L, 3, null);
        }
    }

    public final Object getFinderFilteredActivityScheduleLiveData(List<String> list, List<String> list2, String str, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11792(list, list2, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderFilteredActivityScheduleLiveDataBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/ScheduleElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderFilteredActivityScheduleLiveDataBlocking$1", f = "FinderRepository.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class C11801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>>, Object> {
        final /* synthetic */ List<String> $filtersId;
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11801(List<String> list, List<String> list2, String str, Continuation<? super C11801> continuation) {
            super(2, continuation);
            this.$filtersId = list;
            this.$types = list2;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11801(this.$filtersId, this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends ScheduleElement>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<ScheduleElement>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<ScheduleElement>>> continuation) {
            return ((C11801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$filtersId;
            List<String> list2 = this.$types;
            String str = this.$selectedDay;
            this.label = 1;
            Object finderFilteredActivityScheduleLiveData = finderRepository.getFinderFilteredActivityScheduleLiveData(list, list2, str, this);
            return finderFilteredActivityScheduleLiveData == coroutine_suspended ? coroutine_suspended : finderFilteredActivityScheduleLiveData;
        }
    }

    public final LiveData<List<ScheduleElement>> getFinderFilteredActivityScheduleLiveDataBlocking(List<String> filtersId, List<String> types, String selectedDay) {
        Intrinsics.checkNotNullParameter(filtersId, "filtersId");
        Intrinsics.checkNotNullParameter(selectedDay, "selectedDay");
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11801(filtersId, types, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilteredActivitiesFocusPositionLiveData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFilteredActivitiesFocusPositionLiveData$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ List<String> $filtersId;
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11732(List<String> list, List<String> list2, String str, Continuation<? super C11732> continuation) {
            super(2, continuation);
            this.$filtersId = list;
            this.$types = list2;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11732(this.$filtersId, this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final List<String> list = this.$filtersId;
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list2 = this.$types;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilteredActivitiesFocusPositionLiveData$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11732.invokeSuspend$lambda$0(list, finderRepository, list2, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(List list, FinderRepository finderRepository, List list2, String str) {
            if (list.contains("favorites;type=filter")) {
                Flow<Integer> filterWithFavoriteFocusPosition = finderRepository.databaseInstance.getFrontDB().finderDao().getFilterWithFavoriteFocusPosition(list, list2, str, DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
                Intrinsics.checkNotNullExpressionValue(filterWithFavoriteFocusPosition, "getFilterWithFavoriteFocusPosition(...)");
                return FlowLiveDataConversions.asLiveData$default(filterWithFavoriteFocusPosition, null, 0L, 3, null);
            }
            Flow<Integer> filterFocusPosition = finderRepository.databaseInstance.getFrontDB().finderDao().getFilterFocusPosition(list, list2, str, DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
            Intrinsics.checkNotNullExpressionValue(filterFocusPosition, "getFilterFocusPosition(...)");
            return FlowLiveDataConversions.asLiveData$default(filterFocusPosition, null, 0L, 3, null);
        }
    }

    public final Object getFilteredActivitiesFocusPositionLiveData(List<String> list, List<String> list2, String str, Continuation<? super LiveData<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11732(list, list2, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFilteredActivitiesFocusPositionLiveDataBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFilteredActivitiesFocusPositionLiveDataBlocking$1", f = "FinderRepository.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class C11741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ List<String> $filtersId;
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11741(List<String> list, List<String> list2, String str, Continuation<? super C11741> continuation) {
            super(2, continuation);
            this.$filtersId = list;
            this.$types = list2;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11741(this.$filtersId, this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$filtersId;
            List<String> list2 = this.$types;
            String str = this.$selectedDay;
            this.label = 1;
            Object filteredActivitiesFocusPositionLiveData = finderRepository.getFilteredActivitiesFocusPositionLiveData(list, list2, str, this);
            return filteredActivitiesFocusPositionLiveData == coroutine_suspended ? coroutine_suspended : filteredActivitiesFocusPositionLiveData;
        }
    }

    public final LiveData<Integer> getFilteredActivitiesFocusPositionLiveDataBlocking(List<String> filtersId, List<String> types, String selectedDay) {
        Intrinsics.checkNotNullParameter(filtersId, "filtersId");
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11741(filtersId, types, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivitiesFocusPositionLiveData$2, reason: invalid class name */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivitiesFocusPositionLiveData$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$types = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new AnonymousClass2(this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$types;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivitiesFocusPositionLiveData$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.AnonymousClass2.invokeSuspend$lambda$0(finderRepository, list, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, String str) {
            Flow<Integer> focusPosition = finderRepository.databaseInstance.getFrontDB().finderDao().getFocusPosition(list, str, DateUtils.formatLocalDateTime(OnBoardDateUtils.getCurrentDate()));
            Intrinsics.checkNotNullExpressionValue(focusPosition, "getFocusPosition(...)");
            return FlowLiveDataConversions.asLiveData$default(focusPosition, null, 0L, 3, null);
        }
    }

    public final Object getActivitiesFocusPositionLiveData(List<String> list, String str, Continuation<? super LiveData<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivitiesFocusPositionLiveDataBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivitiesFocusPositionLiveDataBlocking$1", f = "FinderRepository.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $selectedDay;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<String> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$types = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new AnonymousClass1(this.$types, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$types;
            String str = this.$selectedDay;
            this.label = 1;
            Object activitiesFocusPositionLiveData = finderRepository.getActivitiesFocusPositionLiveData(list, str, this);
            return activitiesFocusPositionLiveData == coroutine_suspended ? coroutine_suspended : activitiesFocusPositionLiveData;
        }
    }

    public final LiveData<Integer> getActivitiesFocusPositionLiveDataBlocking(List<String> types, String selectedDay) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(types, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueCategories$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueCategories$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends String>>>, Object> {
        final /* synthetic */ List<String> $subfilters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11812(List<String> list, Continuation<? super C11812> continuation) {
            super(2, continuation);
            this.$subfilters = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11812(this.$subfilters, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<String>>> continuation) {
            return ((C11812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$subfilters;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueCategories$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11812.invokeSuspend$lambda$0(finderRepository, list);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list) {
            return finderRepository.databaseInstance.getFrontDB().filterCategoryDao().getCategories(list);
        }
    }

    public final Object getFinderVenueCategories(List<String> list, Continuation<? super LiveData<List<String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11812(list, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueCategoriesBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueCategoriesBlocking$1", f = "FinderRepository.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
    static final class C11821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends String>>>, Object> {
        final /* synthetic */ List<String> $subfilters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11821(List<String> list, Continuation<? super C11821> continuation) {
            super(2, continuation);
            this.$subfilters = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11821(this.$subfilters, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<String>>> continuation) {
            return ((C11821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$subfilters;
            this.label = 1;
            Object finderVenueCategories = finderRepository.getFinderVenueCategories(list, this);
            return finderVenueCategories == coroutine_suspended ? coroutine_suspended : finderVenueCategories;
        }
    }

    public final LiveData<List<String>> getFinderVenueCategoriesBlocking(List<String> subfilters) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11821(subfilters, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueList$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11832 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>>, Object> {
        final /* synthetic */ List<String> $categories;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11832(List<String> list, String str, Continuation<? super C11832> continuation) {
            super(2, continuation);
            this.$categories = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11832(this.$categories, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<FinderVenueInfo>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
            return ((C11832) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$categories;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueList$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11832.invokeSuspend$lambda$0(finderRepository, list, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, String str) {
            Flow<List<FinderVenueInfo>> finderVenueList = finderRepository.databaseInstance.getFrontDB().finderDao().getFinderVenueList(list, str);
            Intrinsics.checkNotNullExpressionValue(finderVenueList, "getFinderVenueList(...)");
            return FlowLiveDataConversions.asLiveData$default(finderVenueList, null, 0L, 3, null);
        }
    }

    public final Object getFinderVenueList(List<String> list, String str, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11832(list, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueListBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderVenueListBlocking$1", f = "FinderRepository.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    static final class C11841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>>, Object> {
        final /* synthetic */ List<String> $categories;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11841(List<String> list, String str, Continuation<? super C11841> continuation) {
            super(2, continuation);
            this.$categories = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11841(this.$categories, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<FinderVenueInfo>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
            return ((C11841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$categories;
            String str = this.$selectedDay;
            this.label = 1;
            Object finderVenueList = finderRepository.getFinderVenueList(list, str, this);
            return finderVenueList == coroutine_suspended ? coroutine_suspended : finderVenueList;
        }
    }

    public final LiveData<List<FinderVenueInfo>> getFinderVenueListBlocking(List<String> categories, String selectedDay) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11841(categories, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderDiningVenueList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderDiningVenueList$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>>, Object> {
        final /* synthetic */ List<String> $categories;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11772(List<String> list, String str, Continuation<? super C11772> continuation) {
            super(2, continuation);
            this.$categories = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11772(this.$categories, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<FinderVenueInfo>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
            return ((C11772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$categories;
                final String str = this.$selectedDay;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderDiningVenueList$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11772.invokeSuspend$lambda$0(finderRepository, list, str);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, String str) {
            Flow<List<FinderVenueInfo>> finderDiningVenueList = finderRepository.databaseInstance.getFrontDB().finderDao().getFinderDiningVenueList(list, str);
            Intrinsics.checkNotNullExpressionValue(finderDiningVenueList, "getFinderDiningVenueList(...)");
            return FlowLiveDataConversions.asLiveData$default(finderDiningVenueList, null, 0L, 3, null);
        }
    }

    public final Object getFinderDiningVenueList(List<String> list, String str, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11772(list, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderDiningVenueListBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/FinderVenueInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getFinderDiningVenueListBlocking$1", f = "FinderRepository.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    static final class C11781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>>, Object> {
        final /* synthetic */ List<String> $categories;
        final /* synthetic */ String $selectedDay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11781(List<String> list, String str, Continuation<? super C11781> continuation) {
            super(2, continuation);
            this.$categories = list;
            this.$selectedDay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11781(this.$categories, this.$selectedDay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends FinderVenueInfo>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<FinderVenueInfo>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<FinderVenueInfo>>> continuation) {
            return ((C11781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$categories;
            String str = this.$selectedDay;
            this.label = 1;
            Object finderDiningVenueList = finderRepository.getFinderDiningVenueList(list, str, this);
            return finderDiningVenueList == coroutine_suspended ? coroutine_suspended : finderDiningVenueList;
        }
    }

    public final LiveData<List<FinderVenueInfo>> getFinderDiningVenueListBlocking(List<String> categories, String selectedDay) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11781(categories, selectedDay, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getAuthenticatedFilters$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/SelectedFilter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getAuthenticatedFilters$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>>, Object> {
        int label;

        C11692(Continuation<? super C11692> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11692(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<SelectedFilter>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
            return ((C11692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getAuthenticatedFilters$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11692.invokeSuspend$lambda$0(finderRepository);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository) {
            return finderRepository.databaseInstance.getFrontDB().filterDao().getAuthenticatedFilters();
        }
    }

    public final Object getAuthenticatedFilters(Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11692(null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getAuthenticatedFiltersBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/SelectedFilter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getAuthenticatedFiltersBlocking$1", f = "FinderRepository.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    static final class C11701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>>, Object> {
        int label;

        C11701(Continuation<? super C11701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11701(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<SelectedFilter>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
            return ((C11701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            this.label = 1;
            Object authenticatedFilters = finderRepository.getAuthenticatedFilters(this);
            return authenticatedFilters == coroutine_suspended ? coroutine_suspended : authenticatedFilters;
        }
    }

    public final LiveData<List<SelectedFilter>> getAuthenticatedFiltersBlocking() {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11701(null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getNotAuthenticatedFilters$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/SelectedFilter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getNotAuthenticatedFilters$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>>, Object> {
        int label;

        C11852(Continuation<? super C11852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11852(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<SelectedFilter>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
            return ((C11852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getNotAuthenticatedFilters$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11852.invokeSuspend$lambda$0(finderRepository);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository) {
            return finderRepository.databaseInstance.getFrontDB().filterDao().getNotAuthenticatedFilters();
        }
    }

    public final Object getNotAuthenticatedFilters(Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11852(null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getNotAuthenticatedFiltersBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/cruise/disneycruise/model/SelectedFilter;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getNotAuthenticatedFiltersBlocking$1", f = "FinderRepository.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    static final class C11861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>>, Object> {
        int label;

        C11861(Continuation<? super C11861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<List<? extends SelectedFilter>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super LiveData<List<SelectedFilter>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveData<List<SelectedFilter>>> continuation) {
            return ((C11861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            this.label = 1;
            Object notAuthenticatedFilters = finderRepository.getNotAuthenticatedFilters(this);
            return notAuthenticatedFilters == coroutine_suspended ? coroutine_suspended : notAuthenticatedFilters;
        }
    }

    public final LiveData<List<SelectedFilter>> getNotAuthenticatedFiltersBlocking() {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11861(null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountWithFavorites$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountWithFavorites$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $dayDate;
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ String $nextDayDate;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11672(List<String> list, List<String> list2, String str, String str2, Continuation<? super C11672> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$types = list2;
            this.$dayDate = str;
            this.$nextDayDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11672(this.$ids, this.$types, this.$dayDate, this.$nextDayDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$ids;
                final List<String> list2 = this.$types;
                final String str = this.$dayDate;
                final String str2 = this.$nextDayDate;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountWithFavorites$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11672.invokeSuspend$lambda$0(finderRepository, list, list2, str, str2);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, List list2, String str, String str2) {
            Flow<Integer> activityScheduleListCountWithFavorites = finderRepository.databaseInstance.getFrontDB().finderDao().getActivityScheduleListCountWithFavorites(list, list2, str, str2);
            Intrinsics.checkNotNullExpressionValue(activityScheduleListCountWithFavorites, "getActivityScheduleListCountWithFavorites(...)");
            return FlowLiveDataConversions.asLiveData$default(activityScheduleListCountWithFavorites, null, 0L, 3, null);
        }
    }

    public final Object getActivityScheduleListCountWithFavorites(List<String> list, List<String> list2, String str, String str2, Continuation<? super LiveData<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11672(list, list2, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountWithFavoritesBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountWithFavoritesBlocking$1", f = "FinderRepository.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
    static final class C11681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $dayDate;
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ String $nextDayDate;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11681(List<String> list, List<String> list2, String str, String str2, Continuation<? super C11681> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$types = list2;
            this.$dayDate = str;
            this.$nextDayDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11681(this.$ids, this.$types, this.$dayDate, this.$nextDayDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$ids;
            List<String> list2 = this.$types;
            String str = this.$dayDate;
            String str2 = this.$nextDayDate;
            this.label = 1;
            Object activityScheduleListCountWithFavorites = finderRepository.getActivityScheduleListCountWithFavorites(list, list2, str, str2, this);
            return activityScheduleListCountWithFavorites == coroutine_suspended ? coroutine_suspended : activityScheduleListCountWithFavorites;
        }
    }

    public final LiveData<Integer> getActivityScheduleListCountWithFavoritesBlocking(List<String> ids, List<String> types, String dayDate, String nextDayDate) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11681(ids, types, dayDate, nextDayDate, null), 1, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCount$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCount$2", f = "FinderRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $dayDate;
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ String $nextDayDate;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11652(List<String> list, List<String> list2, String str, String str2, Continuation<? super C11652> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$types = list2;
            this.$dayDate = str;
            this.$nextDayDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11652(this.$ids, this.$types, this.$dayDate, this.$nextDayDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DCLDatabase frontDB = FinderRepository.this.databaseInstance.getFrontDB();
                final FinderRepository finderRepository = FinderRepository.this;
                final List<String> list = this.$ids;
                final List<String> list2 = this.$types;
                final String str = this.$dayDate;
                final String str2 = this.$nextDayDate;
                return frontDB.runInTransaction(new Callable() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCount$2$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return FinderRepository.C11652.invokeSuspend$lambda$0(finderRepository, list, list2, str, str2);
                    }
                });
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LiveData invokeSuspend$lambda$0(FinderRepository finderRepository, List list, List list2, String str, String str2) {
            Flow<Integer> activityScheduleListCount = finderRepository.databaseInstance.getFrontDB().finderDao().getActivityScheduleListCount(list, list2, str, str2);
            Intrinsics.checkNotNullExpressionValue(activityScheduleListCount, "getActivityScheduleListCount(...)");
            return FlowLiveDataConversions.asLiveData$default(activityScheduleListCount, null, 0L, 3, null);
        }
    }

    public final Object getActivityScheduleListCount(List<String> list, List<String> list2, String str, String str2, Continuation<? super LiveData<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11652(list, list2, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FinderRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.FinderRepository$getActivityScheduleListCountBlocking$1", f = "FinderRepository.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    static final class C11661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveData<Integer>>, Object> {
        final /* synthetic */ String $dayDate;
        final /* synthetic */ List<String> $ids;
        final /* synthetic */ String $nextDayDate;
        final /* synthetic */ List<String> $types;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11661(List<String> list, List<String> list2, String str, String str2, Continuation<? super C11661> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$types = list2;
            this.$dayDate = str;
            this.$nextDayDate = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FinderRepository.this.new C11661(this.$ids, this.$types, this.$dayDate, this.$nextDayDate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveData<Integer>> continuation) {
            return ((C11661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FinderRepository finderRepository = FinderRepository.this;
            List<String> list = this.$ids;
            List<String> list2 = this.$types;
            String str = this.$dayDate;
            String str2 = this.$nextDayDate;
            this.label = 1;
            Object activityScheduleListCount = finderRepository.getActivityScheduleListCount(list, list2, str, str2, this);
            return activityScheduleListCount == coroutine_suspended ? coroutine_suspended : activityScheduleListCount;
        }
    }

    public final LiveData<Integer> getActivityScheduleListCountBlocking(List<String> ids, List<String> types, String dayDate, String nextDayDate) {
        return (LiveData) BuildersKt__BuildersKt.runBlocking$default(null, new C11661(ids, types, dayDate, nextDayDate, null), 1, null);
    }

    public final boolean isFilterActive() {
        return FilterSession.getInstance().isFilterActive();
    }

    public final List<String> getSelectedFilterIds() {
        List<String> selectedFilterIds = FilterSession.getInstance().getSelectedFilterIds();
        Intrinsics.checkNotNullExpressionValue(selectedFilterIds, "getSelectedFilterIds(...)");
        return selectedFilterIds;
    }

    public final String getSelectedDate() {
        String localDate = DateUtils.formatLocalDate(UserDataSession.getInstance().getDaySelectDate());
        Intrinsics.checkNotNullExpressionValue(localDate, "formatLocalDate(...)");
        return localDate;
    }

    public final VoyageDateSelectedLiveData getVoyageDateSelectedLiveData() {
        if (this.voyageDateSelectedLiveData == null) {
            VoyageDateSelectedLiveData voyageDateSelectedLiveData = new VoyageDateSelectedLiveData();
            this.voyageDateSelectedLiveData = voyageDateSelectedLiveData;
            Intrinsics.checkNotNull(voyageDateSelectedLiveData);
            voyageDateSelectedLiveData.addSource(getRefreshManagerLiveData(), new FinderRepository$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.repositories.FinderRepository$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FinderRepository.getVoyageDateSelectedLiveData$lambda$4(this.f$0, (Boolean) obj);
                }
            }));
        }
        VoyageDateSelectedLiveData voyageDateSelectedLiveData2 = this.voyageDateSelectedLiveData;
        Intrinsics.checkNotNull(voyageDateSelectedLiveData2);
        return voyageDateSelectedLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVoyageDateSelectedLiveData$lambda$4(FinderRepository finderRepository, Boolean bool) {
        finderRepository.setSelectedDay();
        return Unit.INSTANCE;
    }

    public final void setSelectedDay() {
        String localDate = DateUtils.formatLocalDate(UserDataSession.getInstance().getDaySelectDate());
        VoyageDateSelectedLiveData voyageDateSelectedLiveData = this.voyageDateSelectedLiveData;
        Intrinsics.checkNotNull(voyageDateSelectedLiveData);
        voyageDateSelectedLiveData.setValue(localDate);
    }
}
