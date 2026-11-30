package dl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: dl.e, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0001\u0018B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b \u0010\u001c¨\u0006\""}, d2 = {"Ldl/e;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "fontFamily", C4Constants.LogDomain.DEFAULT, "fontSize", C4Constants.LogDomain.DEFAULT, "fontWeight", "lineHeight", "letterSpacing", "<init>", "(Ljava/lang/String;DJDD)V", C4Constants.LogDomain.DEFAULT, "f", "()Ljava/util/List;", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "D", "()D", "c", "J", "()J", "d", "e", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TabBarTypographyData {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String fontFamily;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final double fontSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long fontWeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final double lineHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final double letterSpacing;

    /* JADX INFO: renamed from: dl.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldl/e$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "pigeonVar_list", "Ldl/e;", "a", "(Ljava/util/List;)Ldl/e;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TabBarTypographyData a(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj3).longValue();
            Object obj4 = pigeonVar_list.get(3);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj4).doubleValue();
            Object obj5 = pigeonVar_list.get(4);
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Double");
            return new TabBarTypographyData(str, dDoubleValue, jLongValue, dDoubleValue2, ((Double) obj5).doubleValue());
        }

        private Companion() {
        }
    }

    public TabBarTypographyData(@NotNull String str, double d, long j, double d2, double d3) {
        Intrinsics.checkNotNullParameter(str, "fontFamily");
        this.fontFamily = str;
        this.fontSize = d;
        this.fontWeight = j;
        this.lineHeight = d2;
        this.letterSpacing = d3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final double getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof TabBarTypographyData)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return g.a.a(f(), ((TabBarTypographyData) other).f());
    }

    @NotNull
    public final List<Object> f() {
        return CollectionsKt.listOf(new Object[]{this.fontFamily, Double.valueOf(this.fontSize), Long.valueOf(this.fontWeight), Double.valueOf(this.lineHeight), Double.valueOf(this.letterSpacing)});
    }

    public int hashCode() {
        return f().hashCode();
    }

    @NotNull
    public String toString() {
        return "TabBarTypographyData(fontFamily=" + this.fontFamily + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", lineHeight=" + this.lineHeight + ", letterSpacing=" + this.letterSpacing + ")";
    }
}
