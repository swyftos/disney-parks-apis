package p022hb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p031kb.c;
import p031kb.f;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.AbstractC1365b;
import p035lb.C1367c;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "T", "Llb/b;", "Lkb/c;", "decoder", "", "klassName", "Lhb/a;", "a", "(Llb/b;Lkb/c;Ljava/lang/String;)Lhb/a;", "Lkb/f;", "encoder", "value", "Lhb/j;", "b", "(Llb/b;Lkb/f;Ljava/lang/Object;)Lhb/j;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g {
    public static final <T> a<T> a(AbstractC1365b<T> abstractC1365b, c decoder, String str) {
        C1346t.f(abstractC1365b, "<this>");
        C1346t.f(decoder, "decoder");
        a<T> aVarD = abstractC1365b.d(decoder, str);
        if (aVarD != null) {
            return aVarD;
        }
        C1367c.b(str, abstractC1365b.f());
        throw new KotlinNothingValueException();
    }

    public static final <T> j<T> b(AbstractC1365b<T> abstractC1365b, f encoder, T value) {
        C1346t.f(abstractC1365b, "<this>");
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        j<T> jVarE = abstractC1365b.e(encoder, value);
        if (jVarE != null) {
            return jVarE;
        }
        C1367c.a(O.b(value.getClass()), abstractC1365b.f());
        throw new KotlinNothingValueException();
    }
}
