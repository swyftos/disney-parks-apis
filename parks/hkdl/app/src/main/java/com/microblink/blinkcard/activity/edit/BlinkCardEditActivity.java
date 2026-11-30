package com.microblink.blinkcard.activity.edit;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.view.blinkcard.LabeledEditText;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import ig0.g;
import ig0.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import xg0.z3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public class BlinkCardEditActivity extends d implements TraceFieldInterface {
    LabeledEditText a;
    LabeledEditText b;
    LabeledEditText c;
    LabeledEditText d;
    LabeledEditText e;
    final ArrayList f = new ArrayList();
    BlinkCardEditFieldConfiguration g;
    BlinkCardEditStrings h;
    private RecognizerBundle i;
    private BlinkCardRecognizer j;
    public Trace k;

    public static Intent P1(Context context, BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration, BlinkCardEditStrings blinkCardEditStrings, int i, boolean z, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) BlinkCardEditActivity.class);
        intent.putExtra("MB_FieldConfig", blinkCardEditFieldConfiguration);
        intent.putExtra("MB_Theme", i);
        intent.putExtra("MB_Strings", blinkCardEditStrings);
        intent.putExtra("MB_Secure", z);
        intent.putExtra("MB_FilterTouchesWhenObscured", z2);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void T1(BlinkCardEditActivity blinkCardEditActivity) {
        if (!blinkCardEditActivity.g.f) {
            Iterator it = blinkCardEditActivity.f.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (!((LabeledEditText) it.next()).j()) {
                    z = true;
                }
            }
            if (z) {
                c.a aVar = new c.a(blinkCardEditActivity);
                TextView textView = (TextView) blinkCardEditActivity.getLayoutInflater().inflate(ug0.a.g, (ViewGroup) null, false);
                textView.setTextDirection(5);
                textView.setText(blinkCardEditActivity.h.o);
                aVar.setView(textView);
                aVar.p(blinkCardEditActivity.h.p, (DialogInterface.OnClickListener) null);
                aVar.create().show();
                return;
            }
        }
        Intent intent = blinkCardEditActivity.getIntent();
        new pf0.a(blinkCardEditActivity.a.getValue(), blinkCardEditActivity.b.getValue(), blinkCardEditActivity.d.getValue(), blinkCardEditActivity.c.getValue(), blinkCardEditActivity.e.getValue()).a(intent);
        blinkCardEditActivity.setResult(-1, intent);
        blinkCardEditActivity.finish();
    }

    private void U1(LabeledEditText labeledEditText, ah0.a aVar, boolean z, int i, String str, String str2) {
        if (!z) {
            labeledEditText.setVisibility(8);
            return;
        }
        labeledEditText.setStrings(this.h);
        labeledEditText.setHint(this.h.c);
        labeledEditText.setupValidation(aVar);
        this.f.add(labeledEditText);
        labeledEditText.setImeOptions(5);
        labeledEditText.setInputType(i);
        labeledEditText.setLabel(str);
        labeledEditText.setValue(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void S1() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(ig0.c.c, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(j.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        this.i.h();
        setResult(99);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BlinkCardEditActivity");
        try {
            TraceMachine.enterMethod(this.k, "BlinkCardEditActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BlinkCardEditActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("MB_Theme", 0);
        if (intExtra != 0) {
            setTheme(intExtra);
        }
        S1();
        if (getIntent().getBooleanExtra("MB_Secure", false)) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(getIntent().getBooleanExtra("MB_FilterTouchesWhenObscured", false));
        setContentView(ug0.a.c);
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        this.i = recognizerBundle;
        recognizerBundle.g(getIntent());
        BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration = (BlinkCardEditFieldConfiguration) getIntent().getParcelableExtra("MB_FieldConfig");
        this.g = blinkCardEditFieldConfiguration;
        if (blinkCardEditFieldConfiguration == null) {
            this.g = new BlinkCardEditFieldConfiguration();
        }
        BlinkCardEditStrings blinkCardEditStrings = (BlinkCardEditStrings) getIntent().getParcelableExtra("MB_Strings");
        this.h = blinkCardEditStrings;
        if (blinkCardEditStrings == null) {
            this.h = BlinkCardEditStrings.a(this);
        }
        this.j = null;
        for (Recognizer<Recognizer.Result> recognizer : this.i.m()) {
            if (recognizer instanceof BlinkCardRecognizer) {
                this.j = (BlinkCardRecognizer) recognizer;
            }
            if (recognizer instanceof SuccessFrameGrabberRecognizer) {
                Recognizer<?> recognizerN = ((SuccessFrameGrabberRecognizer) recognizer).n();
                if (recognizerN instanceof BlinkCardRecognizer) {
                    this.j = (BlinkCardRecognizer) recognizerN;
                }
            }
        }
        BlinkCardRecognizer blinkCardRecognizer = this.j;
        if (blinkCardRecognizer == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Edit screen can only be used with BlinkCardRecognizer");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        BlinkCardRecognizer.Result result = (BlinkCardRecognizer.Result) blinkCardRecognizer.d();
        LabeledEditText labeledEditText = (LabeledEditText) findViewById(g.i);
        this.a = labeledEditText;
        U1(labeledEditText, ah0.a.CARD_NUMBER, this.g.a, 4, this.h.d, result.l());
        this.c = (LabeledEditText) findViewById(g.q);
        vg0.a aVarA = result.n().a();
        U1(this.c, ah0.a.EXPIRY_DATE, this.g.d, 20, this.h.e, aVarA == null ? MMEConstants.EMPTY : String.format(Locale.ROOT, "%02d/%02d", Integer.valueOf(aVarA.b()), Integer.valueOf(aVarA.c() % 100)));
        LabeledEditText labeledEditText2 = (LabeledEditText) findViewById(g.B);
        this.b = labeledEditText2;
        U1(labeledEditText2, ah0.a.OWNER, this.g.b, 1, this.h.h, result.p());
        LabeledEditText labeledEditText3 = (LabeledEditText) findViewById(g.k);
        this.d = labeledEditText3;
        U1(labeledEditText3, ah0.a.CVV, this.g.c, 2, this.h.g, result.m());
        LabeledEditText labeledEditText4 = (LabeledEditText) findViewById(g.r);
        this.e = labeledEditText4;
        U1(labeledEditText4, ah0.a.IBAN, this.g.e, 1, this.h.f, result.o());
        Button button = (Button) findViewById(g.o);
        button.setText(this.h.b);
        button.setOnClickListener(new a(this));
        Toolbar toolbarFindViewById = findViewById(g.I);
        setSupportActionBar(toolbarFindViewById);
        setTitle(this.h.a);
        getSupportActionBar().s(true);
        getSupportActionBar().t(true);
        Drawable drawableB = z3.b(this, ig0.c.d);
        if (drawableB != null) {
            toolbarFindViewById.setNavigationIcon(drawableB);
        }
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
        }
        this.i.h();
        setResult(99);
        finish();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onPause() {
        View rootView = findViewById(R.id.content).getRootView();
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(rootView.getWindowToken(), 0);
        rootView.clearFocus();
        super/*androidx.fragment.app.r*/.onPause();
    }

    protected final void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        ArrayList arrayList = this.f;
        ((LabeledEditText) arrayList.get(arrayList.size() - 1)).setImeOptions(6);
        for (LabeledEditText labeledEditText : this.f) {
            if (labeledEditText.getValue().isEmpty()) {
                labeledEditText.requestFocus();
                return;
            }
        }
    }

    protected final void onSaveInstanceState(Bundle bundle) {
        this.i.h();
        super/*androidx.activity.s*/.onSaveInstanceState(bundle);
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
