package androidx.compose.ui;

import androidx.compose.ui.platform.y1;
import androidx.compose.ui.platform.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p008n1.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\n\u0010\u000bR(\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/b;", "Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/platform/z1;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/y1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/ui/e;", "factory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "f", "Lkotlin/jvm/functions/Function3;", "j", "()Lkotlin/jvm/functions/Function3;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
class b extends z1 implements e.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function3<e, m, Integer, e> factory;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super y1, Unit> function1, @NotNull Function3<? super e, ? super m, ? super Integer, ? extends e> function3) {
        super(function1);
        this.factory = function3;
    }

    @NotNull
    public final Function3<e, m, Integer, e> j() {
        return this.factory;
    }
}
