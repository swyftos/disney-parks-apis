package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import p128j9.t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4960h1;
import p337za.G;

/* JADX INFO: compiled from: ClearEditTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR.\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR$\u00101\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lj9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/EditText;", "editText", "Lza/G;", "Y", "(Landroid/widget/EditText;)V", "a0", "()V", "Lt7/h1;", "y", "Lt7/h1;", "binding", "Lkotlin/Function1;", "", "z", "LKa/l;", "getFocusChange", "()LKa/l;", "setFocusChange", "(LKa/l;)V", "focusChange", "", "A", "getAfterTextFixed", "setAfterTextFixed", "afterTextFixed", "B", "getEditorAction", "setEditorAction", "editorAction", "C", "getEditTextStateChanged", "setEditTextStateChanged", "editTextStateChanged", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClearEditTextView extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> afterTextFixed;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, G> editorAction;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4960h1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, G> focusChange;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClearEditTextView.this.setText("");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClearEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(ClearEditTextView clearEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        clearEditTextView.Y(editText);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(ClearEditTextView clearEditTextView, boolean z10) {
        clearEditTextView.focusChange.invoke(Boolean.valueOf(z10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(ClearEditTextView clearEditTextView, String text) {
        C4448t.f(text, "text");
        clearEditTextView.afterTextFixed.invoke(text);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(ClearEditTextView clearEditTextView, int i10) {
        clearEditTextView.editorAction.invoke(Integer.valueOf(i10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(EditText it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(int i10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(boolean z10) {
        return G.f62060a;
    }

    private final void Y(EditText editText) {
        ConstraintLayout container = this.binding.f53454x;
        C4448t.e(container, "container");
        Z(container, editText);
        ImageButton buttonClear = this.binding.f53453w;
        C4448t.e(buttonClear, "buttonClear");
        buttonClear.setVisibility(editText.hasFocus() && getText().length() > 0 ? 0 : 8);
        this.editTextStateChanged.invoke(editText);
    }

    public void Z(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    public final void a0() {
        this.binding.f53455y.setSelection(getText().length());
    }

    public void b0(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    @Override // p128j9.t
    public void c(EditText editText, AttributeSet attributeSet, l<? super EditText, G> lVar, l<? super Boolean, G> lVar2, l<? super String, G> lVar3, l<? super Integer, G> lVar4) {
        t.a.g(this, editText, attributeSet, lVar, lVar2, lVar3, lVar4);
    }

    @Override // p128j9.t
    public void d(EditText editText, AttributeSet attributeSet) {
        t.a.p(this, editText, attributeSet);
    }

    public final l<String, G> getAfterTextFixed() {
        return this.afterTextFixed;
    }

    public final l<EditText, G> getEditTextStateChanged() {
        return this.editTextStateChanged;
    }

    public final l<Integer, G> getEditorAction() {
        return this.editorAction;
    }

    public final l<Boolean, G> getFocusChange() {
        return this.focusChange;
    }

    public final String getText() {
        return this.binding.f53455y.getText().toString();
    }

    public final void setAfterTextFixed(l<? super String, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.afterTextFixed = lVar;
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setEditorAction(l<? super Integer, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.editorAction = lVar;
    }

    public final void setFocusChange(l<? super Boolean, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.focusChange = lVar;
    }

    public final void setText(String value) {
        C4448t.f(value, "value");
        this.binding.f53455y.setText(value);
    }

    public /* synthetic */ ClearEditTextView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearEditTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.focusChange = new l() { // from class: K8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.X(((Boolean) obj).booleanValue());
            }
        };
        this.afterTextFixed = new l() { // from class: K8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.T((String) obj);
            }
        };
        this.editorAction = new l() { // from class: K8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.W(((Integer) obj).intValue());
            }
        };
        this.editTextStateChanged = new l() { // from class: K8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.V((EditText) obj);
            }
        };
        AbstractC4960h1 abstractC4960h1 = (AbstractC4960h1) f.e(LayoutInflater.from(context), R$layout.custom_clear_edit_text, this, true);
        this.binding = abstractC4960h1;
        ImageButton buttonClear = abstractC4960h1.f53453w;
        C4448t.e(buttonClear, "buttonClear");
        buttonClear.setOnClickListener(new a());
        EditText editText = abstractC4960h1.f53455y;
        C4448t.e(editText, "editText");
        c(editText, attributeSet, new l() { // from class: K8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.P(this.f5009a, (EditText) obj);
            }
        }, new l() { // from class: K8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.Q(this.f5015a, ((Boolean) obj).booleanValue());
            }
        }, new l() { // from class: K8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.R(this.f5030a, (String) obj);
            }
        }, new l() { // from class: K8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.S(this.f5031a, ((Integer) obj).intValue());
            }
        });
    }
}
