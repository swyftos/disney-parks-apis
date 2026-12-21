package p144kotlin.reflect.jvm.internal.impl.metadata.builtins;

import Pa.e;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class BuiltInsBinaryVersion extends BinaryVersion {
    public static final Companion Companion = new Companion(null);
    public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(1, 0, 7);
    public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);

    /* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final BuiltInsBinaryVersion readFrom(InputStream stream) {
            C4448t.f(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            e eVar = new e(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(C4423q.v(eVar, 10));
            Iterator<Integer> it = eVar.iterator();
            while (it.hasNext()) {
                ((K) it).a();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrB1 = C4423q.b1(arrayList);
            return new BuiltInsBinaryVersion(Arrays.copyOf(iArrB1, iArrB1.length));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuiltInsBinaryVersion(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        C4448t.f(numbers, "numbers");
    }

    public boolean isCompatibleWithCurrentCompilerVersion() {
        return isCompatibleTo(INSTANCE);
    }
}
