package n9;

import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u000b\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\"¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\"¢\u0006\u0004\b%\u0010$J-\u0010&\u001a\u00020\u000b\"\b\b\u0000\u0010\u001d*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\"¢\u0006\u0004\b&\u0010$J\u001d\u0010(\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u000200¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u000203¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000706¢\u0006\u0004\b7\u00108J!\u00109\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u000b2\n\u0010;\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u001b\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006?"}, d2 = {"Ln9/k;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "a", "(Landroid/os/Bundle;)Landroid/os/Bundle;", ResidentOffersDataFactory.EMPTY_STRING, "key", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Landroid/os/Bundle;Ljava/lang/String;D)V", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Landroid/os/Bundle;Ljava/lang/String;F)V", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Landroid/os/Bundle;Ljava/lang/String;I)V", ResidentOffersDataFactory.EMPTY_STRING, "k", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "m", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/os/Parcelable;", "T", "n", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Parcelable;)V", "r", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "t", "o", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Landroid/os/Bundle;Ljava/lang/String;[F)V", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", ResidentOffersDataFactory.EMPTY_STRING, "s", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "p", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V", "from", "b", "(Landroid/os/Bundle;Landroid/os/Bundle;)V", "u", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class k {
    @PublishedApi
    @NotNull
    public static Bundle a(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "source");
        return bundle;
    }

    public static final void b(Bundle bundle, @NotNull Bundle bundle2) {
        Intrinsics.checkNotNullParameter(bundle2, "from");
        bundle.putAll(bundle2);
    }

    public static final void c(Bundle bundle, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putBoolean(str, z);
    }

    public static final void d(Bundle bundle, @NotNull String str, @NotNull boolean[] zArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(zArr, "value");
        bundle.putBooleanArray(str, zArr);
    }

    public static final void e(Bundle bundle, @NotNull String str, double d) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putDouble(str, d);
    }

    public static final void f(Bundle bundle, @NotNull String str, @NotNull double[] dArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(dArr, "value");
        bundle.putDoubleArray(str, dArr);
    }

    public static final void g(Bundle bundle, @NotNull String str, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putFloat(str, f);
    }

    public static final void h(Bundle bundle, @NotNull String str, @NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fArr, "value");
        bundle.putFloatArray(str, fArr);
    }

    public static final void i(Bundle bundle, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putInt(str, i);
    }

    public static final void j(Bundle bundle, @NotNull String str, @NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(iArr, "value");
        bundle.putIntArray(str, iArr);
    }

    public static final void k(Bundle bundle, @NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putLong(str, j);
    }

    public static final void l(Bundle bundle, @NotNull String str, @NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(jArr, "value");
        bundle.putLongArray(str, jArr);
    }

    public static final void m(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.putString(str, null);
    }

    public static final <T extends Parcelable> void n(Bundle bundle, @NotNull String str, @NotNull T t) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        bundle.putParcelable(str, t);
    }

    public static final <T extends Parcelable> void o(Bundle bundle, @NotNull String str, @NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "value");
        bundle.putParcelableArrayList(str, l.a(list));
    }

    public static final void p(Bundle bundle, @NotNull String str, @NotNull Bundle bundle2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bundle2, "value");
        bundle.putBundle(str, bundle2);
    }

    public static final void q(Bundle bundle, @NotNull String str, @NotNull List<Bundle> list) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "value");
        o(bundle, str, list);
    }

    public static final void r(Bundle bundle, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        bundle.putString(str, str2);
    }

    public static final void s(Bundle bundle, @NotNull String str, @NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(strArr, "value");
        bundle.putStringArray(str, strArr);
    }

    public static final void t(Bundle bundle, @NotNull String str, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(list, "value");
        bundle.putStringArrayList(str, l.a(list));
    }

    public static final void u(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        bundle.remove(str);
    }
}
