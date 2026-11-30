package y4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f22204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22205c;

    public a(int i6, j jVar, int i7) {
        this.f22203a = i6;
        this.f22204b = jVar;
        this.f22205c = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f22203a);
        this.f22204b.f0(this.f22205c, bundle);
    }
}
