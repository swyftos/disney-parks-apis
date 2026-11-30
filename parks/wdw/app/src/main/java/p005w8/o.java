package p005w8;

import androidx.compose.ui.window.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.f0;
import kotlin.jvm.functions.Function3;
import kotlin.l1;
import n1.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lw8/o;", "Lu8/l1;", "Lw8/n$b;", "Lw8/n;", "navigator", ResidentOffersDataFactory.EMPTY_STRING, "route", "Landroidx/compose/ui/window/j;", "dialogProperties", "Lkotlin/Function1;", "Lu8/f0;", ResidentOffersDataFactory.EMPTY_STRING, "content", "<init>", "(Lw8/n;Ljava/lang/String;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function3;)V", "f", "()Lw8/n$b;", "i", "Lw8/n;", "dialogNavigator", "j", "Landroidx/compose/ui/window/j;", "k", "Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o extends l1<n.b> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final n dialogNavigator;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final j dialogProperties;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Function3<f0, m, Integer, Unit> content;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull n nVar, @NotNull String str, @NotNull j jVar, @NotNull Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
        super(nVar, str);
        this.dialogNavigator = nVar;
        this.dialogProperties = jVar;
        this.content = function3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.l1
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public n.b e() {
        return new n.b(this.dialogNavigator, this.dialogProperties, this.content);
    }
}
