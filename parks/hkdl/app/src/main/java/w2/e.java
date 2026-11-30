package w2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lw2/e;", "Landroidx/compose/ui/focus/i;", "<init>", "()V", "", "m", "()Z", "", "n", "b", "Ljava/lang/Boolean;", "canFocusValue", "value", "i", "e", "(Z)V", "canFocus", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,405:1\n78#2,5:406\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/CanFocusChecker\n*L\n382#1:406,5\n*E\n"})
final class e implements androidx.compose.ui.focus.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f22436a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Boolean canFocusValue;

    private e() {
    }

    @Override // androidx.compose.ui.focus.i
    public void e(boolean z6) {
        canFocusValue = Boolean.valueOf(z6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.ui.focus.i
    public boolean i() throws KotlinNothingValueException {
        Boolean bool = canFocusValue;
        if (bool != null) {
            return bool.booleanValue();
        }
        t2.a.c("canFocus is read before it is written");
        throw new KotlinNothingValueException();
    }

    public final boolean m() {
        return canFocusValue != null;
    }

    public final void n() {
        canFocusValue = null;
    }
}
