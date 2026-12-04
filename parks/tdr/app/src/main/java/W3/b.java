package W3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.disney.id.android.R$id;
import com.disney.id.android.R$layout;

/* JADX INFO: compiled from: OneidBrowserPromptBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements p003a2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f4728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f4729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Button f4730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f4731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Space f4732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f4733f;

    private b(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, Space space, TextView textView) {
        this.f4728a = linearLayout;
        this.f4729b = linearLayout2;
        this.f4730c = button;
        this.f4731d = button2;
        this.f4732e = space;
        this.f4733f = textView;
    }

    public static b a(View view) {
        int i5 = R$id.buttonPanel;
        LinearLayout linearLayout = (LinearLayout) p003a2.b.a(view, i5);
        if (linearLayout != null) {
            i5 = R$id.cancel_button;
            Button button = (Button) p003a2.b.a(view, i5);
            if (button != null) {
                i5 = R$id.ok_button;
                Button button2 = (Button) p003a2.b.a(view, i5);
                if (button2 != null) {
                    i5 = R$id.spacer;
                    Space space = (Space) p003a2.b.a(view, i5);
                    if (space != null) {
                        i5 = R$id.target;
                        TextView textView = (TextView) p003a2.b.a(view, i5);
                        if (textView != null) {
                            return new b((LinearLayout) view, linearLayout, button, button2, space, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i5)));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z4) {
        View viewInflate = layoutInflater.inflate(R$layout.oneid_browser_prompt, viewGroup, false);
        if (z4) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public LinearLayout b() {
        return this.f4728a;
    }
}
