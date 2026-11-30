package ob;

import apptentive.com.android.feedback.Apptentive;
import hb.Extras;
import hb.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.Options;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0003\"\"\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0015\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u0005*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u001d\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0013\"\u001d\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013¨\u0006\u0016"}, d2 = {"Lhb/l$c;", "", "a", "Lhb/l$c;", "repeatCountKey", "Lob/c;", "b", "animatedTransformationKey", "Lkotlin/Function0;", "", "c", "animationStartCallbackKey", "d", "animationEndCallbackKey", "Lyb/p;", "(Lyb/p;)I", "repeatCount", "(Lyb/p;)Lob/c;", "animatedTransformation", "(Lyb/p;)Lkotlin/jvm/functions/Function0;", "animationStartCallback", "animationEndCallback", "coil-gif_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nimageRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageRequests.kt\ncoil3/gif/ImageRequestsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class g {

    @NotNull
    private static final Extras.c<Integer> a = new Extras.c<>(-1);

    @NotNull
    private static final Extras.c<c> b = new Extras.c<>(null);

    @NotNull
    private static final Extras.c<Function0<Unit>> c = new Extras.c<>(null);

    @NotNull
    private static final Extras.c<Function0<Unit>> d = new Extras.c<>(null);

    @Nullable
    public static final c a(@NotNull Options options) {
        return (c) m.b(options, b);
    }

    @Nullable
    public static final Function0<Unit> b(@NotNull Options options) {
        return (Function0) m.b(options, d);
    }

    @Nullable
    public static final Function0<Unit> c(@NotNull Options options) {
        return (Function0) m.b(options, c);
    }

    public static final int d(@NotNull Options options) {
        return ((Number) m.b(options, a)).intValue();
    }
}
