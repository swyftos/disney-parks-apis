package p073x7;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: CustomTicketDetailNoticeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class B3 extends ViewDataBinding {
    public final ImageButton w;
    public final WebView x;

    protected B3(Object obj, View view, int i, ImageButton imageButton, WebView webView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = webView;
    }
}
