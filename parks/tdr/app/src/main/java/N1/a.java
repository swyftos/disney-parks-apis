package N1;

import N0.G;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: compiled from: CaptionStyleCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3138g = new a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f3144f;

    public a(int i5, int i6, int i7, int i8, int i9, Typeface typeface) {
        this.f3139a = i5;
        this.f3140b = i6;
        this.f3141c = i7;
        this.f3142d = i8;
        this.f3143e = i9;
        this.f3144f = typeface;
    }

    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        return G.f3052a >= 21 ? b(captionStyle) : new a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static a b(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f3138g.f3139a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f3138g.f3140b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f3138g.f3141c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f3138g.f3142d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f3138g.f3143e, captionStyle.getTypeface());
    }
}
