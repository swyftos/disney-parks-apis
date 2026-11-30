package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nCustomEventAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomEventAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/CustomEventAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1#2:74\n1855#3,2:75\n*S KotlinDebug\n*F\n+ 1 CustomEventAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/CustomEventAgent\n*L\n44#1:75,2\n*E\n"})
public final class tc implements g9 {
    public final ie a;
    public final ob b;
    public final cc c;
    public final kotlinx.coroutines.p0 d;
    public boolean e;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.CustomEventAgent", f = "CustomEventAgent.kt", i = {0}, l = {41, 43}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public tc j;
        public /* synthetic */ Object k;
        public int m;

        public a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= LinearLayoutManager.INVALID_OFFSET;
            return tc.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.CustomEventAgent$reset$1", f = "CustomEventAgent.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return tc.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return tc.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ob obVar = tc.this.b;
                this.j = 1;
                if (obVar.c() == coroutine_suspended) {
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

    public tc(ie ieVar, ob obVar) {
        cc ccVar = cc.CUSTOM_EVENT;
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(ieVar, "customEventCollector");
        Intrinsics.checkNotNullParameter(obVar, "eventStorage");
        Intrinsics.checkNotNullParameter(ccVar, "agentType");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = ieVar;
        this.b = obVar;
        this.c = ccVar;
        this.d = kotlinx.coroutines.q0.a(l0VarB);
    }

    @Override // yj.g9
    public final int a() {
        return this.e ? 1 : 2;
    }

    @Override // yj.g9
    public final cc b() {
        return this.c;
    }

    @Override // yj.g9
    public final void c() {
        ie ieVar = this.a;
        ieVar.b.clear();
        ieVar.a.f("Cleared all custom events");
        kotlinx.coroutines.i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // yj.g9
    public final void start() {
        if (this.e) {
            return;
        }
        this.e = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yj.g9
    public final Object a(ContinuationImpl continuationImpl) {
        id idVar;
        if (continuationImpl instanceof id) {
            idVar = (id) continuationImpl;
            int i = idVar.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                idVar.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                idVar = new id(this, continuationImpl);
            }
        } else {
            idVar = new id(this, continuationImpl);
        }
        Object obj = idVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = idVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.e) {
                idVar.j = this;
                idVar.m = 1;
                if (c(idVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = idVar.j;
        ResultKt.throwOnFailure(obj);
        this.e = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r6 == r1) goto L23;
     */
    @Override // yj.g9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Continuation<? super JSONObject> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar = new a((ContinuationImpl) continuation);
            }
        } else {
            aVar = new a((ContinuationImpl) continuation);
        }
        Object objB = aVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (this.e) {
                aVar.j = this;
                aVar.m = 1;
                if (a(aVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = aVar.j;
            ResultKt.throwOnFailure(objB);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = ((List) objB).iterator();
        while (it.hasNext()) {
            ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
        }
        return jSONObject;
        ob obVar = this.b;
        aVar.j = null;
        aVar.m = 2;
        objB = obVar.b(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        ud udVar;
        if (continuationImpl instanceof ud) {
            udVar = (ud) continuationImpl;
            int i = udVar.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                udVar.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                udVar = new ud(this, continuationImpl);
            }
        } else {
            udVar = new ud(this, continuationImpl);
        }
        Object obj = udVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = udVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.a.b.isEmpty()) {
                ob obVar = this.b;
                List list = CollectionsKt.toList(this.a.b.values());
                udVar.j = this;
                udVar.m = 1;
                if (obVar.a(list, udVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = udVar.j;
        ResultKt.throwOnFailure(obj);
        ie ieVar = this.a;
        ieVar.b.clear();
        ieVar.a.f("Cleared all custom events");
        return Unit.INSTANCE;
    }
}
