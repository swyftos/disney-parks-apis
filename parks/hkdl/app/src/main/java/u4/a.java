package u4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f22195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22196c;

    public a(int i6, j jVar, int i7) {
        this.f22194a = i6;
        this.f22195b = jVar;
        this.f22196c = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f22194a);
        this.f22195b.d0(this.f22196c, bundle);
    }
}
