package com.disney.wdpro.mmdp.changetheme.custom.scroll;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.mmdp.changetheme.di.MmdpChangeDesignModule;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior;", "", "elevationWhenChildUnder", "", "elevationWhenNothingUnder", "<init>", "(FF)V", "onRecyclerScrolled", "", "generalListLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "viewToIncreaseShadowOn", "Landroid/view/View;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class HeaderShadowBehavior {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int FIRST_RECYCLER_VIEW_CHILD_POSITION = 0;
    private final float elevationWhenChildUnder;
    private final float elevationWhenNothingUnder;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/scroll/HeaderShadowBehavior$Companion;", "", "<init>", "()V", "FIRST_RECYCLER_VIEW_CHILD_POSITION", "", "getFIRST_RECYCLER_VIEW_CHILD_POSITION", "()I", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getFIRST_RECYCLER_VIEW_CHILD_POSITION() {
            return HeaderShadowBehavior.FIRST_RECYCLER_VIEW_CHILD_POSITION;
        }

        private Companion() {
        }
    }

    @Inject
    public HeaderShadowBehavior(@Named(MmdpChangeDesignModule.ELEVATION_WHEN_CHILD_UNDER) float f, @Named(MmdpChangeDesignModule.ELEVATION_WHEN_NOTHING_UNDER) float f2) {
        this.elevationWhenChildUnder = f;
        this.elevationWhenNothingUnder = f2;
    }

    public final void onRecyclerScrolled(@NotNull LinearLayoutManager generalListLayoutManager, @NotNull View viewToIncreaseShadowOn) {
        Intrinsics.checkNotNullParameter(generalListLayoutManager, "generalListLayoutManager");
        Intrinsics.checkNotNullParameter(viewToIncreaseShadowOn, "viewToIncreaseShadowOn");
        if (FIRST_RECYCLER_VIEW_CHILD_POSITION != generalListLayoutManager.findFirstCompletelyVisibleItemPosition()) {
            viewToIncreaseShadowOn.setElevation(this.elevationWhenChildUnder);
        } else {
            viewToIncreaseShadowOn.setElevation(this.elevationWhenNothingUnder);
        }
    }
}
