package o3;

import j3.TextLayoutResult;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Deprecated(message = "Use PlatformTextInputModifierNode instead.")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u0006&"}, d2 = {"Lo3/b1;", "", "Lo3/v0;", "textInputService", "Lo3/m0;", "platformTextInputService", "<init>", "(Lo3/v0;Lo3/m0;)V", "", "a", "()V", "Lh2/g;", "rect", "", "c", "(Lh2/g;)Z", "Lo3/t0;", "textFieldValue", "Lo3/i0;", "offsetMapping", "Lj3/b3;", "textLayoutResult", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/e1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "e", "(Lo3/t0;Lo3/i0;Lj3/b3;Lkotlin/jvm/functions/Function1;Lh2/g;Lh2/g;)Z", "oldValue", "newValue", "d", "(Lo3/t0;Lo3/t0;)Z", "Lo3/v0;", "b", "Lo3/m0;", "()Z", "isOpen", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextInputService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n1#1,365:1\n176#1,5:366\n176#1,5:371\n176#1,5:376\n176#1,5:381\n176#1,5:386\n*S KotlinDebug\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n195#1:366,5\n219#1:371,5\n246#1:376,5\n266#1:381,5\n283#1:386,5\n*E\n"})
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v0 textInputService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m0 platformTextInputService;

    public b1(@NotNull v0 v0Var, @NotNull m0 m0Var) {
        this.textInputService = v0Var;
        this.platformTextInputService = m0Var;
    }

    public final void a() {
        this.textInputService.g(this);
    }

    public final boolean b() {
        return Intrinsics.areEqual(this.textInputService.a(), this);
    }

    public final boolean c(@NotNull h2.g rect) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.g(rect);
        }
        return zB;
    }

    public final boolean d(@Nullable TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.c(oldValue, newValue);
        }
        return zB;
    }

    public final boolean e(@NotNull TextFieldValue textFieldValue, @NotNull i0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super androidx.compose.ui.graphics.e1, Unit> textFieldToRootTransform, @NotNull h2.g innerTextFieldBounds, @NotNull h2.g decorationBoxBounds) {
        boolean zB = b();
        if (zB) {
            this.platformTextInputService.b(textFieldValue, offsetMapping, textLayoutResult, textFieldToRootTransform, innerTextFieldBounds, decorationBoxBounds);
        }
        return zB;
    }
}
