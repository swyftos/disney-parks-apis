package wa;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lwa/i;", "Lwa/l;", "", "<init>", "()V", "Lwa/f;", "encoder", "value", "", "b", "(Lwa/f;Ljava/lang/String;)V", "Lwa/d;", "decoder", "a", "(Lwa/d;)Ljava/lang/String;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class i implements l<String> {
    public static final i a = new i();

    private i() {
    }

    @Override // wa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String decode(d decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.decodeString();
    }

    @Override // wa.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void encode(f encoder, String value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeString(value);
    }
}
