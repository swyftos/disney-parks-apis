package co.ujet.android.push.generic;

import co.ujet.android.data.constant.CallPushType;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.push.PushEvent;
import co.ujet.android.push.PushEventProviderImpl;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/generic/GenericPushEventProviderImpl;", "Lco/ujet/android/push/generic/GenericPushEventProvider;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nGenericPushEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericPushEventProvider.kt\nco/ujet/android/push/generic/GenericPushEventProviderImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,73:1\n17#2:74\n19#2:78\n49#2:79\n51#2:83\n46#3:75\n51#3:77\n46#3:80\n51#3:82\n105#4:76\n105#4:81\n*S KotlinDebug\n*F\n+ 1 GenericPushEventProvider.kt\nco/ujet/android/push/generic/GenericPushEventProviderImpl\n*L\n26#1:74\n26#1:78\n29#1:79\n29#1:83\n26#1:75\n26#1:77\n29#1:80\n29#1:82\n26#1:76\n29#1:81\n*E\n"})
public final class GenericPushEventProviderImpl implements GenericPushEventProvider {
    public final Flow a;

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$filter$1] */
    public GenericPushEventProviderImpl() {
        PushEventProviderImpl pushEventProvider = PushEventProviderImpl.a;
        Intrinsics.checkNotNullParameter(pushEventProvider, "pushEventProvider");
        final SharedFlow sharedFlow = PushEventProviderImpl.c;
        final ?? r1 = new Flow<PushEvent>() { // from class: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$filter$1

            /* JADX INFO: renamed from: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 GenericPushEventProvider.kt\nco/ujet/android/push/generic/GenericPushEventProviderImpl\n*L\n1#1,218:1\n18#2:219\n19#2:221\n27#3:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ GenericPushEventProviderImpl b;

                /* JADX INFO: renamed from: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$filter$1$2", f = "GenericPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object a;
                    public int b;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.b |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, GenericPushEventProviderImpl genericPushEventProviderImpl) {
                    this.a = flowCollector;
                    this.b = genericPushEventProviderImpl;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.b;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.b = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.a;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.b;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.a;
                        PushEvent pushEvent = (PushEvent) obj;
                        this.b.getClass();
                        String str = (String) pushEvent.eventData.get("ujet_noti_type");
                        if (str == null) {
                            str = (String) pushEvent.eventData.get("noti_type");
                        }
                        if (!(str == null || str.length() == 0)) {
                            anonymousClass1.b = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super PushEvent> flowCollector, Continuation continuation) {
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.a = FlowKt.filterNotNull(new Flow<GenericPushEvent>() { // from class: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$map$1

            /* JADX INFO: renamed from: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 GenericPushEventProvider.kt\nco/ujet/android/push/generic/GenericPushEventProviderImpl\n*L\n1#1,218:1\n50#2:219\n30#3,2:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ GenericPushEventProviderImpl b;

                /* JADX INFO: renamed from: co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.push.generic.GenericPushEventProviderImpl$special$$inlined$map$1$2", f = "GenericPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object a;
                    public int b;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.b |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, GenericPushEventProviderImpl genericPushEventProviderImpl) {
                    this.a = flowCollector;
                    this.b = genericPushEventProviderImpl;
                }

                /* JADX WARN: Code duplicated, block: B:25:0x0075  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object objA;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.b;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.b = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.a;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.b;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.a;
                        PushEvent pushEvent = (PushEvent) obj;
                        this.b.getClass();
                        String str = (String) pushEvent.eventData.get("ujet_noti_type");
                        if (str == null) {
                            str = (String) pushEvent.eventData.get("noti_type");
                        }
                        if (str == null) {
                            objA = null;
                        } else {
                            GenericPushEventProviderImpl genericPushEventProviderImpl = this.b;
                            Map map = pushEvent.eventData;
                            genericPushEventProviderImpl.getClass();
                            if (Intrinsics.areEqual(str, "connect_call")) {
                                objA = GenericPushEventProviderImpl.a(str, map);
                            } else if (Intrinsics.areEqual(str, "test")) {
                                objA = TestNotification.a;
                            } else {
                                objA = null;
                            }
                        }
                        anonymousClass1.b = 1;
                        if (flowCollector.emit(objA, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super GenericPushEvent> flowCollector, Continuation continuation) {
                Object objCollect = r1.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    @Override // co.ujet.android.push.generic.GenericPushEventProvider
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Flow getA() {
        return this.a;
    }

    public static GenericPushEvent a(String str, Map map) {
        String str2 = (String) map.get("call_id");
        if (str2 == null) {
            Logger.f("No call id in push " + str, new Object[0]);
            return null;
        }
        int i = Integer.parseInt(str2);
        String str3 = (String) map.get("call_type");
        if (str3 == null) {
            Logger.f("No call type in push " + str, new Object[0]);
            return null;
        }
        CallType callTypeA = CallType.a(str3);
        if (callTypeA == null) {
            Logger.f("Invalid call type in push " + str, new Object[0]);
            return null;
        }
        CallPushType callPushTypeA = CallPushType.a(str);
        if (callTypeA.a() && callPushTypeA == CallPushType.CallConnected) {
            return new ConnectIVRCall(i);
        }
        if (CallType.Scheduled == callTypeA || CallType.Incoming == callTypeA) {
            return new ConnectIncomingCall(i);
        }
        return null;
    }
}
