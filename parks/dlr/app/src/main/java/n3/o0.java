package n3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Ln3/o0;", "", "Ln3/m;", "fontFamily", "d", "(Ln3/m;)Ln3/m;", "Ln3/e0;", "fontWeight", "a", "(Ln3/e0;)Ln3/e0;", "Ln3/z;", "fontStyle", "b", "(I)I", "Ln3/a0;", "fontSynthesis", "c", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f20007a;

    /* JADX INFO: renamed from: n3.o0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ln3/o0$a;", "", "<init>", "()V", "Ln3/o0;", "b", "Ln3/o0;", "a", "()Ln3/o0;", "Default", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f20007a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final o0 Default = new C0235a();

        /* JADX INFO: renamed from: n3.o0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n3/o0$a$a", "Ln3/o0;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0235a implements o0 {
            C0235a() {
            }
        }

        private Companion() {
        }

        @NotNull
        public final o0 a() {
            return Default;
        }
    }

    @NotNull
    default FontWeight a(@NotNull FontWeight fontWeight) {
        return fontWeight;
    }

    default int b(int fontStyle) {
        return fontStyle;
    }

    default int c(int fontSynthesis) {
        return fontSynthesis;
    }

    @Nullable
    default m d(@Nullable m fontFamily) {
        return fontFamily;
    }
}
