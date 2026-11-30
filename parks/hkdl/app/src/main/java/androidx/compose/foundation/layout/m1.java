package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR+\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/m1;", "Lv2/d;", "Lv2/j;", "Landroidx/compose/foundation/layout/s3;", "<init>", "()V", "modifierLocalInsets", "a", "(Landroidx/compose/foundation/layout/s3;)Landroidx/compose/foundation/layout/s3;", "Lv2/k;", "scope", "", "n", "(Lv2/k;)V", "<set-?>", "d", "Lk1/o1;", "g", "()Landroidx/compose/foundation/layout/s3;", "i", "(Landroidx/compose/foundation/layout/s3;)V", "consumedInsets", "Lv2/l;", "getKey", "()Lv2/l;", "key", "h", "value", "Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/foundation/layout/n3;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,623:1\n85#2:624\n117#2,2:625\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n*L\n426#1:624\n426#1:625,2\n*E\n"})
abstract class m1 implements v2.d, v2.j<s3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 consumedInsets;

    public /* synthetic */ m1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final s3 g() {
        return (s3) this.consumedInsets.getValue();
    }

    private final void i(s3 s3Var) {
        this.consumedInsets.setValue(s3Var);
    }

    public abstract s3 a(s3 modifierLocalInsets);

    @Override // v2.j
    public v2.l<s3> getKey() {
        return x3.e();
    }

    @Override // v2.j
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s3 getValue() {
        return g();
    }

    @Override // v2.d
    public void n(v2.k scope) {
        i(a((s3) scope.t(x3.e())));
    }

    private m1() {
        this.consumedInsets = androidx.compose.runtime.k0.d(v3.a(0, 0, 0, 0), null, 2, null);
    }
}
