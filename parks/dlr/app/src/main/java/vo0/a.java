package vo0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\u0010\u0014\u001a\u00060\u0012R\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00018TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lvo0/a;", "Lcp0/a;", "", "indents", "", "types", "", "isExplicit", "", "charsEaten", "", "isCheckbox", "<init>", "([I[C[ZIZ)V", "m", "([I[C[ZI)Lcp0/a;", "s", "()Z", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/a$b;", "n", "(Lbp0/c$a;)Lcp0/a$b;", "g", "Z", "o", "()Lcp0/a;", "base", "h", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a extends cp0.a {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final a i = new a(new int[0], new char[0], new boolean[0], 0, false);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isCheckbox;

    /* JADX INFO: renamed from: vo0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lvo0/a$a;", "", "<init>", "()V", "", "originalType", "d", "(C)C", "checkboxType", "e", "Lvo0/a;", "BASE", "Lvo0/a;", "c", "()Lvo0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final char d(char originalType) {
            return (char) (originalType + 'd');
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final char e(char checkboxType) {
            return checkboxType < 128 ? checkboxType : (char) (checkboxType - 'd');
        }

        @NotNull
        public final a c() {
            return a.i;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull int[] iArr, @NotNull char[] cArr, @NotNull boolean[] zArr, int i2, boolean z) {
        super(iArr, cArr, zArr, i2);
        Intrinsics.checkNotNullParameter(iArr, "indents");
        Intrinsics.checkNotNullParameter(cArr, "types");
        Intrinsics.checkNotNullParameter(zArr, "isExplicit");
        this.isCheckbox = z;
    }

    @Override // cp0.a
    @NotNull
    protected cp0.a m(@NotNull int[] indents, @NotNull char[] types, @NotNull boolean[] isExplicit, int charsEaten) {
        Intrinsics.checkNotNullParameter(indents, "indents");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(isExplicit, "isExplicit");
        char c = types[types.length - 1];
        char cE = INSTANCE.e(c);
        types[types.length - 1] = cE;
        return new a(indents, types, isExplicit, charsEaten, c != cE);
    }

    @Override // cp0.a
    @Nullable
    protected cp0.a.ListMarkerInfo n(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        cp0.a.ListMarkerInfo listMarkerInfoN = super.n(pos);
        if (listMarkerInfoN == null) {
            return null;
        }
        String currentLine = pos.getCurrentLine();
        int localPos = pos.getLocalPos() + listMarkerInfoN.getMarkerLength();
        while (localPos < currentLine.length() && (currentLine.charAt(localPos) == ' ' || currentLine.charAt(localPos) == '\t')) {
            localPos++;
        }
        int i2 = localPos + 3;
        if (i2 <= currentLine.length() && currentLine.charAt(localPos) == '[' && currentLine.charAt(localPos + 2) == ']') {
            int i3 = localPos + 1;
            if (currentLine.charAt(i3) == 'x' || currentLine.charAt(i3) == 'X' || currentLine.charAt(i3) == ' ') {
                return new cp0.a.ListMarkerInfo(i2 - pos.getLocalPos(), INSTANCE.d(listMarkerInfoN.getMarkerType()), listMarkerInfoN.getMarkerLength());
            }
        }
        return listMarkerInfoN;
    }

    @Override // cp0.a
    @NotNull
    protected cp0.a o() {
        return i;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsCheckbox() {
        return this.isCheckbox;
    }
}
