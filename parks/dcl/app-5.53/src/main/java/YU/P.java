package YU;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.util.Observable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class P extends Observable implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static int ZCh = 7891;
    public static int xWI = 6343;

    private boolean AwNGzz(View view) {
        int i;
        int i2;
        if (!(view instanceof EditText)) {
            return false;
        }
        EditText editText = (EditText) view;
        if ((editText.getInputType() & 129) == 129) {
            return false;
        }
        int inputType = editText.getInputType() & 18;
        if (xWI > 6342) {
            return (inputType == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? false : true;
        }
        if ((ZCh ^ 7891) == 0) {
            while (true) {
                int i3 = xWI;
                int i4 = i3 + 26;
                if (i4 != 47) {
                    if (i4 != 231) {
                        if (i4 != 281) {
                            continue;
                        } else {
                            xWI = ((i3 % 18) ^ 3345) * 87;
                            if (ZCh <= 7890) {
                                do {
                                    int i5 = ZCh;
                                    i2 = i5 + 65;
                                    if (i2 == 38) {
                                        ZCh = (i5 * 49) % 86;
                                        break;
                                    }
                                    if (i2 == 70) {
                                        while (true) {
                                            ZCh = ((ZCh + i5) % 20) ^ 1478;
                                        }
                                    }
                                } while (i2 != 123);
                                ZCh = (ZCh >> 90) % 45;
                            }
                        }
                    }
                    xWI = (xWI >> 2) + i3;
                    if ((ZCh ^ 7891) != 0) {
                        break;
                    }
                } else {
                    while (true) {
                        xWI *= 4816;
                    }
                }
            }
        }
        while (true) {
            i = ZCh;
            int i6 = i + 39;
            if (i6 != 30) {
                if (i6 == 96) {
                    ZCh = (i % 86) * 77;
                } else if (i6 != 137) {
                    if (i6 == 191) {
                        break;
                    }
                }
                ZCh = (ZCh >> 92) >> 120;
            } else {
                ZCh = ((i >> 78) + i) * 79;
            }
        }
        while (true) {
            ZCh = ((ZCh * 12) >> 98) + i;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (AwNGzz(view)) {
            EditText editText = (EditText) view;
            String strTrim = editText.getText().toString().trim();
            if (!strTrim.isEmpty()) {
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                for (char c : strTrim.toCharArray()) {
                    if (Character.isLetter(c)) {
                        i2++;
                    } else if (Character.isDigit(c)) {
                        i3++;
                    } else if (!Character.isWhitespace(c)) {
                        i++;
                    }
                }
                setChanged();
                notifyObservers(new UO(M.intToChecksum(editText.getId()), strTrim.length(), i, i2, i3));
            }
        }
        if (view2 instanceof EditText) {
            setChanged();
            notifyObservers(new AU(SystemClock.uptimeMillis(), "1", M.intToChecksum(view2.getId()), -1));
        }
        if (view instanceof EditText) {
            setChanged();
            notifyObservers(new AU(SystemClock.uptimeMillis(), "3", M.intToChecksum(view.getId()), -1));
        }
    }
}
