package jp.tokyodisneyresort.portalapp.ui.main.list;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FacilityRecyclerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u0016\u0012\b\u0012\u00060\u0011R\u00020\n\u0012\b\u0012\u00060\u0012R\u00020\n0\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "h1", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "getInlineAdapter", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "inlineAdapter", "Lpa/d;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;", "i1", "Lpa/d;", "getDecor", "()Lpa/d;", "decor", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilityRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: h1, reason: collision with root package name and from kotlin metadata */
    private final C4224a inlineAdapter;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final p207pa.d<C4224a.e, C4224a.i> decor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacilityRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    public final p207pa.d<C4224a.e, C4224a.i> getDecor() {
        return this.decor;
    }

    public final C4224a getInlineAdapter() {
        return this.inlineAdapter;
    }

    public /* synthetic */ FacilityRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        setHasFixedSize(true);
        C4224a c4224a = new C4224a(context);
        this.inlineAdapter = c4224a;
        setAdapter(c4224a);
        p207pa.d<C4224a.e, C4224a.i> dVar = new p207pa.d<>(c4224a, false);
        this.decor = dVar;
        o(dVar);
    }
}
