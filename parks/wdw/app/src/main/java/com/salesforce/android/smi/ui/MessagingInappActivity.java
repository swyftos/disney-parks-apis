package com.salesforce.android.smi.ui;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.s;
import androidx.activity.y0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.salesforce.android.smi.ui.MessagingInappActivity;
import d.n;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.m;
import n1.w;
import n1.y;
import nk0.f;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/ui/MessagingInappActivity;", "Landroidx/activity/s;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMessagingInappActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessagingInappActivity.kt\ncom/salesforce/android/smi/ui/MessagingInappActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,34:1\n1282#2,6:35\n*S KotlinDebug\n*F\n+ 1 MessagingInappActivity.kt\ncom/salesforce/android/smi/ui/MessagingInappActivity\n*L\n29#1:35,6\n*E\n"})
public final class MessagingInappActivity extends s implements TraceFieldInterface {
    public Trace a;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        a(Object obj) {
            super(0, obj, MessagingInappActivity.class, "finish", "finish()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m146invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m146invoke() {
            ((MessagingInappActivity) ((CallableReference) this).receiver).finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c1(com.salesforce.android.smi.ui.a aVar, MessagingInappActivity messagingInappActivity, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-104435923, i, -1, "com.salesforce.android.smi.ui.MessagingInappActivity.onCreate.<anonymous>.<anonymous> (MessagingInappActivity.kt:28)");
            }
            boolean zP = mVar.P(messagingInappActivity);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new a(messagingInappActivity);
                mVar.G(objN);
            }
            aVar.b((Function0) ((KFunction) objN), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("MessagingInappActivity");
        try {
            TraceMachine.enterMethod(this.a, "MessagingInappActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MessagingInappActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        y0 y0VarC = y0.a.c(y0.e, getColor(f.smi_navigation_background), getColor(f.smi_navigation_background), (Function1) null, 4, (Object) null);
        EdgeToEdge.b(this, y0VarC, y0VarC);
        final com.salesforce.android.smi.ui.a aVarC = com.salesforce.android.smi.ui.a.INSTANCE.a().c();
        if (aVarC != null) {
            n.b(this, (y) null, v.c(-104435923, true, new Function2() { // from class: nk0.d
                public final Object invoke(Object obj, Object obj2) {
                    return MessagingInappActivity.c1(aVarC, this, (m) obj, ((Integer) obj2).intValue());
                }
            }), 1, (Object) null);
        } else {
            finish();
        }
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*android.app.Activity*/.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super/*android.app.Activity*/.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
