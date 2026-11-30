package s3;

import android.text.style.TtsSpan;
import j3.VerbatimTtsAnnotation;
import j3.i3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lj3/i3;", "Landroid/text/style/TtsSpan;", "a", "(Lj3/i3;)Landroid/text/style/TtsSpan;", "Lj3/k3;", "b", "(Lj3/k3;)Landroid/text/style/TtsSpan;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final TtsSpan a(@NotNull i3 i3Var) throws NoWhenBranchMatchedException {
        if (i3Var instanceof VerbatimTtsAnnotation) {
            return b((VerbatimTtsAnnotation) i3Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final TtsSpan b(@NotNull VerbatimTtsAnnotation verbatimTtsAnnotation) {
        return new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.getVerbatim()).build();
    }
}
