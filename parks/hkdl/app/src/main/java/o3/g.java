package o3;

import g3.Placeholder;
import g3.TextStyle;
import g3.w;
import g3.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"", "text", "Lg3/z2;", "style", "", "Lg3/e$d;", "Lg3/e$a;", "annotations", "Lg3/e0;", "placeholders", "", "maxLines", "Lr3/v;", "overflow", "Lu3/b;", "constraints", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "Lg3/w;", "b", "(Ljava/lang/String;Lg3/z2;Ljava/util/List;Ljava/util/List;IIJLu3/d;Lk3/l$b;)Lg3/w;", "Lg3/z;", "paragraphIntrinsics", "a", "(Lg3/z;IIJ)Lg3/w;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "AndroidParagraph_androidKt")
public final class g {
    public static final w a(z zVar, int i6, int i7, long j6) {
        Intrinsics.checkNotNull(zVar, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new g3.b((e) zVar, i6, i7, j6, null);
    }

    public static final w b(String str, TextStyle textStyle, List<? extends g3.e.Range<? extends g3.e.a>> list, List<g3.e.Range<Placeholder>> list2, int i6, int i7, long j6, u3.d dVar, k3.l.b bVar) {
        return new g3.b(new e(str, textStyle, list, list2, bVar, dVar), i6, i7, j6, null);
    }
}
