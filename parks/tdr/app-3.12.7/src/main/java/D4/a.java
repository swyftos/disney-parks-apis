package D4;

import D4.b;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.C2620z;
import java.util.LinkedList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class a<T extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f1498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f1499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList f1500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f1501d = new d(this);

    public static void k(FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailabilityM = GoogleApiAvailability.m();
        Context context = frameLayout.getContext();
        int iG = googleApiAvailabilityM.g(context);
        String strC = C2620z.c(context, iG);
        String strB = C2620z.b(context, iG);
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

    private final void p(int i10) {
        while (!this.f1500c.isEmpty() && ((i) this.f1500c.getLast()).a() >= i10) {
            this.f1500c.removeLast();
        }
    }

    private final void q(Bundle bundle, i iVar) {
        b bVar = this.f1498a;
        if (bVar != null) {
            iVar.b(bVar);
            return;
        }
        if (this.f1500c == null) {
            this.f1500c = new LinkedList();
        }
        this.f1500c.add(iVar);
        if (bundle != null) {
            Bundle bundle2 = this.f1499b;
            if (bundle2 == null) {
                this.f1499b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f1501d);
    }

    protected abstract void a(c<T> cVar);

    public T b() {
        return (T) this.f1498a;
    }

    public void c(Bundle bundle) {
        q(bundle, new e(this, bundle));
    }

    public void d() {
        b bVar = this.f1498a;
        if (bVar != null) {
            bVar.r();
        } else {
            p(1);
        }
    }

    public void e() {
        b bVar = this.f1498a;
        if (bVar != null) {
            bVar.onLowMemory();
        }
    }

    public void f() {
        b bVar = this.f1498a;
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
        b bVar = this.f1498a;
        if (bVar != null) {
            bVar.M(bundle);
            return;
        }
        Bundle bundle2 = this.f1499b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void i() {
        q(null, new g(this));
    }

    public void j() {
        b bVar = this.f1498a;
        if (bVar != null) {
            bVar.w();
        } else {
            p(4);
        }
    }
}
