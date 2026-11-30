package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.ProgressData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/views/ProgressIndicator;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", ProgressData.KEY, "", "setProgress", "(I)V", "", "Landroid/widget/ImageView;", "progressImages", "Ljava/util/List;", "Landroid/view/View;", "bars", "Lz70/f;", "binding", "Lz70/f;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\ncom/disney/wdpro/support/views/ProgressIndicator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1#2:65\n1869#3,2:66\n1869#3,2:68\n1869#3,2:70\n1869#3,2:72\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\ncom/disney/wdpro/support/views/ProgressIndicator\n*L\n49#1:66,2\n52#1:68,2\n56#1:70,2\n59#1:72,2\n*E\n"})
public final class ProgressIndicator extends ConstraintLayout {
    private final List<View> bars;
    private final z70.f binding;
    private final List<ImageView> progressImages;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int MAX_PROGRESS = 3;

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.ProgressIndicator$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/views/ProgressIndicator$a;", "", "<init>", "()V", "", "MAX_PROGRESS", "I", "a", "()I", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return ProgressIndicator.MAX_PROGRESS;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        z70.f fVarC = z70.f.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        this.binding = fVarC;
        ImageView imageView = fVarC.progressIndicatorLevel1;
        Intrinsics.checkNotNullExpressionValue(imageView, "progressIndicatorLevel1");
        ImageView imageView2 = fVarC.progressIndicatorLevel2;
        Intrinsics.checkNotNullExpressionValue(imageView2, "progressIndicatorLevel2");
        ImageView imageView3 = fVarC.progressIndicatorLevel3;
        Intrinsics.checkNotNullExpressionValue(imageView3, "progressIndicatorLevel3");
        this.progressImages = CollectionsKt.listOf(new ImageView[]{imageView, imageView2, imageView3});
        View view = fVarC.progressIndicatorHorizontal1;
        Intrinsics.checkNotNullExpressionValue(view, "progressIndicatorHorizontal1");
        View view2 = fVarC.progressIndicatorHorizontal2;
        Intrinsics.checkNotNullExpressionValue(view2, "progressIndicatorHorizontal2");
        this.bars = CollectionsKt.listOf(new View[]{view, view2});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setProgress(int progress) {
        if (progress < 0 || progress > MAX_PROGRESS) {
            throw new IllegalArgumentException(("Progress value must be an integer between 1 and " + MAX_PROGRESS).toString());
        }
        Iterator it = CollectionsKt.take(this.progressImages, progress).iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageResource(j70.e.progress_indicator_circle_active);
        }
        Iterator it2 = CollectionsKt.takeLast(this.progressImages, MAX_PROGRESS - progress).iterator();
        while (it2.hasNext()) {
            ((ImageView) it2.next()).setImageResource(j70.e.progress_indicator_circle);
        }
        Iterator it3 = CollectionsKt.take(this.bars, progress - 1).iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).setBackgroundColor(androidx.core.content.a.getColor(getContext(), j70.c.snowball_active_blue));
        }
        Iterator it4 = CollectionsKt.takeLast(this.bars, MAX_PROGRESS - progress).iterator();
        while (it4.hasNext()) {
            ((View) it4.next()).setBackgroundColor(androidx.core.content.a.getColor(getContext(), j70.c.snowball_default_grey));
        }
    }
}
