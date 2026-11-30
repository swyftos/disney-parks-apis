package p009p0;

import androidx.emoji2.text.e;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "", "index", "d", "(Ljava/lang/String;I)I", "c", "", "ifNotFound", "a", "(Ljava/lang/CharSequence;II)I", "b", "(Ljava/lang/String;II)I", "Landroidx/emoji2/text/e;", "e", "()Landroidx/emoji2/text/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringHelpers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringHelpers.android.kt\nandroidx/compose/foundation/text/StringHelpers_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class e3 {
    private static final int a(CharSequence charSequence, int i6, int i7) {
        return i6 <= 0 ? i7 : Character.offsetByCodePoints(charSequence, i6, -1);
    }

    public static final int b(@NotNull String str, int i6, int i7) {
        int iF;
        if (i6 <= 0) {
            return i7;
        }
        e eVarE = e();
        return (eVarE != null && (iF = eVarE.f(str, i6 + (-1))) >= 0) ? iF : a(str, i6, i7);
    }

    public static final int c(@NotNull String str, int i6) {
        e eVarE = e();
        Integer num = null;
        if (eVarE != null) {
            Integer numValueOf = Integer.valueOf(eVarE.d(str, i6));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i6);
    }

    public static final int d(@NotNull String str, int i6) {
        e eVarE = e();
        Integer num = null;
        if (eVarE != null) {
            Integer numValueOf = Integer.valueOf(eVarE.f(str, Math.max(0, i6 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i6);
    }

    private static final e e() {
        if (e.k()) {
            e eVarC = e.c();
            if (eVarC.g() == 1) {
                return eVarC;
            }
        }
        return null;
    }
}
