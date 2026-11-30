package p001fp0;

import bp0.c;
import bp0.e;
import bp0.g;
import cp0.b;
import dp0.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lfp0/a;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "", "headerSize", "c", "(Lbp0/c$a;I)I", "Lkotlin/ranges/IntRange;", "d", "(Lbp0/c$a;)Lkotlin/ranges/IntRange;", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class a implements d<e.a> {
    private final int c(c.a pos, int headerSize) {
        CharSequence charSequenceD = pos.d();
        int length = charSequenceD.length() - 1;
        while (length > headerSize && CharsKt.isWhitespace(charSequenceD.charAt(length))) {
            length--;
        }
        while (length > headerSize && charSequenceD.charAt(length) == '#' && charSequenceD.charAt(length - 1) != '\\') {
            length--;
        }
        int i = length + 1;
        return (i < charSequenceD.length() && CharsKt.isWhitespace(charSequenceD.charAt(length)) && charSequenceD.charAt(i) == '#') ? pos.getGlobalPos() + length + 1 : pos.getGlobalPos() + charSequenceD.length();
    }

    private final IntRange d(c.a pos) {
        if (pos.getLocalPos() != -1) {
            CharSequence charSequenceD = pos.d();
            int iC = d.Companion.c(d.INSTANCE, charSequenceD, 0, 2, null);
            if (iC < charSequenceD.length() && charSequenceD.charAt(iC) == '#') {
                int i = iC;
                for (int i2 = 0; i2 < 6; i2++) {
                    if (i < charSequenceD.length() && charSequenceD.charAt(i) == '#') {
                        i++;
                    }
                }
                if (i >= charSequenceD.length() || CollectionsKt.listOf(new Character[]{' ', '\t'}).contains(Character.valueOf(charSequenceD.charAt(i)))) {
                    return new IntRange(iC, i - 1);
                }
                return null;
            }
        }
        return null;
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        return d(pos) != null;
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull g productionHolder, @NotNull e.a stateInfo) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        IntRange intRangeD = d(pos);
        return intRangeD != null ? CollectionsKt.listOf(new ep0.a(stateInfo.getCurrentConstraints(), productionHolder, intRangeD, c(pos, intRangeD.getLast()), pos.g())) : CollectionsKt.emptyList();
    }
}
