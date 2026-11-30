package th0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import n1.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R'\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lvk0/f;", "", "<init>", "()V", "Lkotlin/Function1;", "Lth0/d;", "", "Lcom/mikepenz/markdown/compose/components/MarkdownComponent;", "b", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "table", "c", "a", "ignored", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    @NotNull
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Function3<d, m, Integer, Unit> table;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Function3<d, m, Integer, Unit> ignored;

    static {
        c cVar = c.a;
        table = cVar.c();
        ignored = cVar.d();
    }

    private f() {
    }

    @NotNull
    public final Function3<d, m, Integer, Unit> a() {
        return ignored;
    }

    @NotNull
    public final Function3<d, m, Integer, Unit> b() {
        return table;
    }
}
