package com.disney.wdpro.recommender.services.model;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderAccessibilityUtils;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderAccessibilityUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderAccessibilityUtils$Companion;", "", "<init>", "()V", "catchAccessibilityClicks", "", "view", "Landroid/view/View;", "keepExistingOnClickListener", "", "requestAccessibilityFocus", "announceContentDescription", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void catchAccessibilityClicks$default(Companion companion, View view, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            companion.catchAccessibilityClicks(view, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void catchAccessibilityClicks$lambda$0(View view) {
        }

        public final void announceContentDescription(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.sendAccessibilityEvent(16384);
        }

        public final void catchAccessibilityClicks(@NotNull View view, boolean keepExistingOnClickListener) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!keepExistingOnClickListener) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.utils.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RecommenderAccessibilityUtils.Companion.catchAccessibilityClicks$lambda$0(view2);
                    }
                });
            }
            view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderAccessibilityUtils$Companion$catchAccessibilityClicks$2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, RecommenderThemerConstants.HOST);
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                    info.setClickable(false);
                }
            });
        }

        public final void requestAccessibilityFocus(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.sendAccessibilityEvent(8);
        }

        private Companion() {
        }
    }
}
