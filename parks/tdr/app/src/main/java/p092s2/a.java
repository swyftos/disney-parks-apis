package p092s2;

import A2.d;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p097t2.i;

/* JADX INFO: compiled from: FontAssetManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AssetManager f19803d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<String> f19800a = new i<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<i<String>, Typeface> f19801b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Typeface> f19802c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19804e = ".ttf";

    public a(Drawable.Callback callback, p072o2.a aVar) {
        if (callback instanceof View) {
            this.f19803d = ((View) callback).getContext().getAssets();
        } else {
            d.c("LottieDrawable must be inside of a view for images to work.");
            this.f19803d = null;
        }
    }

    private Typeface a(String str) {
        Typeface typeface = this.f19802c.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f19803d, "fonts/" + str + this.f19804e);
        this.f19802c.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    private Typeface d(Typeface typeface, String str) {
        int i5;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i5 = 3;
        } else if (zContains) {
            i5 = 2;
        } else {
            i5 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i5 ? typeface : Typeface.create(typeface, i5);
    }

    public Typeface b(String str, String str2) {
        this.f19800a.b(str, str2);
        Typeface typeface = this.f19801b.get(this.f19800a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceD = d(a(str), str2);
        this.f19801b.put(this.f19800a, typefaceD);
        return typefaceD;
    }

    public void c(p072o2.a aVar) {
    }
}
