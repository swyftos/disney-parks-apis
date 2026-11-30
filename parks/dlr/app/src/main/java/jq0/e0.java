package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a/\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0000¢\u0006\u0002\u0010\n\u001a5\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0005*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u0002H\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH\u0000¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"getClearBox", "Lcom/inmobile/sse/core/storage/StorageContainer;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "getGreyBox", "getSerializable", "T", "key", "", "serializer", "Lkotlinx/serialization/DeserializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "putSerializable", "", ServicesConstants.VALUE, "Lkotlinx/serialization/SerializationStrategy;", "(Lcom/inmobile/sse/core/storage/StorageContainer;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;)V", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStorageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageContainer.kt\ncom/inmobile/sse/core/storage/StorageContainerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
public final class e0 {
    public static int a = 61;
    public static int b = 1;
    public static int c = 2;
    public static int d;

    public static int a() {
        return 0;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 27;
    }

    public static int d() {
        return 1;
    }

    public static final <T> void e(@NotNull j0 j0Var, @NotNull String str, T t, @NotNull SerializationStrategy<? super T> serializationStrategy) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializer");
        String strEncodeToString = Json.Default.encodeToString(serializationStrategy, t);
        int i = a;
        if (((b + i) * i) % c != d) {
            a = c();
            d = 12;
        }
        if ((i * (d() + i)) % c != 0) {
            a = 62;
            d = 33;
        }
        j0Var.e(str, strEncodeToString);
    }

    @NotNull
    public static final j0 f(@NotNull h0 h0Var) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        l0 l0Var = new l0(h0Var, d0.f8041C041C041C);
        int i = a;
        int i2 = b;
        if (((i + i2) * i) % c != d) {
            a = c();
            d = 65;
        }
        if ((i * (i2 + i)) % b() != 0) {
            int i3 = a;
            if ((i3 * (b + i3)) % c != 0) {
                a = c();
                b = 17;
            }
            a = c();
            b = c();
        }
        return l0Var;
    }

    @Nullable
    public static final <T> T g(@NotNull j0 j0Var, @NotNull String str, @NotNull DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(deserializationStrategy, "serializer");
        int i = a;
        if (((b + i) * i) % b() != d) {
            a = c();
            d = c();
        }
        String strF = j0Var.f(str);
        if (strF == null) {
            return null;
        }
        T t = (T) Json.Default.decodeFromString(deserializationStrategy, strF);
        int i2 = a;
        int i3 = b;
        int i4 = c;
        if (((i2 + i3) * i2) % i4 != d) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                a = 11;
                d = 5;
            }
            a = c();
            d = c();
        }
        return t;
    }

    @NotNull
    public static final j0 h(@NotNull h0 h0Var) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        f0 f0Var = new f0(h0Var);
        int i = a;
        int i2 = b;
        int i3 = (i + i2) * i;
        int i4 = c;
        if (i3 % i4 != d) {
            a = 83;
            d = 19;
        }
        int i5 = a;
        if (((i5 + i2) * i5) % i4 != 0) {
            a = 41;
            d = 21;
        }
        if (((i5 + i2) * a) % i4 != a()) {
            a = c();
            d = c();
        }
        return f0Var;
    }
}
