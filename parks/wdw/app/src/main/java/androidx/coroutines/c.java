package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u0000 32\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\"\u0010 \u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\"\u0010$\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b$\u0010%J\"\u0010&\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010(\u001a\u00020\u001b2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020*2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\u00132\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b/\u0010\u0015J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u001000H\u0096\u0001¢\u0006\u0004\b1\u00102¨\u00065"}, d2 = {"Landroidx/room/c;", "Lq9/d;", "delegate", "<init>", "(Lq9/d;)V", ResidentOffersDataFactory.EMPTY_STRING, "index", ResidentOffersDataFactory.EMPTY_STRING, "getBlob", "(I)[B", ResidentOffersDataFactory.EMPTY_STRING, "getDouble", "(I)D", ResidentOffersDataFactory.EMPTY_STRING, "getLong", "(I)J", ResidentOffersDataFactory.EMPTY_STRING, "L1", "(I)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A0", "()Z", ResidentOffersDataFactory.EMPTY_STRING, "reset", "()V", "close", "value", "g", "(I[B)V", "i", "(ID)V", "f", "(IJ)V", "R0", "(ILjava/lang/String;)V", "h", "(I)V", ResidentOffersDataFactory.EMPTY_STRING, "getFloat", "(I)F", "getInt", "(I)I", "getBoolean", ResidentOffersDataFactory.EMPTY_STRING, "getColumnNames", "()Ljava/util/List;", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c implements d {
    private final /* synthetic */ d a;

    public c(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "delegate");
        this.a = dVar;
    }

    @Override // q9.d
    public boolean A0() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    @NotNull
    public String L1(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public void R0(int index, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.R0(index, value);
    }

    @Override // q9.d, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public void f(int index, long value) {
        this.a.f(index, value);
    }

    @Override // q9.d
    public void g(int index, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.g(index, value);
    }

    @Override // q9.d
    @NotNull
    public byte[] getBlob(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public boolean getBoolean(int index) {
        return this.a.getBoolean(index);
    }

    @Override // q9.d
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    @NotNull
    public String getColumnName(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    @NotNull
    public List<String> getColumnNames() {
        return this.a.getColumnNames();
    }

    @Override // q9.d
    public double getDouble(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public float getFloat(int index) {
        return this.a.getFloat(index);
    }

    @Override // q9.d
    public int getInt(int index) {
        return this.a.getInt(index);
    }

    @Override // q9.d
    public long getLong(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public void h(int index) {
        this.a.h(index);
    }

    @Override // q9.d
    public void i(int index, double value) {
        this.a.i(index, value);
    }

    @Override // q9.d
    public boolean isNull(int index) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override // q9.d
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}
