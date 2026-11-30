package kotlin;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010'\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010.\u001a\u0004\u0018\u00010(2\b\u0010!\u001a\u0004\u0018\u00010(8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u0018R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R6\u00108\u001a\b\u0012\u0002\b\u0003\u0018\u0001012\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u0001018\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010?\u001a\u0004\u0018\u00010\u00012\b\u0010!\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lu8/z1;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "id", "Lkotlin/Function1;", "Lu8/o2;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", "c", "(ILkotlin/jvm/functions/Function1;)V", "Lu8/f;", "animBuilder", "a", "(Lkotlin/jvm/functions/Function1;)V", "Lu8/y1;", "b", "()Lu8/y1;", "Lu8/y1$a;", "Lu8/y1$a;", "builder", ResidentOffersDataFactory.EMPTY_STRING, "Z", "getLaunchSingleTop", "()Z", "d", "(Z)V", "launchSingleTop", "getRestoreState", "g", "restoreState", "value", "I", "getPopUpToId", "()I", "e", "(I)V", "popUpToId", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "saveState", "Lkotlin/reflect/KClass;", "h", "Lkotlin/reflect/KClass;", "getPopUpToRouteClass", "()Lkotlin/reflect/KClass;", "setPopUpToRouteClass", "(Lkotlin/reflect/KClass;)V", "popUpToRouteClass", "i", "Ljava/lang/Object;", "getPopUpToRouteObject", "()Ljava/lang/Object;", "setPopUpToRouteObject", "(Ljava/lang/Object;)V", "popUpToRouteObject", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavOptionsBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavOptionsBuilder.android.kt\nandroidx/navigation/NavOptionsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
public final class z1 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean launchSingleTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean restoreState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String popUpToRoute;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private KClass<?> popUpToRouteClass;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private Object popUpToRouteObject;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final y1.a builder = new y1.a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int popUpToId = -1;

    private final void f(String str) {
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void a(@NotNull Function1<? super f, Unit> animBuilder) {
        Intrinsics.checkNotNullParameter(animBuilder, "animBuilder");
        f fVar = new f();
        animBuilder.invoke(fVar);
        this.builder.b(fVar.getEnter()).c(fVar.getExit()).e(fVar.getPopEnter()).f(fVar.getPopExit());
    }

    @NotNull
    public final y1 b() {
        y1.a aVar = this.builder;
        aVar.d(this.launchSingleTop);
        aVar.l(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            aVar.i(str, this.inclusive, this.saveState);
        } else {
            KClass<?> kClass = this.popUpToRouteClass;
            if (kClass != null) {
                Intrinsics.checkNotNull(kClass);
                aVar.j(kClass, this.inclusive, this.saveState);
            } else {
                Object obj = this.popUpToRouteObject;
                if (obj != null) {
                    Intrinsics.checkNotNull(obj);
                    aVar.h(obj, this.inclusive, this.saveState);
                } else {
                    aVar.g(this.popUpToId, this.inclusive, this.saveState);
                }
            }
        }
        return aVar.a();
    }

    public final void c(int id, @NotNull Function1<? super o2, Unit> popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        e(id);
        f(null);
        o2 o2Var = new o2();
        popUpToBuilder.invoke(o2Var);
        this.inclusive = o2Var.getInclusive();
        this.saveState = o2Var.getSaveState();
    }

    public final void d(boolean z) {
        this.launchSingleTop = z;
    }

    public final void e(int i) {
        this.popUpToId = i;
        this.inclusive = false;
    }

    public final void g(boolean z) {
        this.restoreState = z;
    }
}
