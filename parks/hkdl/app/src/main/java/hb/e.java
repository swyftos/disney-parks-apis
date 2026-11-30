package hb;

import ab.Extras;
import ab.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0003\"\"\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0015\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0005*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u001d\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0013\"\u001d\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013¨\u0006\u0016"}, d2 = {"Lab/l$c;", "", "a", "Lab/l$c;", "repeatCountKey", "Lhb/c;", "b", "animatedTransformationKey", "Lkotlin/Function0;", "", "c", "animationStartCallbackKey", "d", "animationEndCallbackKey", "Lrb/q;", "(Lrb/q;)I", "repeatCount", "(Lrb/q;)Lhb/c;", "animatedTransformation", "(Lrb/q;)Lkotlin/jvm/functions/Function0;", "animationStartCallback", "animationEndCallback", "coil-gif_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nimageRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageRequests.kt\ncoil3/gif/ImageRequestsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class e {
    private static final Extras.c<Integer> a = new Extras.c<>(-1);
    private static final Extras.c<c> b = new Extras.c<>(null);
    private static final Extras.c<Function0<Unit>> c = new Extras.c<>(null);
    private static final Extras.c<Function0<Unit>> d = new Extras.c<>(null);

    public static final c a(Options options) {
        return (c) m.b(options, b);
    }

    public static final Function0<Unit> b(Options options) {
        return (Function0) m.b(options, d);
    }

    public static final Function0<Unit> c(Options options) {
        return (Function0) m.b(options, c);
    }

    public static final int d(Options options) {
        return ((Number) m.b(options, a)).intValue();
    }
}
