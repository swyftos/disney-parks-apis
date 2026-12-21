package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$styleable;
import jp.tokyodisneyresort.portalapp.ui.common.OlcTwoButtonRadioGroup;
import p001a0.i;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: OlcTwoButtonRadioGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J)\u0010\u001d\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0010¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010)¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcTwoButtonRadioGroup;", "Landroid/widget/RadioGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "viewId", "", "title", "Landroid/widget/RadioButton;", "f", "(ILjava/lang/String;)Landroid/widget/RadioButton;", "checkedID", "Lza/G;", "setCheckRadioButton", "(I)V", "buttonId", "", "enabled", "g", "(IZ)V", "margin", "setBetweenMargin", "Lkotlin/Function0;", "onLeftChecked", "onRightChecked", "h", "(LKa/a;LKa/a;)V", "d", "()V", "e", "c", "(Z)V", "Landroid/view/LayoutInflater;", "a", "Landroid/view/LayoutInflater;", "inflater", "b", "Landroid/widget/RadioButton;", "leftRadioButton", "rightRadioButton", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcTwoButtonRadioGroup extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater inflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final RadioButton leftRadioButton;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final RadioButton rightRadioButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcTwoButtonRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OlcTwoButtonRadioGroup);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String strB = i.b(typedArrayObtainStyledAttributes, R$styleable.OlcTwoButtonRadioGroup_left_title);
        String strB2 = i.b(typedArrayObtainStyledAttributes, R$styleable.OlcTwoButtonRadioGroup_right_title);
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.OlcTwoButtonRadioGroup_checked, 1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.OlcTwoButtonRadioGroup_between_margin, 0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(0);
        RadioButton radioButtonF = f(1, strB);
        this.leftRadioButton = radioButtonF;
        RadioButton radioButtonF2 = f(2, strB2);
        this.rightRadioButton = radioButtonF2;
        addView(radioButtonF);
        addView(radioButtonF2);
        setCheckRadioButton(i10);
        setBetweenMargin(dimensionPixelSize);
    }

    private final RadioButton f(int viewId, String title) {
        View viewInflate = this.inflater.inflate(R$layout.view_olc_two_radio_button, (ViewGroup) this, false);
        C4448t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setId(viewId);
        radioButton.setText(title);
        return radioButton;
    }

    private final void g(int buttonId, boolean enabled) {
        if (buttonId == 1) {
            this.leftRadioButton.setEnabled(enabled);
        } else {
            this.rightRadioButton.setEnabled(enabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(a aVar, CompoundButton compoundButton, boolean z10) {
        C4448t.f(compoundButton, "<unused var>");
        if (z10) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(a aVar, CompoundButton compoundButton, boolean z10) {
        C4448t.f(compoundButton, "<unused var>");
        if (z10) {
            aVar.invoke();
        }
    }

    private final void setBetweenMargin(int margin) {
        ViewGroup.LayoutParams layoutParams = this.leftRadioButton.getLayoutParams();
        C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.RadioGroup.LayoutParams");
        RadioGroup.LayoutParams layoutParams2 = (RadioGroup.LayoutParams) layoutParams;
        layoutParams2.rightMargin = margin;
        this.leftRadioButton.setLayoutParams(layoutParams2);
    }

    private final void setCheckRadioButton(int checkedID) {
        if (checkedID == 1) {
            this.leftRadioButton.setChecked(true);
        } else {
            this.rightRadioButton.setChecked(true);
        }
    }

    public final void c(boolean enabled) {
        g(1, enabled);
    }

    public final void d() {
        setCheckRadioButton(1);
    }

    public final void e() {
        setCheckRadioButton(2);
    }

    public final void h(final a<G> onLeftChecked, final a<G> onRightChecked) {
        C4448t.f(onLeftChecked, "onLeftChecked");
        C4448t.f(onRightChecked, "onRightChecked");
        this.leftRadioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: K8.b0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                OlcTwoButtonRadioGroup.i(onLeftChecked, compoundButton, z10);
            }
        });
        this.rightRadioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: K8.c0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                OlcTwoButtonRadioGroup.j(onRightChecked, compoundButton, z10);
            }
        });
    }
}
