package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionBaseGetter;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ULong;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "Lcom/newrelic/agent/android/sessionReplay/internal/ReflectionBaseGetter;", "<init>", "()V", "Landroidx/compose/ui/e$c;", "node", "Landroidx/compose/ui/graphics/i0;", "getColor-vNxB06k", "(Landroidx/compose/ui/e$c;)J", "getColor", "Landroidx/compose/ui/graphics/a0;", "getBrush", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/graphics/a0;", "", "getAlpha", "(Landroidx/compose/ui/e$c;)F", "Landroidx/compose/ui/graphics/x1;", "getShape", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/graphics/x1;", "", "areAllFieldsAvailable", "()Z", "", "", "getFieldAvailability", "()Ljava/util/Map;", "Ljava/lang/reflect/Field;", "colorField", "Ljava/lang/reflect/Field;", "brushField", "alphaField", "shapeField", "Companion", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class BackgroundNodeGetter extends ReflectionBaseGetter {

    @NotNull
    private static final String FIELD_ALPHA = "alpha";

    @NotNull
    private static final String FIELD_BRUSH = "brush";

    @NotNull
    private static final String FIELD_COLOR = "color";

    @NotNull
    private static final String FIELD_SHAPE = "shape";

    @NotNull
    private static final String LOG_TAG = "BackgroundNodeGetter";

    @NotNull
    private static final String TARGET_CLASS_NAME = "androidx.compose.foundation.BackgroundNode";

    @Nullable
    private final Field alphaField;

    @Nullable
    private final Field brushField;

    @Nullable
    private final Field colorField;

    @Nullable
    private final Field shapeField;
    public static final int $stable = 8;

    public BackgroundNodeGetter() {
        super(TARGET_CLASS_NAME);
        this.colorField = getField("color");
        this.brushField = getField(FIELD_BRUSH);
        this.alphaField = getField(FIELD_ALPHA);
        this.shapeField = getField(FIELD_SHAPE);
    }

    public final boolean areAllFieldsAvailable() {
        return (this.colorField == null || this.brushField == null || this.alphaField == null || this.shapeField == null) ? false : true;
    }

    public final float getAlpha(@NotNull e.c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.alphaField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if ((fieldValue instanceof Float) || (fieldValue instanceof Number)) {
                return ((Number) fieldValue).floatValue();
            }
            return 1.0f;
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final a0 getBrush(@NotNull e.c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.brushField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof a0) {
                return (a0) fieldValue;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: getColor-vNxB06k, reason: not valid java name */
    public final long m180getColorvNxB06k(@NotNull e.c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.colorField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Long) {
                return i0.n(ULong.constructor-impl(((Number) fieldValue).longValue()));
            }
            return fieldValue instanceof ULong ? i0.n(((ULong) fieldValue).unbox-impl()) : i0.b.j();
        } catch (Exception unused) {
            return i0.b.j();
        }
    }

    @NotNull
    public final Map<String, Boolean> getFieldAvailability() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("color", Boolean.valueOf(this.colorField != null)), TuplesKt.to(FIELD_BRUSH, Boolean.valueOf(this.brushField != null)), TuplesKt.to(FIELD_ALPHA, Boolean.valueOf(this.alphaField != null)), TuplesKt.to(FIELD_SHAPE, Boolean.valueOf(this.shapeField != null))});
    }

    @Nullable
    public final x1 getShape(@NotNull e.c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        try {
            Field field = this.shapeField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof x1) {
                return (x1) fieldValue;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
