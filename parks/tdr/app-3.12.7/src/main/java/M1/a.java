package M1;

import M0.G;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: compiled from: CaptionStyleCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7485g = new a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f7491f;

    public a(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f7486a = i10;
        this.f7487b = i11;
        this.f7488c = i12;
        this.f7489d = i13;
        this.f7490e = i14;
        this.f7491f = typeface;
    }

    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        return G.f7399a >= 21 ? b(captionStyle) : new a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    private static a b(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f7485g.f7486a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f7485g.f7487b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f7485g.f7488c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f7485g.f7489d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f7485g.f7490e, captionStyle.getTypeface());
    }
}
