package kotlin.reflect.jvm.internal.impl.km;

import java.util.ArrayList;
import java.util.List;
import kotlin.contracts.ExperimentalContracts;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@ExperimentalContracts
public final class KmContract {
    private final List<KmEffect> effects = new ArrayList(1);

    public final List<KmEffect> getEffects() {
        return this.effects;
    }
}
