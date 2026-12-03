package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.j;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p038mb.r;

/* JADX INFO: compiled from: JsonStreams.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lmb/b;", "json", "Lnb/o;", "writer", "Lhb/j;", "serializer", "value", "Lza/G;", "a", "(Lmb/b;Lnb/o;Lhb/j;Ljava/lang/Object;)V", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class w {
    public static final <T> void a(AbstractC1415b json, o writer, j<? super T> serializer, T t) {
        C1346t.f(json, "json");
        C1346t.f(writer, "writer");
        C1346t.f(serializer, "serializer");
        new E(writer, json, L.OBJ, new r[L.b().size()]).z(serializer, t);
    }
}
