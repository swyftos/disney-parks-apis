package o3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;

/* JADX INFO: renamed from: o3.u, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u001cBO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010JU\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b%\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lo3/u;", "", "", "singleLine", "Lo3/z;", "capitalization", "autoCorrect", "Lo3/a0;", "keyboardType", "Lo3/t;", "imeAction", "Lo3/l0;", "platformImeOptions", "Lq3/e;", "hintLocales", "<init>", "(ZIZIILo3/l0;Lq3/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(ZIZIILo3/l0;Lq3/e;)Lo3/u;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "j", "()Z", "I", "e", "c", "d", "h", "g", "f", "Lq3/e;", "()Lq3/e;", "Lo3/l0;", "i", "()Lo3/l0;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImeOptions {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final ImeOptions f20337h = new ImeOptions(false, 0, false, 0, 0, null, null, 127, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int capitalization;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean autoCorrect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int keyboardType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int imeAction;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final LocaleList hintLocales;

    /* JADX INFO: renamed from: o3.u$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo3/u$a;", "", "<init>", "()V", "Lo3/u;", "Default", "Lo3/u;", "a", "()Lo3/u;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ImeOptions a() {
            return ImeOptions.f20337h;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ImeOptions(boolean z5, int i6, boolean z6, int i7, int i8, l0 l0Var, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, i6, z6, i7, i8, l0Var, localeList);
    }

    public static /* synthetic */ ImeOptions c(ImeOptions imeOptions, boolean z5, int i6, boolean z6, int i7, int i8, l0 l0Var, LocaleList localeList, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z5 = imeOptions.singleLine;
        }
        if ((i9 & 2) != 0) {
            i6 = imeOptions.capitalization;
        }
        if ((i9 & 4) != 0) {
            z6 = imeOptions.autoCorrect;
        }
        if ((i9 & 8) != 0) {
            i7 = imeOptions.keyboardType;
        }
        if ((i9 & 16) != 0) {
            i8 = imeOptions.imeAction;
        }
        if ((i9 & 32) != 0) {
            imeOptions.getClass();
            l0Var = null;
        }
        if ((i9 & 64) != 0) {
            localeList = imeOptions.hintLocales;
        }
        l0 l0Var2 = l0Var;
        LocaleList localeList2 = localeList;
        int i10 = i8;
        boolean z7 = z6;
        return imeOptions.b(z5, i6, z7, i7, i10, l0Var2, localeList2);
    }

    @NotNull
    public final ImeOptions b(boolean singleLine, int capitalization, boolean autoCorrect, int keyboardType, int imeAction, @Nullable l0 platformImeOptions, @NotNull LocaleList hintLocales) {
        return new ImeOptions(singleLine, capitalization, autoCorrect, keyboardType, imeAction, platformImeOptions, hintLocales, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getAutoCorrect() {
        return this.autoCorrect;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getCapitalization() {
        return this.capitalization;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImeOptions)) {
            return false;
        }
        ImeOptions imeOptions = (ImeOptions) other;
        return this.singleLine == imeOptions.singleLine && z.i(this.capitalization, imeOptions.capitalization) && this.autoCorrect == imeOptions.autoCorrect && a0.n(this.keyboardType, imeOptions.keyboardType) && t.m(this.imeAction, imeOptions.imeAction) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.hintLocales, imeOptions.hintLocales);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getImeAction() {
        return this.imeAction;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getKeyboardType() {
        return this.keyboardType;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.singleLine) * 31) + z.j(this.capitalization)) * 31) + Boolean.hashCode(this.autoCorrect)) * 31) + a0.o(this.keyboardType)) * 31) + t.n(this.imeAction)) * 961) + this.hintLocales.hashCode();
    }

    @Nullable
    public final l0 i() {
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getSingleLine() {
        return this.singleLine;
    }

    @NotNull
    public String toString() {
        return "ImeOptions(singleLine=" + this.singleLine + ", capitalization=" + ((Object) z.k(this.capitalization)) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + ((Object) a0.p(this.keyboardType)) + ", imeAction=" + ((Object) t.o(this.imeAction)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.hintLocales + ')';
    }

    private ImeOptions(boolean z5, int i6, boolean z6, int i7, int i8, l0 l0Var, LocaleList localeList) {
        this.singleLine = z5;
        this.capitalization = i6;
        this.autoCorrect = z6;
        this.keyboardType = i7;
        this.imeAction = i8;
        this.hintLocales = localeList;
    }

    public /* synthetic */ ImeOptions(boolean z5, int i6, boolean z6, int i7, int i8, l0 l0Var, LocaleList localeList, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? false : z5, (i9 & 2) != 0 ? z.INSTANCE.b() : i6, (i9 & 4) != 0 ? true : z6, (i9 & 8) != 0 ? a0.INSTANCE.h() : i7, (i9 & 16) != 0 ? t.INSTANCE.a() : i8, (i9 & 32) != 0 ? null : l0Var, (i9 & 64) != 0 ? LocaleList.INSTANCE.b() : localeList, null);
    }
}
