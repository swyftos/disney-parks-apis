package p182nb;

import p104hb.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.A;
import p170mb.AbstractC4557b;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lmb/b;", "", "discriminator", "Lmb/A;", "element", "Lhb/a;", "deserializer", "a", "(Lmb/b;Ljava/lang/String;Lmb/A;Lhb/a;)Ljava/lang/Object;", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class K {
    public static final <T> T a(AbstractC4557b abstractC4557b, String discriminator, A element, a<? extends T> deserializer) {
        C4448t.f(abstractC4557b, "<this>");
        C4448t.f(discriminator, "discriminator");
        C4448t.f(element, "element");
        C4448t.f(deserializer, "deserializer");
        return (T) new y(abstractC4557b, element, discriminator, deserializer.getDescriptor()).r(deserializer);
    }
}
