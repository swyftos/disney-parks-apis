package YU;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Observable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class Fh extends Observable implements TextWatcher {
    private boolean XfiiAO;
    private final Context endhjJ;
    private final int xwmaXv;
    private int XHDbdq = 0;
    private boolean euZTUF = false;

    /* JADX INFO: Incorrect field signature: Llong; */
    private boolean vVNbZU = false;

    Fh(Context context, int i, boolean z) {
        this.endhjJ = context;
        this.xwmaXv = i;
        this.XfiiAO = z;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        ClipData primaryClip;
        try {
            this.euZTUF = false;
            this.vVNbZU = false;
            String string = "";
            if (i3 > 0 && i >= 0) {
                try {
                    if (i < charSequence.length()) {
                        string = charSequence.subSequence(i, Math.min(i + i3, charSequence.length())).toString();
                    }
                } catch (Exception unused) {
                }
            }
            int i5 = 1;
            if (i3 > 1) {
                ClipboardManager clipboardManager = (ClipboardManager) this.endhjJ.getSystemService(CircleProgressBar.zw("ziv\u007fOFMYF"));
                CharSequence text = (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0).getText();
                if (text == null || !string.equals(text.toString())) {
                    this.vVNbZU = true;
                } else {
                    this.euZTUF = true;
                }
                i4 = -1;
            } else if (i3 == 1 && " ".equals(string)) {
                i4 = 3;
            } else if (i2 >= 1) {
                i4 = 4;
            } else {
                i4 = (i3 == 1 && string.length() > 0 && Character.isUpperCase(string.charAt(0))) ? 5 : 0;
            }
            if (!this.euZTUF) {
                i5 = i4;
            }
            if (this.vVNbZU) {
                i5 = 2;
            }
            int i6 = this.XfiiAO ? 0 : i5;
            setChanged();
            notifyObservers(new AU(SystemClock.uptimeMillis(), "2", this.xwmaXv, i6));
            this.XHDbdq = charSequence.length();
        } catch (Exception unused2) {
        }
    }
}
