package kq0;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import java.util.Observable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class s0 extends Observable implements TextWatcher {
    public static char[] h;
    private final int a;
    private final OfO b;
    private boolean c;
    private int d = 0;
    private boolean e = false;

    /* JADX INFO: Incorrect field signature: Lint; */
    private boolean f = false;
    private final SSK g;

    s0(Context context, int i, String str, boolean z) {
        this.b = context;
        this.a = i;
        this.g = str;
        this.c = z;
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String b(String str) {
        if (h == null) {
            h = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 90) % 63;
                h[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ h[i3])));
        }
        return new String(cArr);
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
            this.e = false;
            this.f = false;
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
                ClipboardManager clipboardManager = (ClipboardManager) this.b.getSystemService(b("Bqq\u007fWm@QN"));
                CharSequence text = (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0).getText();
                if (text == null || !string.equals(text.toString())) {
                    this.f = true;
                } else {
                    this.e = true;
                }
                i4 = -1;
            } else if (i3 == 1 && OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE.equals(string)) {
                i4 = 3;
            } else if (i2 >= 1) {
                i4 = 4;
            } else {
                i4 = (i3 == 1 && string.length() > 0 && Character.isUpperCase(string.charAt(0))) ? 5 : 0;
            }
            if (!this.e) {
                i5 = i4;
            }
            if (this.f) {
                i5 = 2;
            }
            int i6 = this.c ? 0 : i5;
            setChanged();
            notifyObservers(new i(SystemClock.uptimeMillis(), "2", this.a, this.g, i6));
            this.d = charSequence.length();
        } catch (Exception unused2) {
        }
    }
}
