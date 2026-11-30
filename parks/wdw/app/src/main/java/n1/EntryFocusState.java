package n1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: cl0.f0, reason: from toString */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR*\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR*\u0010\"\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001d¨\u0006#"}, d2 = {"Lcl0/f0;", "", "", "entryId", "<init>", "(Ljava/lang/String;)V", "id", "Ln1/v4;", "", "g", "(Ljava/lang/String;Ln1/m;I)Ln1/v4;", "e", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "b", "Z", "isFocused", "()Z", "j", "(Z)V", "isAnimated", "i", "d", "k", "isScrolled", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalOpenToEntryState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalOpenToEntryState.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/EntryFocusState\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,37:1\n1282#2,6:38\n1282#2,6:44\n*S KotlinDebug\n*F\n+ 1 LocalOpenToEntryState.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/EntryFocusState\n*L\n32#1:38,6\n35#1:44,6\n*E\n"})
public final /* data */ class EntryFocusState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final String entryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isFocused;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isAnimated;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isScrolled;

    /* JADX WARN: Illegal instructions before constructor call */
    public EntryFocusState() {
        String str = null;
        this(str, 1, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(EntryFocusState entryFocusState, String str) {
        return !entryFocusState.isAnimated && Intrinsics.areEqual(entryFocusState.entryId, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(EntryFocusState entryFocusState, String str) {
        return !entryFocusState.isFocused && Intrinsics.areEqual(entryFocusState.entryId, str);
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEntryId() {
        return this.entryId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsScrolled() {
        return this.isScrolled;
    }

    @NotNull
    public final v4<Boolean> e(@NotNull final String str, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        if (w.P()) {
            w.Y(-1035141509, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.EntryFocusState.rememberAnimatedState (LocalOpenToEntryState.kt:34)");
        }
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = j4.d(new Function0() { // from class: cl0.d0
                public final Object invoke() {
                    return Boolean.valueOf(EntryFocusState.f(this.a, str));
                }
            });
            mVar.G(objN);
        }
        v4<Boolean> v4Var = (v4) objN;
        if (w.P()) {
            w.X();
        }
        return v4Var;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EntryFocusState) && Intrinsics.areEqual(this.entryId, ((EntryFocusState) other).entryId);
    }

    @NotNull
    public final v4<Boolean> g(@NotNull final String str, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        if (w.P()) {
            w.Y(1252682685, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.EntryFocusState.rememberFocusedState (LocalOpenToEntryState.kt:31)");
        }
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = j4.d(new Function0() { // from class: cl0.e0
                public final Object invoke() {
                    return Boolean.valueOf(EntryFocusState.h(this.a, str));
                }
            });
            mVar.G(objN);
        }
        v4<Boolean> v4Var = (v4) objN;
        if (w.P()) {
            w.X();
        }
        return v4Var;
    }

    public int hashCode() {
        String str = this.entryId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void i(boolean z) {
        if (this.isAnimated) {
            return;
        }
        this.isAnimated = z;
    }

    public final void j(boolean z) {
        if (this.isFocused) {
            return;
        }
        this.isFocused = z;
    }

    public final void k(boolean z) {
        if (this.isScrolled) {
            return;
        }
        this.isScrolled = z;
    }

    @NotNull
    public String toString() {
        return "EntryFocusState(entryId=" + this.entryId + ")";
    }

    public EntryFocusState(@Nullable String str) {
        this.entryId = str;
    }

    public /* synthetic */ EntryFocusState(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
