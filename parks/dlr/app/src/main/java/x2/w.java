package x2;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.y3;
import p008n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a.\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0002\b\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Lkotlin/Function0;", "", "contents", "a", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Ln1/y3;", "Lz2/g;", "Lkotlin/ExtensionFunctionType;", "b", "(Landroidx/compose/ui/e;)Lkotlin/jvm/functions/Function3;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,416:1\n80#1,6:458\n87#1,3:473\n90#1,2:482\n94#1:487\n391#2,9:417\n400#2,3:432\n316#2,9:435\n325#2,2:450\n391#2,9:464\n400#2,3:484\n391#2,9:488\n400#2,3:503\n4360#3,6:426\n4360#3,6:444\n4360#3,6:476\n4360#3,6:497\n1282#4,6:452\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n167#1:458,6\n167#1:473,3\n167#1:482,2\n167#1:487\n84#1:417,9\n84#1:432,3\n126#1:435,9\n126#1:450,2\n167#1:464,9\n167#1:484,3\n244#1:488,9\n244#1:503,3\n89#1:426,6\n132#1:444,6\n167#1:476,6\n251#1:497,6\n170#1:452,6\n*E\n"})
public final class w {

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "(Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,416:1\n35#2,3:417\n39#2:438\n391#3,9:420\n400#3,3:435\n4360#4,6:429\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n*L\n178#1:417,3\n178#1:438\n180#1:420,9\n180#1:435,3\n182#1:429,6\n*E\n"})
    static final class a extends Lambda implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<Function2<p008n1.m, Integer, Unit>> f22776l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<? extends Function2<? super p008n1.m, ? super Integer, Unit>> list) {
            super(2);
            this.f22776l = list;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1271844412, i6, -1, "androidx.compose.ui.layout.combineAsVirtualLayouts.<anonymous> (Layout.kt:177)");
            }
            List<Function2<p008n1.m, Integer, Unit>> list = this.f22776l;
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                Function2<p008n1.m, Integer, Unit> function2 = list.get(i7);
                int iHashCode = Long.hashCode(p008n1.h.b(mVar, 0));
                z2.g.Companion companion = z2.g.INSTANCE;
                Function0<z2.g> function0I = companion.i();
                if (mVar.B() == null) {
                    p008n1.h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0I);
                } else {
                    mVar.g();
                }
                p008n1.m mVarA = z4.a(mVar);
                Function2<z2.g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                function2.invoke(mVar, 0);
                mVar.i();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln1/y3;", "Lz2/g;", "", "a", "(Ln1/m;Ln1/m;I)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n+ 2 Composer.kt\nandroidx/compose/runtime/SkippableUpdater\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,416:1\n4459#2,2:417\n4461#2,2:425\n4360#3,6:419\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n*L\n222#1:417,2\n222#1:425,2\n224#1:419,6\n*E\n"})
    static final class b extends Lambda implements Function3<y3<z2.g>, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f22777l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.e eVar) {
            super(3);
            this.f22777l = eVar;
        }

        public final void a(p008n1.m mVar, p008n1.m mVar2, int i6) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-2123382363, i6, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:219)");
            }
            int iHashCode = Integer.hashCode(p008n1.h.a(mVar2, 0));
            androidx.compose.ui.e eVarF = androidx.compose.ui.c.f(mVar2, this.f22777l);
            mVar.L(509942095);
            p008n1.m mVarA = z4.a(mVar);
            z2.g.Companion companion = z2.g.INSTANCE;
            z4.b(mVarA, eVarF, companion.f());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            mVar.X();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((y3) obj).getComposer(), (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @PublishedApi
    @NotNull
    public static final Function2<p008n1.m, Integer, Unit> a(@NotNull List<? extends Function2<? super p008n1.m, ? super Integer, Unit>> list) {
        return v1.v.c(1271844412, true, new a(list));
    }

    @JvmName(name = "materializerOf")
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Needed only for backwards compatibility. Do not use.")
    @PublishedApi
    public static final Function3<y3<z2.g>, p008n1.m, Integer, Unit> b(@NotNull androidx.compose.ui.e eVar) {
        return v1.v.c(-2123382363, true, new b(eVar));
    }
}
