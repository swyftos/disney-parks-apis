package hq0;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.util.Observable;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class f extends Observable implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static int b = 6170;
    static String c;
    private final String a = f.class.getSimpleName();

    static {
        b(false);
    }

    private boolean a(View view) {
        int i;
        if (!(view instanceof EditText)) {
            return false;
        }
        EditText editText = (EditText) view;
        int inputType = editText.getInputType();
        if ((b ^ 6170) != 0) {
            while (true) {
                int i2 = b;
                int i3 = i2 + 26;
                if (i3 != 54) {
                    if (i3 == 148) {
                        b = (i2 * 58) ^ 4509;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                b = (b ^ 2230) >> 12;
            }
        } else {
            if ((inputType & 129) == 129) {
                return false;
            }
            int inputType2 = editText.getInputType() & 18;
            if ((b ^ 6170) == 0) {
                return (inputType2 == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? false : true;
            }
            do {
                i = b;
            } while (i + 39 != 33);
            while (true) {
                b = (b >> 28) + i;
            }
        }
    }

    public static /* synthetic */ void b(boolean z) {
        if (z) {
            b(false);
        }
        c = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013|V[BM\u001d_SSOg[\u0014Drfd}");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        try {
            if (a(view)) {
                EditText editText = (EditText) view;
                if (editText.getText() == null) {
                    return;
                }
                String strTrim = editText.getText().toString().trim();
                if (!strTrim.isEmpty()) {
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    for (char c2 : strTrim.toCharArray()) {
                        if (Character.isLetter(c2)) {
                            i2++;
                        } else if (Character.isDigit(c2)) {
                            i3++;
                        } else if (!Character.isWhitespace(c2)) {
                            i++;
                        }
                    }
                    setChanged();
                    notifyObservers(new j0(h.e(editText.getId()), h.c(editText), strTrim.length(), i, i2, i3));
                }
            }
            if (view2 instanceof EditText) {
                setChanged();
                notifyObservers(new i(SystemClock.uptimeMillis(), "1", h.e(view2.getId()), h.c((EditText) view2), -1));
            }
            if (view instanceof EditText) {
                setChanged();
                notifyObservers(new i(SystemClock.uptimeMillis(), "3", h.e(view.getId()), h.c((EditText) view), -1));
            }
        } catch (Exception e) {
            a.a.h(this.a, c, new Throwable[]{e});
        }
    }
}
