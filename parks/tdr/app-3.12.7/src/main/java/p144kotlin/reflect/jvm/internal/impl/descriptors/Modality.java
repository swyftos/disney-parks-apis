package p144kotlin.reflect.jvm.internal.impl.descriptors;

import Ea.a;
import Ea.b;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: Modality.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public enum Modality {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;

    private static final /* synthetic */ a $ENTRIES = b.a(values());
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: Modality.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final Modality convertFromFlags(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return Modality.SEALED;
            }
            if (z11) {
                return Modality.ABSTRACT;
            }
            return z12 ? Modality.OPEN : Modality.FINAL;
        }

        private Companion() {
        }
    }
}
