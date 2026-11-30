package b0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\u0003Jd\u0010\u0018\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0003R5\u0010\u001e\u001a#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lb0/o;", "", "<init>", "()V", "Lb0/h;", "colors", "", "b", "(Lb0/h;Landroidx/compose/runtime/Composer;I)V", "d", "Lkotlin/Function0;", "", "label", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/i0;", "Lkotlin/ParameterName;", "name", "iconColor", "leadingIcon", "onClick", "e", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "g", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "a", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "composables", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,443:1\n35#2,5:444\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n*L\n250#1:444,5\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<Function3<ContextMenuColors, Composer, Integer, Unit>> composables = d0.f();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope$item$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,443:1\n51#2,4:444\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope$item$1\n*L\n292#1:444,4\n*E\n"})
    static final class a implements Function3<ContextMenuColors, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, String> f8905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f8907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<i0, Composer, Integer, Unit> f8908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f8909e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Composer, ? super Integer, String> function2, boolean z6, Modifier modifier, Function3<? super i0, ? super Composer, ? super Integer, Unit> function3, Function0<Unit> function0) {
            this.f8905a = function2;
            this.f8906b = z6;
            this.f8907c = modifier;
            this.f8908d = function3;
            this.f8909e = function0;
        }

        public final void a(ContextMenuColors contextMenuColors, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.changed(contextMenuColors) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(424163756, i6, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.android.kt:290)");
            }
            String str = (String) this.f8905a.invoke(composer, 0);
            if (StringsKt.isBlank(str)) {
                f0.e.c("Label must not be blank");
            }
            y.k(str, this.f8906b, contextMenuColors, this.f8907c, this.f8908d, this.f8909e, composer, (i6 << 6) & 896, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ContextMenuColors) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(o oVar, ContextMenuColors contextMenuColors, int i6, Composer composer, int i7) {
        oVar.b(contextMenuColors, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(o oVar, Function2 function2, Modifier modifier, boolean z6, Function3 function3, Function0 function0, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        boolean z7 = z6;
        if ((i6 & 8) != 0) {
            function3 = null;
        }
        oVar.e(function2, modifier2, z7, function3, function0);
    }

    public final void b(final ContextMenuColors contextMenuColors, Composer composer, final int i6) {
        Composer composerD = composer.D(1320309496);
        int i7 = (i6 & 6) == 0 ? (composerD.changed(contextMenuColors) ? 4 : 2) | i6 : i6;
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(this) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1320309496, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:248)");
            }
            SnapshotStateList<Function3<ContextMenuColors, Composer, Integer, Unit>> snapshotStateList = this.composables;
            int size = snapshotStateList.size();
            for (int i8 = 0; i8 < size; i8++) {
                snapshotStateList.get(i8).invoke(contextMenuColors, composerD, Integer.valueOf(i7 & 14));
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b0.n
                public final Object invoke(Object obj, Object obj2) {
                    return o.c(this.f8901a, contextMenuColors, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void d() {
        this.composables.clear();
    }

    public final void e(Function2<? super Composer, ? super Integer, String> label, Modifier modifier, boolean enabled, Function3<? super i0, ? super Composer, ? super Integer, Unit> leadingIcon, Function0<Unit> onClick) {
        this.composables.add(s1.v.c(424163756, true, new a(label, enabled, modifier, leadingIcon, onClick)));
    }

    public final void g() {
        this.composables.add(b0.a.f8865a.a());
    }
}
