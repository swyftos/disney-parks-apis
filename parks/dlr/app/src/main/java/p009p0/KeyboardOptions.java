package p009p0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.ImeOptions;
import o3.a0;
import o3.l0;
import o3.t;
import o3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;

/* JADX INFO: renamed from: p0.n2, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u0000 62\u00020\u0001:\u0001 BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J[\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u00100R\u0014\u00102\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001cR\u0014\u00104\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001cR\u0014\u00105\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010/R\u0014\u00107\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001c¨\u00068"}, d2 = {"Lp0/n2;", "", "Lo3/z;", "capitalization", "", "autoCorrectEnabled", "Lo3/a0;", "keyboardType", "Lo3/t;", "imeAction", "Lo3/l0;", "platformImeOptions", "showKeyboardOnFocus", "Lq3/e;", "hintLocales", "<init>", "(ILjava/lang/Boolean;IILo3/l0;Ljava/lang/Boolean;Lq3/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "singleLine", "Lo3/u;", "i", "(Z)Lo3/u;", "b", "(ILjava/lang/Boolean;IILo3/l0;Ljava/lang/Boolean;Lq3/e;)Lp0/n2;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "getCapitalization-IUNYP9k", "Ljava/lang/Boolean;", "getAutoCorrectEnabled", "()Ljava/lang/Boolean;", "c", "getKeyboardType-PjHm6EE", "d", "getImeAction-eUduSuo", "e", "getShowKeyboardOnFocus", "f", "Lq3/e;", "getHintLocales", "()Lq3/e;", "()Z", "autoCorrectOrDefault", "capitalizationOrDefault", "h", "keyboardTypeOrDefault", "hintLocalesOrDefault", "g", "imeActionOrDefault", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeyboardOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardOptions.kt\nandroidx/compose/foundation/text/KeyboardOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
public final class KeyboardOptions {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final KeyboardOptions f20724h = new KeyboardOptions(0, null, 0, 0, null, null, null, 127, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final KeyboardOptions f20725i = new KeyboardOptions(0, Boolean.FALSE, a0.INSTANCE.f(), 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 121, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int capitalization;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final Boolean autoCorrectEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int keyboardType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final int imeAction;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final Boolean showKeyboardOnFocus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final LocaleList hintLocales;

    /* JADX INFO: renamed from: p0.n2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lp0/n2$a;", "", "<init>", "()V", "Lp0/n2;", "Default", "Lp0/n2;", "a", "()Lp0/n2;", "getDefault$annotations", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KeyboardOptions a() {
            return KeyboardOptions.f20724h;
        }

        private Companion() {
        }
    }

    public /* synthetic */ KeyboardOptions(int i6, Boolean bool, int i7, int i8, l0 l0Var, Boolean bool2, LocaleList localeList, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, bool, i7, i8, l0Var, bool2, localeList);
    }

    public static /* synthetic */ KeyboardOptions c(KeyboardOptions keyboardOptions, int i6, Boolean bool, int i7, int i8, l0 l0Var, Boolean bool2, LocaleList localeList, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i6 = keyboardOptions.capitalization;
        }
        if ((i9 & 2) != 0) {
            bool = keyboardOptions.autoCorrectEnabled;
        }
        if ((i9 & 4) != 0) {
            i7 = keyboardOptions.keyboardType;
        }
        if ((i9 & 8) != 0) {
            i8 = keyboardOptions.imeAction;
        }
        if ((i9 & 16) != 0) {
            keyboardOptions.getClass();
            l0Var = null;
        }
        if ((i9 & 32) != 0) {
            bool2 = null;
        }
        return keyboardOptions.b(i6, bool, i7, i8, l0Var, bool2, (i9 & 64) != 0 ? null : localeList);
    }

    private final boolean d() {
        Boolean bool = this.autoCorrectEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private final int e() {
        z zVarF = z.f(this.capitalization);
        int value = zVarF.getValue();
        z.Companion companion = z.INSTANCE;
        if (z.i(value, companion.d())) {
            zVarF = null;
        }
        return zVarF != null ? zVarF.getValue() : companion.b();
    }

    private final LocaleList f() {
        LocaleList localeList = this.hintLocales;
        return localeList == null ? LocaleList.INSTANCE.b() : localeList;
    }

    private final int h() {
        a0 a0VarK = a0.k(this.keyboardType);
        int value = a0VarK.getValue();
        a0.Companion companion = a0.INSTANCE;
        if (a0.n(value, companion.i())) {
            a0VarK = null;
        }
        return a0VarK != null ? a0VarK.getValue() : companion.h();
    }

    @NotNull
    public final KeyboardOptions b(int capitalization, @Nullable Boolean autoCorrectEnabled, int keyboardType, int imeAction, @Nullable l0 platformImeOptions, @Nullable Boolean showKeyboardOnFocus, @Nullable LocaleList hintLocales) {
        return new KeyboardOptions(capitalization, autoCorrectEnabled, keyboardType, imeAction, platformImeOptions, showKeyboardOnFocus, hintLocales, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) other;
        return z.i(this.capitalization, keyboardOptions.capitalization) && Intrinsics.areEqual(this.autoCorrectEnabled, keyboardOptions.autoCorrectEnabled) && a0.n(this.keyboardType, keyboardOptions.keyboardType) && t.m(this.imeAction, keyboardOptions.imeAction) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.showKeyboardOnFocus, keyboardOptions.showKeyboardOnFocus) && Intrinsics.areEqual(this.hintLocales, keyboardOptions.hintLocales);
    }

    public final int g() {
        t tVarJ = t.j(this.imeAction);
        int value = tVarJ.getValue();
        t.Companion companion = t.INSTANCE;
        if (t.m(value, companion.i())) {
            tVarJ = null;
        }
        return tVarJ != null ? tVarJ.getValue() : companion.a();
    }

    public int hashCode() {
        int iJ = z.j(this.capitalization) * 31;
        Boolean bool = this.autoCorrectEnabled;
        int iHashCode = (((((iJ + (bool != null ? bool.hashCode() : 0)) * 31) + a0.o(this.keyboardType)) * 31) + t.n(this.imeAction)) * 961;
        Boolean bool2 = this.showKeyboardOnFocus;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        LocaleList localeList = this.hintLocales;
        return iHashCode2 + (localeList != null ? localeList.hashCode() : 0);
    }

    @NotNull
    public final ImeOptions i(boolean singleLine) {
        return new ImeOptions(singleLine, e(), d(), h(), g(), null, f(), null);
    }

    @NotNull
    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) z.k(this.capitalization)) + ", autoCorrectEnabled=" + this.autoCorrectEnabled + ", keyboardType=" + ((Object) a0.p(this.keyboardType)) + ", imeAction=" + ((Object) t.o(this.imeAction)) + ", platformImeOptions=" + ((Object) null) + "showKeyboardOnFocus=" + this.showKeyboardOnFocus + ", hintLocales=" + this.hintLocales + ')';
    }

    private KeyboardOptions(int i6, Boolean bool, int i7, int i8, l0 l0Var, Boolean bool2, LocaleList localeList) {
        this.capitalization = i6;
        this.autoCorrectEnabled = bool;
        this.keyboardType = i7;
        this.imeAction = i8;
        this.showKeyboardOnFocus = bool2;
        this.hintLocales = localeList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyboardOptions(int i6, Boolean bool, int i7, int i8, l0 l0Var, Boolean bool2, LocaleList localeList, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        int iD = (i9 & 1) != 0 ? z.INSTANCE.d() : i6;
        Boolean bool3 = (i9 & 2) != 0 ? null : bool;
        int i10 = (i9 & 4) != 0 ? a0.INSTANCE.i() : i7;
        int i11 = (i9 & 8) != 0 ? t.INSTANCE.i() : i8;
        l0 l0Var2 = (i9 & 16) != 0 ? null : l0Var;
        Boolean bool4 = (i9 & 32) != 0 ? null : bool2;
        this(iD, bool3, i10, i11, l0Var2, bool4, (i9 & 64) == 0 ? localeList : null, null);
    }
}
