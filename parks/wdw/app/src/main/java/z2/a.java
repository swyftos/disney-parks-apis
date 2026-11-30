package z2;

import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.ui.platform.AndroidComposeView;
import cj.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g3.a0;
import g3.l;
import g3.o;
import g3.p;
import g3.v;
import h2.d;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Lg3/v;", "d", "(Landroidx/compose/ui/platform/AndroidComposeView;)Lg3/v;", "Lfi/d;", "e", "(Landroidx/compose/ui/platform/AndroidComposeView;)Lfi/d;", "node", ResidentOffersDataFactory.EMPTY_STRING, "indexInParent", "a", "(Lfi/d;I)I", "b", "c", "Lcj/c;", "Lcj/c;", "logger", ResidentOffersDataFactory.EMPTY_STRING, "Z", "isComposeLazyPseudoScrollAxisRange", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewExt.kt\ncom/contentsquare/android/compose/utils/AndroidComposeViewExtKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,125:1\n12744#2,2:126\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewExt.kt\ncom/contentsquare/android/compose/utils/AndroidComposeViewExtKt\n*L\n38#1:126,2\n*E\n"})
public final class a {

    @NotNull
    private static final c a = new c("Compose");
    private static final boolean b;

    static {
        Object obj;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            Method[] declaredMethods = LazyLayoutSemanticState.class.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "classLazyLayoutSemanticState.declaredMethods");
            boolean z = false;
            for (Method method : declaredMethods) {
                String name = method.getName();
                Intrinsics.checkNotNullExpressionValue(name, "method.name");
                i = (StringsKt.contains(name, "pseudo", true) || Intrinsics.areEqual(method.getName(), "getViewport")) ? 0 : i + 1;
                z = true;
                break;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isSuccess-impl(obj)) {
            a.f("Detected compose version ".concat(((Boolean) obj).booleanValue() ? "1.6.0 or higher" : "prior 1.6.0"));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            a.i(th3, "Feature detection failed");
            obj = Boolean.FALSE;
        }
        b = ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int a(d dVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "node");
        boolean z = b;
        if (z) {
            return b(dVar, i);
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return c(dVar, i);
    }

    private static final int b(d dVar, int i) {
        d dVar2;
        v vVarG = dVar.g();
        if (vVarG == null) {
            return i;
        }
        o oVarP = vVarG.p();
        a0 a0Var = a0.a;
        boolean zG = oVarP.g(a0Var.a());
        l lVar = (l) p.a(vVarG.p(), a0Var.O());
        int iCoerceAtLeast = 0;
        if (zG && lVar != null && (dVar2 = (d) CollectionsKt.firstOrNull(dVar.getChildren())) != null) {
            iCoerceAtLeast = RangesKt.coerceAtLeast((int) (((Number) lVar.c().invoke()).floatValue() - (vVarG.l().l() - dVar2.getBounds().l())), 0) / 500;
        }
        return iCoerceAtLeast + i;
    }

    private static final int c(d dVar, int i) {
        v vVarG = dVar.g();
        if (vVarG == null) {
            return i;
        }
        o oVarP = vVarG.p();
        a0 a0Var = a0.a;
        boolean zG = oVarP.g(a0Var.a());
        l lVar = (l) p.a(vVarG.p(), a0Var.O());
        return ((!zG || lVar == null) ? 0 : (int) ((Number) lVar.c().invoke()).floatValue()) + i;
    }

    @NotNull
    public static final v d(AndroidComposeView androidComposeView) {
        Intrinsics.checkNotNullParameter(androidComposeView, "<this>");
        return androidComposeView.getSemanticsOwner().d();
    }

    @NotNull
    public static final d e(AndroidComposeView androidComposeView) {
        Intrinsics.checkNotNullParameter(androidComposeView, "<this>");
        return j0.c(androidComposeView.getRoot());
    }
}
