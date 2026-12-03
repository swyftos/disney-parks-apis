package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.A;
import p038mb.AbstractC1415b;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lmb/b;", "", "discriminator", "Lmb/A;", "element", "Lhb/a;", "deserializer", "a", "(Lmb/b;Ljava/lang/String;Lmb/A;Lhb/a;)Ljava/lang/Object;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class K {
    public static final <T> T a(AbstractC1415b abstractC1415b, String discriminator, A element, a<? extends T> deserializer) {
        C1346t.f(abstractC1415b, "<this>");
        C1346t.f(discriminator, "discriminator");
        C1346t.f(element, "element");
        C1346t.f(deserializer, "deserializer");
        return (T) new y(abstractC1415b, element, discriminator, deserializer.getDescriptor()).r(deserializer);
    }
}
