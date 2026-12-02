package jp.tokyodisneyresort.portalapp.ui.main.list;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FacilityRecyclerView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u0016\u0012\b\u0012\u00060\u0011R\u00020\n\u0012\b\u0012\u00060\u0012R\u00020\n0\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "h1", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "getInlineAdapter", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/a;", "inlineAdapter", "Lqa/d;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$e;", "Ljp/tokyodisneyresort/portalapp/ui/main/list/a$i;", "i1", "Lqa/d;", "getDecor", "()Lqa/d;", "decor", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FacilityRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private final C1133a inlineAdapter;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private final p049qa.d<C1133a.e, C1133a.i> decor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacilityRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    public final p049qa.d<C1133a.e, C1133a.i> getDecor() {
        return this.decor;
    }

    public final C1133a getInlineAdapter() {
        return this.inlineAdapter;
    }

    public /* synthetic */ FacilityRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        setHasFixedSize(true);
        C1133a c1133a = new C1133a(context);
        this.inlineAdapter = c1133a;
        setAdapter(c1133a);
        p049qa.d<C1133a.e, C1133a.i> dVar = new p049qa.d<>(c1133a, false);
        this.decor = dVar;
        n(dVar);
    }
}
