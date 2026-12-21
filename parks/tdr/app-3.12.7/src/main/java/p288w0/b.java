package p288w0;

import Ka.l;
import androidx.datastore.core.CorruptionException;
import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5344d;
import p314y0.e;

/* JADX INFO: compiled from: ReplaceFileCorruptionHandler.jvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lw0/b;", "T", "Lv0/d;", "Lkotlin/Function1;", "Landroidx/datastore/core/CorruptionException;", "produceNewData", "<init>", "(LKa/l;)V", "ex", "a", "(Landroidx/datastore/core/CorruptionException;LCa/e;)Ljava/lang/Object;", "LKa/l;", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b<T> implements InterfaceC5344d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<CorruptionException, T> produceNewData;

    /* JADX WARN: Multi-variable type inference failed */
    public b(l<? super CorruptionException, ? extends T> produceNewData) {
        C4448t.f(produceNewData, "produceNewData");
        this.produceNewData = produceNewData;
    }

    @Override // p275v0.InterfaceC5344d
    public Object a(CorruptionException corruptionException, Ca.e<? super T> eVar) throws IOException {
        return this.produceNewData.invoke(corruptionException);
    }
}
