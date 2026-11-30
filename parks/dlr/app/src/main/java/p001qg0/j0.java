package p001qg0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l2.d;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lqg0/j0;", "Lqg0/l;", "<init>", "()V", "", "link", "Lqg0/k;", "b", "(Ljava/lang/String;Ln1/m;I)Lqg0/k;", "Ll2/d;", "painter", "Lh2/k;", "a", "(Ll2/d;Ln1/m;I)J", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j0 implements l {
    @Override // p001qg0.l
    public long a(@NotNull d dVar, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(dVar, "painter");
        mVar.s(1955390236);
        if (w.P()) {
            w.Y(1955390236, i, -1, "com.mikepenz.markdown.model.NoOpImageTransformerImpl.intrinsicSize (NoOpImageTransformerImpl.kt:14)");
        }
        long jK = dVar.k();
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return jK;
    }

    @Override // p001qg0.l
    @Nullable
    public ImageData b(@NotNull String str, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(str, "link");
        mVar.s(1643297092);
        if (w.P()) {
            w.Y(1643297092, i, -1, "com.mikepenz.markdown.model.NoOpImageTransformerImpl.transform (NoOpImageTransformerImpl.kt:9)");
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return null;
    }

    @Override // p001qg0.l
    @NotNull
    public PlaceholderConfig c(@NotNull x3.d dVar, long j, long j2) {
        return l.a.b(this, dVar, j, j2);
    }
}
