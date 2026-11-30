package b1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p009p0.d3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lb1/g0;", "", "Lb1/s0;", "layout", "Lb1/a0;", "a", "(Lb1/s0;)Lb1/a0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f8058a;

    /* JADX INFO: renamed from: b1.g0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lb1/g0$a;", "", "<init>", "()V", "Lb1/g0;", "b", "Lb1/g0;", "l", "()Lb1/g0;", "None", "c", "getCharacter", "Character", "d", "n", "Word", "e", "m", "Paragraph", "f", "k", "CharacterWithWordAccelerate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f8058a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final g0 None = new g0() { // from class: b1.b0
            @Override // b1.g0
            public final Selection a(s0 s0Var) {
                return g0.Companion.h(s0Var);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final g0 Character = new g0() { // from class: b1.c0
            @Override // b1.g0
            public final Selection a(s0 s0Var) {
                return g0.Companion.f(s0Var);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final g0 Word = new g0() { // from class: b1.d0
            @Override // b1.g0
            public final Selection a(s0 s0Var) {
                return g0.Companion.j(s0Var);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final g0 Paragraph = new g0() { // from class: b1.e0
            @Override // b1.g0
            public final Selection a(s0 s0Var) {
                return g0.Companion.i(s0Var);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final g0 CharacterWithWordAccelerate = new g0() { // from class: b1.f0
            @Override // b1.g0
            public final Selection a(s0 s0Var) {
                return g0.Companion.g(s0Var);
            }
        };

        /* JADX INFO: renamed from: b1.g0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0107a implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0107a f8064a = new C0107a();

            C0107a() {
            }

            @Override // b1.k
            public final long a(y yVar, int i6) {
                return d3.c(yVar.c(), i6);
            }
        }

        /* JADX INFO: renamed from: b1.g0$a$b */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f8065a = new b();

            b() {
            }

            @Override // b1.k
            public final long a(y yVar, int i6) {
                return yVar.getTextLayoutResult().C(i6);
            }
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection f(s0 s0Var) {
            return j0.h(None.a(s0Var), s0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection g(s0 s0Var) {
            Selection.AnchorInfo end;
            Selection.AnchorInfo anchorInfoL;
            Selection.AnchorInfo start;
            Selection.AnchorInfo end2;
            Selection previousSelection = s0Var.getPreviousSelection();
            if (previousSelection == null) {
                return Word.a(s0Var);
            }
            if (s0Var.getIsStartHandle()) {
                end = previousSelection.getStart();
                anchorInfoL = j0.l(s0Var, s0Var.f(), end);
                end2 = previousSelection.getEnd();
                start = anchorInfoL;
            } else {
                end = previousSelection.getEnd();
                anchorInfoL = j0.l(s0Var, s0Var.e(), end);
                start = previousSelection.getStart();
                end2 = anchorInfoL;
            }
            if (Intrinsics.areEqual(anchorInfoL, end)) {
                return previousSelection;
            }
            return j0.h(new Selection(start, end2, s0Var.c() == m.CROSSED || (s0Var.c() == m.COLLAPSED && start.getOffset() > end2.getOffset())), s0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection h(s0 s0Var) {
            return new Selection(s0Var.f().a(s0Var.f().getRawStartHandleOffset()), s0Var.e().a(s0Var.e().getRawEndHandleOffset()), s0Var.c() == m.CROSSED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection i(s0 s0Var) {
            return j0.e(s0Var, C0107a.f8064a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Selection j(s0 s0Var) {
            return j0.e(s0Var, b.f8065a);
        }

        @NotNull
        public final g0 k() {
            return CharacterWithWordAccelerate;
        }

        @NotNull
        public final g0 l() {
            return None;
        }

        @NotNull
        public final g0 m() {
            return Paragraph;
        }

        @NotNull
        public final g0 n() {
            return Word;
        }
    }

    @NotNull
    Selection a(@NotNull s0 layout);
}
