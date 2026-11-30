package t3;

import android.graphics.Paint;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/a2;", "Landroid/graphics/Paint$Join;", "b", "(I)Landroid/graphics/Paint$Join;", "Landroidx/compose/ui/graphics/z1;", "Landroid/graphics/Paint$Cap;", "a", "(I)Landroid/graphics/Paint$Cap;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {
    @NotNull
    public static final Paint.Cap a(int i6) {
        z1.Companion companion = z1.INSTANCE;
        if (z1.e(i6, companion.a())) {
            return Paint.Cap.BUTT;
        }
        if (z1.e(i6, companion.b())) {
            return Paint.Cap.ROUND;
        }
        return z1.e(i6, companion.c()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    @NotNull
    public static final Paint.Join b(int i6) {
        a2.Companion companion = a2.INSTANCE;
        if (a2.e(i6, companion.b())) {
            return Paint.Join.MITER;
        }
        if (a2.e(i6, companion.c())) {
            return Paint.Join.ROUND;
        }
        return a2.e(i6, companion.a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
