package a2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b#\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001d¨\u0006)"}, d2 = {"La2/w;", "", "", "data", "<init>", "(Ljava/lang/String;)V", "", "char", "", "e", "(C)V", "message", "", "m", "(Ljava/lang/String;)Ljava/lang/Void;", "", "h", "(C)Z", "separator", "", "j", "(Ljava/lang/String;)I", "k", "(Ljava/lang/String;)Ljava/lang/String;", "l", "()Ljava/lang/String;", "i", "count", "a", "(I)V", "d", "()C", "c", "()Z", "Ljava/lang/String;", "f", "b", "I", "g", "()I", "setI", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int i;

    public w(@NotNull String str) {
        this.data = str;
    }

    public static /* synthetic */ void b(w wVar, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = 1;
        }
        wVar.a(i6);
    }

    public final void a(int count) {
        this.i += count;
    }

    public final boolean c() {
        return this.i >= this.data.length();
    }

    public final char d() {
        return this.data.charAt(this.i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void e(char c6) throws u, KotlinNothingValueException {
        if (h(c6)) {
            return;
        }
        m("expected " + c6);
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getI() {
        return this.i;
    }

    public final boolean h(char c6) {
        return this.i < this.data.length() && this.data.charAt(this.i) == c6;
    }

    public final void i(@NotNull String separator) {
        while (this.i < this.data.length() && !StringsKt.contains$default(separator, this.data.charAt(this.i), false, 2, (Object) null)) {
            this.i++;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final int j(@NotNull String separator) throws u, KotlinNothingValueException {
        Integer intOrNull = StringsKt.toIntOrNull(k(separator));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        m("expected int");
        throw new KotlinNothingValueException();
    }

    @NotNull
    public final String k(@NotNull String separator) {
        int i6 = this.i;
        i(separator);
        int i7 = this.i;
        if (i7 <= i6) {
            return "";
        }
        String strSubstring = this.data.substring(i6, i7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final String l() {
        String str = this.data;
        String strSubstring = str.substring(this.i, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final Void m(@NotNull String message) throws u {
        int iMin = Math.min(this.i, this.data.length());
        StringBuilder sb = new StringBuilder();
        sb.append("Error while parsing source information: ");
        sb.append(message);
        sb.append(" at ");
        String strSubstring = this.data.substring(0, iMin);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append('|');
        String strSubstring2 = this.data.substring(iMin);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        throw new u(sb.toString());
    }
}
