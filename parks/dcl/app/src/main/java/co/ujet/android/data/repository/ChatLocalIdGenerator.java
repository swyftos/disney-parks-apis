package co.ujet.android.data.repository;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/data/repository/ChatLocalIdGenerator;", "", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatLocalIdGenerator {
    public final AtomicInteger a = new AtomicInteger(0);

    public final int a() {
        return this.a.incrementAndGet();
    }
}
