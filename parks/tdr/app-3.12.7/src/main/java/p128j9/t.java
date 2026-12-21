package p128j9;

import Ka.l;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$styleable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.f1;
import p337za.G;

/* JADX INFO: compiled from: OlcEditTextInterface.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001Js\u0010\u000e\u001a\u00020\u0006*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u0006*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lj9/t;", "", "Landroid/widget/EditText;", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/Function1;", "Lza/G;", "onChangeEditTextState", "", "onFocusChange", "", "onAfterTextFixed", "", "onEditorAction", "c", "(Landroid/widget/EditText;Landroid/util/AttributeSet;LKa/l;LKa/l;LKa/l;LKa/l;)V", "d", "(Landroid/widget/EditText;Landroid/util/AttributeSet;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t {
    void c(EditText editText, AttributeSet attributeSet, l<? super EditText, G> lVar, l<? super Boolean, G> lVar2, l<? super String, G> lVar3, l<? super Integer, G> lVar4);

    void d(EditText editText, AttributeSet attributeSet);

    /* JADX INFO: compiled from: OlcEditTextInterface.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void g(t tVar, final EditText receiver, AttributeSet attributeSet, final l<? super EditText, G> onChangeEditTextState, final l<? super Boolean, G> onFocusChange, l<? super String, G> onAfterTextFixed, final l<? super Integer, G> onEditorAction) {
            C4448t.f(receiver, "$receiver");
            C4448t.f(onChangeEditTextState, "onChangeEditTextState");
            C4448t.f(onFocusChange, "onFocusChange");
            C4448t.f(onAfterTextFixed, "onAfterTextFixed");
            C4448t.f(onEditorAction, "onEditorAction");
            tVar.d(receiver, attributeSet);
            receiver.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: j9.n
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    t.a.l(onChangeEditTextState, receiver, onFocusChange, view, z10);
                }
            });
            receiver.addTextChangedListener(new C0351a(onChangeEditTextState, receiver));
            receiver.addTextChangedListener(new b(onAfterTextFixed));
            receiver.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: j9.o
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                    return t.a.n(onEditorAction, textView, i10, keyEvent);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void h(t tVar, EditText editText, AttributeSet attributeSet, l lVar, l lVar2, l lVar3, l lVar4, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i10 & 4) != 0) {
                lVar2 = new l() { // from class: j9.p
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return t.a.i(((Boolean) obj2).booleanValue());
                    }
                };
            }
            l lVar5 = lVar2;
            if ((i10 & 8) != 0) {
                lVar3 = new l() { // from class: j9.q
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return t.a.j((String) obj2);
                    }
                };
            }
            l lVar6 = lVar3;
            if ((i10 & 16) != 0) {
                lVar4 = new l() { // from class: j9.r
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return t.a.k(((Integer) obj2).intValue());
                    }
                };
            }
            tVar.c(editText, attributeSet, lVar, lVar5, lVar6, lVar4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G i(boolean z10) {
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G j(String it) {
            C4448t.f(it, "it");
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G k(int i10) {
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void l(l lVar, final EditText editText, l lVar2, View view, boolean z10) {
            lVar.invoke(editText);
            if (z10) {
                editText.post(new Runnable() { // from class: j9.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a.m(editText);
                    }
                });
            }
            lVar2.invoke(Boolean.valueOf(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void m(EditText editText) {
            editText.setSelection(editText.getText().length());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(l lVar, TextView textView, int i10, KeyEvent keyEvent) {
            lVar.invoke(Integer.valueOf(i10));
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0023  */
        public static void o(t tVar, View receiver, EditText editText) {
            int i10;
            C4448t.f(receiver, "$receiver");
            C4448t.f(editText, "editText");
            if (editText.hasFocus()) {
                i10 = R$drawable.background_edit_text_usually;
            } else {
                Editable text = editText.getText();
                C4448t.e(text, "getText(...)");
                if (text.length() > 0) {
                    i10 = R$drawable.background_edit_text_usually;
                } else {
                    i10 = R$drawable.background_edit_text_inactive;
                }
            }
            receiver.setBackgroundResource(i10);
        }

        public static void p(t tVar, EditText receiver, AttributeSet attributeSet) {
            C4448t.f(receiver, "$receiver");
            TypedArray typedArrayObtainStyledAttributes = receiver.getContext().obtainStyledAttributes(attributeSet, R$styleable.OlcEditTextInterface);
            C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            receiver.setHint(typedArrayObtainStyledAttributes.getString(R$styleable.OlcEditTextInterface_android_hint));
            receiver.setInputType(typedArrayObtainStyledAttributes.getInt(R$styleable.OlcEditTextInterface_android_inputType, 0));
            int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.OlcEditTextInterface_android_maxLength, -1);
            if (i10 > -1) {
                receiver.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i10)});
            }
            receiver.setImeOptions(typedArrayObtainStyledAttributes.getInt(R$styleable.OlcEditTextInterface_android_imeOptions, 5));
            receiver.setCompoundDrawablesWithIntrinsicBounds(typedArrayObtainStyledAttributes.getDrawable(R$styleable.OlcEditTextInterface_android_drawableStart), (Drawable) null, (Drawable) null, (Drawable) null);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0023  */
        public static void q(t tVar, TextView receiver, EditText editText) {
            int i10;
            C4448t.f(receiver, "$receiver");
            C4448t.f(editText, "editText");
            if (editText.hasFocus()) {
                i10 = R$color.f37726b4;
            } else {
                Editable text = editText.getText();
                C4448t.e(text, "getText(...)");
                if (text.length() > 0) {
                    i10 = R$color.f37726b4;
                } else {
                    i10 = R$color.f37729g3;
                }
            }
            f1.d(receiver, i10);
        }

        /* JADX INFO: renamed from: j9.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"j9/t$a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lza/G;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0351a implements TextWatcher {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f37630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ EditText f37631b;

            public C0351a(l lVar, EditText editText) {
                this.f37630a = lVar;
                this.f37631b = editText;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                String.valueOf(s10);
                this.f37630a.invoke(this.f37631b);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s10, int start, int before, int count) {
            }
        }

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"j9/t$a$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Lza/G;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "", "a", "Ljava/lang/String;", "getFixedText", "()Ljava/lang/String;", "setFixedText", "(Ljava/lang/String;)V", "fixedText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements TextWatcher {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private String fixedText = "";

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f37633b;

            public b(l lVar) {
                this.f37633b = lVar;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                if (s10 != null) {
                    int length = s10.length();
                    String string = s10.toString();
                    if (C4448t.a(this.fixedText, string)) {
                        return;
                    }
                    for (Object obj : s10.getSpans(0, length, Object.class)) {
                        if (obj instanceof UnderlineSpan) {
                            return;
                        }
                    }
                    this.fixedText = string;
                    this.f37633b.invoke(string);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s10, int start, int before, int count) {
            }
        }
    }
}
