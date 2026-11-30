package com.disney.wdpro.eservices_ui.resort.utils;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.eservices_ui.resort.utils.DelayedCommand;
import com.google.common.base.s;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u0017\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0006\u0010\u0019\u001a\u00020\u0011J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001c\u0010\u001c\u001a\u00020\u00112\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR6\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand;", "", "executionDelayMillis", "", "initialDelayMillis", "handler", "Landroid/os/Handler;", "<init>", "(JJLandroid/os/Handler;)V", "getExecutionDelayMillis", "()J", "getInitialDelayMillis", "getHandler", "()Landroid/os/Handler;", "receivers", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "", "Lkotlin/collections/ArrayList;", "getReceivers", "()Ljava/util/ArrayList;", "setReceivers", "(Ljava/util/ArrayList;)V", "addReceiver", "receiver", "execute", "getReceiversCount", "", "runAndScheduleNext", "iterator", "", "Factory", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DelayedCommand {
    private final long executionDelayMillis;

    @NotNull
    private final Handler handler;
    private final long initialDelayMillis;

    @NotNull
    private ArrayList<Function0<Unit>> receivers;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand$Factory;", "", "<init>", "()V", "createInstance", "Lcom/disney/wdpro/eservices_ui/resort/utils/DelayedCommand;", "executionDelayMillis", "", "initialDelayMillis", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        @NotNull
        public final DelayedCommand createInstance(long executionDelayMillis, long initialDelayMillis) {
            return new DelayedCommand(executionDelayMillis, initialDelayMillis, new Handler(Looper.getMainLooper()));
        }
    }

    public DelayedCommand(long j, long j2, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.executionDelayMillis = j;
        this.initialDelayMillis = j2;
        this.handler = handler;
        this.receivers = new ArrayList<>();
        s.p(j >= 0, "Execution delay must be a positive value.", new Object[0]);
        s.p(j2 >= 0, "Initial delay must be a positive value.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$0(DelayedCommand delayedCommand) {
        Iterator<Function0<Unit>> it = delayedCommand.receivers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        delayedCommand.runAndScheduleNext(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runAndScheduleNext(final Iterator<? extends Function0<Unit>> iterator) {
        if (iterator.hasNext()) {
            iterator.next().invoke();
            this.handler.postDelayed(new Runnable() { // from class: go.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.runAndScheduleNext(iterator);
                }
            }, this.executionDelayMillis);
        }
    }

    public final void addReceiver(@NotNull Function0<Unit> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.receivers.add(receiver);
    }

    public final void execute() {
        this.handler.postDelayed(new Runnable() { // from class: go.b
            @Override // java.lang.Runnable
            public final void run() {
                DelayedCommand.execute$lambda$0(this.a);
            }
        }, this.initialDelayMillis);
    }

    public final long getExecutionDelayMillis() {
        return this.executionDelayMillis;
    }

    @NotNull
    public final Handler getHandler() {
        return this.handler;
    }

    public final long getInitialDelayMillis() {
        return this.initialDelayMillis;
    }

    @NotNull
    public final ArrayList<Function0<Unit>> getReceivers() {
        return this.receivers;
    }

    public final int getReceiversCount() {
        return this.receivers.size();
    }

    public final void setReceivers(@NotNull ArrayList<Function0<Unit>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.receivers = arrayList;
    }
}
