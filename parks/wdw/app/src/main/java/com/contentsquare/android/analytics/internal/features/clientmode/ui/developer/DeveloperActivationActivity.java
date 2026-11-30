package com.contentsquare.android.analytics.internal.features.clientmode.ui.developer;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.d;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.developer.DeveloperActivationActivity;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import dj.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uh.n;
import uh.o;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/developer/DeveloperActivationActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class DeveloperActivationActivity extends d implements TraceFieldInterface {

    @NotNull
    public final a.C0122a a = new a.C0122a(pi.a.INSTANCE.c(this).getPreferencesStore());
    public a b;
    public Trace c;

    public static final void g1(DeveloperActivationActivity developerActivationActivity, EditText editText, View view) {
        Intrinsics.checkNotNullParameter(developerActivationActivity, "this$0");
        developerActivationActivity.h1(editText.getText().toString());
    }

    public static final boolean i1(DeveloperActivationActivity developerActivationActivity, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(developerActivationActivity, "this$0");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (i != 2) {
            return false;
        }
        developerActivationActivity.h1(textView.getText().toString());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f1() {
        final EditText editText = (EditText) findViewById(n.developer_password);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: xh.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return DeveloperActivationActivity.i1(this.a, textView, i, keyEvent);
            }
        });
        ((Button) findViewById(n.developer_password_button)).setOnClickListener(new View.OnClickListener() { // from class: xh.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeveloperActivationActivity.g1(this.a, editText, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1(String str) {
        boolean zAreEqual;
        a aVar = this.b;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("developerActivationViewModel");
            aVar = null;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(str, "code");
        List listSplit$default = StringsKt.split$default("28/04/20/08", new String[]{"/"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        if (StringsKt.toIntOrNull(str) == null || str.length() != arrayList.size()) {
            zAreEqual = false;
        } else {
            int length = str.length();
            String str2 = ResidentOffersDataFactory.EMPTY_STRING;
            for (int i = 0; i < length; i++) {
                str2 = str2 + ((((Number) arrayList.get(i)).intValue() ^ CharsKt.digitToInt(str.charAt(i))) << 1);
            }
            zAreEqual = Intrinsics.areEqual(str2, "62144216");
        }
        if (!zAreEqual) {
            Toast.makeText((Context) this, (CharSequence) "Invalid password.", 0).show();
            return;
        }
        a aVar3 = this.b;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("developerActivationViewModel");
        } else {
            aVar2 = aVar3;
        }
        aVar2.a.h(c.DEVELOPER_MODE_ACTIVATION_STATE, true);
        aVar2.a.h(c.SESSION_REPLAY_DEFAULT_MASKING, true);
        aVar2.a.h(c.VERBOSE_LOG, true);
        setResult(-1);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("DeveloperActivationActivity");
        try {
            TraceMachine.enterMethod(this.c, "DeveloperActivationActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DeveloperActivationActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(o.contentsquare_developer_activation_activity);
        f1();
        setFinishOnTouchOutside(false);
        this.b = (a) this.a.create(a.class);
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
