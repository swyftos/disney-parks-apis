package co.ujet.android.service;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import co.ujet.android.R;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.data.model.Chat;
import co.ujet.android.service.chat.ChatManager;
import co.ujet.android.service.chat.ChatNotificationManager;
import co.ujet.android.service.chat.push.ChatAssigned;
import co.ujet.android.service.chat.push.ChatChannelCreated;
import co.ujet.android.service.chat.push.ChatDismissed;
import co.ujet.android.service.chat.push.ChatEnded;
import co.ujet.android.service.chat.push.ChatMessageReceived;
import co.ujet.android.service.chat.push.ChatPushEvent;
import co.ujet.android.service.chat.push.ChatPushEventProvider;
import co.ujet.android.service.chat.push.ChatTransferred;
import co.ujet.android.service.chat.push.CustomNotification;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.service.UjetChatService$initializePushEvents$1", f = "UjetChatService.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
final class UjetChatService$initializePushEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ UjetChatService b;

    /* JADX INFO: renamed from: co.ujet.android.service.UjetChatService$initializePushEvents$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "co.ujet.android.service.UjetChatService$initializePushEvents$1$1", f = "UjetChatService.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ UjetChatService b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UjetChatService ujetChatService, Continuation continuation) {
            super(2, continuation);
            this.b = ujetChatService;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new AnonymousClass1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow a = ((ChatPushEventProvider) this.b.j.getValue()).getA();
                final UjetChatService ujetChatService = this.b;
                FlowCollector flowCollector = new FlowCollector() { // from class: co.ujet.android.service.UjetChatService.initializePushEvents.1.1.1
                    /* JADX WARN: Code duplicated, block: B:68:0x00b8 A[PHI: r2
  0x00b8: PHI (r2v9 co.ujet.android.service.chat.ChatManager) = (r2v4 co.ujet.android.service.chat.ChatManager), (r2v10 co.ujet.android.service.chat.ChatManager) binds: [B:67:0x00b6, B:28:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, co.ujet.android.service.UjetChatService, java.lang.Object] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    public final Object emit(Object obj2, Continuation continuation) {
                        String str;
                        ChatManager chatManager;
                        ChatNotificationManager chatNotificationManager;
                        Chat chat;
                        ChatPushEvent chatPushEvent = (ChatPushEvent) obj2;
                        ?? r2 = ujetChatService;
                        boolean z = UjetChatService.J;
                        r2.getClass();
                        int i2 = chatPushEvent.a;
                        ChatManager chatManager2 = r2.k;
                        if ((chatManager2 == null || (chat = chatManager2.j) == null || chat.getId() != i2) ? false : true) {
                            if (chatPushEvent instanceof ChatAssigned) {
                                ChatManager chatManager3 = r2.k;
                                if (chatManager3 != null) {
                                    chatManager3.c();
                                }
                                ChatAssigned chatAssigned = (ChatAssigned) chatPushEvent;
                                if (chatAssigned.b != null && r2.k() && (chatNotificationManager = r2.m) != null) {
                                    str = chatAssigned.b;
                                    Intrinsics.checkNotNullParameter(str, "message");
                                    chatNotificationManager.a(100001, str);
                                }
                            } else if (chatPushEvent instanceof ChatChannelCreated) {
                                chatManager = r2.k;
                                if (chatManager != null) {
                                    chatManager.c();
                                }
                            } else if (chatPushEvent instanceof ChatDismissed) {
                                ChatManager chatManager4 = r2.k;
                                if (chatManager4 != null) {
                                    chatManager4.c();
                                }
                                if (r2.k() && (chatNotificationManager = r2.m) != null) {
                                    String string = r2.getString(R.string.ujet_push_chat_dismissed);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_push_chat_dismissed)");
                                    str = string;
                                    ChatNotificationManager chatNotificationManager2 = chatNotificationManager;
                                    Intrinsics.checkNotNullParameter(str, "message");
                                    chatNotificationManager2.a(100001, str);
                                }
                            } else if (chatPushEvent instanceof ChatEnded) {
                                ChatManager chatManager5 = r2.k;
                                if (chatManager5 != null) {
                                    chatManager5.c();
                                }
                                ChatEnded chatEnded = (ChatEnded) chatPushEvent;
                                if (chatEnded.b != null && ((!ApplicationUtil.d(r2) || r2.l()) && (chatNotificationManager2 = r2.m) != null)) {
                                    str = chatEnded.b;
                                    Intrinsics.checkNotNullParameter(str, "message");
                                    chatNotificationManager2.a(100001, str);
                                }
                            } else if (chatPushEvent instanceof ChatMessageReceived) {
                                ChatMessageReceived chatMessageReceived = (ChatMessageReceived) chatPushEvent;
                                if (chatMessageReceived.b != null && r2.k() && (chatNotificationManager2 = r2.m) != null) {
                                    str = chatMessageReceived.b;
                                    Intrinsics.checkNotNullParameter(str, "message");
                                    chatNotificationManager2.a(100001, str);
                                }
                            } else if (chatPushEvent instanceof ChatTransferred) {
                                r2.q = chatPushEvent.a;
                                chatManager = r2.k;
                                if (chatManager != null) {
                                    chatManager.c();
                                }
                            } else if (chatPushEvent instanceof CustomNotification) {
                                ChatManager chatManager6 = r2.k;
                                if (chatManager6 != null) {
                                    chatManager6.c();
                                }
                                if (!ApplicationUtil.d(r2) && (chatNotificationManager2 = r2.m) != null) {
                                    str = ((CustomNotification) chatPushEvent).b;
                                    Intrinsics.checkNotNullParameter(str, "message");
                                    chatNotificationManager2.a(100001, str);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.a = 1;
                if (a.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjetChatService$initializePushEvents$1(UjetChatService ujetChatService, Continuation continuation) {
        super(2, continuation);
        this.b = ujetChatService;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new UjetChatService$initializePushEvents$1(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new UjetChatService$initializePushEvents$1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UjetChatService ujetChatService = this.b;
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ujetChatService, null);
            this.a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(ujetChatService, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
