package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ReflectionUtils {
    public static Paint getFillPaint(GradientDrawable gradientDrawable) {
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mFillPaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Paint getStrokePaint(GradientDrawable gradientDrawable) {
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mStrokePaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static LayoutNode getLayoutNode(SemanticsNode semanticsNode) {
        try {
            Field declaredField = SemanticsNode.class.getDeclaredField("layoutNode");
            declaredField.setAccessible(true);
            return (LayoutNode) declaredField.get(semanticsNode);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Placeable getPlaceable(LayoutNode layoutNode) {
        try {
            Field declaredField = LayoutNode.class.getDeclaredField("_innerLayerCoordinator");
            declaredField.setAccessible(true);
            return (Placeable) declaredField.get(layoutNode);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static float getPaddingTop(Modifier modifier) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.PaddingElement").getDeclaredField(ComposeSessionReplayConstants.CSS.TOP);
            declaredField.setAccessible(true);
            return ((Float) declaredField.get(modifier)).floatValue();
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float getPaddingBottom(Modifier modifier) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.PaddingElement").getDeclaredField("bottom");
            declaredField.setAccessible(true);
            return ((Float) declaredField.get(modifier)).floatValue();
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float getPaddingStart(Modifier modifier) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.PaddingElement").getDeclaredField(TtmlNode.START);
            declaredField.setAccessible(true);
            return ((Float) declaredField.get(modifier)).floatValue();
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float getPaddingEnd(Modifier modifier) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.PaddingElement").getDeclaredField(TtmlNode.END);
            declaredField.setAccessible(true);
            return ((Float) declaredField.get(modifier)).floatValue();
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }
}
