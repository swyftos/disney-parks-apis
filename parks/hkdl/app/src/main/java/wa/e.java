package wa;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lwa/e;", "Lwa/l;", "", "<init>", "()V", "Lwa/f;", "encoder", "value", "", "b", "(Lwa/f;D)V", "Lwa/d;", "decoder", "a", "(Lwa/d;)Ljava/lang/Double;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e implements l<Double> {
    public static final e a = new e();

    private e() {
    }

    @Override // wa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double decode(d decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Double.valueOf(decoder.decodeDouble());
    }

    public void b(f encoder, double value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeDouble(value);
    }

    @Override // wa.k
    public /* bridge */ /* synthetic */ void encode(f fVar, Object obj) {
        b(fVar, ((Number) obj).doubleValue());
    }
}
