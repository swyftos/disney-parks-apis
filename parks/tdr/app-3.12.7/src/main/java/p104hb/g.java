package p104hb;

import p143kb.c;
import p143kb.f;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p157lb.AbstractC4457b;
import p157lb.C4459c;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "T", "Llb/b;", "Lkb/c;", "decoder", "", "klassName", "Lhb/a;", "a", "(Llb/b;Lkb/c;Ljava/lang/String;)Lhb/a;", "Lkb/f;", "encoder", "value", "Lhb/j;", "b", "(Llb/b;Lkb/f;Ljava/lang/Object;)Lhb/j;", "kotlinx-serialization-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {
    public static final <T> a<T> a(AbstractC4457b<T> abstractC4457b, c decoder, String str) {
        C4448t.f(abstractC4457b, "<this>");
        C4448t.f(decoder, "decoder");
        a<T> aVarD = abstractC4457b.d(decoder, str);
        if (aVarD != null) {
            return aVarD;
        }
        C4459c.b(str, abstractC4457b.f());
        throw new KotlinNothingValueException();
    }

    public static final <T> j<T> b(AbstractC4457b<T> abstractC4457b, f encoder, T value) {
        C4448t.f(abstractC4457b, "<this>");
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        j<T> jVarE = abstractC4457b.e(encoder, value);
        if (jVarE != null) {
            return jVarE;
        }
        C4459c.a(O.b(value.getClass()), abstractC4457b.f());
        throw new KotlinNothingValueException();
    }
}
