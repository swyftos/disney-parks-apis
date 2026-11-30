package z2;

import androidx.compose.ui.e;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Loi/b;", "Loi/f;", "<init>", "()V", "Landroidx/compose/ui/e$c;", "node", "Landroidx/compose/ui/graphics/i0;", "e", "(Landroidx/compose/ui/e$c;)J", "Landroidx/compose/ui/graphics/a0;", "d", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/graphics/a0;", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Landroidx/compose/ui/e$c;)F", "Landroidx/compose/ui/graphics/x1;", "f", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/graphics/x1;", "Ljava/lang/reflect/Field;", "Ljava/lang/reflect/Field;", "colorField", "brushField", "g", "alphaField", "h", "shapeField", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackgroundNodeGetter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundNodeGetter.kt\ncom/contentsquare/android/compose/utils/BackgroundNodeGetter\n+ 2 ReflectionBaseGetter.kt\ncom/contentsquare/android/compose/utils/ReflectionBaseGetter\n*L\n1#1,28:1\n52#2,3:29\n52#2,3:32\n52#2,3:35\n52#2,3:38\n*S KotlinDebug\n*F\n+ 1 BackgroundNodeGetter.kt\ncom/contentsquare/android/compose/utils/BackgroundNodeGetter\n*L\n18#1:29,3\n22#1:32,3\n24#1:35,3\n26#1:38,3\n*E\n"})
public final class b extends f {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final Field colorField;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final Field brushField;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final Field alphaField;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final Field shapeField;

    public b() {
        super("androidx.compose.foundation.BackgroundNode");
        this.colorField = a("color");
        this.brushField = a("brush");
        this.alphaField = a("alpha");
        this.shapeField = a("shape");
    }

    public final float c(e.c node) {
        Object obj;
        Intrinsics.checkNotNullParameter(node, "node");
        Field field = this.alphaField;
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = field != null ? field.get(node) : null;
            if (!(obj2 instanceof Float)) {
                obj2 = null;
            }
            obj = Result.constructor-impl((Float) obj2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Float f = (Float) (Result.isFailure-impl(obj) ? null : obj);
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Nullable
    public final a0 d(e.c node) {
        Object obj;
        Intrinsics.checkNotNullParameter(node, "node");
        Field field = this.brushField;
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = field != null ? field.get(node) : null;
            if (!(obj2 instanceof a0)) {
                obj2 = null;
            }
            obj = Result.constructor-impl((a0) obj2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return (a0) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final long e(e.c node) {
        Object obj;
        Intrinsics.checkNotNullParameter(node, "node");
        Field field = this.colorField;
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = field != null ? field.get(node) : null;
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            obj = Result.constructor-impl((Long) obj2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Long l = (Long) (Result.isFailure-impl(obj) ? null : obj);
        return l != null ? i0.n(ULong.constructor-impl(l.longValue())) : i0.b.j();
    }

    @Nullable
    public final x1 f(e.c node) {
        Object obj;
        Intrinsics.checkNotNullParameter(node, "node");
        Field field = this.shapeField;
        try {
            Result.Companion companion = Result.Companion;
            Object obj2 = field != null ? field.get(node) : null;
            if (!(obj2 instanceof x1)) {
                obj2 = null;
            }
            obj = Result.constructor-impl((x1) obj2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return (x1) (Result.isFailure-impl(obj) ? null : obj);
    }
}
