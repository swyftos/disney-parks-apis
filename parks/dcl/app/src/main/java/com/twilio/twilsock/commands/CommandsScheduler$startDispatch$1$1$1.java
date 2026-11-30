package com.twilio.twilsock.commands;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: CommandsScheduler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.twilsock.commands.CommandsScheduler$startDispatch$1$1$1", f = "CommandsScheduler.kt", i = {0, 0, 1}, l = {52, 41}, m = "invokeSuspend", n = {"$this$launch", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nCommandsScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandsScheduler.kt\ncom/twilio/twilsock/commands/CommandsScheduler$startDispatch$1$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n82#2,7:48\n90#2:56\n1#3:55\n*S KotlinDebug\n*F\n+ 1 CommandsScheduler.kt\ncom/twilio/twilsock/commands/CommandsScheduler$startDispatch$1$1$1\n*L\n39#1:48,7\n39#1:56\n*E\n"})
final class CommandsScheduler$startDispatch$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseCommand<?> $command;
    final /* synthetic */ Semaphore $semaphore;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CommandsScheduler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommandsScheduler$startDispatch$1$1$1(Semaphore semaphore, BaseCommand<?> baseCommand, CommandsScheduler commandsScheduler, Continuation<? super CommandsScheduler$startDispatch$1$1$1> continuation) {
        super(2, continuation);
        this.$semaphore = semaphore;
        this.$command = baseCommand;
        this.this$0 = commandsScheduler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommandsScheduler$startDispatch$1$1$1 commandsScheduler$startDispatch$1$1$1 = new CommandsScheduler$startDispatch$1$1$1(this.$semaphore, this.$command, this.this$0, continuation);
        commandsScheduler$startDispatch$1$1$1.L$0 = obj;
        return commandsScheduler$startDispatch$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommandsScheduler$startDispatch$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Semaphore semaphore;
        CommandsScheduler commandsScheduler;
        BaseCommand<?> baseCommand;
        Semaphore semaphore2;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    semaphore = this.$semaphore;
                    BaseCommand<?> baseCommand2 = this.$command;
                    commandsScheduler = this.this$0;
                    this.L$0 = coroutineScope;
                    this.L$1 = semaphore;
                    this.L$2 = baseCommand2;
                    this.L$3 = commandsScheduler;
                    this.label = 1;
                    if (semaphore.acquire(this) != coroutine_suspended) {
                        baseCommand = baseCommand2;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    semaphore2 = (Semaphore) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Result.m7411constructorimpl(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Result.m7411constructorimpl(ResultKt.createFailure(th));
                        } catch (Throwable th3) {
                            semaphore = semaphore2;
                            th = th3;
                            semaphore.release();
                            throw th;
                        }
                    }
                    semaphore = semaphore2;
                    Unit unit = Unit.INSTANCE;
                    semaphore.release();
                    return Unit.INSTANCE;
                }
                CommandsScheduler commandsScheduler2 = (CommandsScheduler) this.L$3;
                baseCommand = (BaseCommand) this.L$2;
                Semaphore semaphore3 = (Semaphore) this.L$1;
                ResultKt.throwOnFailure(obj);
                commandsScheduler = commandsScheduler2;
                semaphore = semaphore3;
                Result.Companion companion2 = Result.INSTANCE;
                this.L$0 = semaphore;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                obj = baseCommand.awaitResult(this);
                if (obj != coroutine_suspended) {
                    semaphore2 = semaphore;
                    Result.m7411constructorimpl(obj);
                    semaphore = semaphore2;
                    Unit unit2 = Unit.INSTANCE;
                    semaphore.release();
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                semaphore2 = semaphore;
                Result.Companion companion3 = Result.INSTANCE;
                Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
            baseCommand.execute(commandsScheduler.twilsock);
        } catch (Throwable th5) {
            th = th5;
            semaphore.release();
            throw th;
        }
    }
}
