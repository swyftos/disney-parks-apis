package androidx.coroutines;

import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u0000 12\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\"\u0010 \u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\"\u0010$\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020(2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u00132\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b-\u0010\u0015J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100.H\u0096\u0001¢\u0006\u0004\b/\u00100¨\u00063"}, d2 = {"Landroidx/room/c;", "Lj9/d;", "delegate", "<init>", "(Lj9/d;)V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "getBlob", "(I)[B", "", "getDouble", "(I)D", "", "getLong", "(I)J", "", "V1", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "B0", "()Z", "", "reset", "()V", "close", "value", "e", "(I[B)V", d.a, "(IJ)V", "S0", "(ILjava/lang/String;)V", "p", "(I)V", "", "getFloat", "(I)F", "getInt", "(I)I", "getBoolean", "", "getColumnNames", "()Ljava/util/List;", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c implements j9.d {
    private final /* synthetic */ j9.d a;

    public c(j9.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "delegate");
        this.a = dVar;
    }

    @Override // j9.d
    public boolean B0() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public void S0(int index, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.S0(index, value);
    }

    @Override // j9.d
    public String V1(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public void d(int index, long value) {
        this.a.d(index, value);
    }

    @Override // j9.d
    public void e(int index, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.e(index, value);
    }

    @Override // j9.d
    public byte[] getBlob(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public boolean getBoolean(int index) {
        return this.a.getBoolean(index);
    }

    @Override // j9.d
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public String getColumnName(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public List<String> getColumnNames() {
        return this.a.getColumnNames();
    }

    @Override // j9.d
    public double getDouble(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public float getFloat(int index) {
        return this.a.getFloat(index);
    }

    @Override // j9.d
    public int getInt(int index) {
        return this.a.getInt(index);
    }

    @Override // j9.d
    public long getLong(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public boolean isNull(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // j9.d
    public void p(int index) {
        this.a.p(index);
    }

    @Override // j9.d
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
