package co.ujet.android.common.log;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/common/log/LogQueue;", "", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLogQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogQueue.kt\nco/ujet/android/common/log/LogQueue\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n785#2:34\n796#2:35\n1872#2,2:36\n797#2,2:38\n1874#2:40\n799#2:41\n*S KotlinDebug\n*F\n+ 1 LogQueue.kt\nco/ujet/android/common/log/LogQueue\n*L\n15#1:34\n15#1:35\n15#1:36,2\n15#1:38,2\n15#1:40\n15#1:41\n*E\n"})
public final class LogQueue {
    public ArrayList a = new ArrayList();

    public final synchronized void a(UjetLogEntity ujetLogEntity) {
        Intrinsics.checkNotNullParameter(ujetLogEntity, "logEntity");
        this.a.add(ujetLogEntity);
    }

    public final synchronized List b() {
        return this.a;
    }

    public final synchronized void a() {
        this.a = new ArrayList();
    }

    public final synchronized void a(int i) {
        try {
            ArrayList arrayList = this.a;
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i2 < i) {
                    arrayList2.add(obj);
                }
                i2 = i3;
            }
            this.a.removeAll(CollectionsKt.toMutableList(arrayList2));
        } catch (Throwable th) {
            throw th;
        }
    }
}
