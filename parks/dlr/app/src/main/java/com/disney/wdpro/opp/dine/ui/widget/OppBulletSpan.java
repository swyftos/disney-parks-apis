package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Parcel;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppBulletSpan implements LeadingMarginSpan {
    private Path bulletPath;
    private final int bulletRadius;
    private final int color;
    private final int gapWidth;
    private final boolean hasCustomColor;

    public OppBulletSpan(Context context) {
        this.bulletPath = null;
        this.bulletRadius = context.getResources().getDimensionPixelSize(R.dimen.opp_dine_bullet_radius);
        this.gapWidth = context.getResources().getDimensionPixelSize(R.dimen.opp_dine_bullet_gap_width);
        this.hasCustomColor = false;
        this.color = 0;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (((Spanned) charSequence).getSpanStart(this) == i6) {
            Paint.Style style = paint.getStyle();
            if (this.hasCustomColor) {
                paint.setColor(this.color);
            }
            paint.setStyle(Paint.Style.FILL);
            if (canvas.isHardwareAccelerated()) {
                if (this.bulletPath == null) {
                    Path path = new Path();
                    this.bulletPath = path;
                    path.addCircle(AnimUtils.SCALE_DOWN, AnimUtils.SCALE_DOWN, this.bulletRadius + 1.2f, Path.Direction.CW);
                }
                canvas.save();
                canvas.translate(i + i2 + this.bulletRadius, (i3 + i5) / 2.0f);
                canvas.drawPath(this.bulletPath, paint);
                canvas.restore();
            } else {
                int i8 = this.bulletRadius;
                canvas.drawCircle(i + i2 + i8, (i3 + i5) / 2.0f, i8, paint);
            }
            paint.setStyle(style);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return (this.bulletRadius * 2) + this.gapWidth;
    }

    public OppBulletSpan(Context context, int i) {
        this.bulletPath = null;
        this.bulletRadius = context.getResources().getDimensionPixelSize(R.dimen.opp_dine_bullet_radius);
        this.gapWidth = i;
        this.hasCustomColor = false;
        this.color = 0;
    }

    public OppBulletSpan(Context context, int i, int i2) {
        this.bulletPath = null;
        this.bulletRadius = context.getResources().getDimensionPixelSize(R.dimen.opp_dine_bullet_radius);
        this.gapWidth = i;
        this.hasCustomColor = true;
        this.color = i2;
    }

    public OppBulletSpan(Context context, Parcel parcel) {
        this.bulletPath = null;
        this.bulletRadius = context.getResources().getDimensionPixelSize(R.dimen.opp_dine_bullet_radius);
        this.gapWidth = parcel.readInt();
        this.hasCustomColor = parcel.readInt() != 0;
        this.color = parcel.readInt();
    }
}
