package com.disney.dpep_database.event_channels;

import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.dpep_database.util.managers.FacilityInfoDao;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.google.common.collect.n1;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u0018\u001a\u00020\u00152\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u001aj\b\u0012\u0004\u0012\u00020\u0011`\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/dpep_database/event_channels/FacilityDataEventHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", PassesResourceConstants.AffiliationConstants.NAME, "", "getName", "()Ljava/lang/String;", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "mainHandler", "Landroid/os/Handler;", "releaseCallback", "Lcom/disney/dpep_database/util/managers/FacilityInfoDao$FacilityInfoDisposable;", "setupExecutor", "Ljava/util/concurrent/Executor;", "lock", "", "generation", "", "onListen", "", "arguments", "events", "streamToFlutter", "facilityInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "onCancel", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FacilityDataEventHandler implements EventChannel.StreamHandler {

    @Nullable
    private EventChannel.EventSink eventSink;
    private volatile long generation;

    @NotNull
    private final Object lock;

    @NotNull
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Nullable
    private volatile FacilityInfoDao.FacilityInfoDisposable releaseCallback;

    @NotNull
    private final Executor setupExecutor;

    public FacilityDataEventHandler() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.setupExecutor = executorServiceNewSingleThreadExecutor;
        this.lock = new Object();
        DpepDatabaseUtils.INSTANCE.getTaggedLog(getName() + " - has been initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCancel$lambda$1(Ref.ObjectRef objectRef) {
        ((FacilityInfoDao.FacilityInfoDisposable) objectRef.element).dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onListen$lambda$1(Object obj, final FacilityDataEventHandler facilityDataEventHandler, Ref.LongRef longRef) {
        boolean z;
        try {
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                throw new IllegalArgumentException("FacilityDataEventHandler.arguments must be a Map");
            }
            Object obj2 = map.get(MethodChannelParams.FILTERS);
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 == null) {
                throw new IllegalArgumentException("'filters' must be provided. Valid values: 'specificFacilities', 'facet'");
            }
            Object obj3 = map2.get(MethodChannelParams.IDS);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            FacilityInfoDao.FacilityInfoDisposable facilitiesInfo = FacilityInfoDao.INSTANCE.getFacilitiesInfo((List) obj3, new FacilityInfoDao.FacilityInfoCallback() { // from class: com.disney.dpep_database.event_channels.FacilityDataEventHandler$onListen$2$facilityInfoCallback$1
                @Override // com.disney.dpep_database.util.managers.FacilityInfoDao.FacilityInfoCallback
                public void onResult(ArrayList<Object> facilityInfoList) {
                    Intrinsics.checkNotNullParameter(facilityInfoList, "facilityInfoList");
                    this.this$0.streamToFlutter(facilityInfoList);
                }
            });
            synchronized (facilityDataEventHandler.lock) {
                try {
                    z = longRef.element == facilityDataEventHandler.generation && facilityDataEventHandler.eventSink != null;
                    if (z) {
                        facilityDataEventHandler.releaseCallback = facilitiesInfo;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                return;
            }
            DpepDatabaseUtils.INSTANCE.getTaggedLog(facilityDataEventHandler.getName() + " - setup superseded; disposing newly registered observers");
            facilitiesInfo.dispose();
        } catch (Exception e) {
            DpepDatabaseUtils.INSTANCE.getTaggedLog(facilityDataEventHandler.getName() + " - Error: " + e.getMessage());
            ArrayList<Object> arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            facilityDataEventHandler.streamToFlutter(arrayListI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void streamToFlutter(final ArrayList<Object> facilityInfoList) {
        DpepDatabaseUtils.INSTANCE.getTaggedLog(getName() + " - streamToFlutter. FacilitiesInfoList: " + facilityInfoList.size());
        this.mainHandler.post(new Runnable() { // from class: com.disney.dpep_database.event_channels.c
            @Override // java.lang.Runnable
            public final void run() {
                FacilityDataEventHandler.streamToFlutter$lambda$0(this.a, facilityInfoList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void streamToFlutter$lambda$0(FacilityDataEventHandler facilityDataEventHandler, ArrayList arrayList) {
        EventChannel.EventSink eventSink = facilityDataEventHandler.eventSink;
        if (eventSink != null) {
            eventSink.success(arrayList);
        }
    }

    @NotNull
    public final String getName() {
        return "dpep_database/FacilityDataEventHandler";
    }

    public void onCancel(@Nullable Object arguments) {
        long jNanoTime = System.nanoTime();
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils.getTaggedLog(getName() + " - shutting down event handler.");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.lock) {
            this.eventSink = null;
            this.generation++;
            objectRef.element = this.releaseCallback;
            this.releaseCallback = null;
            Unit unit = Unit.INSTANCE;
        }
        if (objectRef.element != null) {
            this.setupExecutor.execute(new Runnable() { // from class: com.disney.dpep_database.event_channels.a
                @Override // java.lang.Runnable
                public final void run() {
                    FacilityDataEventHandler.onCancel$lambda$1(objectRef);
                }
            });
        }
        double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
        dpepDatabaseUtils.getTaggedLog(getName() + " - onCancel main-thread time=" + dNanoTime + "ms");
    }

    public void onListen(@Nullable final Object arguments, @Nullable EventChannel.EventSink events) {
        DpepDatabaseUtils.INSTANCE.getTaggedLog(getName() + " - Listener started.");
        final Ref.LongRef longRef = new Ref.LongRef();
        synchronized (this.lock) {
            this.eventSink = events;
            this.generation++;
            longRef.element = this.generation;
            Unit unit = Unit.INSTANCE;
        }
        this.setupExecutor.execute(new Runnable() { // from class: com.disney.dpep_database.event_channels.b
            @Override // java.lang.Runnable
            public final void run() {
                FacilityDataEventHandler.onListen$lambda$1(arguments, this, longRef);
            }
        });
    }
}
