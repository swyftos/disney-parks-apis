package x2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.a2;
import p008n1.b2;
import p008n1.g4;
import p008n1.q4;
import p008n1.r2;
import p008n1.y1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010!\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001a8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010*\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0013\u0010)R\u001a\u0010+\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b\"\u0010)R\"\u0010/\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010-\u001a\u0004\b\b\u0010\u001e\"\u0004\b.\u0010 R\"\u00101\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010-\u001a\u0004\b\u000e\u0010\u001e\"\u0004\b0\u0010 R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b\u001b\u0010\u001e\"\u0004\b2\u0010 R\"\u00105\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010-\u001a\u0004\b'\u0010\u001e\"\u0004\b4\u0010 ¨\u00066"}, d2 = {"Lx2/a1;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "", "<set-?>", "a", "Ln1/b2;", "isVisible", "()Z", "p", "(Z)V", "b", "g", "i", "isAnimating", "", "c", "Ln1/y1;", "getFraction", "()F", "l", "(F)V", "fraction", "", "d", "Ln1/a2;", "getDurationMillis", "()J", "k", "(J)V", "durationMillis", "e", "getAlpha", "h", "alpha", "Landroidx/compose/ui/layout/x;", "f", "Landroidx/compose/ui/layout/x;", "()Landroidx/compose/ui/layout/x;", "source", "target", "Lx2/x0;", "J", "j", "current", "m", "maximum", "n", "sourceValueInsets", "o", "targetValueInsets", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,576:1\n85#2:577\n117#2,2:578\n85#2:580\n117#2,2:581\n81#3:583\n114#3,2:584\n81#3:589\n114#3,2:590\n79#4:586\n112#4,2:587\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n*L\n68#1:577\n68#1:578,2\n69#1:580\n69#1:581,2\n70#1:583\n70#1:584,2\n72#1:589\n72#1:590,2\n71#1:586\n71#1:587,2\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.layout.x source;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.ui.layout.x target;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isVisible = q4.d(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isAnimating = q4.d(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 fraction = r2.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a2 durationMillis = g4.a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 alpha = r2.a(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long current = y0.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long maximum = y0.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long sourceValueInsets = y0.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long targetValueInsets = y0.a();

    public a1(@NotNull String str) {
        this.source = androidx.compose.ui.layout.z.a(str + " source");
        this.target = androidx.compose.ui.layout.z.a(str + " target");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMaximum() {
        return this.maximum;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public androidx.compose.ui.layout.x getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSourceValueInsets() {
        return this.sourceValueInsets;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public androidx.compose.ui.layout.x getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTargetValueInsets() {
        return this.targetValueInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean g() {
        return ((Boolean) this.isAnimating.getValue()).booleanValue();
    }

    public void h(float f6) {
        this.alpha.n(f6);
    }

    public void i(boolean z5) {
        this.isAnimating.setValue(Boolean.valueOf(z5));
    }

    public final void j(long j6) {
        this.current = j6;
    }

    public void k(long j6) {
        this.durationMillis.x(j6);
    }

    public void l(float f6) {
        this.fraction.n(f6);
    }

    public final void m(long j6) {
        this.maximum = j6;
    }

    public final void n(long j6) {
        this.sourceValueInsets = j6;
    }

    public final void o(long j6) {
        this.targetValueInsets = j6;
    }

    public void p(boolean z5) {
        this.isVisible.setValue(Boolean.valueOf(z5));
    }
}
