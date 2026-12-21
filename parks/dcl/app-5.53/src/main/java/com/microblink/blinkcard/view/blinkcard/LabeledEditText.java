package com.microblink.blinkcard.view.blinkcard;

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
import com.microblink.blinkcard.activity.edit.BlinkCardEditStrings;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardUtils;
import com.microblink.blinkcard.entities.recognizers.blinkcard.Issuer;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.resources.Layouts;
import com.microblink.blinkcard.secured.IlIIllIIII;
import com.microblink.blinkcard.secured.IlllIIlIIl;
import com.microblink.blinkcard.secured.IllllIIlII;
import com.microblink.blinkcard.secured.lIlllIllII;
import java.util.Locale;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class LabeledEditText extends LinearLayout {
    private IIlIIIllIl IIlIIIllIl;
    private final TextView IlIllIlIIl;
    private final int IlIllIlllI;
    private final AppCompatImageView IllIIIIllI;
    private final TextView IllIIIllII;
    private final int IllIIlIIII;
    private BlinkCardEditStrings lIIIIIlIlI;
    private FieldValidationState lIIIIIllll;
    private final View lIlIIIIlIl;
    private final AppCompatEditText llIIIlllll;
    private FieldValidator llIIlIIlll;
    private final Context llIIlIlIIl;
    private final int lllIIIlIlI;
    private final int lllIlIlIIl;

    public LabeledEditText(Context context) {
        this(context, null, 0);
    }

    static void IllIIIllII(LabeledEditText labeledEditText) {
        labeledEditText.IlIllIlIIl();
        labeledEditText.IllIIIllII();
        labeledEditText.llIIIlllll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Issuer getCardIssuer() {
        return BlinkCardUtils.determineIssuerFromCardNumberPrefix(this.llIIIlllll.getText().toString().replaceAll(" ", ""));
    }

    static String llIIlIlIIl(LabeledEditText labeledEditText, FieldValidationState fieldValidationState) {
        labeledEditText.getClass();
        switch (IlIIllIIII.IlIllIlIIl[fieldValidationState.ordinal()]) {
            case 2:
                return labeledEditText.lIIIIIlIlI.errorInvalidCardNumber;
            case 3:
                return labeledEditText.lIIIIIlIlI.errorInvalidSecurityCode;
            case 4:
                return labeledEditText.lIIIIIlIlI.errorInvalidIban;
            case 5:
                return labeledEditText.lIIIIIlIlI.errorInvalidDate;
            case 6:
                return labeledEditText.lIIIIIlIlI.errorCardExpired;
            case 7:
                return labeledEditText.lIIIIIlIlI.errorRequiredFieldMissing;
            default:
                return null;
        }
    }

    private void setFieldValidator(FieldValidator fieldValidator) {
        this.llIIlIIlll = fieldValidator;
        this.llIIIlllll.addTextChangedListener(fieldValidator);
        IIlIIIllIl iIlIIIllIl = new IIlIIIllIl(this);
        this.IIlIIIllIl = iIlIIIllIl;
        fieldValidator.registerListener(iIlIIIllIl);
    }

    public String getValue() {
        return this.llIIIlllll.getText().toString();
    }

    public void setHint(String str) {
        this.llIIIlllll.setHint(str);
    }

    public void setImeOptions(int i) {
        this.llIIIlllll.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.llIIIlllll.setInputType(i);
    }

    public void setLabel(String str) {
        this.IlIllIlIIl.setText(str);
    }

    public void setStrings(BlinkCardEditStrings blinkCardEditStrings) {
        this.lIIIIIlIlI = blinkCardEditStrings;
    }

    public void setValue(String str) {
        this.llIIIlllll.setText(this.llIIlIIlll.reformatValue(str));
    }

    public void setupValidation(FieldValidation fieldValidation) {
        int i = IlIIllIIII.llIIlIlIIl[fieldValidation.ordinal()];
        if (i == 1) {
            this.llIIIlllll.setFilters(new InputFilter[]{new InputFilter.LengthFilter(23)});
            setFieldValidator(new llIIlIlIIl());
            this.IllIIIIllI.setVisibility(0);
            this.IllIIIIllI.setImageResource(IllllIIlII.llIIlIlIIl(getCardIssuer()));
            this.llIIIlllll.addTextChangedListener(new lIIIIIllll(this));
            return;
        }
        if (i == 2) {
            setFieldValidator(new IllIIIllII());
            this.llIIIlllll.setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
            return;
        }
        if (i == 3) {
            this.llIIIlllll.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
            setFieldValidator(new IlIllIlIIl());
        } else if (i == 4) {
            this.llIIIlllll.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
        } else {
            if (i != 5) {
                return;
            }
            this.llIIIlllll.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(40)});
            setFieldValidator(new llIIIlllll());
        }
    }

    public LabeledEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static void IlIllIlIIl(LabeledEditText labeledEditText) {
        labeledEditText.IlIllIlIIl();
        labeledEditText.IllIIIllII();
        IlllIIlIIl.llIIlIlIIl(labeledEditText.llIIlIlIIl);
        labeledEditText.IIlIIIllIl.onValidationStateUpdate(FieldValidationState.VALID);
    }

    public final boolean llIIIlllll() {
        FieldValidationState fieldValidationStateValidate = this.llIIlIIlll.validate(this.llIIIlllll.getText().toString());
        this.IIlIIIllIl.onValidationStateUpdate(fieldValidationStateValidate);
        return fieldValidationStateValidate == FieldValidationState.VALID;
    }

    public LabeledEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lIIIIIllll = FieldValidationState.VALID;
        this.llIIlIlIIl = context;
        setOrientation(1);
        View.inflate(context, Layouts.IIlIIIllIl, this);
        this.IlIllIlIIl = (TextView) findViewById(R.id.tvLabel);
        this.IllIIIllII = (TextView) findViewById(R.id.tvError);
        AppCompatEditText appCompatEditTextFindViewById = findViewById(R.id.etValue);
        this.llIIIlllll = appCompatEditTextFindViewById;
        this.lIlIIIIlIl = findViewById(R.id.divider);
        this.IllIIIIllI = findViewById(R.id.cardTypeImg);
        this.lllIlIlIIl = lIlllIllII.llIIlIlIIl(context, R.attr.mb_blinkcardEditErrorColor);
        this.IllIIlIIII = lIlllIllII.llIIlIlIIl(context, android.R.attr.colorAccent);
        this.lllIIIlIlI = lIlllIllII.llIIlIlIIl(context, R.attr.mb_blinkcardEditDividerColor);
        this.IlIllIlllI = lIlllIllII.llIIlIlIIl(context, R.attr.mb_blinkcardEditLabelTextColor);
        llIIlIlIIl();
        appCompatEditTextFindViewById.setOnFocusChangeListener(new IllIIIIllI(this));
        setFieldValidator(new lllIIIlIlI());
        appCompatEditTextFindViewById.setOnEditorActionListener(new lIlIIIIlIl(this));
        appCompatEditTextFindViewById.setTextDirection(5);
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            appCompatEditTextFindViewById.setGravity(3);
        } else {
            appCompatEditTextFindViewById.setGravity(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IllIIIllII() {
        if (this.llIIIlllll.hasFocus()) {
            this.IlIllIlIIl.setTextColor(this.IllIIlIIII);
        } else if (this.lIIIIIllll != FieldValidationState.VALID) {
            this.IlIllIlIIl.setTextColor(this.lllIlIlIIl);
        } else {
            this.IlIllIlIIl.setTextColor(this.IlIllIlllI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlIllIlIIl() {
        if (this.llIIIlllll.hasFocus()) {
            this.lIlIIIIlIl.setBackgroundColor(this.IllIIlIIII);
        } else if (this.lIIIIIllll != FieldValidationState.VALID) {
            this.lIlIIIIlIl.setBackgroundColor(this.lllIlIlIIl);
        } else {
            this.lIlIIIIlIl.setBackgroundColor(this.lllIIIlIlI);
        }
    }

    static boolean llIIlIlIIl(LabeledEditText labeledEditText) {
        Context context = labeledEditText.llIIlIlIIl;
        if (context instanceof Activity) {
            return ((Activity) context).isFinishing();
        }
        return false;
    }

    private void llIIlIlIIl() {
        View viewFindViewById = findViewById(R.id.containerValue);
        viewFindViewById.post(new llIIlIIlll(this, viewFindViewById));
    }

    static void llIIlIlIIl(LabeledEditText labeledEditText, Issuer issuer) {
        labeledEditText.IllIIIIllI.setImageResource(IllllIIlII.llIIlIlIIl(issuer));
    }
}
