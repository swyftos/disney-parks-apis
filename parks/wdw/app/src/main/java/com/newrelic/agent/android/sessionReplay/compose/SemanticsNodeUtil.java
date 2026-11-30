package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import g3.v;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil;", "", "()V", "Companion", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class SemanticsNodeUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<BackgroundNodeGetter> backgroundNodeGetter$delegate = LazyKt.lazy(new Function0<BackgroundNodeGetter>() { // from class: com.newrelic.agent.android.sessionReplay.compose.SemanticsNodeUtil$Companion$backgroundNodeGetter$2
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final BackgroundNodeGetter m185invoke() {
            return new BackgroundNodeGetter();
        }
    });

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil$Companion;", "", "<init>", "()V", "Lg3/v;", "node", "", "isNodePositionUnAvailable", "(Lg3/v;)Z", "Landroidx/compose/ui/e;", "modifier", "", "getBackgroundColor", "(Landroidx/compose/ui/e;)Ljava/lang/String;", "Landroidx/compose/ui/e$c;", "getBackgroundColorFromNode", "(Landroidx/compose/ui/e$c;)Ljava/lang/String;", "", "getBackgroundAlpha", "(Landroidx/compose/ui/e$c;)F", "hasGradientBackground", "(Landroidx/compose/ui/e$c;)Z", "hasVisibleBackground", "Landroidx/compose/ui/graphics/x1;", "getBackgroundShape", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/graphics/x1;", "Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "getBackgroundGetter", "()Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "backgroundNodeGetter$delegate", "Lkotlin/Lazy;", "getBackgroundNodeGetter", "backgroundNodeGetter", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final BackgroundNodeGetter getBackgroundNodeGetter() {
            return (BackgroundNodeGetter) SemanticsNodeUtil.backgroundNodeGetter$delegate.getValue();
        }

        public final float getBackgroundAlpha(@NotNull e.c node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (getBackgroundNodeGetter().isInstance(node)) {
                    return getBackgroundNodeGetter().getAlpha(node);
                }
                return 1.0f;
            } catch (Exception e) {
                e.printStackTrace();
                return 1.0f;
            }
        }

        @Nullable
        public final String getBackgroundColor(@Nullable e modifier) throws ClassNotFoundException {
            try {
                Field declaredField = Class.forName(ComposeSessionReplayConstants.ReflectionFields.BACKGROUND_ELEMENT_CLASS).getDeclaredField("color");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(modifier);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                String hexString = Integer.toHexString(k0.j(i0.n(ULong.constructor-impl(((Long) obj).longValue()))));
                if (hexString.length() <= 2) {
                    return ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
                }
                Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                String strSubstring = hexString.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                return strSubstring;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        @Nullable
        public final String getBackgroundColorFromNode(@NotNull e.c node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (!getBackgroundNodeGetter().isInstance(node)) {
                    return null;
                }
                long jM180getColorvNxB06k = getBackgroundNodeGetter().m180getColorvNxB06k(node);
                if (!i0.s(jM180getColorvNxB06k, i0.b.j())) {
                    String hexString = Integer.toHexString(k0.j(jM180getColorvNxB06k));
                    if (hexString.length() <= 2) {
                        return ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
                    }
                    Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                    String strSubstring = hexString.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @NotNull
        public final BackgroundNodeGetter getBackgroundGetter() {
            return getBackgroundNodeGetter();
        }

        @Nullable
        public final x1 getBackgroundShape(@NotNull e.c node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (getBackgroundNodeGetter().isInstance(node)) {
                    return getBackgroundNodeGetter().getShape(node);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public final boolean hasGradientBackground(@NotNull e.c node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                return getBackgroundNodeGetter().isInstance(node) && getBackgroundNodeGetter().getBrush(node) != null;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public final boolean hasVisibleBackground(@NotNull e.c node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (!getBackgroundNodeGetter().isInstance(node) || getBackgroundNodeGetter().getAlpha(node) == 0.0f) {
                    return false;
                }
                if (getBackgroundNodeGetter().getBrush(node) != null) {
                    return true;
                }
                long jM180getColorvNxB06k = getBackgroundNodeGetter().m180getColorvNxB06k(node);
                i0.a aVar = i0.b;
                return (i0.s(jM180getColorvNxB06k, aVar.j()) || i0.s(jM180getColorvNxB06k, aVar.i())) ? false : true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public final boolean isNodePositionUnAvailable(@NotNull v node) {
            Intrinsics.checkNotNullParameter(node, "node");
            return h2.e.j(node.u(), h2.e.b.c()) && node.m().isEmpty();
        }

        private Companion() {
        }
    }
}
