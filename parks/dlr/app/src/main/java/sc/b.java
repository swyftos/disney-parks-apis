package sc;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0005\n\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\r\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lsc/b;", "", "<init>", "()V", "Lsc/b$b;", "b", "Lsc/b$b;", "()Lsc/b$b;", "padding", "Lsc/b$d;", "c", "Lsc/b$d;", "()Lsc/b$d;", "spacing", "Lsc/b$a;", "d", "Lsc/b$a;", "a", "()Lsc/b$a;", "button", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceTheme.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,111:1\n154#2:112\n154#2:113\n154#2:114\n154#2:115\n154#2:116\n154#2:117\n154#2:118\n154#2:119\n154#2:120\n154#2:121\n*S KotlinDebug\n*F\n+ 1 AssuranceTheme.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions\n*L\n61#1:112\n62#1:113\n63#1:114\n64#1:115\n65#1:116\n66#1:117\n70#1:118\n71#1:119\n72#1:120\n73#1:121\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final C0087b padding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final d spacing;

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final a button = new a(new c(32, 40, 48, 56, 64), new c(40, 80, 120, 160, 200));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lsc/b$a;", "", "Lsc/b$c;", "height", "width", "<init>", "(Lsc/b$c;Lsc/b$c;)V", "a", "Lsc/b$c;", "()Lsc/b$c;", "b", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final c height;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final c width;

        public a(@NotNull c cVar, @NotNull c cVar2) {
            Intrinsics.checkNotNullParameter(cVar, "height");
            Intrinsics.checkNotNullParameter(cVar2, "width");
            this.height = cVar;
            this.width = cVar2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getHeight() {
            return this.height;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final c getWidth() {
            return this.width;
        }
    }

    /* JADX INFO: renamed from: sc.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\u000eR \u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000b\u0010\u000eR \u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0011\u0010\u000eR \u0010\b\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0012\u0010\u000e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Lsc/b$b;", "", "Lx3/h;", "xSmall", "small", "medium", "large", "xLarge", "xxLarge", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "F", "e", "()F", "b", "c", "d", "f", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0087b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float xSmall;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float small;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float medium;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float large;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final float xLarge;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final float xxLarge;

        public /* synthetic */ C0087b(float f, float f2, float f3, float f4, float f5, float f6, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, f3, f4, f5, f6);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getLarge() {
            return this.large;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getMedium() {
            return this.medium;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getSmall() {
            return this.small;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getXLarge() {
            return this.xLarge;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final float getXSmall() {
            return this.xSmall;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final float getXxLarge() {
            return this.xxLarge;
        }

        private C0087b(float f, float f2, float f3, float f4, float f5, float f6) {
            this.xSmall = f;
            this.small = f2;
            this.medium = f3;
            this.large = f4;
            this.xLarge = f5;
            this.xxLarge = f6;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lsc/b$c;", "", "", "small", "medium", "large", "xLarge", "xxLarge", "<init>", "(IIIII)V", "a", "I", "c", "()I", "b", "d", "getXLarge", "e", "getXxLarge", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int small;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int medium;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int large;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int xLarge;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int xxLarge;

        public c(int i, int i2, int i3, int i4, int i5) {
            this.small = i;
            this.medium = i2;
            this.large = i3;
            this.xLarge = i4;
            this.xxLarge = i5;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLarge() {
            return this.large;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMedium() {
            return this.medium;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getSmall() {
            return this.small;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B*\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR \u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR \u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Lsc/b$d;", "", "Lx3/h;", "small", "medium", "large", "xLarge", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "F", "b", "()F", "c", "getLarge-D9Ej5fM", "d", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float small;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float medium;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float large;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float xLarge;

        public /* synthetic */ d(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, f3, f4);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getMedium() {
            return this.medium;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getSmall() {
            return this.small;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getXLarge() {
            return this.xLarge;
        }

        private d(float f, float f2, float f3, float f4) {
            this.small = f;
            this.medium = f2;
            this.large = f3;
            this.xLarge = f4;
        }
    }

    static {
        float f = 24;
        float f2 = 32;
        float f3 = 64;
        padding = new C0087b(h.h(4), h.h(8), h.h(16), h.h(f), h.h(f2), h.h(f3), null);
        spacing = new d(h.h(20), h.h(f), h.h(f2), h.h(f3), null);
    }

    private b() {
    }

    @NotNull
    public final a a() {
        return button;
    }

    @NotNull
    public final C0087b b() {
        return padding;
    }

    @NotNull
    public final d c() {
        return spacing;
    }
}
