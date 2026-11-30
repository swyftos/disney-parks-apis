package com.newrelic.agent.android.sessionReplay.internal;

import android.util.Log;
import android.view.View;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.media3.container.NalUnitUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeViewReflectionUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposeViewReflectionUtils;", "", "()V", "LOG_TAG", "", "getSemanticsOwnerFromView", "Landroidx/compose/ui/semantics/SemanticsOwner;", "view", "Landroid/view/View;", "getUnmergedRootSemanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsOwner", "isAndroidComposeView", "", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class ComposeViewReflectionUtils {
    public static final int $stable = 0;
    public static final ComposeViewReflectionUtils INSTANCE = new ComposeViewReflectionUtils();
    private static final String LOG_TAG = "ComposeViewReflectionUtils";

    private ComposeViewReflectionUtils() {
    }

    public final SemanticsOwner getSemanticsOwnerFromView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Class<?> cls = Class.forName("androidx.compose.ui.platform.AndroidComposeView");
            if (!cls.isInstance(view)) {
                return null;
            }
            Object objInvoke = cls.getMethod("getSemanticsOwner", new Class[0]).invoke(view, new Object[0]);
            if (objInvoke instanceof SemanticsOwner) {
                return (SemanticsOwner) objInvoke;
            }
            return null;
        } catch (ClassNotFoundException e) {
            Log.w(LOG_TAG, "AndroidComposeView class not found. Compose may not be available.", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.w(LOG_TAG, "getSemanticsOwner method not found on AndroidComposeView", e2);
            return null;
        } catch (Exception e3) {
            Log.e(LOG_TAG, "Error getting SemanticsOwner from AndroidComposeView", e3);
            return null;
        }
    }

    public final SemanticsNode getUnmergedRootSemanticsNode(SemanticsOwner semanticsOwner) {
        Intrinsics.checkNotNullParameter(semanticsOwner, "semanticsOwner");
        try {
            Object objInvoke = semanticsOwner.getClass().getMethod("getUnmergedRootSemanticsNode", new Class[0]).invoke(semanticsOwner, new Object[0]);
            if (objInvoke instanceof SemanticsNode) {
                return (SemanticsNode) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException e) {
            Log.w(LOG_TAG, "getUnmergedRootSemanticsNode method not found on SemanticsOwner", e);
            return null;
        } catch (Exception e2) {
            Log.e(LOG_TAG, "Error getting unmerged root SemanticsNode", e2);
            return null;
        }
    }

    public final boolean isAndroidComposeView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            return Class.forName("androidx.compose.ui.platform.AndroidComposeView").isInstance(view);
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            Log.e(LOG_TAG, "Error checking if view is AndroidComposeView", e);
            return false;
        }
    }
}
