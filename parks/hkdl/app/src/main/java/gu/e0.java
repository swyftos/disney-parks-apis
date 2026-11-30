package gu;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.i2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lgu/e0;", "Lgu/x;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "", "glyph", "", "a", "(Ljava/lang/String;)Z", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoryIconResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryIconResolver.kt\ncom/disney/wdpro/facilityui/util/PeptasiaGlyphValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class e0 implements x {
    private final Paint paint;

    @Inject
    public e0(Context context) {
        Paint paint;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Typeface typefaceH = h4.h.h(context, i2.peptasia);
        if (typefaceH != null) {
            paint = new Paint();
            paint.setTypeface(typefaceH);
        } else {
            paint = null;
        }
        this.paint = paint;
    }

    @Override // gu.x
    public boolean a(String glyph) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Paint paint = this.paint;
        return paint != null && paint.hasGlyph(glyph);
    }
}
