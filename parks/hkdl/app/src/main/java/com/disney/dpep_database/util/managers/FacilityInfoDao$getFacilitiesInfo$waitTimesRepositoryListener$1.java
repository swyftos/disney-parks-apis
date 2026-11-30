package com.disney.dpep_database.util.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096\u0002¨\u0006\u0007"}, d2 = {"com/disney/dpep_database/util/managers/FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", C4Constants.LogDomain.DEFAULT, "invoke", "waitTimes", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1 implements Function1<List<? extends WaitTimeInfo>, Unit> {
    final /* synthetic */ Ref.ObjectRef<List<Facility>> $facilitiesFound;
    final /* synthetic */ FacilityInfoDao.FacilityInfoCallback $facilityInfoCallback;
    final /* synthetic */ Ref.BooleanRef $hasCalledCallback;
    final /* synthetic */ ReentrantReadWriteLock $lock;
    final /* synthetic */ Ref.ObjectRef<List<Schedule>> $todaySchedules;
    final /* synthetic */ Ref.ObjectRef<List<WaitTimeInfo>> $waitTimesFound;

    FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1(ReentrantReadWriteLock reentrantReadWriteLock, Ref.ObjectRef<List<WaitTimeInfo>> objectRef, Ref.BooleanRef booleanRef, Ref.ObjectRef<List<Facility>> objectRef2, Ref.ObjectRef<List<Schedule>> objectRef3, FacilityInfoDao.FacilityInfoCallback facilityInfoCallback) {
        this.$lock = reentrantReadWriteLock;
        this.$waitTimesFound = objectRef;
        this.$hasCalledCallback = booleanRef;
        this.$facilitiesFound = objectRef2;
        this.$todaySchedules = objectRef3;
        this.$facilityInfoCallback = facilityInfoCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(List list, List list2, List list3, FacilityInfoDao.FacilityInfoCallback facilityInfoCallback) {
        FacilityInfoDao facilityInfoDao = FacilityInfoDao.INSTANCE;
        facilityInfoCallback.onResult(facilityInfoDao.processFacilityData(facilityInfoDao.getFacilityInfoList(list, list2, list3)));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<? extends WaitTimeInfo>) obj);
        return Unit.INSTANCE;
    }

    public void invoke(List<? extends WaitTimeInfo> waitTimes) {
        Intrinsics.checkNotNullParameter(waitTimes, "waitTimes");
        DpepDatabaseUtils.INSTANCE.getTaggedLog("LiveUpdate - waitTimesRepositoryListener invoked");
        ReentrantReadWriteLock reentrantReadWriteLock = this.$lock;
        Ref.ObjectRef<List<WaitTimeInfo>> objectRef = this.$waitTimesFound;
        Ref.BooleanRef booleanRef = this.$hasCalledCallback;
        Ref.ObjectRef<List<Facility>> objectRef2 = this.$facilitiesFound;
        Ref.ObjectRef<List<Schedule>> objectRef3 = this.$todaySchedules;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            objectRef.element = waitTimes;
            boolean z = booleanRef.element;
            boolean z2 = z || !(objectRef2.element == null || objectRef3.element == null || waitTimes == null);
            if (z2 && !z) {
                booleanRef.element = true;
            }
            List listEmptyList = (List) objectRef2.element;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List listEmptyList2 = (List) objectRef3.element;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List listEmptyList3 = (List) objectRef.element;
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            Tuple4 tuple4 = new Tuple4(listEmptyList, listEmptyList2, listEmptyList3, Boolean.valueOf(z2));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            final List list = (List) tuple4.component1();
            final List list2 = (List) tuple4.component2();
            final List list3 = (List) tuple4.component3();
            if (((Boolean) tuple4.component4()).booleanValue()) {
                Executor executor = FacilityInfoDao.processingExecutor;
                final FacilityInfoDao.FacilityInfoCallback facilityInfoCallback = this.$facilityInfoCallback;
                executor.execute(new Runnable() { // from class: com.disney.dpep_database.util.managers.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        FacilityInfoDao$getFacilitiesInfo$waitTimesRepositoryListener$1.invoke$lambda$1(list, list2, list3, facilityInfoCallback);
                    }
                });
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
