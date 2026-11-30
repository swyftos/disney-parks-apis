package g3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\" \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0004\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lu1/z;", "Lg3/g0;", "", "a", "Lu1/z;", "PlatformParagraphStyleSaver", "Lr3/f;", "b", "LineBreakSaver", "Lr3/u;", "c", "TextMotionSaver", "Lg3/g0$a;", "m", "(Lg3/g0$a;)Lu1/z;", "Saver", "Lr3/f$a;", "n", "(Lr3/f$a;)Lu1/z;", "Lr3/u$a;", "o", "(Lr3/u$a;)Lu1/z;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n+ 2 Savers.kt\nandroidx/compose/ui/text/SaversKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n93#2:56\n93#2:58\n93#2:60\n1#3:57\n1#3:59\n1#3:61\n*S KotlinDebug\n*F\n+ 1 Savers.android.kt\nandroidx/compose/ui/text/Savers_androidKt\n*L\n32#1:56\n33#1:58\n52#1:60\n32#1:57\n33#1:59\n52#1:61\n*E\n"})
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u1.z<PlatformParagraphStyle, Object> f15762a = u1.c0.e(new Function2() { // from class: g3.c2
        public final Object invoke(Object obj, Object obj2) {
            return i2.i((u1.d0) obj, (PlatformParagraphStyle) obj2);
        }
    }, new Function1() { // from class: g3.d2
        public final Object invoke(Object obj) {
            return i2.j(obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u1.z<r3.f, Object> f15763b = u1.c0.e(new Function2() { // from class: g3.e2
        public final Object invoke(Object obj, Object obj2) {
            return i2.g((u1.d0) obj, (r3.f) obj2);
        }
    }, new Function1() { // from class: g3.f2
        public final Object invoke(Object obj) {
            return i2.h(obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u1.z<r3.u, Object> f15764c = u1.c0.e(new Function2() { // from class: g3.g2
        public final Object invoke(Object obj, Object obj2) {
            return i2.k((u1.d0) obj, (r3.u) obj2);
        }
    }, new Function1() { // from class: g3.h2
        public final Object invoke(Object obj) {
            return i2.l(obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(u1.d0 d0Var, r3.f fVar) {
        return Integer.valueOf(fVar.getMask());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r3.f h(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return r3.f.c(r3.f.d(((Integer) obj).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(u1.d0 d0Var, PlatformParagraphStyle platformParagraphStyle) {
        return CollectionsKt.arrayListOf(new Object[]{b2.Z0(Boolean.valueOf(platformParagraphStyle.getIncludeFontPadding())), b2.Z0(j.d(platformParagraphStyle.getEmojiSupportMatch()))});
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
        j jVar = obj3 != null ? (j) obj3 : null;
        Intrinsics.checkNotNull(jVar);
        return new PlatformParagraphStyle(jVar.getValue(), zBooleanValue, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(u1.d0 d0Var, r3.u uVar) {
        return CollectionsKt.arrayListOf(new Object[]{b2.Z0(r3.u.b.d(uVar.getLinearity())), b2.Z0(Boolean.valueOf(uVar.getSubpixelTextPositioning()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r3.u l(Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        r3.u.b bVar = obj2 != null ? (r3.u.b) obj2 : null;
        Intrinsics.checkNotNull(bVar);
        int value = bVar.getValue();
        Object obj3 = list.get(1);
        Boolean bool = obj3 != null ? (Boolean) obj3 : null;
        Intrinsics.checkNotNull(bool);
        return new r3.u(value, bool.booleanValue(), null);
    }

    public static final u1.z<PlatformParagraphStyle, Object> m(PlatformParagraphStyle.Companion companion) {
        return f15762a;
    }

    public static final u1.z<r3.f, Object> n(r3.f.Companion companion) {
        return f15763b;
    }

    public static final u1.z<r3.u, Object> o(r3.u.Companion companion) {
        return f15764c;
    }
}
