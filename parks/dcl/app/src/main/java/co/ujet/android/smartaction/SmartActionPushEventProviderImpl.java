package co.ujet.android.smartaction;

import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.push.PushEvent;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.smartaction.data.SmartActionType;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/SmartActionPushEventProviderImpl;", "Lco/ujet/android/smartaction/SmartActionPushEventProvider;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSmartActionPushEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartActionPushEventProvider.kt\nco/ujet/android/smartaction/SmartActionPushEventProviderImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,71:1\n17#2:72\n19#2:76\n49#2:77\n51#2:81\n46#3:73\n51#3:75\n46#3:78\n51#3:80\n105#4:74\n105#4:79\n*S KotlinDebug\n*F\n+ 1 SmartActionPushEventProvider.kt\nco/ujet/android/smartaction/SmartActionPushEventProviderImpl\n*L\n26#1:72\n26#1:76\n30#1:77\n30#1:81\n26#1:73\n26#1:75\n30#1:78\n30#1:80\n26#1:74\n30#1:79\n*E\n"})
public final class SmartActionPushEventProviderImpl implements SmartActionPushEventProvider {
    public final Flow a;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[7] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[9] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[10] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$filter$1] */
    public SmartActionPushEventProviderImpl() {
        PushEventProviderImpl pushEventProvider = PushEventProviderImpl.a;
        Intrinsics.checkNotNullParameter(pushEventProvider, "pushEventProvider");
        final SharedFlow sharedFlow = PushEventProviderImpl.c;
        final ?? r1 = new Flow<PushEvent>() { // from class: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$filter$1

            /* JADX INFO: renamed from: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SmartActionPushEventProvider.kt\nco/ujet/android/smartaction/SmartActionPushEventProviderImpl\n*L\n1#1,218:1\n18#2:219\n19#2:222\n27#3,2:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$filter$1$2", f = "SmartActionPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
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
                        String strA = SmartActionPushEventProviderKt.a(pushEvent);
                        if (strA != null && pushEvent.eventData.containsKey("smart_action_id") && SmartActionType.Companion.a(strA) != null) {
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
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        this.a = FlowKt.filterNotNull(new Flow<SmartActionPushEvent>() { // from class: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$map$1

            /* JADX INFO: renamed from: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 SmartActionPushEventProvider.kt\nco/ujet/android/smartaction/SmartActionPushEventProviderImpl\n*L\n1#1,218:1\n50#2:219\n32#3,32:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.smartaction.SmartActionPushEventProviderImpl$special$$inlined$map$1$2", f = "SmartActionPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, SmartActionPushEventProviderImpl smartActionPushEventProviderImpl) {
                    this.a = flowCollector;
                }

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
                    String str;
                    Integer intOrNull;
                    Integer intOrNull2;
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
                        String strA = SmartActionPushEventProviderKt.a(pushEvent);
                        Object photoSmartActionPushEvent = null;
                        if (strA != null && (str = (String) pushEvent.getEventData().get("smart_action_id")) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                            int iIntValue = intOrNull.intValue();
                            String str2 = (String) pushEvent.getEventData().get("comm_class");
                            if (str2 == null) {
                                Logger.f("Smart action push message does not contain 'comm_class' in " + strA, new Object[0]);
                            } else {
                                CommunicationType communicationTypeA = CommunicationType.Companion.a(str2);
                                if (communicationTypeA == null) {
                                    Logger.f("Smart action push message has unknown 'comm_class' in " + strA, new Object[0]);
                                } else {
                                    String str3 = (String) pushEvent.getEventData().get("comm_id");
                                    if (str3 == null || (intOrNull2 = StringsKt.toIntOrNull(str3)) == null) {
                                        Logger.f("Smart action push message does not contain 'comm_id' in " + strA, new Object[0]);
                                    } else {
                                        int iIntValue2 = intOrNull2.intValue();
                                        String str4 = (String) pushEvent.getEventData().get("message");
                                        if (str4 == null) {
                                            Logger.f("Smart action push message does not contain in " + strA, new Object[0]);
                                        } else {
                                            SmartActionType smartActionTypeA = SmartActionType.Companion.a(strA);
                                            if (smartActionTypeA == null) {
                                                Logger.f("No smart action type in push " + strA, new Object[0]);
                                            } else {
                                                Logger.d("Received the smart action type: " + smartActionTypeA, new Object[0]);
                                                int iOrdinal = smartActionTypeA.ordinal();
                                                if (iOrdinal == 0) {
                                                    photoSmartActionPushEvent = new PhotoSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                } else if (iOrdinal == 9) {
                                                    photoSmartActionPushEvent = new VerificationSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                } else if (iOrdinal == 10) {
                                                    photoSmartActionPushEvent = new CobrowseSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                } else if (iOrdinal == 5) {
                                                    photoSmartActionPushEvent = new ScreenshotSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                } else if (iOrdinal == 6) {
                                                    photoSmartActionPushEvent = new TextSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                } else if (iOrdinal == 7) {
                                                    photoSmartActionPushEvent = new VideoSmartActionPushEvent(iIntValue, communicationTypeA, iIntValue2, str4);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        anonymousClass1.b = 1;
                        if (flowCollector.emit(photoSmartActionPushEvent, anonymousClass1) == coroutine_suspended) {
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
            public final Object collect(FlowCollector<? super SmartActionPushEvent> flowCollector, Continuation continuation) {
                Object objCollect = r1.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    @Override // co.ujet.android.smartaction.SmartActionPushEventProvider
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Flow getA() {
        return this.a;
    }
}
