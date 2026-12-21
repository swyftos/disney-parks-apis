package com.allegion.accesssdk.interfaces;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016R.\u0010\u0003\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005`\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesssdk/interfaces/Publisher;", "T", "", "subscribers", "Ljava/util/ArrayList;", "Lcom/allegion/accesssdk/interfaces/Subscriber;", "Lkotlin/collections/ArrayList;", "getSubscribers", "()Ljava/util/ArrayList;", "publishUpdate", "", "newData", "(Ljava/lang/Object;)V", "subscribe", "subscriber", "unsubscribe", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface Publisher<T> {
    @NotNull
    ArrayList<Subscriber<T>> getSubscribers();

    void publishUpdate(T newData);

    void subscribe(@NotNull Subscriber<T> subscriber);

    void unsubscribe(@NotNull Subscriber<T> subscriber);

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static <T> void unsubscribe(@NotNull Publisher<T> publisher, @NotNull Subscriber<T> subscriber) {
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            publisher.getSubscribers().remove(subscriber);
        }

        public static <T> void subscribe(@NotNull Publisher<T> publisher, @NotNull Subscriber<T> subscriber) {
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            publisher.getSubscribers().add(subscriber);
        }

        public static <T> void publishUpdate(@NotNull Publisher<T> publisher, T t) {
            Iterator<Subscriber<T>> it = publisher.getSubscribers().iterator();
            while (it.hasNext()) {
                it.next().receiveUpdate(t);
            }
        }
    }
}
