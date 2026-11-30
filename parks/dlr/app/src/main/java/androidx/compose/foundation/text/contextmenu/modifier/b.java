package androidx.compose.foundation.text.contextmenu.modifier;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import z2.h;
import z2.i;
import z2.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B&\u0012\u001d\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nR9\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/b;", "Lz2/m;", "Lz2/h;", "Lkotlin/Function2;", "Lr0/a;", "Landroid/content/Context;", "", "Lkotlin/ExtensionFunctionType;", "builder", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "c", "Lkotlin/jvm/functions/Function2;", "getBuilder", "()Lkotlin/jvm/functions/Function2;", "U2", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b extends m implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function2<? super r0.a, ? super Context, Unit> builder;

    public b(@NotNull Function2<? super r0.a, ? super Context, Unit> function2) {
        this.builder = function2;
        M2(new v0.a(new Function1() { // from class: androidx.compose.foundation.text.contextmenu.modifier.a
            public final Object invoke(Object obj) {
                return b.T2(this.f4387a, (r0.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(b bVar, r0.a aVar) {
        bVar.builder.invoke(aVar, i.a(bVar, AndroidCompositionLocals_androidKt.g()));
        return Unit.INSTANCE;
    }

    public final void U2(@NotNull Function2<? super r0.a, ? super Context, Unit> function2) {
        this.builder = function2;
    }
}
