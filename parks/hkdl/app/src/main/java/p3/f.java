package p3;

import android.text.style.TtsSpan;
import g3.VerbatimTtsAnnotation;
import g3.b3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lg3/b3;", "Landroid/text/style/TtsSpan;", "a", "(Lg3/b3;)Landroid/text/style/TtsSpan;", "Lg3/d3;", "b", "(Lg3/d3;)Landroid/text/style/TtsSpan;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final TtsSpan a(b3 b3Var) throws NoWhenBranchMatchedException {
        if (b3Var instanceof VerbatimTtsAnnotation) {
            return b((VerbatimTtsAnnotation) b3Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final TtsSpan b(VerbatimTtsAnnotation verbatimTtsAnnotation) {
        return new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.getVerbatim()).build();
    }
}
