package jp.tokyodisneyresort.portalapp.ui.common;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.l;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.t;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: OlcEditTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019R$\u0010-\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcEditTextView;", "Landroidx/appcompat/widget/l;", "Lk9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/EditText;", "editText", "Lza/G;", "w", "(Landroid/widget/EditText;)V", "y", "()V", "Lkotlin/Function1;", "", "g", "LKa/l;", "getFocusChange", "()LKa/l;", "setFocusChange", "(LKa/l;)V", "focusChange", "", "h", "getAfterTextFixed", "setAfterTextFixed", "afterTextFixed", "i", "getEditorAction", "setEditorAction", "editorAction", "j", "getEditTextStateChanged", "setEditTextStateChanged", "editTextStateChanged", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OlcEditTextView extends l implements t {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Ka.l<? super Boolean, G> focusChange;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<? super String, G> afterTextFixed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.l<? super Integer, G> editorAction;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Ka.l<? super EditText, G> editTextStateChanged;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(OlcEditTextView olcEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        olcEditTextView.w(editText);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p(OlcEditTextView olcEditTextView, boolean z) {
        olcEditTextView.focusChange.invoke(Boolean.valueOf(z));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(OlcEditTextView olcEditTextView, String text) {
        C1346t.f(text, "text");
        olcEditTextView.afterTextFixed.invoke(text);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r(OlcEditTextView olcEditTextView, int i) {
        olcEditTextView.editorAction.invoke(Integer.valueOf(i));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t(EditText it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(int i) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(boolean z) {
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w(EditText editText) {
        x(this, editText);
        this.editTextStateChanged.invoke(editText);
    }

    @Override // p029k9.t
    public void c(EditText editText, AttributeSet attributeSet, Ka.l<? super EditText, G> lVar, Ka.l<? super Boolean, G> lVar2, Ka.l<? super String, G> lVar3, Ka.l<? super Integer, G> lVar4) {
        t.a.g(this, editText, attributeSet, lVar, lVar2, lVar3, lVar4);
    }

    @Override // p029k9.t
    public void d(EditText editText, AttributeSet attributeSet) {
        t.a.p(this, editText, attributeSet);
    }

    public final Ka.l<String, G> getAfterTextFixed() {
        return this.afterTextFixed;
    }

    public final Ka.l<EditText, G> getEditTextStateChanged() {
        return this.editTextStateChanged;
    }

    public final Ka.l<Integer, G> getEditorAction() {
        return this.editorAction;
    }

    public final Ka.l<Boolean, G> getFocusChange() {
        return this.focusChange;
    }

    public final String getText() {
        return String.valueOf(getText());
    }

    public final void setAfterTextFixed(Ka.l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.afterTextFixed = lVar;
    }

    public final void setEditTextStateChanged(Ka.l<? super EditText, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setEditorAction(Ka.l<? super Integer, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editorAction = lVar;
    }

    public final void setFocusChange(Ka.l<? super Boolean, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.focusChange = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setText(String value) {
        C1346t.f(value, "value");
        setText((CharSequence) value);
    }

    public void x(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y() {
        setSelection(getText().length());
    }

    public void z(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    public /* synthetic */ OlcEditTextView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.editTextStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OlcEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.focusChange = new Ka.l() { // from class: L8.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.v(((Boolean) obj).booleanValue());
            }
        };
        this.afterTextFixed = new Ka.l() { // from class: L8.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.s((String) obj);
            }
        };
        this.editorAction = new Ka.l() { // from class: L8.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.u(((Integer) obj).intValue());
            }
        };
        this.editTextStateChanged = new Ka.l() { // from class: L8.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.t((EditText) obj);
            }
        };
        c(this, attributeSet, new Ka.l() { // from class: L8.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.o(this.a, (EditText) obj);
            }
        }, new Ka.l() { // from class: L8.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.p(this.a, ((Boolean) obj).booleanValue());
            }
        }, new Ka.l() { // from class: L8.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.q(this.a, (String) obj);
            }
        }, new Ka.l() { // from class: L8.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return OlcEditTextView.r(this.a, ((Integer) obj).intValue());
            }
        });
    }
}
