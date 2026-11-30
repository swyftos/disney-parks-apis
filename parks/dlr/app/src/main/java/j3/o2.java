package j3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\" \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0004\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lx1/z;", "Lj3/l0;", "", "a", "Lx1/z;", "PlatformParagraphStyleSaver", "Lu3/f;", "b", "LineBreakSaver", "Lu3/u;", "c", "TextMotionSaver", "Lj3/l0$a;", "m", "(Lj3/l0$a;)Lx1/z;", "Saver", "Lu3/f$a;", "n", "(Lu3/f$a;)Lx1/z;", "Lu3/u$a;", "o", "(Lu3/u$a;)Lx1/z;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n93#2:56\n93#2:58\n93#2:60\n1#3:57\n1#3:59\n1#3:61\n*S KotlinDebug\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n*L\n32#1:56\n33#1:58\n52#1:60\n32#1:57\n33#1:59\n52#1:61\n*E\n"})
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final x1.z<PlatformParagraphStyle, Object> f17036a = x1.c0.e(new Function2() { // from class: j3.i2
        public final Object invoke(Object obj, Object obj2) {
            return o2.i((x1.d0) obj, (PlatformParagraphStyle) obj2);
        }
    }, new Function1() { // from class: j3.j2
        public final Object invoke(Object obj) {
            return o2.j(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final x1.z<u3.f, Object> f17037b = x1.c0.e(new Function2() { // from class: j3.k2
        public final Object invoke(Object obj, Object obj2) {
            return o2.g((x1.d0) obj, (u3.f) obj2);
        }
    }, new Function1() { // from class: j3.l2
        public final Object invoke(Object obj) {
            return o2.h(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final x1.z<u3.u, Object> f17038c = x1.c0.e(new Function2() { // from class: j3.m2
        public final Object invoke(Object obj, Object obj2) {
            return o2.k((x1.d0) obj, (u3.u) obj2);
        }
    }, new Function1() { // from class: j3.n2
        public final Object invoke(Object obj) {
            return o2.l(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(x1.d0 d0Var, u3.f fVar) {
        return Integer.valueOf(fVar.getMask());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.f h(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return u3.f.c(u3.f.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(x1.d0 d0Var, PlatformParagraphStyle platformParagraphStyle) {
        return CollectionsKt.arrayListOf(new Object[]{h2.Z0(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), h2.Z0(n.d(platformParagraphStyle.getEmojiSupportMatch()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformParagraphStyle j(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        Boolean bool = obj2 != null ? (Boolean) obj2 : null;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        Object obj3 = list.get(1);
        n nVar = obj3 != null ? (n) obj3 : null;
        Intrinsics.checkNotNull(nVar);
        return new PlatformParagraphStyle(nVar.getValue(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(x1.d0 d0Var, u3.u uVar) {
        return CollectionsKt.arrayListOf(new Object[]{h2.Z0(u3.u.b.d(uVar.getLinearity())), h2.Z0(Boolean.valueOf(uVar.getSubpixelTextPositioning()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.u l(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        u3.u.b bVar = obj2 != null ? (u3.u.b) obj2 : null;
        Intrinsics.checkNotNull(bVar);
        int value = bVar.getValue();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        Intrinsics.checkNotNull(bool);
        return new u3.u(value, bool.booleanValue(), null);
    }

    @NotNull
    public static final x1.z<PlatformParagraphStyle, Object> m(@NotNull PlatformParagraphStyle.Companion companion) {
        return f17036a;
    }

    @NotNull
    public static final x1.z<u3.f, Object> n(@NotNull u3.f.Companion companion) {
        return f17037b;
    }

    @NotNull
    public static final x1.z<u3.u, Object> o(@NotNull u3.u.Companion companion) {
        return f17038c;
    }
}
