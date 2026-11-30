package co.ujet.android.service.chat.push;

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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/chat/push/ChatPushEventProviderImpl;", "Lco/ujet/android/service/chat/push/ChatPushEventProvider;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChatPushEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatPushEventProvider.kt\nco/ujet/android/service/chat/push/ChatPushEventProviderImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,134:1\n17#2:135\n19#2:139\n49#2:140\n51#2:144\n46#3:136\n51#3:138\n46#3:141\n51#3:143\n105#4:137\n105#4:142\n*S KotlinDebug\n*F\n+ 1 ChatPushEventProvider.kt\nco/ujet/android/service/chat/push/ChatPushEventProviderImpl\n*L\n28#1:135\n28#1:139\n31#1:140\n31#1:144\n28#1:136\n28#1:138\n31#1:141\n31#1:143\n28#1:137\n31#1:142\n*E\n"})
public final class ChatPushEventProviderImpl implements ChatPushEventProvider {
    public final Flow a;

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$filter$1] */
    public ChatPushEventProviderImpl() {
        PushEventProviderImpl pushEventProvider = PushEventProviderImpl.a;
        Intrinsics.checkNotNullParameter(pushEventProvider, "pushEventProvider");
        final SharedFlow sharedFlow = PushEventProviderImpl.c;
        final ?? r1 = new Flow<PushEvent>() { // from class: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$filter$1

            /* JADX INFO: renamed from: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatPushEventProvider.kt\nco/ujet/android/service/chat/push/ChatPushEventProviderImpl\n*L\n1#1,218:1\n18#2:219\n19#2:221\n29#3:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ ChatPushEventProviderImpl b;

                /* JADX INFO: renamed from: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$filter$1$2", f = "ChatPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, ChatPushEventProviderImpl chatPushEventProviderImpl) {
                    this.a = flowCollector;
                    this.b = chatPushEventProviderImpl;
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
        this.a = FlowKt.filterNotNull(new Flow<ChatPushEvent>() { // from class: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$map$1

            /* JADX INFO: renamed from: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ChatPushEventProvider.kt\nco/ujet/android/service/chat/push/ChatPushEventProviderImpl\n*L\n1#1,218:1\n50#2:219\n32#3,2:220\n*E\n"})
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ ChatPushEventProviderImpl b;

                /* JADX INFO: renamed from: co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "co.ujet.android.service.chat.push.ChatPushEventProviderImpl$special$$inlined$map$1$2", f = "ChatPushEventProvider.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, ChatPushEventProviderImpl chatPushEventProviderImpl) {
                    this.a = flowCollector;
                    this.b = chatPushEventProviderImpl;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
                        ChatPushEvent chatTransferred = null;
                        if (str != null) {
                            ChatPushEventProviderImpl chatPushEventProviderImpl = this.b;
                            Map map = pushEvent.eventData;
                            chatPushEventProviderImpl.getClass();
                            switch (str.hashCode()) {
                                case -2008779578:
                                    if (str.equals("transferred")) {
                                        String str2 = (String) map.get("chat_id");
                                        if (str2 == null) {
                                            Logger.f("No chat id in push chat_transferred", new Object[0]);
                                        } else {
                                            int i3 = Integer.parseInt(str2);
                                            String str3 = (String) map.get("agent_id");
                                            if (str3 != null) {
                                                Integer.parseInt(str3);
                                            }
                                            chatTransferred = new ChatTransferred(i3);
                                        }
                                    }
                                    break;
                                case -1349088399:
                                    if (str.equals("custom")) {
                                        String str4 = (String) map.get("chat_id");
                                        if (str4 == null) {
                                            Logger.f("No chat id in push custom", new Object[0]);
                                        } else {
                                            int i4 = Integer.parseInt(str4);
                                            String str5 = (String) map.get("message");
                                            if (str5 != null) {
                                                chatTransferred = new CustomNotification(i4, str5);
                                            } else {
                                                Logger.f("No chat message in push custom", new Object[0]);
                                            }
                                        }
                                    }
                                    break;
                                case -1330127085:
                                    if (str.equals("chat_ended")) {
                                        String str6 = (String) map.get("chat_id");
                                        if (str6 == null) {
                                            Logger.f("No chat id in push chat_ended", new Object[0]);
                                        } else {
                                            int i5 = Integer.parseInt(str6);
                                            String str7 = (String) map.get("message");
                                            if (str7 != null) {
                                                chatTransferred = new ChatEnded(i5, str7);
                                            } else {
                                                Logger.f("No chat message in push chat_ended", new Object[0]);
                                            }
                                        }
                                    }
                                    break;
                                case -1072158523:
                                    if (str.equals("chat_channel_created")) {
                                        String str8 = (String) map.get("chat_id");
                                        if (str8 == null) {
                                            Logger.f("No chat id in push chat_channel_created", new Object[0]);
                                        } else {
                                            int i6 = Integer.parseInt(str8);
                                            String str9 = (String) map.get("channel_sid");
                                            if (str9 != null) {
                                                chatTransferred = new ChatChannelCreated(i6, str9);
                                            } else {
                                                Logger.f("No channel sid in push chat_channel_created", new Object[0]);
                                            }
                                        }
                                    }
                                    break;
                                case 1353876610:
                                    if (str.equals("chat_dismissed")) {
                                        String str10 = (String) map.get("chat_id");
                                        if (str10 == null) {
                                            Logger.f("No chat id in push chat_dismissed", new Object[0]);
                                        } else {
                                            chatTransferred = new ChatDismissed(Integer.parseInt(str10));
                                        }
                                    }
                                    break;
                                case 1746857685:
                                    if (str.equals("chat_assigned")) {
                                        String str11 = (String) map.get("chat_id");
                                        if (str11 == null) {
                                            Logger.f("No chat id in push chat_assigned", new Object[0]);
                                        } else {
                                            int i7 = Integer.parseInt(str11);
                                            String str12 = (String) map.get("message");
                                            if (str12 != null) {
                                                chatTransferred = new ChatAssigned(i7, str12);
                                            } else {
                                                Logger.f("No chat message in push chat_assigned", new Object[0]);
                                            }
                                        }
                                    }
                                    break;
                                case 1871477335:
                                    if (str.equals("chat_message_sent")) {
                                        String str13 = (String) map.get("chat_id");
                                        if (str13 == null) {
                                            Logger.f("No chat id in push chat_message_sent", new Object[0]);
                                        } else {
                                            int i8 = Integer.parseInt(str13);
                                            String str14 = (String) map.get("message");
                                            if (str14 != null) {
                                                chatTransferred = new ChatMessageReceived(i8, str14);
                                            } else {
                                                Logger.f("No chat message in push chat_message_sent", new Object[0]);
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                        anonymousClass1.b = 1;
                        if (flowCollector.emit(chatTransferred, anonymousClass1) == coroutine_suspended) {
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
            public final Object collect(FlowCollector<? super ChatPushEvent> flowCollector, Continuation continuation) {
                Object objCollect = r1.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    @Override // co.ujet.android.service.chat.push.ChatPushEventProvider
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Flow getA() {
        return this.a;
    }
}
