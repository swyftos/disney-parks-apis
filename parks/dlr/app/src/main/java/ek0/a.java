package ek0;

import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.yx0;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lek0/a;", "Lek0/b$a;", "<init>", "()V", "Lek0/b$a$b;", "", "b", "Lek0/b$a$b;", "PROPERTY_AMOUNT", "", "c", "Ljava/util/Set;", "getProperties", "()Ljava/util/Set;", "properties", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements b.a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final b.a.InterfaceC0047b<Float> PROPERTY_AMOUNT;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Set<b.a.InterfaceC0047b<?>> properties;

    static {
        yx0 yx0Var = new yx0("amount");
        PROPERTY_AMOUNT = yx0Var;
        Set<b.a.InterfaceC0047b<?>> setSingleton = Collections.singleton(yx0Var);
        vc0.i(setSingleton, "singleton(element)");
        properties = setSingleton;
    }

    private a() {
    }
}
