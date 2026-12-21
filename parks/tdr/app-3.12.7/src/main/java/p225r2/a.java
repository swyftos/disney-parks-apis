package p225r2;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p238s2.i;
import p329z2.d;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f50992d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<String> f50989a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<i<String>, Typeface> f50990b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f50991c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50993e = ".ttf";

    public a(Drawable.Callback callback, p173n2.a aVar) {
        if (callback instanceof View) {
            this.f50992d = ((View) callback).getContext().getAssets();
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f50992d = null;
        }
    }

    private Typeface a(String str) {
        Typeface typeface = this.f50991c.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f50992d, "fonts/" + str + this.f50993e);
        this.f50991c.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface d(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public Typeface b(String str, String str2) {
        this.f50989a.b(str, str2);
        Typeface typeface = this.f50990b.get(this.f50989a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceD = d(a(str), str2);
        this.f50990b.put(this.f50989a, typefaceD);
        return typefaceD;
    }

    public void c(p173n2.a aVar) {
    }
}
