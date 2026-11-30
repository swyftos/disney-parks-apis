package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννΰΰνΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/CollectionOk;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "value", "", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionResult.kt\ncom/inmobile/sse/datacollection/providers/CollectionOk\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class C0329 implements InterfaceC0297 {

    /* JADX INFO: renamed from: у04430443у0443у0443, reason: contains not printable characters */
    public static int f29470443044304430443 = 17;

    /* JADX INFO: renamed from: у0443у04430443у0443, reason: contains not printable characters */
    public static int f29480443044304430443 = 1;

    /* JADX INFO: renamed from: уу044304430443у0443, reason: contains not printable characters */
    public static int f29490443044304430443 = 2;

    /* JADX INFO: renamed from: ууу04430443у0443, reason: contains not printable characters */
    public static int f2950044304430443;

    /* JADX INFO: renamed from: ѓѓѓ045304530453ѓ, reason: contains not printable characters */
    private final Object f2951045304530453;

    public C0329(Object obj) {
        this.f2951045304530453 = obj;
    }

    /* JADX INFO: renamed from: у0443044304430443у0443, reason: contains not printable characters */
    public static int m944704430443044304430443() {
        return 16;
    }

    public String toString() {
        String qualifiedName;
        Object obj = this.f2951045304530453;
        if (obj != null) {
            qualifiedName = Reflection.getOrCreateKotlinClass(obj.getClass()).getQualifiedName();
            int i = f29470443044304430443;
            if ((i * (f29480443044304430443 + i)) % f29490443044304430443 != 0) {
                f29470443044304430443 = m944704430443044304430443();
                f2950044304430443 = 35;
            }
        } else {
            qualifiedName = null;
        }
        return "Collected value of type " + qualifiedName + ": " + this.f2951045304530453;
    }

    /* JADX INFO: renamed from: єєє0454єєє, reason: contains not printable characters */
    public final Object m94480454() {
        Object obj = this.f2951045304530453;
        int i = f29470443044304430443;
        int i2 = f29480443044304430443;
        int i3 = (i + i2) * i;
        int i4 = f29490443044304430443;
        if (i3 % i4 != f2950044304430443) {
            f29470443044304430443 = 59;
            f2950044304430443 = 53;
            if ((59 * (i2 + 59)) % i4 != 0) {
                f29470443044304430443 = m944704430443044304430443();
                f2950044304430443 = 37;
            }
        }
        return obj;
    }
}
