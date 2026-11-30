package yk;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lyk/a;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "Lyk/b;", "photoPassARParkApp", C4Constants.LogDomain.DEFAULT, "getParkAppGroupId", "(Lyk/b;)Ljava/lang/String;", "Companion", "a", "PROD_LENS_GROUP", "PRE_PROD_LENS_GROUP", "DESIGN_TEST_LENS", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum a {
    PROD_LENS_GROUP,
    PRE_PROD_LENS_GROUP,
    DESIGN_TEST_LENS;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<String> lensesGroupIds = CollectionsKt.listOf(new String[]{"PROD_LENS_GROUP", "PRE_PROD_LENS_GROUP"});

    /* JADX INFO: renamed from: yk.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lyk/a$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "lensesGroupId", "Lyk/a;", "a", "(Ljava/lang/String;)Lyk/a;", C4Constants.LogDomain.DEFAULT, "lensesGroupIds", "Ljava/util/List;", "b", "()Ljava/util/List;", "getLensesGroupIds$annotations", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLensesGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LensesGroup.kt\ncom/disney/media/ar/plus/model/LensesGroup$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,60:1\n1400#2,2:61\n*S KotlinDebug\n*F\n+ 1 LensesGroup.kt\ncom/disney/media/ar/plus/model/LensesGroup$Companion\n*L\n55#1:61,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        @JvmStatic
        @NotNull
        public final a a(@NotNull String lensesGroupId) {
            Intrinsics.checkNotNullParameter(lensesGroupId, "lensesGroupId");
            for (a aVar : a.values()) {
                if (Intrinsics.areEqual(aVar.name(), lensesGroupId)) {
                    if (aVar == null) {
                        return a.PROD_LENS_GROUP;
                    }
                    return aVar;
                }
            }
            aVar = null;
            if (aVar == null) {
                return a.PROD_LENS_GROUP;
            }
            return aVar;
        }

        @NotNull
        public final List<String> b() {
            return a.lensesGroupIds;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[yk.b.values().length];
            try {
                iArr[yk.b.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yk.b.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.PROD_LENS_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[a.PRE_PROD_LENS_GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[a.DESIGN_TEST_LENS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    @JvmStatic
    @NotNull
    public static final a from(@NotNull String str) {
        return INSTANCE.a(str);
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final List<String> getLensesGroupIds() {
        return INSTANCE.b();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String getParkAppGroupId(@NotNull yk.b photoPassARParkApp) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassARParkApp, "photoPassARParkApp");
        int i = b.b[ordinal()];
        if (i == 1) {
            int i2 = b.a[photoPassARParkApp.ordinal()];
            if (i2 != 1) {
                return i2 != 2 ? new String() : "5677651805077504";
            }
            return "5701736840822784";
        }
        if (i != 2) {
            if (i == 3) {
                return "22d42518-2e49-48b0-a05d-79e2ccfa5720";
            }
            throw new NoWhenBranchMatchedException();
        }
        int i3 = b.a[photoPassARParkApp.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? new String() : "0f9e4324-5053-4f42-b45e-0552dd3e8937";
        }
        return "5655210735173632";
    }
}
