package com.disney.wdpro.async_messaging.salesforce.repository;

import androidx.lifecycle.x;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0016\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0014H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\fJ$\u0010!\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\u0014H¦@¢\u0006\u0004\b!\u0010\u0017J\u001d\u0010$\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\"H'¢\u0006\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "", "", "token", "", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/x;", "asyncScope", "c", "(Landroidx/lifecycle/x;)V", "g", "()V", "", "clearStorage", "e", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "onUnreadCount", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "hiddenPreChat", "h", "(Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;)V", "getConversationId", "()Ljava/lang/String;", "a", "Lcom/disney/wdpro/async_messaging/salesforce/repository/q;", "onSurvey", "d", "Lkotlin/Function0;", "onExit", "i", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "isInitialized", "()Z", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface l {
    void a();

    @Nullable
    Object b(@NotNull Continuation<? super Integer> continuation);

    void c(@NotNull x asyncScope);

    @Nullable
    Object d(@NotNull Function1<? super SurveyInterceptEvent, Unit> function1, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object e(boolean z, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object f(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    void g();

    @NotNull
    String getConversationId();

    void h(@NotNull com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a hiddenPreChat);

    void i(@NotNull Function0<Unit> function0, @Nullable n1.m mVar, int i);

    boolean isInitialized();

    @Nullable
    Object j(@NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super Unit> continuation);
}
