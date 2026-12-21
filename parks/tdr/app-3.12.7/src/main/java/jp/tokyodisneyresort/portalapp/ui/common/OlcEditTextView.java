package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.C2258l;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import p128j9.t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: OlcEditTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019R$\u0010-\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcEditTextView;", "Landroidx/appcompat/widget/l;", "Lj9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/EditText;", "editText", "Lza/G;", "w", "(Landroid/widget/EditText;)V", "y", "()V", "Lkotlin/Function1;", "", "g", "LKa/l;", "getFocusChange", "()LKa/l;", "setFocusChange", "(LKa/l;)V", "focusChange", "", "h", "getAfterTextFixed", "setAfterTextFixed", "afterTextFixed", "i", "getEditorAction", "setEditorAction", "editorAction", "j", "getEditTextStateChanged", "setEditTextStateChanged", "editTextStateChanged", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcEditTextView extends C2258l implements t {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, G> focusChange;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private l<? super String, G> afterTextFixed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, G> editorAction;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(OlcEditTextView olcEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        olcEditTextView.w(editText);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(OlcEditTextView olcEditTextView, boolean z10) {
        olcEditTextView.focusChange.invoke(Boolean.valueOf(z10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(OlcEditTextView olcEditTextView, String text) {
        C4448t.f(text, "text");
        olcEditTextView.afterTextFixed.invoke(text);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r(OlcEditTextView olcEditTextView, int i10) {
        olcEditTextView.editorAction.invoke(Integer.valueOf(i10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(EditText it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(int i10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(boolean z10) {
        return G.f62060a;
    }

    private final void w(EditText editText) {
        x(this, editText);
        this.editTextStateChanged.invoke(editText);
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

    @Override // androidx.appcompat.widget.C2258l, android.widget.EditText, android.widget.TextView
    public final String getText() {
        return String.valueOf(getText());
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
        setText((CharSequence) value);
    }

    public void x(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    public final void y() {
        setSelection(getText().length());
    }

    public void z(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    public /* synthetic */ OlcEditTextView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R.attr.editTextStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcEditTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.focusChange = new l() { // from class: K8.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.v(((Boolean) obj).booleanValue());
            }
        };
        this.afterTextFixed = new l() { // from class: K8.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.s((String) obj);
            }
        };
        this.editorAction = new l() { // from class: K8.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.u(((Integer) obj).intValue());
            }
        };
        this.editTextStateChanged = new l() { // from class: K8.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.t((EditText) obj);
            }
        };
        c(this, attributeSet, new l() { // from class: K8.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.o(this.f4927a, (EditText) obj);
            }
        }, new l() { // from class: K8.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.p(this.f4928a, ((Boolean) obj).booleanValue());
            }
        }, new l() { // from class: K8.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.q(this.f4929a, (String) obj);
            }
        }, new l() { // from class: K8.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.r(this.f4930a, ((Integer) obj).intValue());
            }
        });
    }
}
