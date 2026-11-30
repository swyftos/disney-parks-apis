package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/focus/n;", "Lg2/p;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/focus/k;", "focusRequester", "<init>", "(Landroidx/compose/ui/focus/k;)V", "", "v2", "()V", "w2", "a", "Landroidx/compose/ui/focus/k;", "M2", "()Landroidx/compose/ui/focus/k;", "N2", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequesterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,79:1\n643#2,2:80\n648#2,2:82\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterNode\n*L\n71#1:80,2\n75#1:82,2\n*E\n"})
final class n extends androidx.compose.ui.e.c implements g2.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k focusRequester;

    public n(@NotNull k kVar) {
        this.focusRequester = kVar;
    }

    @NotNull
    /* JADX INFO: renamed from: M2, reason: from getter */
    public final k getFocusRequester() {
        return this.focusRequester;
    }

    public final void N2(@NotNull k kVar) {
        this.focusRequester = kVar;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        super.v2();
        this.focusRequester.e().d(this);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.focusRequester.e().s(this);
        super.w2();
    }
}
