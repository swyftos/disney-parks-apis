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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.entities.recognizers.successframe.SuccessFrameGrabberRecognizer;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.results.date.SimpleDate;
import com.microblink.blinkcard.secured.lIlllIllII;
import com.microblink.blinkcard.view.blinkcard.FieldValidation;
import com.microblink.blinkcard.view.blinkcard.LabeledEditText;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class BlinkCardEditActivity extends AppCompatActivity implements TraceFieldInterface {
    public static final int RESULT_RETRY = 99;
    BlinkCardEditStrings IIlIIIllIl;
    LabeledEditText IlIllIlIIl;
    LabeledEditText IllIIIIllI;
    LabeledEditText IllIIIllII;
    public Trace _nr_trace;
    private RecognizerBundle lIIIIIllll;
    final ArrayList lIlIIIIlIl = new ArrayList();
    LabeledEditText llIIIlllll;
    BlinkCardEditFieldConfiguration llIIlIIlll;
    LabeledEditText llIIlIlIIl;
    private BlinkCardRecognizer lllIIIlIlI;

    public static Intent buildIntent(Context context, BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration, BlinkCardEditStrings blinkCardEditStrings, int i, boolean z, boolean z2) {
        Intent intent = new Intent(context, (Class<?>) BlinkCardEditActivity.class);
        intent.putExtra("MB_FieldConfig", blinkCardEditFieldConfiguration);
        intent.putExtra("MB_Theme", i);
        intent.putExtra("MB_Strings", blinkCardEditStrings);
        intent.putExtra("MB_Secure", z);
        intent.putExtra("MB_FilterTouchesWhenObscured", z2);
        return intent;
    }

    private void llIIlIlIIl(LabeledEditText labeledEditText, FieldValidation fieldValidation, boolean z, int i, String str, String str2) {
        if (!z) {
            labeledEditText.setVisibility(8);
            return;
        }
        labeledEditText.setStrings(this.IIlIIIllIl);
        labeledEditText.setHint(this.IIlIIIllIl.IllIIIllII);
        labeledEditText.setupValidation(fieldValidation);
        this.lIlIIIIlIl.add(labeledEditText);
        labeledEditText.setImeOptions(5);
        labeledEditText.setInputType(i);
        labeledEditText.setLabel(str);
        labeledEditText.setValue(str2);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.lIIIIIllll.saveState();
        setResult(99);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BlinkCardEditActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BlinkCardEditActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BlinkCardEditActivity#onCreate", null);
        }
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("MB_Theme", 0);
        if (intExtra != 0) {
            setTheme(intExtra);
        }
        llIIlIlIIl();
        if (getIntent().getBooleanExtra("MB_Secure", false)) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(getIntent().getBooleanExtra("MB_FilterTouchesWhenObscured", false));
        setContentView(Layouts.IllIIIllII);
        RecognizerBundle recognizerBundle = new RecognizerBundle(new Recognizer[0]);
        this.lIIIIIllll = recognizerBundle;
        recognizerBundle.loadFromIntent(getIntent());
        BlinkCardEditFieldConfiguration blinkCardEditFieldConfiguration = (BlinkCardEditFieldConfiguration) getIntent().getParcelableExtra("MB_FieldConfig");
        this.llIIlIIlll = blinkCardEditFieldConfiguration;
        if (blinkCardEditFieldConfiguration == null) {
            this.llIIlIIlll = new BlinkCardEditFieldConfiguration();
        }
        BlinkCardEditStrings blinkCardEditStrings = (BlinkCardEditStrings) getIntent().getParcelableExtra("MB_Strings");
        this.IIlIIIllIl = blinkCardEditStrings;
        if (blinkCardEditStrings == null) {
            this.IIlIIIllIl = BlinkCardEditStrings.createDefault(this);
        }
        this.lllIIIlIlI = null;
        for (Recognizer<Recognizer.Result> recognizer : this.lIIIIIllll.getRecognizers()) {
            if (recognizer instanceof BlinkCardRecognizer) {
                this.lllIIIlIlI = (BlinkCardRecognizer) recognizer;
            }
            if (recognizer instanceof SuccessFrameGrabberRecognizer) {
                Recognizer<?> slaveRecognizer = ((SuccessFrameGrabberRecognizer) recognizer).getSlaveRecognizer();
                if (slaveRecognizer instanceof BlinkCardRecognizer) {
                    this.lllIIIlIlI = (BlinkCardRecognizer) slaveRecognizer;
                }
            }
        }
        BlinkCardRecognizer blinkCardRecognizer = this.lllIIIlIlI;
        if (blinkCardRecognizer == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Edit screen can only be used with BlinkCardRecognizer");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        BlinkCardRecognizer.Result result = (BlinkCardRecognizer.Result) blinkCardRecognizer.getResult();
        LabeledEditText labeledEditText = (LabeledEditText) findViewById(com.microblink.blinkcard.library.R.id.card_number_layout);
        this.llIIlIlIIl = labeledEditText;
        llIIlIlIIl(labeledEditText, FieldValidation.CARD_NUMBER, this.llIIlIIlll.shouldDisplayCardNumber, 4, this.IIlIIIllIl.llIIIlllll, result.getCardNumber());
        this.IllIIIllII = (LabeledEditText) findViewById(com.microblink.blinkcard.library.R.id.expiry_layout);
        SimpleDate date = result.getExpiryDate().getDate();
        llIIlIlIIl(this.IllIIIllII, FieldValidation.EXPIRY_DATE, this.llIIlIIlll.shouldDisplayExpiryDate, 20, this.IIlIIIllIl.IllIIIIllI, date == null ? "" : String.format(Locale.ROOT, "%02d/%02d", Integer.valueOf(date.getMonth()), Integer.valueOf(date.getYear() % 100)));
        LabeledEditText labeledEditText2 = (LabeledEditText) findViewById(com.microblink.blinkcard.library.R.id.owner_layout);
        this.IlIllIlIIl = labeledEditText2;
        llIIlIlIIl(labeledEditText2, FieldValidation.OWNER, this.llIIlIIlll.shouldDisplayOwner, 1, this.IIlIIIllIl.IIlIIIllIl, result.getOwner());
        LabeledEditText labeledEditText3 = (LabeledEditText) findViewById(com.microblink.blinkcard.library.R.id.cvv_layout);
        this.llIIIlllll = labeledEditText3;
        llIIlIlIIl(labeledEditText3, FieldValidation.CVV, this.llIIlIIlll.shouldDisplayCvv, 2, this.IIlIIIllIl.llIIlIIlll, result.getCvv());
        LabeledEditText labeledEditText4 = (LabeledEditText) findViewById(com.microblink.blinkcard.library.R.id.iban_layout);
        this.IllIIIIllI = labeledEditText4;
        llIIlIlIIl(labeledEditText4, FieldValidation.IBAN, this.llIIlIIlll.shouldDisplayIban, 1, this.IIlIIIllIl.lIlIIIIlIl, result.getIban());
        Button button = (Button) findViewById(com.microblink.blinkcard.library.R.id.done_btn);
        button.setText(this.IIlIIIllIl.IlIllIlIIl);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.activity.edit.BlinkCardEditActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BlinkCardEditActivity.llIIlIlIIl(BlinkCardEditActivity.this);
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(com.microblink.blinkcard.library.R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(this.IIlIIIllIl.llIIlIlIIl);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        Drawable drawableLlIIlIlIIl = lIlllIllII.llIIlIlIIl(this, com.microblink.blinkcard.library.R.attr.mb_blinkcardEditToolbarNavigationIcon);
        if (drawableLlIIlIlIIl != null) {
            toolbar.setNavigationIcon(drawableLlIIlIlIIl);
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.lIIIIIllll.saveState();
        setResult(99);
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected final void onPause() {
        View rootView = findViewById(R.id.content).getRootView();
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(rootView.getWindowToken(), 0);
        rootView.clearFocus();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected final void onResume() {
        super.onResume();
        ArrayList arrayList = this.lIlIIIIlIl;
        ((LabeledEditText) arrayList.get(arrayList.size() - 1)).setImeOptions(6);
        for (LabeledEditText labeledEditText : this.lIlIIIIlIl) {
            if (labeledEditText.getValue().isEmpty()) {
                labeledEditText.requestFocus();
                return;
            }
        }
    }

    @Override // androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        this.lIIIIIllll.saveState();
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    final void llIIlIlIIl() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(com.microblink.blinkcard.library.R.attr.mb_blinkcardEditLabelTextColor, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(com.microblink.blinkcard.library.R.style.MB_theme_blinkcard_edit_screen);
        }
    }

    static void llIIlIlIIl(BlinkCardEditActivity blinkCardEditActivity) {
        if (!blinkCardEditActivity.llIIlIIlll.allowCardsWithInvalidFields) {
            Iterator it = blinkCardEditActivity.lIlIIIIlIl.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (!((LabeledEditText) it.next()).llIIIlllll()) {
                    z = true;
                }
            }
            if (z) {
                AlertDialog.Builder builder = new AlertDialog.Builder(blinkCardEditActivity);
                TextView textView = (TextView) blinkCardEditActivity.getLayoutInflater().inflate(Layouts.llIIlIIlll, (ViewGroup) null, false);
                textView.setTextDirection(5);
                textView.setText(blinkCardEditActivity.IIlIIIllIl.lIIIIIllll);
                builder.setView(textView);
                builder.setPositiveButton(blinkCardEditActivity.IIlIIIllIl.lllIIIlIlI, (DialogInterface.OnClickListener) null);
                builder.create().show();
                return;
            }
        }
        Intent intent = blinkCardEditActivity.getIntent();
        new BlinkCardEditResultBundle(blinkCardEditActivity.llIIlIlIIl.getValue(), blinkCardEditActivity.IlIllIlIIl.getValue(), blinkCardEditActivity.llIIIlllll.getValue(), blinkCardEditActivity.IllIIIllII.getValue(), blinkCardEditActivity.IllIIIIllI.getValue()).saveToIntent(intent);
        blinkCardEditActivity.setResult(-1, intent);
        blinkCardEditActivity.finish();
    }
}
