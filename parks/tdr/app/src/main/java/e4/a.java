package E4;

import E4.b;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.C0831z;
import java.util.LinkedList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class a<T extends b> {
    private b a;
    private Bundle b;
    private LinkedList c;
    private final c d = new d(this);

    public static void k(FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailabilityM = GoogleApiAvailability.m();
        Context context = frameLayout.getContext();
        int iG = googleApiAvailabilityM.g(context);
        String strC = C0831z.c(context, iG);
        String strB = C0831z.b(context, iG);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentB = googleApiAvailabilityM.b(context, iG, null);
        if (intentB != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strB);
            linearLayout.addView(button);
            button.setOnClickListener(new f(context, intentB));
        }
    }

    private final void p(int i) {
        while (!this.c.isEmpty() && ((i) this.c.getLast()).a() >= i) {
            this.c.removeLast();
        }
    }

    private final void q(Bundle bundle, i iVar) {
        b bVar = this.a;
        if (bVar != null) {
            iVar.b(bVar);
            return;
        }
        if (this.c == null) {
            this.c = new LinkedList();
        }
        this.c.add(iVar);
        if (bundle != null) {
            Bundle bundle2 = this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.d);
    }

    protected abstract void a(c<T> cVar);

    public T b() {
        return (T) this.a;
    }

    public void c(Bundle bundle) {
        q(bundle, new e(this, bundle));
    }

    public void d() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.r();
        } else {
            p(1);
        }
    }

    public void e() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onLowMemory();
        }
    }

    public void f() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.K();
        } else {
            p(5);
        }
    }

    public void g() {
        q(null, new h(this));
    }

    public void h(Bundle bundle) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.M(bundle);
            return;
        }
        Bundle bundle2 = this.b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void i() {
        q(null, new g(this));
    }

    public void j() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.w();
        } else {
            p(4);
        }
    }
}
