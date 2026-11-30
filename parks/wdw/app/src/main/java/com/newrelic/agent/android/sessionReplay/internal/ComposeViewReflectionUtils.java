package com.newrelic.agent.android.sessionReplay.internal;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import g3.v;
import g3.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposeViewReflectionUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "Lg3/y;", "getSemanticsOwnerFromView", "(Landroid/view/View;)Lg3/y;", "semanticsOwner", "Lg3/v;", "getUnmergedRootSemanticsNode", "(Lg3/y;)Lg3/v;", "", "isAndroidComposeView", "(Landroid/view/View;)Z", "", "LOG_TAG", "Ljava/lang/String;", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ComposeViewReflectionUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ComposeViewReflectionUtils INSTANCE = new ComposeViewReflectionUtils();

    @NotNull
    private static final String LOG_TAG = "ComposeViewReflectionUtils";

    private ComposeViewReflectionUtils() {
    }

    @Nullable
    public final y getSemanticsOwnerFromView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            AndroidComposeView.a aVar = AndroidComposeView.c1;
            if (AndroidComposeView.class.isInstance(view)) {
                Object objInvoke = AndroidComposeView.class.getMethod("getSemanticsOwner", null).invoke(view, null);
                if (objInvoke instanceof y) {
                    return (y) objInvoke;
                }
            }
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
        }
        return null;
    }

    @Nullable
    public final v getUnmergedRootSemanticsNode(@NotNull y semanticsOwner) {
        Intrinsics.checkNotNullParameter(semanticsOwner, "semanticsOwner");
        try {
            Object objInvoke = semanticsOwner.getClass().getMethod("getUnmergedRootSemanticsNode", null).invoke(semanticsOwner, null);
            if (objInvoke instanceof v) {
                return (v) objInvoke;
            }
        } catch (NoSuchMethodException | Exception unused) {
        }
        return null;
    }

    public final boolean isAndroidComposeView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            AndroidComposeView.a aVar = AndroidComposeView.c1;
            return AndroidComposeView.class.isInstance(view);
        } catch (ClassNotFoundException | Exception unused) {
            return false;
        }
    }
}
