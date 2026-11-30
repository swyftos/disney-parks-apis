package xo0;

import bp0.g;
import dp0.c;
import gp0.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import vo0.e;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u00182\u00020\u0001:\u0001.B+\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00172\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u00132\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010(R\"\u0010-\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lxo0/a;", "Ldp0/c;", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "Lbp0/g;", "productionHolder", "", "tableColumnsNumber", "<init>", "(Lbp0/c$a;Lcp0/b;Lbp0/g;I)V", "", "Lgp0/f$a;", "m", "(Lbp0/c$a;)Ljava/util/List;", "", "line", "", "n", "(Ljava/lang/CharSequence;)Z", "currentConstraints", "Ldp0/b$c;", "h", "(Lbp0/c$a;Lcp0/b;)Ldp0/b$c;", "Ldp0/b$a;", "j", "()Ldp0/b$a;", "g", "(Lbp0/c$a;)I", "Lqo0/a;", "k", "()Lqo0/a;", "d", "(Lbp0/c$a;)Z", "f", "()Z", "e", "Lbp0/g;", "I", "getCurrentLine", "()I", "setCurrentLine", "(I)V", "currentLine", "a", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a extends c {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final g productionHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int tableColumnsNumber;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int currentLine;

    /* JADX INFO: renamed from: xo0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lxo0/a$a;", "", "<init>", "()V", "", TextBundle.TEXT_ENTRY, "", "", "a", "(Ljava/lang/CharSequence;)Ljava/util/List;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<String> a(@NotNull CharSequence text) {
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            ArrayList arrayList = new ArrayList();
            int length = text.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (text.charAt(i2) == '|' && text.charAt(RangesKt.coerceAtLeast(i2 - 1, 0)) != '\\') {
                    arrayList.add(text.subSequence(i, i2).toString());
                    i = i2 + 1;
                }
            }
            arrayList.add(text.subSequence(i, text.length()).toString());
            return arrayList;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull bp0.c.a aVar, @NotNull cp0.b bVar, @NotNull g gVar, int i) {
        super(bVar, gVar.e());
        Intrinsics.checkNotNullParameter(aVar, "pos");
        Intrinsics.checkNotNullParameter(bVar, CryptoServicesPermission.CONSTRAINTS);
        Intrinsics.checkNotNullParameter(gVar, "productionHolder");
        this.productionHolder = gVar;
        this.tableColumnsNumber = i;
        gVar.b(CollectionsKt.listOf(new f.Node(new IntRange(aVar.getGlobalPos(), aVar.g()), vo0.b.HEADER)));
        gVar.b(m(aVar));
    }

    private final List<f.Node> m(bp0.c.a pos) {
        ArrayList arrayList = new ArrayList();
        int globalPos = pos.getGlobalPos();
        if (pos.getLocalPos() == -1) {
            globalPos += cp0.c.f(i(), pos.getCurrentLine()) + 1;
        }
        List<String> listA = INSTANCE.a(cp0.c.c(i(), pos.getCurrentLine()));
        int size = listA.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            String str = listA.get(i2);
            if (!StringsKt.isBlank(str) || (1 <= i2 && i2 <= CollectionsKt.getLastIndex(listA) - 1)) {
                arrayList.add(new f.Node(new IntRange(globalPos, str.length() + globalPos), e.CELL));
                i++;
            }
            int length = globalPos + str.length();
            if (i2 < CollectionsKt.getLastIndex(listA)) {
                arrayList.add(new f.Node(new IntRange(length, length + 1), e.TABLE_SEPARATOR));
            }
            globalPos = length + 1;
            if (i >= this.tableColumnsNumber) {
                if (globalPos >= pos.g()) {
                    break;
                }
                arrayList.add(new f.Node(new IntRange(globalPos, pos.g()), e.TABLE_SEPARATOR));
                return arrayList;
            }
        }
        return arrayList;
    }

    private final boolean n(CharSequence line) {
        return StringsKt.contains$default(line, '|', false, 2, (Object) null);
    }

    @Override // dp0.b
    public boolean d(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.getLocalPos() == -1;
    }

    @Override // dp0.b
    public boolean f() {
        return false;
    }

    @Override // dp0.c
    protected int g(@NotNull bp0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        return pos.g();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.c h(@NotNull bp0.c.a pos, @NotNull cp0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        int i = this.currentLine + 1;
        this.currentLine = i;
        if (i == 1) {
            this.productionHolder.b(CollectionsKt.listOf(new f.Node(new IntRange(pos.getGlobalPos() + 1, pos.g()), e.TABLE_SEPARATOR)));
            return dp0.b.c.INSTANCE.a();
        }
        if (!n(pos.getCurrentLine())) {
            return dp0.b.c.INSTANCE.b();
        }
        List<f.Node> listM = m(pos);
        if (listM.isEmpty()) {
            return dp0.b.c.INSTANCE.b();
        }
        this.productionHolder.b(CollectionsKt.plus(CollectionsKt.listOf(new f.Node(new IntRange(((f.Node) CollectionsKt.first(listM)).getRange().getFirst(), ((f.Node) CollectionsKt.last(listM)).getRange().getLast()), vo0.b.ROW)), listM));
        return dp0.b.c.INSTANCE.a();
    }

    @Override // dp0.c
    @NotNull
    protected dp0.b.a j() {
        return dp0.b.a.DONE;
    }

    @Override // dp0.c
    @NotNull
    /* JADX INFO: renamed from: k */
    public qo0.a getNodeType() {
        return vo0.b.TABLE;
    }
}
