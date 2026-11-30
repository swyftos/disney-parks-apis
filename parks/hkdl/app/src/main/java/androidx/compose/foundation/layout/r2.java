package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0001\nJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/r2;", "", "Lu3/t;", "layoutDirection", "Lu3/h;", "c", "(Lu3/t;)F", "d", "()F", "b", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface r2 {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u0012\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u0012\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u0012\u0004\b \u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u0012\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/r2$a;", "Landroidx/compose/foundation/layout/r2;", "Lu3/h;", "left", "top", "right", "bottom", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/t;", "layoutDirection", "c", "(Lu3/t;)F", "d", "()F", "b", "a", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "getLeft-D9Ej5fM$annotations", "()V", "getTop-D9Ej5fM$annotations", "getRight-D9Ej5fM$annotations", "getBottom-D9Ej5fM$annotations", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,477:1\n93#2,4:478\n113#3:482\n113#3:483\n113#3:484\n113#3:485\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n*L\n207#1:478,4\n200#1:482\n201#1:483\n202#1:484\n203#1:485\n*E\n"})
    public static final class a implements r2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final float left;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final float top;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final float right;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final float bottom;

        public /* synthetic */ a(float f6, float f7, float f8, float f9, DefaultConstructorMarker defaultConstructorMarker) {
            this(f6, f7, f8, f9);
        }

        @Override // androidx.compose.foundation.layout.r2
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getBottom() {
            return this.bottom;
        }

        @Override // androidx.compose.foundation.layout.r2
        public float b(u3.t layoutDirection) {
            return this.right;
        }

        @Override // androidx.compose.foundation.layout.r2
        public float c(u3.t layoutDirection) {
            return this.left;
        }

        @Override // androidx.compose.foundation.layout.r2
        /* JADX INFO: renamed from: d, reason: from getter */
        public float getTop() {
            return this.top;
        }

        public boolean equals(Object other) {
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return u3.h.l(this.left, aVar.left) && u3.h.l(this.top, aVar.top) && u3.h.l(this.right, aVar.right) && u3.h.l(this.bottom, aVar.bottom);
        }

        public int hashCode() {
            return (((((u3.h.m(this.left) * 31) + u3.h.m(this.top)) * 31) + u3.h.m(this.right)) * 31) + u3.h.m(this.bottom);
        }

        public String toString() {
            return "PaddingValues.Absolute(left=" + ((Object) u3.h.n(this.left)) + ", top=" + ((Object) u3.h.n(this.top)) + ", right=" + ((Object) u3.h.n(this.right)) + ", bottom=" + ((Object) u3.h.n(this.bottom)) + ')';
        }

        private a(float f6, float f7, float f8, float f9) {
            this.left = f6;
            this.top = f7;
            this.right = f8;
            this.bottom = f9;
            if (!((f6 >= 0.0f) & (f7 >= 0.0f) & (f8 >= 0.0f)) || !(f9 >= 0.0f)) {
                g0.a.a("Padding must be non-negative");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    float getBottom();

    float b(u3.t layoutDirection);

    float c(u3.t layoutDirection);

    /* JADX INFO: renamed from: d */
    float getTop();
}
