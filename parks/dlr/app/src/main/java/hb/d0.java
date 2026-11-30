package hb;

import a0.d1;
import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR\u0013\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¨\u0006\r"}, d2 = {"Lhb/d0;", "", "<init>", "()V", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lhb/s;", "a", "(Landroid/content/Context;)Lhb/s;", "c", "Lkotlinx/atomicfu/AtomicRef;", "reference", "coil_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonImageLoader.kt\ncoil3/SingletonImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public final class d0 {

    @NotNull
    public static final d0 a = new d0();
    private static final /* synthetic */ AtomicReference b = new AtomicReference(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lhb/d0$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lhb/s;", "a", "(Landroid/content/Context;)Lhb/s;", "coil_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public interface a {
        @NotNull
        s a(@NotNull Context context);
    }

    private d0() {
    }

    @JvmStatic
    @NotNull
    public static final s a(@NotNull Context context) {
        d0 d0Var = a;
        Object obj = d0Var.b().get();
        s sVar = obj instanceof s ? (s) obj : null;
        return sVar == null ? d0Var.c(context) : sVar;
    }

    private final /* synthetic */ AtomicReference b() {
        return b;
    }

    private final s c(Context context) {
        s sVar;
        AtomicReference atomicReferenceB = b();
        s sVarA = null;
        while (true) {
            Object obj = atomicReferenceB.get();
            if (obj instanceof s) {
                sVar = sVarA;
                sVarA = (s) obj;
            } else {
                if (sVarA == null) {
                    a aVar = obj instanceof a ? (a) obj : null;
                    if (aVar == null || (sVarA = aVar.a(context)) == null) {
                        a aVarA = g0.a(context);
                        sVarA = aVarA != null ? aVarA.a(context) : f0.a.a(context);
                    }
                }
                sVar = sVarA;
            }
            if (d1.a(atomicReferenceB, obj, sVarA)) {
                Intrinsics.checkNotNull(sVarA, "null cannot be cast to non-null type coil3.ImageLoader");
                return sVarA;
            }
            sVarA = sVar;
        }
    }
}
