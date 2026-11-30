package com.newrelic.agent.android.sessionReplay.compose;

import android.util.Log;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.media3.container.NalUnitUtil;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionBaseGetter;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ULong;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundNodeGetter.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0\u0015J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "Lcom/newrelic/agent/android/sessionReplay/internal/ReflectionBaseGetter;", "()V", "alphaField", "Ljava/lang/reflect/Field;", "brushField", "colorField", "shapeField", "areAllFieldsAvailable", "", "getAlpha", "", "node", "Landroidx/compose/ui/Modifier$Node;", "getBrush", "Landroidx/compose/ui/graphics/Brush;", "getColor", "Landroidx/compose/ui/graphics/Color;", "getColor-vNxB06k", "(Landroidx/compose/ui/Modifier$Node;)J", "getFieldAvailability", "", "", "getShape", "Landroidx/compose/ui/graphics/Shape;", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class BackgroundNodeGetter extends ReflectionBaseGetter {
    private static final String FIELD_ALPHA = "alpha";
    private static final String FIELD_BRUSH = "brush";
    private static final String FIELD_COLOR = "color";
    private static final String FIELD_SHAPE = "shape";
    private static final String LOG_TAG = "BackgroundNodeGetter";
    private static final String TARGET_CLASS_NAME = "androidx.compose.foundation.BackgroundNode";
    private final Field alphaField;
    private final Field brushField;
    private final Field colorField;
    private final Field shapeField;
    public static final int $stable = 8;

    public BackgroundNodeGetter() {
        super(TARGET_CLASS_NAME);
        this.colorField = getField("color");
        this.brushField = getField(FIELD_BRUSH);
        this.alphaField = getField(FIELD_ALPHA);
        this.shapeField = getField(FIELD_SHAPE);
    }

    /* JADX INFO: renamed from: getColor-vNxB06k, reason: not valid java name */
    public final long m632getColorvNxB06k(Modifier.Node node) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.colorField;
            String simpleName = null;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Long) {
                return Color.constructor-impl(ULong.constructor-impl(((Number) fieldValue).longValue()));
            }
            if (fieldValue instanceof ULong) {
                return Color.constructor-impl(((ULong) fieldValue).unbox-impl());
            }
            StringBuilder sb = new StringBuilder("Color field value is not Long/ULong: ");
            if (fieldValue != null && (cls = fieldValue.getClass()) != null) {
                simpleName = cls.getSimpleName();
            }
            Log.d(LOG_TAG, sb.append(simpleName).toString());
            return Color.Companion.getUnspecified-0d7_KjU();
        } catch (Exception e) {
            Log.w(LOG_TAG, "Error getting color from BackgroundNode", e);
            return Color.Companion.getUnspecified-0d7_KjU();
        }
    }

    public final Brush getBrush(Modifier.Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.brushField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Brush) {
                return (Brush) fieldValue;
            }
            if (fieldValue != null) {
                Log.d(LOG_TAG, "Brush field value is not Brush: " + fieldValue.getClass().getSimpleName());
            }
            return null;
        } catch (Exception e) {
            Log.w(LOG_TAG, "Error getting brush from BackgroundNode", e);
            return null;
        }
    }

    public final float getAlpha(Modifier.Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.alphaField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (!(fieldValue instanceof Float) && !(fieldValue instanceof Number)) {
                if (fieldValue != null) {
                    Log.d(LOG_TAG, "Alpha field value is not Float: " + fieldValue.getClass().getSimpleName());
                }
                return 1.0f;
            }
            return ((Number) fieldValue).floatValue();
        } catch (Exception e) {
            Log.w(LOG_TAG, "Error getting alpha from BackgroundNode", e);
            return 1.0f;
        }
    }

    public final Shape getShape(Modifier.Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.shapeField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Shape) {
                return (Shape) fieldValue;
            }
            if (fieldValue != null) {
                Log.d(LOG_TAG, "Shape field value is not Shape: " + fieldValue.getClass().getSimpleName());
            }
            return null;
        } catch (Exception e) {
            Log.w(LOG_TAG, "Error getting shape from BackgroundNode", e);
            return null;
        }
    }

    public final boolean areAllFieldsAvailable() {
        return (this.colorField == null || this.brushField == null || this.alphaField == null || this.shapeField == null) ? false : true;
    }

    public final Map<String, Boolean> getFieldAvailability() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("color", Boolean.valueOf(this.colorField != null));
        pairArr[1] = TuplesKt.to(FIELD_BRUSH, Boolean.valueOf(this.brushField != null));
        pairArr[2] = TuplesKt.to(FIELD_ALPHA, Boolean.valueOf(this.alphaField != null));
        pairArr[3] = TuplesKt.to(FIELD_SHAPE, Boolean.valueOf(this.shapeField != null));
        return MapsKt.mapOf(pairArr);
    }
}
