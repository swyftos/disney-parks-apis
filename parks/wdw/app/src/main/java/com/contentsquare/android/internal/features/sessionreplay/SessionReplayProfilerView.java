package com.contentsquare.android.internal.features.sessionreplay;

import ak.h4;
import ak.tl;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.l;
import com.contentsquare.android.internal.features.sessionreplay.SessionReplayProfilerView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/contentsquare/android/internal/features/sessionreplay/SessionReplayProfilerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", ResidentOffersDataFactory.EMPTY_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSessionReplayProfilerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayProfilerView.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProfilerView\n+ 2 BaseProfiler.kt\ncom/contentsquare/android/internal/features/profiler/BaseProfiler\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n51#2,2:127\n53#2:136\n766#3:129\n857#3,2:130\n1549#3:132\n1620#3,3:133\n1549#3:137\n1620#3,3:138\n*S KotlinDebug\n*F\n+ 1 SessionReplayProfilerView.kt\ncom/contentsquare/android/internal/features/sessionreplay/SessionReplayProfilerView\n*L\n40#1:127,2\n40#1:136\n40#1:129\n40#1:130,2\n40#1:132\n40#1:133,3\n41#1:137\n41#1:138,3\n*E\n"})
public final class SessionReplayProfilerView extends View {
    public float a;
    public int b;

    @NotNull
    public final Paint c;

    @NotNull
    public final Paint d;

    @NotNull
    public final Paint e;

    @NotNull
    public final Paint.FontMetrics f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SessionReplayProfilerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(SessionReplayProfilerView sessionReplayProfilerView) {
        Intrinsics.checkNotNullParameter(sessionReplayProfilerView, "this$0");
        sessionReplayProfilerView.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(@NotNull Canvas canvas) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        postDelayed(new Runnable() { // from class: xj.a
            @Override // java.lang.Runnable
            public final void run() {
                SessionReplayProfilerView.a(this.a);
            }
        }, 100L);
        super.onDraw(canvas);
        a aVar = (a) a.f.getValue();
        a.b bVar = a.b.ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS;
        synchronized (aVar) {
            try {
                tl tlVar = (tl) aVar.c.get(bVar);
                List listA = tlVar != null ? tlVar.a() : null;
                if (listA == null) {
                    listA = CollectionsKt.emptyList();
                }
                ArrayList<h4.a> arrayList2 = new ArrayList();
                for (Object obj : listA) {
                    Long l = ((h4.a) obj).b;
                    arrayList2.add(obj);
                }
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (h4.a aVar2 : arrayList2) {
                    arrayList.add(new h4.a(aVar2.a, aVar2.b));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        List listTakeLast = CollectionsKt.takeLast(arrayList, 25);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
        Iterator it = listTakeLast.iterator();
        while (it.hasNext()) {
            arrayList3.add(Long.valueOf(((h4.a) it.next()).b.longValue()));
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float size = width / arrayList3.size();
        Long l2 = (Long) CollectionsKt.maxOrNull(arrayList3);
        float fLongValue = l2 != null ? l2.longValue() : 1.0f;
        float f = this.a;
        int i = 0;
        if (fLongValue >= f) {
            this.a = fLongValue;
        } else {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 >= 50) {
                float f2 = f * 0.8f;
                this.a = f2;
                if (f2 < fLongValue) {
                    this.a = fLongValue;
                    this.b = 0;
                }
            }
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
        int size2 = arrayList3.size();
        while (i < size2) {
            int i3 = i + 1;
            canvas.drawRect(i * size, height - ((((Number) arrayList3.get(i)).longValue() / this.a) * height), i3 * size, height, this.d);
            i = i3;
        }
        String str = "Max: " + ((int) this.a) + "ms";
        this.e.getFontMetrics(this.f);
        Paint.FontMetrics fontMetrics = this.f;
        float f3 = fontMetrics.bottom - fontMetrics.top;
        this.e.setTextAlign(Paint.Align.LEFT);
        canvas.drawText(str, 10.0f, f3, this.e);
        long jLongValue = ((Number) arrayList3.get(arrayList3.size() - 1)).longValue();
        float f4 = (jLongValue / this.a) * height;
        String strValueOf = String.valueOf((int) jLongValue);
        this.e.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText(strValueOf, width, (height - f4) - this.f.descent, this.e);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = RangesKt.coerceAtMost(l.e.DEFAULT_DRAG_ANIMATION_DURATION, size);
        } else if (mode != 1073741824) {
            size = 200;
        }
        setMeasuredDimension(size, size);
    }

    public /* synthetic */ SessionReplayProfilerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SessionReplayProfilerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#000000"));
        paint.setAlpha(100);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#4ECDC4"));
        paint2.setStyle(style);
        this.d = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(Color.parseColor("#6BFFB5"));
        paint3.setTextSize(40.0f);
        this.e = paint3;
        this.f = new Paint.FontMetrics();
    }
}
