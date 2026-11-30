package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/views/ProgressIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bars", "", "Landroid/view/View;", "progressImages", "Landroid/widget/ImageView;", "setProgress", "", "progress", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProgressIndicator extends ConstraintLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_PROGRESS = 3;
    public Map<Integer, View> _$_findViewCache;
    private final List<View> bars;
    private final List<ImageView> progressImages;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: compiled from: ProgressIndicator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/views/ProgressIndicator$Companion;", "", "()V", "MAX_PROGRESS", "", "getMAX_PROGRESS", "()I", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getMAX_PROGRESS() {
            return ProgressIndicator.MAX_PROGRESS;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProgressIndicator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.progress_indicator, (ViewGroup) this, true);
        this.progressImages = CollectionsKt.listOf(new ImageView[]{(ImageView) _$_findCachedViewById(R.id.progress_indicator_level_1), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_2), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_3)});
        this.bars = CollectionsKt.listOf(new View[]{_$_findCachedViewById(R.id.progress_indicator_horizontal_1), _$_findCachedViewById(R.id.progress_indicator_horizontal_2)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this._$_findViewCache = new LinkedHashMap();
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.progress_indicator, (ViewGroup) this, true);
        this.progressImages = CollectionsKt.listOf(new ImageView[]{(ImageView) _$_findCachedViewById(R.id.progress_indicator_level_1), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_2), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_3)});
        this.bars = CollectionsKt.listOf(new View[]{_$_findCachedViewById(R.id.progress_indicator_horizontal_1), _$_findCachedViewById(R.id.progress_indicator_horizontal_2)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this._$_findViewCache = new LinkedHashMap();
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.progress_indicator, (ViewGroup) this, true);
        this.progressImages = CollectionsKt.listOf(new ImageView[]{(ImageView) _$_findCachedViewById(R.id.progress_indicator_level_1), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_2), (ImageView) _$_findCachedViewById(R.id.progress_indicator_level_3)});
        this.bars = CollectionsKt.listOf(new View[]{_$_findCachedViewById(R.id.progress_indicator_horizontal_1), _$_findCachedViewById(R.id.progress_indicator_horizontal_2)});
    }

    public final void setProgress(int progress) {
        if (progress < 0 || progress > MAX_PROGRESS) {
            throw new IllegalArgumentException(("Progress value must be an integer between 1 and " + MAX_PROGRESS).toString());
        }
        Iterator it = CollectionsKt.take(this.progressImages, progress).iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageResource(R.drawable.progress_indicator_circle_active);
        }
        Iterator it2 = CollectionsKt.takeLast(this.progressImages, MAX_PROGRESS - progress).iterator();
        while (it2.hasNext()) {
            ((ImageView) it2.next()).setImageResource(R.drawable.progress_indicator_circle);
        }
        Iterator it3 = CollectionsKt.take(this.bars, progress - 1).iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).setBackgroundColor(ContextCompat.getColor(getContext(), R.color.snowball_active_blue));
        }
        Iterator it4 = CollectionsKt.takeLast(this.bars, MAX_PROGRESS - progress).iterator();
        while (it4.hasNext()) {
            ((View) it4.next()).setBackgroundColor(ContextCompat.getColor(getContext(), R.color.snowball_default_grey));
        }
    }
}
