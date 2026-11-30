package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.media3.container.NalUnitUtil;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SemanticsNodeUtil.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil;", "", "()V", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class SemanticsNodeUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<BackgroundNodeGetter> backgroundNodeGetter$delegate = LazyKt.lazy(new Function0<BackgroundNodeGetter>() { // from class: com.newrelic.agent.android.sessionReplay.compose.SemanticsNodeUtil$Companion$backgroundNodeGetter$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final BackgroundNodeGetter m638invoke() {
            return new BackgroundNodeGetter();
        }
    });

    /* JADX INFO: compiled from: SemanticsNodeUtil.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u0019R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil$Companion;", "", "()V", "backgroundNodeGetter", "Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "getBackgroundNodeGetter", "()Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "backgroundNodeGetter$delegate", "Lkotlin/Lazy;", "getBackgroundAlpha", "", "node", "Landroidx/compose/ui/Modifier$Node;", "getBackgroundColor", "", "modifier", "Landroidx/compose/ui/Modifier;", "getBackgroundColorFromNode", "getBackgroundGetter", "getBackgroundShape", "Landroidx/compose/ui/graphics/Shape;", "hasGradientBackground", "", "hasVisibleBackground", "isNodePositionUnAvailable", "Landroidx/compose/ui/semantics/SemanticsNode;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final BackgroundNodeGetter getBackgroundNodeGetter() {
            return (BackgroundNodeGetter) SemanticsNodeUtil.backgroundNodeGetter$delegate.getValue();
        }

        public final boolean isNodePositionUnAvailable(SemanticsNode node) {
            Intrinsics.checkNotNullParameter(node, "node");
            return Offset.equals-impl0(node.getPositionInRoot-F1C5BW0(), Offset.Companion.getZero-F1C5BW0()) && node.getChildren().isEmpty();
        }

        public final String getBackgroundColor(Modifier modifier) throws ClassNotFoundException {
            try {
                Field declaredField = Class.forName(ComposeSessionReplayConstants.ReflectionFields.BACKGROUND_ELEMENT_CLASS).getDeclaredField("color");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(modifier);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                String hexString = Integer.toHexString(ColorKt.toArgb-8_81llA(Color.constructor-impl(ULong.constructor-impl(((Long) obj).longValue()))));
                if (hexString.length() > 2) {
                    Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                    String strSubstring = hexString.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return strSubstring;
                }
                return ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (NoSuchFieldException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        public final String getBackgroundColorFromNode(Modifier.Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (!getBackgroundNodeGetter().isInstance(node)) {
                    return null;
                }
                long jM632getColorvNxB06k = getBackgroundNodeGetter().m632getColorvNxB06k(node);
                if (!Color.equals-impl0(jM632getColorvNxB06k, Color.Companion.getUnspecified-0d7_KjU())) {
                    String hexString = Integer.toHexString(ColorKt.toArgb-8_81llA(jM632getColorvNxB06k));
                    if (hexString.length() > 2) {
                        Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                        String strSubstring = hexString.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        return strSubstring;
                    }
                    return ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        public final float getBackgroundAlpha(Modifier.Node node) {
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

        public final boolean hasGradientBackground(Modifier.Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                return getBackgroundNodeGetter().isInstance(node) && getBackgroundNodeGetter().getBrush(node) != null;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public final boolean hasVisibleBackground(Modifier.Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            try {
                if (!getBackgroundNodeGetter().isInstance(node) || getBackgroundNodeGetter().getAlpha(node) == 0.0f) {
                    return false;
                }
                if (getBackgroundNodeGetter().getBrush(node) != null) {
                    return true;
                }
                long jM632getColorvNxB06k = getBackgroundNodeGetter().m632getColorvNxB06k(node);
                return (Color.equals-impl0(jM632getColorvNxB06k, Color.Companion.getUnspecified-0d7_KjU()) || Color.equals-impl0(jM632getColorvNxB06k, Color.Companion.getTransparent-0d7_KjU())) ? false : true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        public final Shape getBackgroundShape(Modifier.Node node) {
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

        public final BackgroundNodeGetter getBackgroundGetter() {
            return getBackgroundNodeGetter();
        }
    }
}
