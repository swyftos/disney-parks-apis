package g3;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001au\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b0\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u0010*\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"", "text", "Lg3/z2;", "style", "Lu3/b;", "constraints", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "", "Lg3/e$d;", "Lg3/j2;", "spanStyles", "Lg3/e0;", "placeholders", "", "maxLines", "Lr3/v;", "overflow", "Lg3/w;", "a", "(Ljava/lang/String;Lg3/z2;JLu3/d;Lk3/l$b;Ljava/util/List;Ljava/util/List;II)Lg3/w;", "Lg3/z;", "paragraphIntrinsics", "c", "(Lg3/z;JII)Lg3/w;", "", "d", "(F)I", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b0 {
    public static final w a(String str, TextStyle textStyle, long j6, u3.d dVar, k3.l.b bVar, List<e.Range<SpanStyle>> list, List<e.Range<Placeholder>> list2, int i6, int i7) {
        return o3.g.b(str, textStyle, list, list2, i6, i7, j6, dVar, bVar);
    }

    public static final w c(z zVar, long j6, int i6, int i7) {
        return o3.g.a(zVar, i6, i7, j6);
    }

    public static final int d(float f6) {
        return (int) Math.ceil(f6);
    }
}
