package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/r0;", "", "<init>", "()V", "Li2/c;", "colorSpace", "Landroid/graphics/ColorSpace;", "a", "(Li2/c;)Landroid/graphics/ColorSpace;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r0 f5202a = new r0();

    private r0() {
    }

    @JvmStatic
    @Nullable
    public static final ColorSpace a(@NotNull i2.c colorSpace) {
        i2.k kVar = i2.k.f16050a;
        if (Intrinsics.areEqual(colorSpace, kVar.q())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (Intrinsics.areEqual(colorSpace, kVar.r())) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }
}
