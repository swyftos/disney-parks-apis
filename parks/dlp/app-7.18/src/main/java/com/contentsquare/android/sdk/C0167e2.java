package com.contentsquare.android.sdk;

import android.app.Application;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Predicate;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0167e2 implements X1.a {

    @NotNull
    public final F7 a;

    @NotNull
    public final Application b;

    @NotNull
    public Y1 c;

    @NotNull
    public final E1 d;

    @NotNull
    public final C0214j e;

    @NotNull
    public final C0187g2 f;

    @NotNull
    public final Logger g;

    @JvmOverloads
    public C0167e2() {
        this(null, 63);
    }

    public static final boolean a(View view) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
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
    public final void b(@Nullable C0177f2 c0177f2) {
        int i;
        IBinder windowToken;
        Logger logger;
        String str;
        Object obj;
        String str2;
        AbstractC0164e.a<?> aVar;
        this.g.d("processGestureResult() called with result [" + c0177f2 + ']');
        if (c0177f2.c == null) {
            return;
        }
        C0187g2 c0187g2 = this.f;
        c0187g2.getClass();
        Intrinsics.checkNotNullParameter(c0177f2, "gestureResult");
        int i2 = c0177f2.b;
        AbstractC0164e.a<?> aVar2 = null;
        aVar2 = null;
        if ((i2 == 9 || i2 == 10) && ((i = c0177f2.d) == 1 || i == 2)) {
            x8<View> x8Var = c0177f2.k;
            if (x8Var != null) {
                x8.a aVar3 = x8Var.a;
                while (true) {
                    if (aVar3 == null) {
                        obj = null;
                        break;
                    }
                    obj = aVar3.a.get();
                    if (obj != null) {
                        break;
                    } else {
                        aVar3 = aVar3.b;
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
                c0187g2.b = new C0187g2.a(windowToken, (int) c0177f2.g, (int) c0177f2.h);
                logger = c0187g2.a;
                str = "vertical scroll gesture target saved";
            } else {
                logger = c0187g2.a;
                str = "vertical scroll gesture skipped, target not found";
            }
            logger.d(str);
        } else {
            c0187g2.a.d("gesture skipped, not vertical scroll: gesture=" + c0177f2.b);
        }
        int i3 = c0177f2.b;
        if (i3 != -1) {
            if (i3 != 6) {
                switch (i3) {
                    case 8:
                        S2.a aVar4 = (S2.a) E1.a(this.d, 8);
                        Y6 y6 = c0177f2.c;
                        String strA = y6 != null ? y6.a() : null;
                        str2 = strA != null ? strA : "";
                        Intrinsics.checkNotNullParameter(str2, "touchPath");
                        aVar4.k = str2;
                        aVar = aVar4;
                        break;
                    case 9:
                        C0176f1.a aVar5 = (C0176f1.a) E1.a(this.d, 9);
                        Y6 y7 = c0177f2.c;
                        String strA2 = y7 != null ? y7.a() : null;
                        str2 = strA2 != null ? strA2 : "";
                        Intrinsics.checkNotNullParameter(str2, "touchPath");
                        aVar5.k = str2;
                        aVar5.l = c0177f2.d;
                        aVar5.m = (int) c0177f2.e;
                        aVar5.n = (int) c0177f2.f;
                        aVar = aVar5;
                        break;
                    case 10:
                        R1.a aVar6 = (R1.a) E1.a(this.d, 10);
                        Y6 y8 = c0177f2.c;
                        String strA3 = y8 != null ? y8.a() : null;
                        str2 = strA3 != null ? strA3 : "";
                        Intrinsics.checkNotNullParameter(str2, "touchPath");
                        aVar6.k = str2;
                        aVar6.l = c0177f2.d;
                        aVar6.m = (int) c0177f2.e;
                        aVar6.n = (int) c0177f2.f;
                        aVar = aVar6;
                        break;
                    default:
                        this.g.d("GestureProcessor: Failed to get event for type: " + c0177f2.b);
                        break;
                }
            } else {
                X6.a aVar7 = (X6.a) E1.a(this.d, 6);
                Y6 y9 = c0177f2.c;
                String strA4 = y9 != null ? y9.a() : null;
                str2 = strA4 != null ? strA4 : "";
                Intrinsics.checkNotNullParameter(str2, "touchPath");
                aVar7.k = str2;
                aVar7.l = c0177f2.a;
                aVar = aVar7;
            }
            aVar2 = aVar;
        }
        if (aVar2 != null) {
            this.e.a(aVar2);
            this.g.d("message sent to the reservoir: [ " + aVar2 + " ]");
        }
    }

    public /* synthetic */ C0167e2(F7 f7, int i) {
        F7 f8 = (i & 1) != 0 ? new F7(new Predicate() { // from class: com.contentsquare.android.sdk.e2$$ExternalSyntheticLambda0
            public final boolean test(Object obj) {
                return C0167e2.a((View) obj);
            }
        }) : f7;
        CsApplicationModule csApplicationModule = CsApplicationModule.getInstance();
        Intrinsics.checkNotNull(csApplicationModule);
        Application application = csApplicationModule.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getInstance()!!.application");
        CsApplicationModule csApplicationModule2 = CsApplicationModule.getInstance();
        Intrinsics.checkNotNull(csApplicationModule2);
        Application application2 = csApplicationModule2.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getInstance()!!.application");
        Y1 y1 = new Y1(application2, f8, new SystemInstantiable(), new C0131a6());
        CsApplicationModule csApplicationModule3 = CsApplicationModule.getInstance();
        Intrinsics.checkNotNull(csApplicationModule3);
        E1 eventsBuildersFactory = csApplicationModule3.getEventsBuildersFactory();
        Intrinsics.checkNotNullExpressionValue(eventsBuildersFactory, "getInstance()!!.eventsBuildersFactory");
        CsApplicationModule csApplicationModule4 = CsApplicationModule.getInstance();
        Intrinsics.checkNotNull(csApplicationModule4);
        C0214j analyticsPipeline = csApplicationModule4.getAnalyticsPipeline();
        Intrinsics.checkNotNullExpressionValue(analyticsPipeline, "getInstance()!!.analyticsPipeline");
        this(f8, application, y1, eventsBuildersFactory, analyticsPipeline, new C0187g2());
    }

    @Override // com.contentsquare.android.sdk.X1.a
    public final void a(@NotNull C0177f2 c0177f2) {
        String strA;
        Intrinsics.checkNotNullParameter(c0177f2, "result");
        this.g.d("onGestureDetected() called with result [" + c0177f2 + ']');
        Y6 y6 = c0177f2.c;
        if (y6 != null && (strA = y6.a()) != null) {
            if (C0177f2.a.a(strA)) {
                return;
            }
            Intrinsics.checkNotNullParameter(strA, ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH);
            if (StringsKt.contains$default(strA, ">FlutterView", false, 2, (Object) null) && !StringsKt.contains$default(strA, ">PlatformViewWrapper", false, 2, (Object) null)) {
                return;
            }
        }
        b(c0177f2);
    }

    @JvmOverloads
    public C0167e2(@NotNull F7 f7, @NotNull Application application, @NotNull Y1 y1, @NotNull E1 e1, @NotNull C0214j c0214j, @NotNull C0187g2 c0187g2) {
        Intrinsics.checkNotNullParameter(f7, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(y1, "gestureDetector");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(c0187g2, "gestureStorage");
        this.a = f7;
        this.b = application;
        this.c = y1;
        this.d = e1;
        this.e = c0214j;
        this.f = c0187g2;
        this.g = new Logger("GestureProcessor");
        this.c.p = this;
    }

    public final void a(@NotNull MotionEvent motionEvent, @NotNull ViewGroup viewGroup) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        Intrinsics.checkNotNullParameter(viewGroup, "decorView");
        if (motionEvent.getPointerCount() > 1) {
            this.g.d("event with multiple pointers skipped");
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.c.a();
            Y1 y1 = this.c;
            y1.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            Intrinsics.checkNotNullParameter(viewGroup, "decorView");
            y1.a(motionEvent);
            F7 f7 = y1.q;
            int i = y1.e;
            int i2 = y1.f;
            f7.getClass();
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            x8<View> x8Var = new x8<>();
            E7 e7 = new E7(x8Var, i, i2);
            Predicate<View> predicate = f7.a;
            Intrinsics.checkNotNullParameter(e7, "processor");
            Intrinsics.checkNotNullParameter(predicate, "viewFilter");
            new K2(e7, predicate).a(viewGroup);
            y1.r = x8Var;
            this.g.d("processed MotionEvent.ACTION_DOWN event type");
            return;
        }
        if (action == 1) {
            this.c.b(motionEvent);
            Y1 y2 = new Y1(this.b, this.a, new SystemInstantiable(), new C0131a6());
            this.c = y2;
            y2.p = this;
            this.g.d("processed MotionEvent.ACTION_UP event type");
            return;
        }
        if (action != 2) {
            Y1 y3 = new Y1(this.b, this.a, new SystemInstantiable(), new C0131a6());
            this.c = y3;
            y3.p = this;
            this.g.w("received unhandled event type: " + motionEvent);
            return;
        }
        Y1 y4 = this.c;
        y4.getClass();
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        if (y4.m != Long.MIN_VALUE && (velocityTracker = y4.c) != null) {
            velocityTracker.addMovement(motionEvent);
        }
        this.g.d("processed MotionEvent.ACTION_MOVE event type");
    }
}
