package p182nb;

import p104hb.j;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;
import p170mb.r;

/* JADX INFO: compiled from: JsonStreams.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lmb/b;", "json", "Lnb/o;", "writer", "Lhb/j;", "serializer", "value", "Lza/G;", "a", "(Lmb/b;Lnb/o;Lhb/j;Ljava/lang/Object;)V", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w {
    public static final <T> void a(AbstractC4557b json, o writer, j<? super T> serializer, T t10) {
        C4448t.f(json, "json");
        C4448t.f(writer, "writer");
        C4448t.f(serializer, "serializer");
        new E(writer, json, L.OBJ, new r[L.b().size()]).z(serializer, t10);
    }
}
