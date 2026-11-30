package p001qc;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00132\u00020\u0001:\u0004\u000b\u000f\u0011\u0014B0\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\u0082\u0001\u0003\u0017\u0018\u0019\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Lqc/c;", "", "", "text", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "foregroundColor", "", "clickable", "<init>", "(IJJZ)V", "a", "I", "f", "()I", "b", "J", "c", "()J", "e", "d", "Z", "()Z", "Lqc/c$b;", "Lqc/c$c;", "Lqc/c$d;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long f = k0.d(4278619364L);
    private static final long g = k0.d(4282928720L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long foregroundColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean clickable;

    /* JADX INFO: renamed from: qc.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u000e\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Lqc/c$a;", "", "<init>", "()V", "Ljc/c;", "connectionState", "Lqc/c;", "a", "(Ljc/c;)Lqc/c;", "Landroidx/compose/ui/graphics/i0;", "activeBackgroundColor", "J", "b", "()J", "inactiveBackgroundColor", "c", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nProgressButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressButton.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/ButtonState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull jc.c connectionState) {
            Intrinsics.checkNotNullParameter(connectionState, "connectionState");
            if (connectionState instanceof jc.c.Disconnected) {
                if (((jc.c.Disconnected) connectionState).getError() != null) {
                    return new C0078c(0L, 0L, false, 7, null);
                }
                return new b(0L, 0L, false, 7, null);
            }
            if (connectionState instanceof jc.c.b) {
                return new d(0L, 0L, false, 7, null);
            }
            return new b(0L, 0L, false, 7, null);
        }

        public final long b() {
            return c.f;
        }

        public final long c() {
            return c.g;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B(\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lqc/c$b;", "Lqc/c;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "foregroundColor", "", "clickable", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b extends c {
        public /* synthetic */ b(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ b(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? c.INSTANCE.b() : j, (i & 2) != 0 ? i0.b.k() : j2, (i & 4) != 0 ? true : z, null);
        }

        private b(long j, long j2, boolean z) {
            super(hc.b.quick_connect_screen_button_connect, j, j2, z, null);
        }
    }

    /* JADX INFO: renamed from: qc.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B(\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lqc/c$c;", "Lqc/c;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "foregroundColor", "", "clickable", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0078c extends c {
        public /* synthetic */ C0078c(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ C0078c(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? c.INSTANCE.b() : j, (i & 2) != 0 ? i0.b.k() : j2, (i & 4) != 0 ? true : z, null);
        }

        private C0078c(long j, long j2, boolean z) {
            super(hc.b.quick_connect_screen_button_retry, j, j2, z, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B(\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lqc/c$d;", "Lqc/c;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "foregroundColor", "", "clickable", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class d extends c {
        public /* synthetic */ d(long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, z);
        }

        public /* synthetic */ d(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? c.INSTANCE.c() : j, (i & 2) != 0 ? i0.b.k() : j2, (i & 4) != 0 ? false : z, null);
        }

        private d(long j, long j2, boolean z) {
            super(hc.b.quick_connect_screen_button_waiting, j, j2, z, null);
        }
    }

    public /* synthetic */ c(int i, long j, long j2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, z);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getForegroundColor() {
        return this.foregroundColor;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getText() {
        return this.text;
    }

    private c(int i, long j, long j2, boolean z) {
        this.text = i;
        this.backgroundColor = j;
        this.foregroundColor = j2;
        this.clickable = z;
    }
}
