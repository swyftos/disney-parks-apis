package androidx.view;

import com.baidu.mapsdkplatform.comapi.d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u00100\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0019R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R6\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u0001042\f\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u0001048\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010A\u001a\u0004\u0018\u00010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010D\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00048F@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\bC\u0010\u0003\u001a\u0004\bB\u0010%\"\u0004\b5\u0010'¨\u0006E"}, d2 = {"Landroidx/navigation/a2;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/p2;", "", "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", d.a, "(ILkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/f;", "animBuilder", "b", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/y1;", "c", "()Landroidx/navigation/y1;", "Landroidx/navigation/y1$a;", "a", "Landroidx/navigation/y1$a;", "builder", "", "Z", "getLaunchSingleTop", "()Z", "g", "(Z)V", "launchSingleTop", "getRestoreState", "k", "restoreState", "value", "I", "getPopUpToId", "()I", "i", "(I)V", "popUpToId", "", "e", "Ljava/lang/String;", "getPopUpToRoute", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "popUpToRoute", "f", "inclusive", "saveState", "Lkotlin/reflect/KClass;", "h", "Lkotlin/reflect/KClass;", "getPopUpToRouteClass", "()Lkotlin/reflect/KClass;", "setPopUpToRouteClass", "(Lkotlin/reflect/KClass;)V", "popUpToRouteClass", "Ljava/lang/Object;", "getPopUpToRouteObject", "()Ljava/lang/Object;", "setPopUpToRouteObject", "(Ljava/lang/Object;)V", "popUpToRouteObject", "getPopUpTo", "getPopUpTo$annotations", "popUpTo", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavOptionsBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavOptionsBuilder.android.kt\nandroidx/navigation/NavOptionsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
public final class a2 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean launchSingleTop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean restoreState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String popUpToRoute;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean inclusive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean saveState;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private KClass<?> popUpToRouteClass;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Object popUpToRouteObject;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final y1.a builder = new y1.a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int popUpToId = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(a2 a2Var, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: androidx.navigation.z1
                public final Object invoke(Object obj2) {
                    return a2.f((p2) obj2);
                }
            };
        }
        a2Var.d(i, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(p2 p2Var) {
        Intrinsics.checkNotNullParameter(p2Var, "<this>");
        return Unit.INSTANCE;
    }

    private final void j(String str) {
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.popUpToRoute = str;
            this.inclusive = false;
        }
    }

    public final void b(Function1<? super f, Unit> animBuilder) {
        Intrinsics.checkNotNullParameter(animBuilder, "animBuilder");
        f fVar = new f();
        animBuilder.invoke(fVar);
        this.builder.b(fVar.getEnter()).c(fVar.getExit()).e(fVar.getPopEnter()).f(fVar.getPopExit());
    }

    public final y1 c() {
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

    public final void d(int id, Function1<? super p2, Unit> popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        i(id);
        j(null);
        p2 p2Var = new p2();
        popUpToBuilder.invoke(p2Var);
        this.inclusive = p2Var.getInclusive();
        this.saveState = p2Var.getSaveState();
    }

    public final void g(boolean z) {
        this.launchSingleTop = z;
    }

    @Deprecated(message = "Use the popUpTo function and passing in the id.")
    public final void h(int i) {
        e(this, i, null, 2, null);
    }

    public final void i(int i) {
        this.popUpToId = i;
        this.inclusive = false;
    }

    public final void k(boolean z) {
        this.restoreState = z;
    }
}
