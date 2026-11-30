package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class h {
    static final int o = 1;
    private CharSequence a;
    private final TextPaint b;
    private final int c;
    private int e;
    private boolean l;
    private i n;
    private int d = 0;
    private Layout.Alignment f = Layout.Alignment.ALIGN_NORMAL;
    private int g = Integer.MAX_VALUE;
    private float h = BitmapDescriptorFactory.HUE_RED;
    private float i = 1.0f;
    private int j = o;
    private boolean k = true;
    private TextUtils.TruncateAt m = null;

    public static class a extends Exception {
    }

    private h(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
        this.e = charSequence.length();
    }

    public static h b(CharSequence charSequence, TextPaint textPaint, int i) {
        return new h(charSequence, textPaint, i);
    }

    public StaticLayout a() throws a {
        if (this.a == null) {
            this.a = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.a;
        if (this.g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.b, iMax, this.m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.e);
        this.e = iMin;
        if (this.l && this.g == 1) {
            this.f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.d, iMin, this.b, iMax);
        builderObtain.setAlignment(this.f);
        builderObtain.setIncludePad(this.k);
        builderObtain.setTextDirection(this.l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.g);
        float f = this.h;
        if (f != BitmapDescriptorFactory.HUE_RED || this.i != 1.0f) {
            builderObtain.setLineSpacing(f, this.i);
        }
        if (this.g > 1) {
            builderObtain.setHyphenationFrequency(this.j);
        }
        i iVar = this.n;
        if (iVar != null) {
            iVar.a(builderObtain);
        }
        return builderObtain.build();
    }

    public h c(Layout.Alignment alignment) {
        this.f = alignment;
        return this;
    }

    public h d(TextUtils.TruncateAt truncateAt) {
        this.m = truncateAt;
        return this;
    }

    public h e(int i) {
        this.j = i;
        return this;
    }

    public h f(boolean z) {
        this.k = z;
        return this;
    }

    public h g(boolean z) {
        this.l = z;
        return this;
    }

    public h h(float f, float f2) {
        this.h = f;
        this.i = f2;
        return this;
    }

    public h i(int i) {
        this.g = i;
        return this;
    }

    public h j(i iVar) {
        this.n = iVar;
        return this;
    }
}
