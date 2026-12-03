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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p029k9.t;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.j1;

/* JADX INFO: compiled from: ClearEditTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR.\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR.\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR$\u00101\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lk9/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/EditText;", "editText", "Lza/G;", "W", "(Landroid/widget/EditText;)V", "Y", "()V", "Lx7/j1;", "y", "Lx7/j1;", "binding", "Lkotlin/Function1;", "", "z", "LKa/l;", "getFocusChange", "()LKa/l;", "setFocusChange", "(LKa/l;)V", "focusChange", "", "A", "getAfterTextFixed", "setAfterTextFixed", "afterTextFixed", "B", "getEditorAction", "setEditorAction", "editorAction", "C", "getEditTextStateChanged", "setEditTextStateChanged", "editTextStateChanged", "value", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ClearEditTextView extends ConstraintLayout implements t {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private l<? super String, G> afterTextFixed;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private l<? super Integer, G> editorAction;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private l<? super EditText, G> editTextStateChanged;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final j1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super Boolean, G> focusChange;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(ClearEditTextView clearEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        clearEditTextView.W(editText);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(ClearEditTextView clearEditTextView, boolean z) {
        clearEditTextView.focusChange.invoke(Boolean.valueOf(z));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(ClearEditTextView clearEditTextView, String text) {
        C1346t.f(text, "text");
        clearEditTextView.afterTextFixed.invoke(text);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(ClearEditTextView clearEditTextView, int i) {
        clearEditTextView.editorAction.invoke(Integer.valueOf(i));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(EditText it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G U(int i) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(boolean z) {
        return G.a;
    }

    private final void W(EditText editText) {
        ConstraintLayout container = this.binding.x;
        C1346t.e(container, "container");
        X(container, editText);
        ImageButton buttonClear = this.binding.w;
        C1346t.e(buttonClear, "buttonClear");
        buttonClear.setVisibility(editText.hasFocus() && getText().length() > 0 ? 0 : 8);
        this.editTextStateChanged.invoke(editText);
    }

    public void X(View view, EditText editText) {
        t.a.o(this, view, editText);
    }

    public final void Y() {
        this.binding.y.setSelection(getText().length());
    }

    public void Z(TextView textView, EditText editText) {
        t.a.q(this, textView, editText);
    }

    @Override // p029k9.t
    public void c(EditText editText, AttributeSet attributeSet, l<? super EditText, G> lVar, l<? super Boolean, G> lVar2, l<? super String, G> lVar3, l<? super Integer, G> lVar4) {
        t.a.g(this, editText, attributeSet, lVar, lVar2, lVar3, lVar4);
    }

    @Override // p029k9.t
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
        return this.binding.y.getText().toString();
    }

    public final void setAfterTextFixed(l<? super String, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.afterTextFixed = lVar;
    }

    public final void setEditTextStateChanged(l<? super EditText, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editTextStateChanged = lVar;
    }

    public final void setEditorAction(l<? super Integer, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.editorAction = lVar;
    }

    public final void setFocusChange(l<? super Boolean, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.focusChange = lVar;
    }

    public final void setText(String value) {
        C1346t.f(value, "value");
        this.binding.y.setText(value);
    }

    public /* synthetic */ ClearEditTextView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ClearEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.focusChange = new l() { // from class: L8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.V(((Boolean) obj).booleanValue());
            }
        };
        this.afterTextFixed = new l() { // from class: L8.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.S((String) obj);
            }
        };
        this.editorAction = new l() { // from class: L8.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.U(((Integer) obj).intValue());
            }
        };
        this.editTextStateChanged = new l() { // from class: L8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.T((EditText) obj);
            }
        };
        j1 j1VarE = f.e(LayoutInflater.from(context), R.layout.custom_clear_edit_text, this, true);
        this.binding = j1VarE;
        ImageButton buttonClear = j1VarE.w;
        C1346t.e(buttonClear, "buttonClear");
        buttonClear.setOnClickListener(new a());
        EditText editText = j1VarE.y;
        C1346t.e(editText, "editText");
        c(editText, attributeSet, new l() { // from class: L8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.O(this.a, (EditText) obj);
            }
        }, new l() { // from class: L8.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.P(this.a, ((Boolean) obj).booleanValue());
            }
        }, new l() { // from class: L8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.Q(this.a, (String) obj);
            }
        }, new l() { // from class: L8.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ClearEditTextView.R(this.a, ((Integer) obj).intValue());
            }
        });
    }
}
