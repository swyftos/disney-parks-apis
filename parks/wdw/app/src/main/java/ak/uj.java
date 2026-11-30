package ak;

import android.app.Application;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class uj implements lg.a {

    @NotNull
    public final l1 a;

    @NotNull
    public final Application b;

    @Nullable
    public final l7 c;

    @NotNull
    public wg d;

    @NotNull
    public final q7 e;

    @NotNull
    public final rc f;

    @NotNull
    public final qk g;

    @NotNull
    public final cj.c h;

    @JvmOverloads
    public uj() {
        this(null, SignalFilter.MAX_RSSI);
    }

    public static final boolean c(View view) {
        return false;
    }

    @Override // ak.lg.a
    public final void a(@NotNull fk fkVar) {
        String strA;
        Intrinsics.checkNotNullParameter(fkVar, "result");
        this.h.f("onGestureDetected() called with result [" + fkVar + ']');
        j0 j0Var = fkVar.l;
        if (Intrinsics.areEqual(j0Var != null ? j0Var.a.a : null, "[cs_internal_discard]")) {
            this.h.f("Discarded analytics tap due to ongoing scroll: " + fkVar);
            return;
        }
        m6 m6Var = fkVar.c;
        if (m6Var == null || (strA = m6Var.a()) == null || !(fk.a.b(strA) || fk.a.a(strA))) {
            d(fkVar);
        }
    }

    public final void b(@NotNull MotionEvent motionEvent, @NotNull ViewGroup viewGroup) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        Intrinsics.checkNotNullParameter(viewGroup, "decorView");
        if (motionEvent.getPointerCount() > 1) {
            this.h.f("event with multiple pointers skipped");
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d.a();
            wg wgVar = this.d;
            wgVar.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            Intrinsics.checkNotNullParameter(viewGroup, "decorView");
            wgVar.c(motionEvent);
            l1 l1Var = wgVar.q;
            int i = wgVar.e;
            int i2 = wgVar.f;
            l1Var.getClass();
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            w3<View> w3Var = new w3<>();
            z0 z0Var = new z0(w3Var, i, i2);
            x4.k<View> kVar = l1Var.a;
            Intrinsics.checkNotNullParameter(z0Var, "processor");
            Intrinsics.checkNotNullParameter(kVar, "viewFilter");
            new ka(z0Var, kVar).a(viewGroup);
            wgVar.s = w3Var;
            this.h.f("processed MotionEvent.ACTION_DOWN event type");
            return;
        }
        if (action == 1) {
            this.d.d(motionEvent);
            wg wgVar2 = new wg(this.b, this.a, new gj.t(), new a6(), this.c);
            this.d = wgVar2;
            wgVar2.p = this;
            this.h.f("processed MotionEvent.ACTION_UP event type");
            return;
        }
        if (action != 2) {
            wg wgVar3 = new wg(this.b, this.a, new gj.t(), new a6(), this.c);
            this.d = wgVar3;
            wgVar3.p = this;
            this.h.l("received unhandled event type: " + motionEvent);
            return;
        }
        wg wgVar4 = this.d;
        wgVar4.getClass();
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (wgVar4.m != Long.MIN_VALUE && (velocityTracker = wgVar4.c) != null) {
            velocityTracker.addMovement(motionEvent);
        }
        this.h.f("processed MotionEvent.ACTION_MOVE event type");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(@Nullable fk fkVar) {
        int i;
        IBinder windowToken;
        Object obj;
        ti.a.AbstractC0313a<?> abstractC0313a;
        this.h.f("processGestureResult() called with result [" + fkVar + ']');
        if (fkVar.c == null) {
            return;
        }
        qk qkVar = this.g;
        qkVar.getClass();
        Intrinsics.checkNotNullParameter(fkVar, "gestureResult");
        int i2 = fkVar.b;
        ti.a.AbstractC0313a<?> abstractC0313a2 = null;
        abstractC0313a2 = null;
        if ((i2 == 9 || i2 == 10) && ((i = fkVar.d) == 1 || i == 2)) {
            w3<View> w3Var = fkVar.k;
            if (w3Var != null) {
                w3.a aVar = w3Var.a;
                while (true) {
                    if (aVar == null) {
                        obj = null;
                        break;
                    }
                    obj = aVar.a.get();
                    if (obj != null) {
                        break;
                    } else {
                        aVar = aVar.b;
                    }
                }
                View view = (View) obj;
                if (view != null) {
                    windowToken = view.getWindowToken();
                } else {
                    windowToken = null;
                }
            } else {
                windowToken = null;
            }
            if (windowToken != null) {
                qkVar.b = new qk.a(windowToken, (int) fkVar.g, (int) fkVar.h);
                qkVar.a.f("vertical scroll gesture target saved");
            } else {
                qkVar.a.f("vertical scroll gesture skipped, target not found");
            }
        } else {
            qkVar.a.f("gesture skipped, not vertical scroll: gesture=" + fkVar.b);
        }
        int i3 = fkVar.b;
        if (i3 != -1) {
            String str = ResidentOffersDataFactory.EMPTY_STRING;
            if (i3 != 6) {
                switch (i3) {
                    case 8:
                        ke.a aVar2 = (ke.a) q7.b(this.e, 8);
                        m6 m6Var = fkVar.c;
                        String strA = m6Var != null ? m6Var.a() : null;
                        if (strA != null) {
                            str = strA;
                        }
                        aVar2.getClass();
                        Intrinsics.checkNotNullParameter(str, "touchPath");
                        aVar2.k = str;
                        abstractC0313a = aVar2;
                        break;
                    case 9:
                        pk.a aVar3 = (pk.a) q7.b(this.e, 9);
                        m6 m6Var2 = fkVar.c;
                        String strA2 = m6Var2 != null ? m6Var2.a() : null;
                        if (strA2 != null) {
                            str = strA2;
                        }
                        aVar3.getClass();
                        Intrinsics.checkNotNullParameter(str, "touchPath");
                        aVar3.k = str;
                        aVar3.l = fkVar.d;
                        aVar3.m = (int) fkVar.e;
                        aVar3.n = (int) fkVar.f;
                        abstractC0313a = aVar3;
                        break;
                    case 10:
                        jd.a aVar4 = (jd.a) q7.b(this.e, 10);
                        m6 m6Var3 = fkVar.c;
                        String strA3 = m6Var3 != null ? m6Var3.a() : null;
                        if (strA3 != null) {
                            str = strA3;
                        }
                        aVar4.getClass();
                        Intrinsics.checkNotNullParameter(str, "touchPath");
                        aVar4.k = str;
                        aVar4.l = fkVar.d;
                        aVar4.m = (int) fkVar.e;
                        aVar4.n = (int) fkVar.f;
                        abstractC0313a = aVar4;
                        break;
                    default:
                        this.h.f("GestureProcessor: Failed to get event for type: " + fkVar.b);
                        break;
                }
            } else {
                b6.a aVar5 = (b6.a) q7.b(this.e, 6);
                m6 m6Var4 = fkVar.c;
                String strA4 = m6Var4 != null ? m6Var4.a() : null;
                if (strA4 != null) {
                    str = strA4;
                }
                aVar5.getClass();
                Intrinsics.checkNotNullParameter(str, "touchPath");
                aVar5.k = str;
                aVar5.l = fkVar.a;
                aVar5.m = fkVar.l;
                abstractC0313a = aVar5;
            }
            abstractC0313a2 = abstractC0313a;
        }
        if (abstractC0313a2 != null) {
            this.f.a(abstractC0313a2);
            this.h.f("message sent to the reservoir: [ " + abstractC0313a2 + " ]");
        }
    }

    @JvmOverloads
    public uj(@NotNull l1 l1Var, @NotNull Application application, @Nullable l7 l7Var, @NotNull wg wgVar, @NotNull q7 q7Var, @NotNull rc rcVar, @NotNull qk qkVar) {
        Intrinsics.checkNotNullParameter(l1Var, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(wgVar, "gestureDetector");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(qkVar, "gestureStorage");
        this.a = l1Var;
        this.b = application;
        this.c = l7Var;
        this.d = wgVar;
        this.e = q7Var;
        this.f = rcVar;
        this.g = qkVar;
        this.h = new cj.c("GestureProcessor");
        this.d.p = this;
    }

    public /* synthetic */ uj(l1 l1Var, int i) {
        l1 l1Var2 = (i & 1) != 0 ? new l1(new x4.k() { // from class: ak.tj
            public final boolean test(Object obj) {
                return uj.c((View) obj);
            }
        }) : l1Var;
        wj.b bVarI = wj.b.i();
        Intrinsics.checkNotNull(bVarI);
        Application applicationB = bVarI.b();
        Intrinsics.checkNotNullExpressionValue(applicationB, "getInstance()!!.application");
        wj.b bVarI2 = wj.b.i();
        Intrinsics.checkNotNull(bVarI2);
        Application applicationB2 = bVarI2.b();
        Intrinsics.checkNotNullExpressionValue(applicationB2, "getInstance()!!.application");
        wg wgVar = new wg(applicationB2, l1Var2, new gj.t(), new a6(), null);
        wj.b bVarI3 = wj.b.i();
        Intrinsics.checkNotNull(bVarI3);
        q7 q7VarD = bVarI3.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "getInstance()!!.eventsBuildersFactory");
        wj.b bVarI4 = wj.b.i();
        Intrinsics.checkNotNull(bVarI4);
        rc rcVarA = bVarI4.a();
        Intrinsics.checkNotNullExpressionValue(rcVarA, "getInstance()!!.analyticsPipeline");
        this(l1Var2, applicationB, null, wgVar, q7VarD, rcVarA, new qk());
    }
}
