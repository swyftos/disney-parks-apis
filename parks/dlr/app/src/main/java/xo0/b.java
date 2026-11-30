package xo0;

import bp0.c;
import bp0.e;
import bp0.g;
import dp0.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lxo0/b;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "c", "(Lbp0/c$a;Lcp0/b;)Ljava/lang/CharSequence;", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGitHubTableMarkerProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GitHubTableMarkerProvider.kt\norg/intellij/markdown/flavours/gfm/table/GitHubTableMarkerProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1567#2:114\n1598#2,4:115\n1782#2,4:119\n*S KotlinDebug\n*F\n+ 1 GitHubTableMarkerProvider.kt\norg/intellij/markdown/flavours/gfm/table/GitHubTableMarkerProvider\n*L\n26#1:114\n26#1:115,4\n27#1:119,4\n*E\n"})
public final class b implements d<e.a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: xo0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lxo0/b$a;", "", "<init>", "()V", "", "line", "", "a", "(Ljava/lang/CharSequence;)I", "offset", "b", "(Ljava/lang/CharSequence;I)I", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(@NotNull CharSequence line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int iB = b(line, 0);
            if (iB < line.length() && line.charAt(iB) == '|') {
                iB++;
            }
            int i = 0;
            while (iB < line.length()) {
                int iB2 = b(line, iB);
                if (iB2 < line.length() && line.charAt(iB2) == ':') {
                    iB2 = b(line, iB2 + 1);
                }
                int i2 = 0;
                while (iB2 < line.length() && line.charAt(iB2) == '-') {
                    iB2++;
                    i2++;
                }
                if (i2 < 1) {
                    return 0;
                }
                i++;
                iB = b(line, iB2);
                if (iB < line.length() && line.charAt(iB) == ':') {
                    iB = b(line, iB + 1);
                }
                if (iB >= line.length() || line.charAt(iB) != '|') {
                    break;
                }
                iB = b(line, iB + 1);
            }
            if (iB == line.length()) {
                return i;
            }
            return 0;
        }

        public final int b(@NotNull CharSequence line, int offset) {
            Intrinsics.checkNotNullParameter(line, "line");
            while (offset < line.length() && (line.charAt(offset) == ' ' || line.charAt(offset) == '\t')) {
                offset++;
            }
            return offset;
        }

        private Companion() {
        }
    }

    private final CharSequence c(c.a pos, cp0.b constraints) {
        String strE = pos.e();
        if (strE == null) {
            return null;
        }
        cp0.b bVarE = constraints.e(pos.l());
        if (cp0.c.e(bVarE, constraints)) {
            return cp0.c.c(bVarE, strE);
        }
        return null;
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull cp0.b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        return false;
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull g productionHolder, @NotNull e.a stateInfo) {
        CharSequence charSequenceC;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        cp0.b currentConstraints = stateInfo.getCurrentConstraints();
        if (!Intrinsics.areEqual(stateInfo.getNextConstraints(), currentConstraints)) {
            return CollectionsKt.emptyList();
        }
        CharSequence charSequenceD = pos.d();
        int i = 0;
        if (!StringsKt.contains$default(charSequenceD, '|', false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        List<String> listA = a.INSTANCE.a(charSequenceD);
        List<String> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(Boolean.valueOf((i2 > 0 && i2 < CollectionsKt.getLastIndex(listA)) || !StringsKt.isBlank((String) obj)));
            i2 = i3;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i != 0 && (charSequenceC = c(pos, currentConstraints)) != null && INSTANCE.a(charSequenceC) == i) {
            return CollectionsKt.listOf(new a(pos, currentConstraints, productionHolder, i));
        }
        return CollectionsKt.emptyList();
    }
}
