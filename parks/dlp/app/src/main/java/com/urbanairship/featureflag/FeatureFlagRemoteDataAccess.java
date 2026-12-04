package com.urbanairship.featureflag;

import com.urbanairship.experiment.TimeCriteria;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.remotedata.RemoteData;
import com.urbanairship.remotedata.RemoteDataInfo;
import com.urbanairship.remotedata.RemoteDataPayload;
import com.urbanairship.remotedata.RemoteDataSource;
import com.urbanairship.util.Clock;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/urbanairship/featureflag/FeatureFlagRemoteDataAccess;", "", "remoteData", "Lcom/urbanairship/remotedata/RemoteData;", "clock", "Lcom/urbanairship/util/Clock;", "(Lcom/urbanairship/remotedata/RemoteData;Lcom/urbanairship/util/Clock;)V", PermissionsResponse.STATUS_KEY, "Lcom/urbanairship/featureflag/FeatureFlagRemoteDataStatus;", "getStatus", "()Lcom/urbanairship/featureflag/FeatureFlagRemoteDataStatus;", "statusUpdates", "Lkotlinx/coroutines/flow/Flow;", "getStatusUpdates", "()Lkotlinx/coroutines/flow/Flow;", "bestEffortRefresh", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFlagRemoteInfo", "Lcom/urbanairship/featureflag/RemoteDataFeatureFlagInfo;", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyOutOfDate", "remoteDataInfo", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "(Lcom/urbanairship/remotedata/RemoteDataInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-feature-flag_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeatureFlagRemoteDataAccess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureFlagRemoteDataAccess.kt\ncom/urbanairship/featureflag/FeatureFlagRemoteDataAccess\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n49#2:77\n51#2:81\n46#3:78\n51#3:80\n105#4:79\n766#5:82\n857#5,2:83\n*S KotlinDebug\n*F\n+ 1 FeatureFlagRemoteDataAccess.kt\ncom/urbanairship/featureflag/FeatureFlagRemoteDataAccess\n*L\n30#1:77\n30#1:81\n30#1:78\n30#1:80\n30#1:79\n45#1:82\n45#1:83,2\n*E\n"})
public final class FeatureFlagRemoteDataAccess {
    private static final long MAX_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(15);
    private final Clock clock;
    private final RemoteData remoteData;

    /* JADX INFO: renamed from: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return FeatureFlagRemoteDataAccess.this.fetchFlagRemoteInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$notifyOutOfDate$1, reason: invalid class name and case insensitive filesystem */
    static final class C04601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return FeatureFlagRemoteDataAccess.this.notifyOutOfDate(null, this);
        }
    }

    public FeatureFlagRemoteDataAccess(@NotNull RemoteData remoteData, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.remoteData = remoteData;
        this.clock = clock;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FeatureFlagRemoteDataAccess(RemoteData remoteData, Clock DEFAULT_CLOCK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        }
        this(remoteData, DEFAULT_CLOCK);
    }

    @NotNull
    public final FeatureFlagRemoteDataStatus getStatus() {
        return FeatureFlagRemoteDataAccessKt.toFeatureFlagStatus(this.remoteData.status(RemoteDataSource.APP));
    }

    @Nullable
    public final Flow<FeatureFlagRemoteDataStatus> getStatusUpdates() {
        final StateFlow<RemoteData.Status> stateFlowStatusFlow = this.remoteData.statusFlow(RemoteDataSource.APP);
        if (stateFlowStatusFlow != null) {
            return new Flow<FeatureFlagRemoteDataStatus>() { // from class: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$special$$inlined$map$1

                /* JADX INFO: renamed from: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$special$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 FeatureFlagRemoteDataAccess.kt\ncom/urbanairship/featureflag/FeatureFlagRemoteDataAccess\n*L\n1#1,218:1\n50#2:219\n30#3:220\n*E\n"})
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$special$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$special$$inlined$map$1$2", f = "FeatureFlagRemoteDataAccess.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= IntCompanionObject.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Nullable
                    public final Object emit(Object obj, @NotNull Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            FeatureFlagRemoteDataStatus featureFlagStatus = FeatureFlagRemoteDataAccessKt.toFeatureFlagStatus((RemoteData.Status) obj);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(featureFlagStatus, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Nullable
                public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                    Object objCollect = stateFlowStatusFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
        }
        return null;
    }

    @Nullable
    public final Object bestEffortRefresh(@NotNull Continuation<? super Unit> continuation) {
        Object objWaitForRefresh = this.remoteData.waitForRefresh(RemoteDataSource.APP, Boxing.boxLong(MAX_TIMEOUT_MILLIS), continuation);
        return objWaitForRefresh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWaitForRefresh : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object notifyOutOfDate(@Nullable RemoteDataInfo remoteDataInfo, @NotNull Continuation<? super Unit> continuation) {
        C04601 c04601;
        if (continuation instanceof C04601) {
            c04601 = (C04601) continuation;
            int i = c04601.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c04601.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c04601 = new C04601(continuation);
            }
        } else {
            c04601 = new C04601(continuation);
        }
        Object obj = c04601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (remoteDataInfo != null) {
                RemoteData remoteData = this.remoteData;
                c04601.L$0 = remoteDataInfo;
                c04601.label = 1;
                if (remoteData.notifyOutdated(remoteDataInfo, c04601) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object fetchFlagRemoteInfo(@NotNull final String str, @NotNull Continuation<? super RemoteDataFeatureFlagInfo> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objPayloads = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPayloads);
            RemoteData remoteData = this.remoteData;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.label = 1;
            objPayloads = remoteData.payloads("feature_flags", anonymousClass1);
            if (objPayloads == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$1;
            this = (FeatureFlagRemoteDataAccess) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objPayloads);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objPayloads).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            RemoteDataInfo remoteDataInfo = ((RemoteDataPayload) next).getRemoteDataInfo();
            if ((remoteDataInfo != null ? remoteDataInfo.getSource() : null) == RemoteDataSource.APP) {
                arrayList.add(next);
            }
        }
        List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.filter(SequencesKt.mapNotNull(SequencesKt.map(SequencesKt.flattenSequenceOfIterable(SequencesKt.mapNotNull(CollectionsKt.asSequence(arrayList), new Function1() { // from class: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$flags$1
            @Override // kotlin.jvm.functions.Function1
            public final List invoke(RemoteDataPayload it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                JsonList list2 = it2.getData().opt("feature_flags").getList();
                if (list2 != null) {
                    return list2.getList();
                }
                return null;
            }
        })), new Function1() { // from class: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$flags$2
            @Override // kotlin.jvm.functions.Function1
            public final JsonMap invoke(JsonValue jsonValue) {
                return jsonValue.optMap();
            }
        }), new FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$flags$3(FeatureFlagInfo.INSTANCE)), new Function1() { // from class: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$flags$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FeatureFlagInfo it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it2.getName(), str));
            }
        }), new Function1() { // from class: com.urbanairship.featureflag.FeatureFlagRemoteDataAccess$fetchFlagRemoteInfo$flags$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FeatureFlagInfo it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                TimeCriteria timeCriteria = it2.getTimeCriteria();
                return Boolean.valueOf(timeCriteria != null ? timeCriteria.meets(this.this$0.clock.currentTimeMillis()) : true);
            }
        }));
        RemoteDataPayload remoteDataPayload = (RemoteDataPayload) CollectionsKt.firstOrNull((List) arrayList);
        return new RemoteDataFeatureFlagInfo(list, remoteDataPayload != null ? remoteDataPayload.getRemoteDataInfo() : null);
    }
}
