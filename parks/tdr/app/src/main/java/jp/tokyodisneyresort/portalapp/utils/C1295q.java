package jp.tokyodisneyresort.portalapp.utils;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Diff.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u000eB7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/q;", "T", "I", "", "", "old", "new", "Lkotlin/Function1;", "identifier", "<init>", "(Ljava/util/List;Ljava/util/List;LKa/l;)V", "Landroidx/recyclerview/widget/h$e;", "d", "()Landroidx/recyclerview/widget/h$e;", "a", "Ljava/util/List;", "b", "c", "LKa/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1295q<T, I> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<T> old;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<T> new;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Ka.l<T, I> identifier;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.q$a */
    /* JADX INFO: compiled from: Diff.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/q$a;", "Landroidx/recyclerview/widget/h$b;", "<init>", "(Ljp/tokyodisneyresort/portalapp/utils/q;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "areContentsTheSame", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a extends androidx.recyclerview.widget.h.b {
        public a() {
        }

        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return C1346t.a(((C1295q) C1295q.this).old.get(oldItemPosition), ((C1295q) C1295q.this).new.get(newItemPosition));
        }

        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            return C1346t.a(((C1295q) C1295q.this).identifier.invoke(((C1295q) C1295q.this).old.get(oldItemPosition)), ((C1295q) C1295q.this).identifier.invoke(((C1295q) C1295q.this).new.get(newItemPosition)));
        }

        public int getNewListSize() {
            return ((C1295q) C1295q.this).new.size();
        }

        public int getOldListSize() {
            return ((C1295q) C1295q.this).old.size();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1295q(List<? extends T> old, List<? extends T> list, Ka.l<? super T, ? extends I> identifier) {
        C1346t.f(old, "old");
        C1346t.f(list, "new");
        C1346t.f(identifier, "identifier");
        this.old = old;
        this.new = list;
        this.identifier = identifier;
    }

    public final androidx.recyclerview.widget.h.e d() {
        androidx.recyclerview.widget.h.e eVarB = androidx.recyclerview.widget.h.b(new a());
        C1346t.e(eVarB, "calculateDiff(...)");
        return eVarB;
    }
}
