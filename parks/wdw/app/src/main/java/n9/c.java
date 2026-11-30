package n9;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.preference.Preference;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001eJ3\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\b\b\u0000\u0010\"*\u00020!2\u0006\u0010\b\u001a\u00020\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020'2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u0002002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u0002032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b4\u00105J\u001b\u00107\u001a\b\u0012\u0004\u0012\u00020\u0007062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0014¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\u000bJ\u0018\u0010A\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\bA\u0010\u000bJ\u0019\u0010C\u001a\u00020\t2\n\u0010B\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0014¢\u0006\u0004\bE\u0010=J\u001b\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010F¢\u0006\u0004\bG\u0010H\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006I"}, d2 = {"Ln9/c;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "a", "(Landroid/os/Bundle;)Landroid/os/Bundle;", ResidentOffersDataFactory.EMPTY_STRING, "key", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Landroid/os/Bundle;Ljava/lang/String;)Z", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Landroid/os/Bundle;Ljava/lang/String;)D", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Landroid/os/Bundle;Ljava/lang/String;)F", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Landroid/os/Bundle;Ljava/lang/String;)I", ResidentOffersDataFactory.EMPTY_STRING, "n", "(Landroid/os/Bundle;Ljava/lang/String;)J", "t", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "r", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "v", "w", "Landroid/os/Parcelable;", "T", "Lkotlin/reflect/KClass;", "parcelableClass", "p", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Landroid/os/Bundle;Ljava/lang/String;)[Z", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Landroid/os/Bundle;Ljava/lang/String;)[D", ResidentOffersDataFactory.EMPTY_STRING, "k", "(Landroid/os/Bundle;Ljava/lang/String;)[F", ResidentOffersDataFactory.EMPTY_STRING, "m", "(Landroid/os/Bundle;Ljava/lang/String;)[I", ResidentOffersDataFactory.EMPTY_STRING, "o", "(Landroid/os/Bundle;Ljava/lang/String;)[J", ResidentOffersDataFactory.EMPTY_STRING, "u", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;", "s", "z", "(Landroid/os/Bundle;)I", "x", "(Landroid/os/Bundle;)Z", "y", "b", "other", "c", "(Landroid/os/Bundle;Landroid/os/Bundle;)Z", "d", ResidentOffersDataFactory.EMPTY_STRING, "A", "(Landroid/os/Bundle;)Ljava/util/Map;", "savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSavedStateReader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,914:1\n651#1:915\n687#1:916\n508#1:917\n543#1:918\n1#2:919\n*S KotlinDebug\n*F\n+ 1 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n419#1:915\n424#1:916\n454#1:917\n459#1:918\n*E\n"})
public final class c {
    @NotNull
    public static final Map<String, Object> A(Bundle bundle) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.checkNotNull(str);
            mapCreateMapBuilder.put(str, bundle.get(str));
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    @PublishedApi
    @NotNull
    public static Bundle a(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return bundle.containsKey(str);
    }

    public static final boolean c(Bundle bundle, @NotNull Bundle bundle2) {
        Intrinsics.checkNotNullParameter(bundle2, "other");
        return f.c(bundle, bundle2);
    }

    public static final int d(Bundle bundle) {
        return f.d(bundle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final boolean e(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final boolean[] f(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        boolean[] booleanArray = bundle.getBooleanArray(str);
        if (booleanArray != null) {
            return booleanArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final Boolean g(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final double h(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        double d = bundle.getDouble(str, Double.MIN_VALUE);
        if (d != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
            return d;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final double[] i(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        double[] doubleArray = bundle.getDoubleArray(str);
        if (doubleArray != null) {
            return doubleArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final float j(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final float[] k(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray != null) {
            return floatArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final int l(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Preference.DEFAULT_ORDER) != Integer.MAX_VALUE) {
            return i;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final int[] m(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final long n(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final long[] o(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        long[] longArray = bundle.getLongArray(str);
        if (longArray != null) {
            return longArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final <T extends Parcelable> List<T> p(Bundle bundle, @NotNull String str, @NotNull KClass<T> kClass) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(kClass, "parcelableClass");
        ArrayList arrayListB = t4.d.b(bundle, str, JvmClassMappingKt.getJavaClass(kClass));
        if (arrayListB != null) {
            return arrayListB;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final Bundle q(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    @NotNull
    public static final List<Bundle> r(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return p(bundle, str, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    @Nullable
    public static final Bundle s(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return bundle.getBundle(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final String t(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final String[] u(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @NotNull
    public static final List<String> v(Bundle bundle, @NotNull String str) throws KotlinNothingValueException {
        Intrinsics.checkNotNullParameter(str, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        d.a(str);
        throw new KotlinNothingValueException();
    }

    @Nullable
    public static final List<String> w(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean x(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final boolean y(Bundle bundle, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return b(bundle, str) && bundle.get(str) == null;
    }

    public static final int z(Bundle bundle) {
        return bundle.size();
    }
}
