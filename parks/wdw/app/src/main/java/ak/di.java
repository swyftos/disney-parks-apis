package ak;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class di implements yi.d {

    @NotNull
    public final View a;

    @NotNull
    public final yi.c b;

    @NotNull
    public final bj c;

    @Nullable
    public Bitmap d;

    public di(@NotNull View view, @NotNull yi.c cVar, @NotNull bj bjVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(bjVar, "viewCache");
        this.a = view;
        this.b = cVar;
        this.c = bjVar;
    }

    @Override // yi.d
    public final void a() {
        String name = this.a.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
        if (StringsKt.contains$default(name, "AndroidComposeView", false, 2, (Object) null)) {
            return;
        }
        this.d = this.c.a(this.a, this.b.getRecordingId()).h.getBitmap();
    }

    @Override // yi.d
    @Nullable
    public final Integer getBackgroundColor() {
        View view = this.a;
        if (view instanceof ViewGroup) {
            Drawable background = ((ViewGroup) view).getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                return Integer.valueOf(colorDrawable.getColor());
            }
        }
        return null;
    }

    @Override // yi.d
    @Nullable
    public final Bitmap getBitmap() {
        return this.d;
    }
}
