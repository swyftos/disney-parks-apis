package com.disney.dpep_database.util.managers;

import android.os.Handler;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.DpepDatabasePlugin;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.dash.couchbase.e0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.dpep_database.util.managers.DocumentObservationManager$onListenPrivate$job$1", f = "DocumentObservationManager.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
final class DocumentObservationManager$onListenPrivate$job$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $channelName;
    final /* synthetic */ String $docId;
    final /* synthetic */ String $routingId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DocumentObservationManager this$0;

    /* JADX INFO: renamed from: com.disney.dpep_database.util.managers.DocumentObservationManager$onListenPrivate$job$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final class AnonymousClass1<T> implements po0.j {
        final /* synthetic */ p0 $$this$launch;
        final /* synthetic */ String $routingId;
        final /* synthetic */ DocumentObservationManager this$0;

        AnonymousClass1(p0 p0Var, String str, DocumentObservationManager documentObservationManager) {
            this.$$this$launch = p0Var;
            this.$routingId = str;
            this.this$0 = documentObservationManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void emit$lambda$0(DocumentObservationManager documentObservationManager, Map map) {
            documentObservationManager.methodChannel.invokeMethod(DpepDatabasePlugin.PRIVATE_DOCUMENT_CHANGED, map);
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((Map<String, ? extends Object>) obj, (Continuation<? super Unit>) continuation);
        }

        public final Object emit(Map<String, ? extends Object> map, Continuation<? super Unit> continuation) {
            if (!q0.i(this.$$this$launch)) {
                return Unit.INSTANCE;
            }
            final Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(MethodChannelParams.ROUTING_ID, this.$routingId), TuplesKt.to("data", map)});
            Handler handler = this.this$0.mainHandler;
            final DocumentObservationManager documentObservationManager = this.this$0;
            handler.post(new Runnable() { // from class: com.disney.dpep_database.util.managers.c
                @Override // java.lang.Runnable
                public final void run() {
                    DocumentObservationManager$onListenPrivate$job$1.AnonymousClass1.emit$lambda$0(documentObservationManager, mapMapOf);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DocumentObservationManager$onListenPrivate$job$1(String str, String str2, String str3, DocumentObservationManager documentObservationManager, Continuation<? super DocumentObservationManager$onListenPrivate$job$1> continuation) {
        super(2, continuation);
        this.$channelName = str;
        this.$docId = str2;
        this.$routingId = str3;
        this.this$0 = documentObservationManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DocumentObservationManager$onListenPrivate$job$1 documentObservationManager$onListenPrivate$job$1 = new DocumentObservationManager$onListenPrivate$job$1(this.$channelName, this.$docId, this.$routingId, this.this$0, continuation);
        documentObservationManager$onListenPrivate$job$1.L$0 = obj;
        return documentObservationManager$onListenPrivate$job$1;
    }

    public final Object invokeSuspend(Object obj) {
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            po0.i iVarC = e0.INSTANCE.c(this.$channelName, this.$docId);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(p0Var, this.$routingId, this.this$0);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 1;
            if (iVarC.collect(anonymousClass1, this) == coroutine_suspended) {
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

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
