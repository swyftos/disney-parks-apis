package yj;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class di implements wi.d {
    public final View a;
    public final wi.c b;
    public final bj c;
    public Bitmap d;

    public di(View view, wi.c cVar, bj bjVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(bjVar, "viewCache");
        this.a = view;
        this.b = cVar;
        this.c = bjVar;
    }

    @Override // wi.d
    public final void a() {
        String name = this.a.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
        if (StringsKt.contains$default(name, "AndroidComposeView", false, 2, (Object) null)) {
            return;
        }
        this.d = this.c.a(this.a, this.b.getRecordingId()).h.getBitmap();
    }

    @Override // wi.d
    public final Integer b() {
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

    @Override // wi.d
    public final Bitmap getBitmap() {
        return this.d;
    }
}
