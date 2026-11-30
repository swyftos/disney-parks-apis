package ak0;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.h0;
import n1.i4;
import n1.m;
import n1.w;
import n1.w2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ak0.e, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0001\u0019B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lak0/e;", "", "Lak0/f;", "lightColorTokens", "darkColorTokens", "Lak0/c;", "lightBrandingTokens", "darkBrandingTokens", "<init>", "(Lak0/f;Lak0/f;Lak0/c;Lak0/c;)V", "", "isDarkMode", "e", "(Z)Lak0/f;", "d", "(Z)Lak0/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lak0/f;", "getLightColorTokens", "()Lak0/f;", "b", "getDarkColorTokens", "c", "Lak0/c;", "getLightBrandingTokens", "()Lak0/c;", "getDarkBrandingTokens", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SMIColorSchemes {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final w2<SMIBrandingTokens> f = h0.h((i4) null, new Function0() { // from class: ak0.d
        public final Object invoke() {
            return SMIColorSchemes.b();
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final SMIColorTokens lightColorTokens;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final SMIColorTokens darkColorTokens;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final SMIBrandingTokens lightBrandingTokens;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final SMIBrandingTokens darkBrandingTokens;

    /* JADX INFO: renamed from: ak0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lak0/e$a;", "", "<init>", "()V", "Lak0/e;", "a", "(Ln1/m;I)Lak0/e;", "Ln1/w2;", "Lak0/c;", "LocalBrandingTokens", "Ln1/w2;", "b", "()Ln1/w2;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SMIColorSchemes a(@Nullable m mVar, int i) {
            if (w.P()) {
                w.Y(490183156, i, -1, "com.salesforce.android.smi.ui.internal.theme.colors.SMIColorSchemes.Companion.defaultColorSchemes (SMIColorSchemes.kt:32)");
            }
            SMIColorTokens.Companion companion = SMIColorTokens.INSTANCE;
            SMIColorTokens sMIColorTokensA = companion.a(mVar, 6);
            SMIColorTokens sMIColorTokensA2 = companion.a(mVar, 6);
            SMIBrandingTokens.Companion companion2 = SMIBrandingTokens.INSTANCE;
            SMIColorSchemes sMIColorSchemes = new SMIColorSchemes(sMIColorTokensA, sMIColorTokensA2, companion2.a(mVar, 6), companion2.a(mVar, 6));
            if (w.P()) {
                w.X();
            }
            return sMIColorSchemes;
        }

        @NotNull
        public final w2<SMIBrandingTokens> b() {
            return SMIColorSchemes.f;
        }

        private Companion() {
        }
    }

    public SMIColorSchemes(@NotNull SMIColorTokens sMIColorTokens, @NotNull SMIColorTokens sMIColorTokens2, @NotNull SMIBrandingTokens sMIBrandingTokens, @NotNull SMIBrandingTokens sMIBrandingTokens2) {
        Intrinsics.checkNotNullParameter(sMIColorTokens, "lightColorTokens");
        Intrinsics.checkNotNullParameter(sMIColorTokens2, "darkColorTokens");
        Intrinsics.checkNotNullParameter(sMIBrandingTokens, "lightBrandingTokens");
        Intrinsics.checkNotNullParameter(sMIBrandingTokens2, "darkBrandingTokens");
        this.lightColorTokens = sMIColorTokens;
        this.darkColorTokens = sMIColorTokens2;
        this.lightBrandingTokens = sMIBrandingTokens;
        this.darkBrandingTokens = sMIBrandingTokens2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SMIBrandingTokens b() {
        return new SMIColorSchemes(null, null, null, null, 15, null).lightBrandingTokens;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final SMIBrandingTokens d(boolean isDarkMode) throws NoWhenBranchMatchedException {
        if (isDarkMode) {
            return this.darkBrandingTokens;
        }
        if (isDarkMode) {
            throw new NoWhenBranchMatchedException();
        }
        return this.lightBrandingTokens;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final SMIColorTokens e(boolean isDarkMode) throws NoWhenBranchMatchedException {
        if (isDarkMode) {
            return this.darkColorTokens;
        }
        if (isDarkMode) {
            throw new NoWhenBranchMatchedException();
        }
        return this.lightColorTokens;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMIColorSchemes)) {
            return false;
        }
        SMIColorSchemes sMIColorSchemes = (SMIColorSchemes) other;
        return Intrinsics.areEqual(this.lightColorTokens, sMIColorSchemes.lightColorTokens) && Intrinsics.areEqual(this.darkColorTokens, sMIColorSchemes.darkColorTokens) && Intrinsics.areEqual(this.lightBrandingTokens, sMIColorSchemes.lightBrandingTokens) && Intrinsics.areEqual(this.darkBrandingTokens, sMIColorSchemes.darkBrandingTokens);
    }

    public int hashCode() {
        return (((((this.lightColorTokens.hashCode() * 31) + this.darkColorTokens.hashCode()) * 31) + this.lightBrandingTokens.hashCode()) * 31) + this.darkBrandingTokens.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMIColorSchemes(lightColorTokens=" + this.lightColorTokens + ", darkColorTokens=" + this.darkColorTokens + ", lightBrandingTokens=" + this.lightBrandingTokens + ", darkBrandingTokens=" + this.darkBrandingTokens + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SMIColorSchemes(SMIColorTokens sMIColorTokens, SMIColorTokens sMIColorTokens2, SMIBrandingTokens sMIBrandingTokens, SMIBrandingTokens sMIBrandingTokens2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        sMIColorTokens = (i & 1) != 0 ? SMIColorTokens.INSTANCE.c() : sMIColorTokens;
        sMIColorTokens2 = (i & 2) != 0 ? SMIColorTokens.INSTANCE.b() : sMIColorTokens2;
        this(sMIColorTokens, sMIColorTokens2, (i & 4) != 0 ? new SMIBrandingTokens(sMIColorTokens) : sMIBrandingTokens, (i & 8) != 0 ? new SMIBrandingTokens(sMIColorTokens2) : sMIBrandingTokens2);
    }
}
