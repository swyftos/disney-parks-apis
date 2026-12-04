package p071o0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f19077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19078c;

    public a(int i5, h hVar, int i6) {
        this.f19076a = i5;
        this.f19077b = hVar;
        this.f19078c = i6;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f19076a);
        this.f19077b.V(this.f19078c, bundle);
    }
}
