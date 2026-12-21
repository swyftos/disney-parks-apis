package V3;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements Z1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f11921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f11922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Button f11923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f11924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Space f11925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f11926f;

    private b(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, Space space, TextView textView) {
        this.f11921a = linearLayout;
        this.f11922b = linearLayout2;
        this.f11923c = button;
        this.f11924d = button2;
        this.f11925e = space;
        this.f11926f = textView;
    }

    public static b a(View view) {
        int i10 = R$id.buttonPanel;
        LinearLayout linearLayout = (LinearLayout) Z1.b.a(view, i10);
        if (linearLayout != null) {
            i10 = R$id.cancel_button;
            Button button = (Button) Z1.b.a(view, i10);
            if (button != null) {
                i10 = R$id.ok_button;
                Button button2 = (Button) Z1.b.a(view, i10);
                if (button2 != null) {
                    i10 = R$id.spacer;
                    Space space = (Space) Z1.b.a(view, i10);
                    if (space != null) {
                        i10 = R$id.target;
                        TextView textView = (TextView) Z1.b.a(view, i10);
                        if (textView != null) {
                            return new b((LinearLayout) view, linearLayout, button, button2, space, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.oneid_browser_prompt, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public LinearLayout b() {
        return this.f11921a;
    }
}
