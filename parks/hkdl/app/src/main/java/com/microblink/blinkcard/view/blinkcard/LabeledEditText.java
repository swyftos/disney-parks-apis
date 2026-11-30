package com.microblink.blinkcard.view.blinkcard;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.activity.edit.BlinkCardEditStrings;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardUtils;
import java.util.Locale;
import xg0.d1;
import xg0.f2;
import xg0.h2;
import xg0.z3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class LabeledEditText extends LinearLayout {
    private final Context a;
    private final TextView b;
    private final TextView c;
    private final AppCompatEditText d;
    private final AppCompatImageView e;
    private final View f;
    private a g;
    private b h;
    private ah0.b i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private BlinkCardEditStrings n;

    public LabeledEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.d.hasFocus()) {
            this.f.setBackgroundColor(this.m);
        } else if (this.i != ah0.b.VALID) {
            this.f.setBackgroundColor(this.l);
        } else {
            this.f.setBackgroundColor(this.j);
        }
    }

    static void c(LabeledEditText labeledEditText) {
        labeledEditText.b();
        labeledEditText.f();
        f2.a(labeledEditText.a);
        labeledEditText.h.a(ah0.b.VALID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.d.hasFocus()) {
            this.b.setTextColor(this.m);
        } else if (this.i != ah0.b.VALID) {
            this.b.setTextColor(this.l);
        } else {
            this.b.setTextColor(this.k);
        }
    }

    static void g(LabeledEditText labeledEditText) {
        labeledEditText.b();
        labeledEditText.f();
        labeledEditText.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.microblink.blinkcard.entities.recognizers.blinkcard.c getCardIssuer() {
        return BlinkCardUtils.a(this.d.getText().toString().replaceAll(" ", MMEConstants.EMPTY));
    }

    static String l(LabeledEditText labeledEditText, ah0.b bVar) {
        labeledEditText.getClass();
        switch (d1.b[bVar.ordinal()]) {
            case InMobileRootLogCallback.f210442 /* 2 */:
                return labeledEditText.n.i;
            case 3:
                return labeledEditText.n.m;
            case 4:
                return labeledEditText.n.l;
            case 5:
                return labeledEditText.n.k;
            case 6:
                return labeledEditText.n.j;
            case 7:
                return labeledEditText.n.n;
            default:
                return null;
        }
    }

    private void m() {
        View viewFindViewById = findViewById(ig0.g.j);
        viewFindViewById.post(new i(this, viewFindViewById));
    }

    static void n(LabeledEditText labeledEditText, com.microblink.blinkcard.entities.recognizers.blinkcard.c cVar) {
        labeledEditText.e.setImageResource(h2.a(cVar));
    }

    static boolean o(LabeledEditText labeledEditText) {
        Context context = labeledEditText.a;
        if (context instanceof Activity) {
            return ((Activity) context).isFinishing();
        }
        return false;
    }

    private void setFieldValidator(a aVar) {
        this.g = aVar;
        this.d.addTextChangedListener(aVar);
        b bVar = new b(this);
        this.h = bVar;
        aVar.c(bVar);
    }

    public String getValue() {
        return this.d.getText().toString();
    }

    public final boolean j() {
        ah0.b bVarValidate = this.g.validate(this.d.getText().toString());
        this.h.a(bVarValidate);
        return bVarValidate == ah0.b.VALID;
    }

    public void setHint(String str) {
        this.d.setHint(str);
    }

    public void setImeOptions(int i) {
        this.d.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.d.setInputType(i);
    }

    public void setLabel(String str) {
        this.b.setText(str);
    }

    public void setStrings(BlinkCardEditStrings blinkCardEditStrings) {
        this.n = blinkCardEditStrings;
    }

    public void setValue(String str) {
        this.d.setText(this.g.a(str));
    }

    public void setupValidation(ah0.a aVar) {
        int i = d1.a[aVar.ordinal()];
        if (i == 1) {
            this.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(23)});
            setFieldValidator(new j());
            this.e.setVisibility(0);
            this.e.setImageResource(h2.a(getCardIssuer()));
            this.d.addTextChangedListener(new f(this));
            return;
        }
        if (i == 2) {
            setFieldValidator(new e());
            this.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
            return;
        }
        if (i == 3) {
            this.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
            setFieldValidator(new c());
        } else if (i == 4) {
            this.d.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
        } else {
            if (i != 5) {
                return;
            }
            this.d.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(40)});
            setFieldValidator(new h());
        }
    }

    public LabeledEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = ah0.b.VALID;
        this.a = context;
        setOrientation(1);
        View.inflate(context, ug0.a.h, this);
        this.b = (TextView) findViewById(ig0.g.M);
        this.c = (TextView) findViewById(ig0.g.L);
        AppCompatEditText appCompatEditTextFindViewById = findViewById(ig0.g.p);
        this.d = appCompatEditTextFindViewById;
        this.f = findViewById(ig0.g.n);
        this.e = findViewById(ig0.g.h);
        this.l = z3.a(context, ig0.c.b);
        this.m = z3.a(context, R.attr.colorAccent);
        this.j = z3.a(context, ig0.c.a);
        this.k = z3.a(context, ig0.c.c);
        m();
        appCompatEditTextFindViewById.setOnFocusChangeListener(new d(this));
        setFieldValidator(new k());
        appCompatEditTextFindViewById.setOnEditorActionListener(new g(this));
        appCompatEditTextFindViewById.setTextDirection(5);
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            appCompatEditTextFindViewById.setGravity(3);
        } else {
            appCompatEditTextFindViewById.setGravity(5);
        }
    }
}
