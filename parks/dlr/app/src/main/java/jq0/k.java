package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/CollectionOk;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "", ServicesConstants.VALUE, "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionResult.kt\ncom/inmobile/sse/datacollection/providers/CollectionOk\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class k implements rrdmyaixwdidvtq.c {
    public static int g = 17;
    public static int h = 0;
    public static int i = 1;
    public static int j = 2;

    @Nullable
    private final Object f;

    public k(@Nullable Object obj) {
        this.f = obj;
    }

    public static int a() {
        return 16;
    }

    @Nullable
    public final Object b() {
        Object obj = this.f;
        int i2 = g;
        int i3 = i;
        int i4 = (i2 + i3) * i2;
        int i5 = j;
        if (i4 % i5 != h) {
            g = 59;
            h = 53;
            if ((59 * (i3 + 59)) % i5 != 0) {
                g = a();
                h = 37;
            }
        }
        return obj;
    }

    @NotNull
    public String toString() {
        String qualifiedName;
        Object obj = this.f;
        if (obj != null) {
            qualifiedName = Reflection.getOrCreateKotlinClass(obj.getClass()).getQualifiedName();
            int i2 = g;
            if ((i2 * (i + i2)) % j != 0) {
                g = a();
                h = 35;
            }
        } else {
            qualifiedName = null;
        }
        return "Collected value of type " + qualifiedName + ": " + this.f;
    }
}
