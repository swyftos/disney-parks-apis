package com.snap.camerakit.internal;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/internal/hi1;", "Landroid/widget/FrameLayout;", "Lcom/snap/camerakit/internal/ge;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", Utils.Str.EMPTY_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/snap/camerakit/internal/cj5", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class hi1 extends FrameLayout implements ge {
    public final et4 a;
    public final EditText b;
    public boolean c;
    public boolean d;
    public no e;
    public final fk1 f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hi1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        vc0.j(context, "context");
    }

    public static final boolean d(hi1 hi1Var, TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        int i3;
        vc0.j(hi1Var, "this$0");
        if (keyEvent == null || keyEvent.getAction() == 0) {
            String string = hi1Var.b.getText().toString();
            int selectionStart = hi1Var.b.getSelectionStart();
            int selectionEnd = hi1Var.b.getSelectionEnd();
            if (hi1Var.c) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = string.substring(0, selectionStart);
                vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('\n');
                String strSubstring2 = string.substring(selectionEnd);
                vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                string = sb.toString();
                int i4 = selectionStart + 1;
                hi1Var.d = false;
                hi1Var.b.setText(string);
                hi1Var.b(i4, i4);
                hi1Var.d = true;
                i2 = i4;
                i3 = i2;
            } else {
                i2 = selectionStart;
                i3 = selectionEnd;
            }
            String str = string;
            if (hi1Var.d) {
                boolean z = hi1Var.c;
                no noVar = hi1Var.e;
                if (noVar != null) {
                    noVar.b(new w35(str, i2, i3, true, z));
                }
            }
            if (!hi1Var.c) {
                hi1Var.a();
            }
        }
        return true;
    }

    public final void a() {
        this.d = false;
        Editable text = this.b.getText();
        if (text != null) {
            text.clear();
        }
        this.b.setFocusable(false);
        this.b.setFocusableInTouchMode(false);
        ((InputMethodManager) this.a.getValue()).hideSoftInputFromWindow(this.b.getWindowToken(), 0);
        if (this.b.hasFocus()) {
            this.b.clearFocus();
        }
        no noVar = this.e;
        if (noVar != null) {
            noVar.b(new tt4(false, false));
        }
        setVisibility(8);
    }

    public final void b(int i, int i2) {
        if (i > i2) {
            i2 = i;
        }
        Editable text = this.b.getText();
        int length = text != null ? text.length() : 0;
        if (i < 0 || i2 < 0 || i > length || i2 > length) {
            i = length;
            i2 = i;
        }
        this.b.setSelection(i, i2);
    }

    @Override // com.snap.camerakit.internal.mo2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void accept(h4 h4Var) {
        int i;
        n8 n8Var;
        vc0.j(h4Var, "model");
        fu0.a.a("DefaultTextInputView", "Accept model: " + h4Var, new Object[0]);
        if (!(h4Var instanceof wx5)) {
            if (h4Var instanceof rn5) {
                a();
                return;
            } else {
                if (h4Var instanceof q76) {
                    q76 q76Var = (q76) h4Var;
                    b(q76Var.a, q76Var.b);
                    return;
                }
                return;
            }
        }
        setVisibility(0);
        this.d = false;
        wx5 wx5Var = (wx5) h4Var;
        this.b.setText(wx5Var.a);
        EditText editText = this.b;
        int i2 = 3;
        switch (gd1.b[wx5Var.e.ordinal()]) {
            case 1:
                i = 6;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 5;
                break;
            case 4:
                i = 0;
                break;
            case 5:
                i = 3;
                break;
            case 6:
                i = 4;
                break;
            default:
                throw new vh3();
        }
        editText.setImeOptions(i);
        boolean z = wx5Var.e == zr1.Return && ((n8Var = wx5Var.d) == n8.Text || n8Var == n8.Url);
        this.c = z;
        EditText editText2 = this.b;
        if (z) {
            int i3 = gd1.a[wx5Var.d.ordinal()];
            if (i3 == 1) {
                i2 = 2;
            } else if (i3 != 2) {
                if (i3 == 3) {
                    i2 = 1;
                } else {
                    if (i3 != 4) {
                        throw new vh3();
                    }
                    i2 = 17;
                }
            }
            i2 |= 131072;
        } else {
            int i4 = gd1.a[wx5Var.d.ordinal()];
            if (i4 == 1) {
                i2 = 2;
            } else if (i4 != 2) {
                if (i4 == 3) {
                    i2 = 1;
                } else {
                    if (i4 != 4) {
                        throw new vh3();
                    }
                    i2 = 17;
                }
            }
        }
        editText2.setInputType(i2);
        this.b.setMaxLines(2);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.d = true;
        this.b.requestFocus();
        ((InputMethodManager) this.a.getValue()).showSoftInput(this.b, 0);
        no noVar = this.e;
        if (noVar != null) {
            noVar.b(new tt4(true, wx5Var.f));
        }
        setAlpha(wx5Var.f ? 1.0f : 0.0f);
        EditText editText3 = this.b;
        ViewGroup.LayoutParams layoutParams = editText3.getLayoutParams();
        if (wx5Var.f) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        editText3.setLayoutParams(layoutParams);
        b(wx5Var.b, wx5Var.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        vc0.j(keyEvent, "event");
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
            a();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        vc0.j(keyEvent, "event");
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
            a();
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        no noVar;
        super.onWindowVisibilityChanged(i);
        if (getVisibility() != 0 || i == 0 || (noVar = this.e) == null) {
            return;
        }
        noVar.b(new tt4(false, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vc0.j(context, "context");
        this.a = new et4(new kt0(this));
        this.c = true;
        this.f = new ez(this).t0();
        View.inflate(context, dk0.n.j, this);
        View viewFindViewById = findViewById(dk0.m.h);
        vc0.i(viewFindViewById, "findViewById(R.id.camera…t_lenses_text_input_view)");
        EditText editText = (EditText) viewFindViewById;
        this.b = editText;
        editText.setHorizontallyScrolling(false);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.snap.camerakit.internal.f31
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return hi1.d(this.a, textView, i2, keyEvent);
            }
        });
        editText.addTextChangedListener(new zi0(this));
    }
}
