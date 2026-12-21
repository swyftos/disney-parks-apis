package p172n0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f48671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48672c;

    public a(int i10, h hVar, int i11) {
        this.f48670a = i10;
        this.f48671b = hVar;
        this.f48672c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f48670a);
        this.f48671b.V(this.f48672c, bundle);
    }
}
