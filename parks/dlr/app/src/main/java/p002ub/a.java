package p002ub;

import apptentive.com.android.feedback.Apptentive;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.f;
import org.jetbrains.annotations.NotNull;
import vb.e;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lub/a;", "", "<init>", "()V", "Lokio/BufferedSource;", "source", "Lub/q;", "a", "(Lokio/BufferedSource;)Lub/q;", "response", "Lokio/f;", "sink", "", "b", "(Lub/q;Lokio/f;)V", "coil-network-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nCacheNetworkResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheNetworkResponse.kt\ncoil3/network/CacheNetworkResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    private a() {
    }

    @NotNull
    public final NetworkResponse a(@NotNull BufferedSource source) {
        int i = Integer.parseInt(source.o1());
        long j = Long.parseLong(source.o1());
        long j2 = Long.parseLong(source.o1());
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        int i2 = Integer.parseInt(source.o1());
        for (int i3 = 0; i3 < i2; i3++) {
            e.b(aVar, source.o1());
        }
        return new NetworkResponse(i, j, j2, aVar.b(), null, null, 48, null);
    }

    public final void b(@NotNull NetworkResponse response, @NotNull f sink) {
        sink.J(response.getCode()).writeByte(10);
        sink.J(response.getRequestMillis()).writeByte(10);
        sink.J(response.getResponseMillis()).writeByte(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = response.getHeaders().b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        sink.J(size).writeByte(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                sink.e1(entry.getKey()).e1(":").e1(it2.next()).writeByte(10);
            }
        }
    }
}
