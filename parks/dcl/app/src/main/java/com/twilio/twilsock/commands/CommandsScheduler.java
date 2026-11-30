package com.twilio.twilsock.commands;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.twilio.twilsock.client.Twilsock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import org.jivesoftware.smackx.commands.packet.AdHocCommandData;

/* JADX INFO: compiled from: CommandsScheduler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000bH\u0086@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0018\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/twilio/twilsock/commands/CommandsScheduler;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "twilsock", "Lcom/twilio/twilsock/client/Twilsock;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/twilio/twilsock/commands/CommandsConfig;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/twilio/twilsock/client/Twilsock;Lcom/twilio/twilsock/commands/CommandsConfig;)V", "commandsChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/twilio/twilsock/commands/BaseCommand;", "getConfig", "()Lcom/twilio/twilsock/commands/CommandsConfig;", "post", "T", AdHocCommandData.ELEMENT, "(Lcom/twilio/twilsock/commands/BaseCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDispatch", "Lkotlinx/coroutines/Job;", "twilsock_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommandsScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandsScheduler.kt\ncom/twilio/twilsock/commands/CommandsScheduler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class CommandsScheduler {
    private final Channel<BaseCommand<?>> commandsChannel;
    private final CommandsConfig config;
    private final CoroutineScope coroutineScope;
    private final Twilsock twilsock;

    public CommandsScheduler(CoroutineScope coroutineScope, Twilsock twilsock, CommandsConfig config) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(twilsock, "twilsock");
        Intrinsics.checkNotNullParameter(config, "config");
        this.coroutineScope = coroutineScope;
        this.twilsock = twilsock;
        this.config = config;
        this.commandsChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        startDispatch();
    }

    public final CommandsConfig getConfig() {
        return this.config;
    }

    public final <T> Object post(BaseCommand<T> baseCommand, Continuation<? super T> continuation) {
        baseCommand.startTimer();
        if (!ChannelResult.m8931isSuccessimpl(this.commandsChannel.mo8921trySendJP2dKIU(baseCommand))) {
            throw new IllegalStateException("trySend on UNLIMITED channel is always success");
        }
        return baseCommand.awaitResult(continuation);
    }

    /* JADX INFO: renamed from: com.twilio.twilsock.commands.CommandsScheduler$startDispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommandsScheduler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.twilsock.commands.CommandsScheduler$startDispatch$1", f = "CommandsScheduler.kt", i = {0, 0, 0}, l = {55}, m = "invokeSuspend", n = {"$this$launch", "semaphore", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3"})
    @SourceDebugExtension({"SMAP\nCommandsScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandsScheduler.kt\ncom/twilio/twilsock/commands/CommandsScheduler$startDispatch$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,47:1\n105#2:48\n82#2,6:49\n106#2,2:55\n92#2:57\n88#2,3:58\n*S KotlinDebug\n*F\n+ 1 CommandsScheduler.kt\ncom/twilio/twilsock/commands/CommandsScheduler$startDispatch$1\n*L\n37#1:48\n37#1:49,6\n37#1:55,2\n37#1:57\n37#1:58,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CommandsScheduler.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0068 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0071 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:6:0x0020, B:17:0x0069, B:19:0x0071, B:14:0x0056, B:20:0x0084, B:13:0x004e), top: B:27:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0066 -> B:17:0x0069). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L2f
                if (r1 != r2) goto L27
                java.lang.Object r1 = r13.L$4
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                java.lang.Object r4 = r13.L$3
                kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
                java.lang.Object r5 = r13.L$2
                com.twilio.twilsock.commands.CommandsScheduler r5 = (com.twilio.twilsock.commands.CommandsScheduler) r5
                java.lang.Object r6 = r13.L$1
                kotlinx.coroutines.sync.Semaphore r6 = (kotlinx.coroutines.sync.Semaphore) r6
                java.lang.Object r7 = r13.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L24
                goto L69
            L24:
                r0 = move-exception
                r13 = r0
                goto L8c
            L27:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L2f:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
                com.twilio.twilsock.commands.CommandsScheduler r1 = com.twilio.twilsock.commands.CommandsScheduler.this
                com.twilio.twilsock.commands.CommandsConfig r1 = r1.getConfig()
                int r1 = r1.getMaxParallelCommands()
                r4 = 0
                r5 = 2
                kotlinx.coroutines.sync.Semaphore r1 = kotlinx.coroutines.sync.SemaphoreKt.Semaphore$default(r1, r4, r5, r3)
                com.twilio.twilsock.commands.CommandsScheduler r4 = com.twilio.twilsock.commands.CommandsScheduler.this
                kotlinx.coroutines.channels.Channel r4 = com.twilio.twilsock.commands.CommandsScheduler.access$getCommandsChannel$p(r4)
                com.twilio.twilsock.commands.CommandsScheduler r5 = com.twilio.twilsock.commands.CommandsScheduler.this
                kotlinx.coroutines.channels.ChannelIterator r6 = r4.iterator()     // Catch: java.lang.Throwable -> L24
                r7 = r6
                r6 = r1
                r1 = r7
                r7 = r14
            L56:
                r13.L$0 = r7     // Catch: java.lang.Throwable -> L24
                r13.L$1 = r6     // Catch: java.lang.Throwable -> L24
                r13.L$2 = r5     // Catch: java.lang.Throwable -> L24
                r13.L$3 = r4     // Catch: java.lang.Throwable -> L24
                r13.L$4 = r1     // Catch: java.lang.Throwable -> L24
                r13.label = r2     // Catch: java.lang.Throwable -> L24
                java.lang.Object r14 = r1.hasNext(r13)     // Catch: java.lang.Throwable -> L24
                if (r14 != r0) goto L69
                return r0
            L69:
                java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L24
                boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L24
                if (r14 == 0) goto L84
                java.lang.Object r14 = r1.next()     // Catch: java.lang.Throwable -> L24
                com.twilio.twilsock.commands.BaseCommand r14 = (com.twilio.twilsock.commands.BaseCommand) r14     // Catch: java.lang.Throwable -> L24
                com.twilio.twilsock.commands.CommandsScheduler$startDispatch$1$1$1 r10 = new com.twilio.twilsock.commands.CommandsScheduler$startDispatch$1$1$1     // Catch: java.lang.Throwable -> L24
                r10.<init>(r6, r14, r5, r3)     // Catch: java.lang.Throwable -> L24
                r11 = 3
                r12 = 0
                r8 = 0
                r9 = 0
                kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L24
                goto L56
            L84:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
                kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r3)
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            L8c:
                throw r13     // Catch: java.lang.Throwable -> L8d
            L8d:
                r0 = move-exception
                r14 = r0
                kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r4, r13)
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.twilio.twilsock.commands.CommandsScheduler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Job startDispatch() {
        return BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }
}
