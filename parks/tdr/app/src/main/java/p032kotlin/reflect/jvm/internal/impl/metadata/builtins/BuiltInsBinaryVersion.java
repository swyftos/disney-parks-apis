package p032kotlin.reflect.jvm.internal.impl.metadata.builtins;

import Pa.e;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p032kotlin.collections.C1321q;
import p032kotlin.collections.K;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class BuiltInsBinaryVersion extends BinaryVersion {
    public static final Companion Companion = new Companion(null);
    public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(1, 0, 7);
    public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);

    /* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final BuiltInsBinaryVersion readFrom(InputStream stream) {
            C1346t.f(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            e eVar = new e(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(C1321q.v(eVar, 10));
            Iterator<Integer> it = eVar.iterator();
            while (it.hasNext()) {
                ((K) it).a();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrB1 = C1321q.b1(arrayList);
            return new BuiltInsBinaryVersion(Arrays.copyOf(iArrB1, iArrB1.length));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuiltInsBinaryVersion(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        C1346t.f(numbers, "numbers");
    }

    public boolean isCompatibleWithCurrentCompilerVersion() {
        return isCompatibleTo(INSTANCE);
    }
}
