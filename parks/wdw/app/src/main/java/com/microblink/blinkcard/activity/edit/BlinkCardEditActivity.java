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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import lh0.a4;
import wg0.g;
import wg0.j;

/* JADX INFO: loaded from: classes3.dex */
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

    public static Intent f1(Context context, BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration, BlinkCardEditStrings blinkCardEditStrings, int i, boolean z, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) BlinkCardEditActivity.class);
        intent.putExtra("MB_FieldConfig", blinkCardEditFieldConfiguration);
        intent.putExtra("MB_Theme", i);
        intent.putExtra("MB_Strings", blinkCardEditStrings);
        intent.putExtra("MB_Secure", z);
        intent.putExtra("MB_FilterTouchesWhenObscured", z2);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void h1(BlinkCardEditActivity blinkCardEditActivity) {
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
                TextView textView = (TextView) blinkCardEditActivity.getLayoutInflater().inflate(ih0.a.g, (ViewGroup) null, false);
                textView.setTextDirection(5);
                textView.setText(blinkCardEditActivity.h.o);
                aVar.setView(textView);
                aVar.o(blinkCardEditActivity.h.p, (DialogInterface.OnClickListener) null);
                aVar.create().show();
                return;
            }
        }
        Intent intent = blinkCardEditActivity.getIntent();
        new dg0.a(blinkCardEditActivity.a.getValue(), blinkCardEditActivity.b.getValue(), blinkCardEditActivity.d.getValue(), blinkCardEditActivity.c.getValue(), blinkCardEditActivity.e.getValue()).a(intent);
        blinkCardEditActivity.setResult(-1, intent);
        blinkCardEditActivity.finish();
    }

    private void i1(LabeledEditText labeledEditText, oh0.a aVar, boolean z, int i, String str, String str2) {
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
    final void g1() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(wg0.c.mb_blinkcardEditLabelTextColor, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(j.MB_theme_blinkcard_edit_screen);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        this.i.g();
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
        g1();
        if (getIntent().getBooleanExtra("MB_Secure", false)) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(getIntent().getBooleanExtra("MB_FilterTouchesWhenObscured", false));
        setContentView(ih0.a.c);
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        this.i = recognizerBundle;
        recognizerBundle.f(getIntent());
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
        for (Recognizer<Recognizer.Result> recognizer : this.i.l()) {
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
        BlinkCardRecognizer.Result result = (BlinkCardRecognizer.Result) blinkCardRecognizer.e();
        LabeledEditText labeledEditText = (LabeledEditText) findViewById(g.card_number_layout);
        this.a = labeledEditText;
        i1(labeledEditText, oh0.a.CARD_NUMBER, this.g.a, 4, this.h.d, result.k());
        this.c = (LabeledEditText) findViewById(g.expiry_layout);
        jh0.a aVarA = result.m().a();
        i1(this.c, oh0.a.EXPIRY_DATE, this.g.d, 20, this.h.e, aVarA == null ? "" : String.format(Locale.ROOT, "%02d/%02d", Integer.valueOf(aVarA.b()), Integer.valueOf(aVarA.c() % 100)));
        LabeledEditText labeledEditText2 = (LabeledEditText) findViewById(g.owner_layout);
        this.b = labeledEditText2;
        i1(labeledEditText2, oh0.a.OWNER, this.g.b, 1, this.h.h, result.o());
        LabeledEditText labeledEditText3 = (LabeledEditText) findViewById(g.cvv_layout);
        this.d = labeledEditText3;
        i1(labeledEditText3, oh0.a.CVV, this.g.c, 2, this.h.g, result.l());
        LabeledEditText labeledEditText4 = (LabeledEditText) findViewById(g.iban_layout);
        this.e = labeledEditText4;
        i1(labeledEditText4, oh0.a.IBAN, this.g.e, 1, this.h.f, result.n());
        Button button = (Button) findViewById(g.done_btn);
        button.setText(this.h.b);
        button.setOnClickListener(new a(this));
        Toolbar toolbarFindViewById = findViewById(g.toolbar);
        setSupportActionBar(toolbarFindViewById);
        setTitle(this.h.a);
        getSupportActionBar().s(true);
        getSupportActionBar().t(true);
        Drawable drawableB = a4.b(this, wg0.c.mb_blinkcardEditToolbarNavigationIcon);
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
        this.i.g();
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
        this.i.g();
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
