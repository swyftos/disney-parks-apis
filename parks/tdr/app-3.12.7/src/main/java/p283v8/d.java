package p283v8;

import Ca.e;
import Ka.p;
import Xa.A;
import Xa.B0;
import Xa.C2042c0;
import Xa.C2057k;
import Xa.L;
import Xa.M;
import Za.a;
import java.util.Arrays;
import java.util.List;
import p012ab.o;
import p012ab.t;
import p012ab.v;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lv8/d;", "", "<init>", "()V", "", "Lv8/b;", "actions", "Lv8/v;", "displayType", "", "errorTag", "Lza/G;", "b", "([Lv8/b;Lv8/v;Ljava/lang/String;)V", "LXa/A;", "a", "LXa/A;", "job", "LXa/L;", "LXa/L;", "scope", "Lab/o;", "Lv8/a;", "c", "Lab/o;", "_actions", "Lab/t;", "d", "()Lab/t;", "events", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final A job;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final L scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o<a> _actions;

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineDispatcher$dispatch$1", f = "CoroutineDispatcher.kt", l = {61, 63, 66, 69}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements p<L, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f57393j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f57395l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ ActionCreate[] f57396m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f57397n;

        /* JADX INFO: compiled from: CoroutineDispatcher.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class a extends C4446q implements p<p283v8.a, e<? super G>, Object> {
            a(Object obj) {
                super(2, obj, o.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // Ka.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(p283v8.a aVar, e<? super G> eVar) {
                return ((o) this.receiver).emit(aVar, eVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v vVar, ActionCreate[] bVarArr, String str, e<? super b> eVar) {
            super(2, eVar);
            this.f57395l = vVar;
            this.f57396m = bVarArr;
            this.f57397n = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return d.this.new b(this.f57395l, this.f57396m, this.f57397n, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super G> eVar) {
            return ((b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006d  */
        /* JADX WARN: Code duplicated, block: B:25:0x009b  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b5, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L27;
         */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            o oVar;
            c.ErrorThrown aVar;
            Object objF = Da.b.f();
            int i10 = this.f57393j;
            if (i10 == 0) {
                s.b(obj);
                o oVar2 = d.this._actions;
                c.RequestStatusChanged bVar = new c.RequestStatusChanged(new RequestStatus(t.REQUESTING, this.f57395l));
                this.f57393j = 1;
                if (oVar2.emit(bVar, this) != objF) {
                }
                return objF;
            }
            if (i10 == 1) {
                s.b(obj);
            } else {
                if (i10 == 2) {
                    s.b(obj);
                    exc = (Exception) obj;
                    if (exc != null) {
                        ActionCreate[] bVarArr = this.f57396m;
                        String str = this.f57397n;
                        d dVar = d.this;
                        jc.a.INSTANCE.c(exc);
                        A8.b bVar2 = new A8.b(exc, (ActionCreate[]) Arrays.copyOf(bVarArr, bVarArr.length), str, null, 8, null);
                        oVar = dVar._actions;
                        aVar = new c.ErrorThrown(bVar2);
                        this.f57393j = 3;
                        if (oVar.emit(aVar, this) != objF) {
                            o oVar3 = d.this._actions;
                            c.RequestStatusChanged bVar3 = new c.RequestStatusChanged(new RequestStatus(t.SUCCEEDED, this.f57395l));
                            this.f57393j = 4;
                        }
                    } else {
                        o oVar4 = d.this._actions;
                        c.RequestStatusChanged bVar4 = new c.RequestStatusChanged(new RequestStatus(t.SUCCEEDED, this.f57395l));
                        this.f57393j = 4;
                    }
                    return objF;
                }
                if (i10 == 3) {
                    s.b(obj);
                    o oVar5 = d.this._actions;
                    c.RequestStatusChanged bVar5 = new c.RequestStatusChanged(new RequestStatus(t.SUCCEEDED, this.f57395l));
                    this.f57393j = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            }
            return G.f62060a;
            List listD = C4416j.d(this.f57396m);
            a aVar2 = new a(d.this._actions);
            this.f57393j = 2;
            obj = e.a(listD, aVar2, this);
            if (obj != objF) {
                exc = (Exception) obj;
                if (exc != null) {
                    ActionCreate[] bVarArr2 = this.f57396m;
                    String str2 = this.f57397n;
                    d dVar2 = d.this;
                    jc.a.INSTANCE.c(exc);
                    A8.b bVar6 = new A8.b(exc, (ActionCreate[]) Arrays.copyOf(bVarArr2, bVarArr2.length), str2, null, 8, null);
                    oVar = dVar2._actions;
                    aVar = new c.ErrorThrown(bVar6);
                    this.f57393j = 3;
                    if (oVar.emit(aVar, this) != objF) {
                        o oVar6 = d.this._actions;
                        c.RequestStatusChanged bVar7 = new c.RequestStatusChanged(new RequestStatus(t.SUCCEEDED, this.f57395l));
                        this.f57393j = 4;
                    }
                } else {
                    o oVar7 = d.this._actions;
                    c.RequestStatusChanged bVar8 = new c.RequestStatusChanged(new RequestStatus(t.SUCCEEDED, this.f57395l));
                    this.f57393j = 4;
                }
            }
            return objF;
        }
    }

    public d() {
        A aB = B0.b(null, 1, null);
        this.job = aB;
        this.scope = M.a(C2042c0.b().plus(aB));
        this._actions = v.a(0, 64, a.SUSPEND);
    }

    public static /* synthetic */ void c(d dVar, ActionCreate[] bVarArr, v vVar, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            vVar = v.NONE;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        dVar.b(bVarArr, vVar, str);
    }

    public final void b(ActionCreate[] actions, v displayType, String errorTag) {
        C4448t.f(actions, "actions");
        C4448t.f(displayType, "displayType");
        C4448t.f(errorTag, "errorTag");
        C2057k.d(this.scope, null, null, new b(displayType, actions, errorTag, null), 3, null);
    }

    public final t<a> d() {
        return p012ab.f.a(this._actions);
    }
}
