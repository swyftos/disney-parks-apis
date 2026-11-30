package n3;

import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ln3/q0;", "Ln3/p0;", "<init>", "()V", "", "genericFontFamily", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "Landroid/graphics/Typeface;", "c", "(Ljava/lang/String;Ln3/e0;I)Landroid/graphics/Typeface;", "b", "(Ln3/e0;I)Landroid/graphics/Typeface;", "Ln3/i0;", "name", "a", "(Ln3/i0;Ln3/e0;I)Landroid/graphics/Typeface;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q0 implements p0 {
    private final Typeface c(String genericFontFamily, FontWeight fontWeight, int fontStyle) {
        z.Companion companion = z.INSTANCE;
        if (z.f(fontStyle, companion.b()) && Intrinsics.areEqual(fontWeight, FontWeight.INSTANCE.f()) && (genericFontFamily == null || genericFontFamily.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(genericFontFamily == null ? Typeface.DEFAULT : Typeface.create(genericFontFamily, 0), fontWeight.v(), z.f(fontStyle, companion.a()));
    }

    @Override // n3.p0
    @NotNull
    public Typeface a(@NotNull i0 name, @NotNull FontWeight fontWeight, int fontStyle) {
        return c(name.getName(), fontWeight, fontStyle);
    }

    @Override // n3.p0
    @NotNull
    public Typeface b(@NotNull FontWeight fontWeight, int fontStyle) {
        return c(null, fontWeight, fontStyle);
    }
}
