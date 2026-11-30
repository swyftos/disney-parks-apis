package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "T", "", "", "name", "Lkotlin/reflect/KType;", ServicesConstants.TYPE, "<init>", "(Ljava/lang/String;Lkotlin/reflect/KType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "component2", "()Lkotlin/reflect/KType;", "copy", "(Ljava/lang/String;Lkotlin/reflect/KType;)Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Ljava/lang/String;", "getName", "Lkotlin/reflect/KType;", "getType", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class o<T> {
    public static int c = 44;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @NotNull
    private final String a;

    @NotNull
    private final KType b;

    public o(@NotNull String str, @NotNull KType kType) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(kType, ServicesConstants.TYPE);
        this.a = str;
        this.b = kType;
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 73;
    }

    @NotNull
    public final KType c() {
        int i = c;
        if (((e + i) * i) % f != d) {
            c = b();
            d = 95;
        }
        return this.b;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof o)) {
            int i = c;
            if ((i * (e + i)) % f != 0) {
                c = 67;
                d = b();
            }
            return false;
        }
        o oVar = (o) other;
        if (!Intrinsics.areEqual(this.a, oVar.a) || !Intrinsics.areEqual(this.b, oVar.b)) {
            return false;
        }
        int i2 = c;
        if (((e + i2) * i2) % a() != d) {
            c = b();
            d = b();
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        int i = c;
        int i2 = e;
        int i3 = (i + i2) * i;
        int i4 = f;
        if (i3 % i4 != d) {
            c = 7;
            d = 74;
            if (((i2 + 7) * 7) % i4 != 74) {
                c = 26;
                d = 12;
            }
        }
        return iHashCode;
    }

    @NotNull
    public String toString() {
        int i = c;
        if (((e + i) * i) % f != 0) {
            c = b();
            d = b();
        }
        if (((i + e) * c) % f != d) {
            c = 99;
            d = 25;
        }
        return "DataIdentifier(\"" + this.a + "\")";
    }
}
