package com.urbanairship.android.framework.proxy.proxies;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.urbanairship.Predicate;
import com.urbanairship.UAirship;
import com.urbanairship.android.framework.proxy.MessageCenterMessage;
import com.urbanairship.android.framework.proxy.ProxyLogger;
import com.urbanairship.android.framework.proxy.ProxyStore;
import com.urbanairship.messagecenter.Inbox;
import com.urbanairship.messagecenter.Message;
import com.urbanairship.messagecenter.MessageCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010 \u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\nJ\u0010\u0010#\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/urbanairship/android/framework/proxy/proxies/MessageCenterProxy;", "", "proxyStore", "Lcom/urbanairship/android/framework/proxy/ProxyStore;", "messageCenterProvider", "Lkotlin/Function0;", "Lcom/urbanairship/messagecenter/MessageCenter;", "(Lcom/urbanairship/android/framework/proxy/ProxyStore;Lkotlin/jvm/functions/Function0;)V", "_displayState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "displayState", "Lkotlinx/coroutines/flow/StateFlow;", "getDisplayState$airship_framework_proxy_release", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteMessage", "", "messageId", "", "dismiss", "display", "getMessage", "Lcom/urbanairship/android/framework/proxy/MessageCenterMessage;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessages", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnreadMessagesCount", "", "launchMessageCenterIntent", "intentAction", "markMessageRead", "refreshInbox", "setAutoLaunchDefaultMessageCenter", "enabled", "showMessageCenter", "showMessageView", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageCenterProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageCenterProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/MessageCenterProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1549#2:103\n1620#2,3:104\n*S KotlinDebug\n*F\n+ 1 MessageCenterProxy.kt\ncom/urbanairship/android/framework/proxy/proxies/MessageCenterProxy\n*L\n71#1:103\n71#1:104,3\n*E\n"})
public final class MessageCenterProxy {
    private final MutableStateFlow _displayState;
    private final StateFlow displayState;
    private final Function0 messageCenterProvider;
    private final ProxyStore proxyStore;

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy$getMessage$1, reason: invalid class name and case insensitive filesystem */
    static final class C03801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03801(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageCenterProxy.this.getMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy$getMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C03811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03811(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageCenterProxy.this.getMessages(this);
        }
    }

    public MessageCenterProxy(@NotNull ProxyStore proxyStore, @NotNull Function0<MessageCenter> function0) {
        Intrinsics.checkNotNullParameter(proxyStore, "proxyStore");
        Intrinsics.checkNotNullParameter(function0, "messageCenterProvider");
        this.proxyStore = proxyStore;
        this.messageCenterProvider = function0;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._displayState = MutableStateFlow;
        this.displayState = MutableStateFlow;
    }

    @NotNull
    public final StateFlow<Boolean> getDisplayState$airship_framework_proxy_release() {
        return this.displayState;
    }

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy$display$1, reason: invalid class name and case insensitive filesystem */
    static final class C03791 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03791(String str, Continuation continuation) {
            super(2, continuation);
            this.$messageId = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return MessageCenterProxy.this.new C03791(this.$messageId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = MessageCenterProxy.this._displayState;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (mutableStateFlow.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$messageId != null) {
                ((MessageCenter) MessageCenterProxy.this.messageCenterProvider.invoke()).showMessageCenter(this.$messageId);
            } else {
                MessageCenter.showMessageCenter$default((MessageCenter) MessageCenterProxy.this.messageCenterProvider.invoke(), (String) null, 1, (Object) null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void display(@Nullable String messageId) {
        BuildersKt.launch$default(CoroutineScopeKt.MainScope(), (CoroutineContext) null, (CoroutineStart) null, new C03791(messageId, null), 3, (Object) null);
    }

    public final void showMessageView(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        launchMessageCenterIntent("com.urbanairship.VIEW_RICH_PUSH_MESSAGE", messageId);
    }

    public final void showMessageCenter(@Nullable String messageId) {
        launchMessageCenterIntent("com.urbanairship.VIEW_RICH_PUSH_INBOX", messageId);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy$launchMessageCenterIntent$1, reason: invalid class name and case insensitive filesystem */
    static final class C03821 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $intentAction;
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03821(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$intentAction = str;
            this.$messageId = str2;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return MessageCenterProxy.this.new C03821(this.$intentAction, this.$messageId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = MessageCenterProxy.this._displayState;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 1;
                if (mutableStateFlow.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MessageCenterProxy.this.messageCenterProvider.invoke();
            Context applicationContext = UAirship.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Intent intentAddFlags = new Intent(this.$intentAction).setPackage(UAirship.getApplicationContext().getPackageName()).addFlags(805306368);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            String str = this.$messageId;
            if (str != null) {
                intentAddFlags.setData(Uri.fromParts("message", str, null));
            }
            try {
                applicationContext.startActivity(intentAddFlags);
            } catch (Exception e) {
                ProxyLogger.error(e);
            }
            return Unit.INSTANCE;
        }
    }

    private final void launchMessageCenterIntent(String intentAction, String messageId) {
        BuildersKt.launch$default(CoroutineScopeKt.MainScope(), (CoroutineContext) null, (CoroutineStart) null, new C03821(intentAction, messageId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy$dismiss$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return MessageCenterProxy.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = MessageCenterProxy.this._displayState;
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.label = 1;
                if (mutableStateFlow.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    public final void dismiss() {
        BuildersKt.launch$default(CoroutineScopeKt.MainScope(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessages(@NotNull Continuation<? super List<MessageCenterMessage>> continuation) {
        C03811 c03811;
        if (continuation instanceof C03811) {
            c03811 = (C03811) continuation;
            int i = c03811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03811.label = i - Integer.MIN_VALUE;
            } else {
                c03811 = new C03811(continuation);
            }
        } else {
            c03811 = new C03811(continuation);
        }
        Object messages$default = c03811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(messages$default);
            Inbox inbox = ((MessageCenter) this.messageCenterProvider.invoke()).getInbox();
            c03811.label = 1;
            messages$default = Inbox.getMessages$default(inbox, (Predicate) null, c03811, 1, (Object) null);
            if (messages$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(messages$default);
        }
        Iterable iterable = (Iterable) messages$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new MessageCenterMessage((Message) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getMessage(@NotNull String str, @NotNull Continuation<? super MessageCenterMessage> continuation) {
        C03801 c03801;
        if (continuation instanceof C03801) {
            c03801 = (C03801) continuation;
            int i = c03801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03801.label = i - Integer.MIN_VALUE;
            } else {
                c03801 = new C03801(continuation);
            }
        } else {
            c03801 = new C03801(continuation);
        }
        Object message = c03801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(message);
            Inbox inbox = ((MessageCenter) this.messageCenterProvider.invoke()).getInbox();
            c03801.label = 1;
            message = inbox.getMessage(str, c03801);
            if (message == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(message);
        }
        if (message != null) {
            return new MessageCenterMessage((Message) message);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void deleteMessage(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        ((MessageCenter) this.messageCenterProvider.invoke()).getInbox().deleteMessages(new String[]{messageId});
    }

    public final void markMessageRead(@NotNull String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        ((MessageCenter) this.messageCenterProvider.invoke()).getInbox().markMessagesRead(new String[]{messageId});
    }

    @Nullable
    public final Object refreshInbox(@NotNull Continuation<? super Boolean> continuation) {
        return ((MessageCenter) this.messageCenterProvider.invoke()).getInbox().fetchMessages(continuation);
    }

    @Nullable
    public final Object getUnreadMessagesCount(@NotNull Continuation<? super Integer> continuation) {
        return ((MessageCenter) this.messageCenterProvider.invoke()).getInbox().getUnreadCount(continuation);
    }

    public final void setAutoLaunchDefaultMessageCenter(boolean enabled) {
        this.proxyStore.setAutoLaunchMessageCenterEnabled(enabled);
    }
}
