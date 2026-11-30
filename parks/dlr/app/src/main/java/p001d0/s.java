package p001d0;

import a0.k;
import a0.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\b8WX\u0097\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Ld0/s;", "", "", "offset", "size", "containerSize", "b", "(FFF)F", "La0/k;", "a", "()La0/k;", "getScrollAnimationSpec$annotations", "()V", "scrollAnimationSpec", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f10930a;

    /* JADX INFO: renamed from: d0.s$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"Ld0/s$a;", "", "<init>", "()V", "", "offset", "size", "containerSize", "a", "(FFF)F", "La0/k;", "b", "La0/k;", "c", "()La0/k;", "DefaultScrollAnimationSpec", "Ld0/s;", "Ld0/s;", "()Ld0/s;", "DefaultBringIntoViewSpec", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f10930a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final k<Float> DefaultScrollAnimationSpec = l.j(0.0f, 0.0f, null, 7, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final s DefaultBringIntoViewSpec = new C0142a();

        /* JADX INFO: renamed from: d0.s$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"d0/s$a$a", "Ld0/s;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0142a implements s {
            C0142a() {
            }
        }

        private Companion() {
        }

        public final float a(float offset, float size, float containerSize) {
            float f6 = size + offset;
            if (offset >= 0.0f && f6 <= containerSize) {
                return 0.0f;
            }
            if (offset < 0.0f && f6 > containerSize) {
                return 0.0f;
            }
            float f7 = f6 - containerSize;
            return Math.abs(offset) < Math.abs(f7) ? offset : f7;
        }

        @NotNull
        public final s b() {
            return DefaultBringIntoViewSpec;
        }

        @NotNull
        public final k<Float> c() {
            return DefaultScrollAnimationSpec;
        }
    }

    @Deprecated(message = "Animation spec customization is no longer supported.")
    @NotNull
    default k<Float> a() {
        return INSTANCE.c();
    }

    default float b(float offset, float size, float containerSize) {
        return INSTANCE.a(offset, size, containerSize);
    }
}
