package a0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR,\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000e\u0010\u000fRM\u0010\u001c\u001a8\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Luk0/f;", Utils.Str.EMPTY_STRING, "<init>", "()V", "La0/k;", Utils.Str.EMPTY_STRING, "b", "La0/k;", "()La0/k;", "SpringAnimationSpec", "Lkotlin/Function1;", "Luk0/h;", "c", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "getMaximumFlingDistance$annotations", "MaximumFlingDistance", "Lkotlin/Function3;", Utils.Str.EMPTY_STRING, "Lkotlin/ParameterName;", "name", SpellCheckPlugin.START_INDEX_KEY, "targetIndex", "d", "Lkotlin/jvm/functions/Function3;", "getSnapIndex", "()Lkotlin/jvm/functions/Function3;", "SnapIndex", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class f {

    @NotNull
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final k<Float> SpringAnimationSpec = l.j(0.0f, 400.0f, (Object) null, 5, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Function1<h, Float> MaximumFlingDistance = a.l;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Function3<h, Integer, Integer, Integer> SnapIndex = b.l;
    public static final int e = 8;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Luk0/h;", "it", Utils.Str.EMPTY_STRING, "a", "(Luk0/h;)Ljava/lang/Float;"}, k = 3, mv = {1, 6, 0})
    static final class a extends Lambda implements Function1<h, Float> {
        public static final a l = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull h it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(Float.MAX_VALUE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Luk0/h;", "<anonymous parameter 0>", Utils.Str.EMPTY_STRING, "<anonymous parameter 1>", "targetIndex", "a", "(Luk0/h;II)Ljava/lang/Integer;"}, k = 3, mv = {1, 6, 0})
    static final class b extends Lambda implements Function3<h, Integer, Integer, Integer> {
        public static final b l = new b();

        b() {
            super(3);
        }

        @NotNull
        public final Integer a(@NotNull h noName_0, int i, int i2) {
            Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
            return Integer.valueOf(i2);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(h hVar, Integer num, Integer num2) {
            return a(hVar, num.intValue(), num2.intValue());
        }
    }

    private f() {
    }

    @NotNull
    public final Function1<h, Float> a() {
        return MaximumFlingDistance;
    }

    @NotNull
    public final k<Float> b() {
        return SpringAnimationSpec;
    }
}
