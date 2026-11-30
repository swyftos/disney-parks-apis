package com.disney.wdpro.park.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R(\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/helpers/d;", "", "Lyn/a;", "analyticsWatcherRepository", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lyn/a;Lkotlinx/coroutines/l0;)V", "Lun/b;", "eventConfig", "", "d", "(Lun/b;)Z", "", "", "", "e", "()Ljava/util/Map;", "", "f", "()V", "Lyn/a;", "Lkotlinx/coroutines/l0;", "", "events", "Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventWatcherHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventWatcherHelper.kt\ncom/disney/wdpro/park/helpers/EventWatcherHelper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,35:1\n382#2,7:36\n*S KotlinDebug\n*F\n+ 1 EventWatcherHelper.kt\ncom/disney/wdpro/park/helpers/EventWatcherHelper\n*L\n33#1:36,7\n*E\n"})
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final yn.a analyticsWatcherRepository;

    @NotNull
    private final l0 dispatcher;

    @NotNull
    private Map<String, List<un.b>> events;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.helpers.EventWatcherHelper$refreshDatabaseEvents$1", f = "EventWatcherHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nEventWatcherHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventWatcherHelper.kt\ncom/disney/wdpro/park/helpers/EventWatcherHelper$refreshDatabaseEvents$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2,2:36\n*S KotlinDebug\n*F\n+ 1 EventWatcherHelper.kt\ncom/disney/wdpro/park/helpers/EventWatcherHelper$refreshDatabaseEvents$1\n*L\n25#1:36,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            un.a aVarA = d.this.analyticsWatcherRepository.a();
            List<un.b> listA = aVarA != null ? aVarA.a() : null;
            List list = listA;
            if (list != null && !list.isEmpty()) {
                d.this.events.clear();
                d dVar = d.this;
                for (un.b bVar : listA) {
                    Intrinsics.checkNotNull(bVar);
                    dVar.d(bVar);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public d(@NotNull yn.a aVar, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(aVar, "analyticsWatcherRepository");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.analyticsWatcherRepository = aVar;
        this.dispatcher = l0Var;
        this.events = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d(un.b eventConfig) {
        Map<String, List<un.b>> map = this.events;
        String strB = eventConfig.b();
        List<un.b> arrayList = map.get(strB);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(strB, arrayList);
        }
        return arrayList.add(eventConfig);
    }

    @NotNull
    public final Map<String, List<un.b>> e() {
        return this.events;
    }

    public final void f() {
        kotlinx.coroutines.i.d(x1.a, this.dispatcher, (r0) null, new a(null), 2, (Object) null);
    }
}
