package ak;

import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nCircularBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularBuffer.kt\ncom/contentsquare/android/internal/features/profiler/CircularBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class tl<T> {
    public final int a;

    @NotNull
    public final ArrayList b;
    public int c;
    public int d;

    public tl(int i) {
        this.a = i;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        this.b = arrayList;
    }

    @NotNull
    public final synchronized ArrayList a() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            int i = this.d;
            int iMin = Math.min(this.c, this.a);
            for (int i2 = 0; i2 < iMin; i2++) {
                Object obj = this.b.get(i);
                if (obj != null) {
                    arrayList.add(obj);
                }
                i = (i + 1) % this.a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized void b(h4.a aVar) {
        try {
            int i = this.c;
            if (i < this.a) {
                ArrayList arrayList = this.b;
                this.c = i + 1;
                arrayList.set(i, aVar);
            } else {
                this.b.set(this.d, aVar);
                this.d = (this.d + 1) % this.a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
