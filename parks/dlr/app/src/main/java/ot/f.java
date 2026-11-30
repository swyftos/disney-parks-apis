package ot;

import android.bluetooth.BluetoothGatt;
import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lot/f;", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "Lot/d;", "callback", "<init>", "(Landroid/bluetooth/BluetoothGatt;Lot/d;)V", StringUtils.EMPTY, "c", "()V", "Landroid/bluetooth/BluetoothGatt;", "d", "()Landroid/bluetooth/BluetoothGatt;", "Lot/d;", "Lgn0/a;", "lock", "Lgn0/a;", "a", "b", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,91:1\n116#2,11:92\n*S KotlinDebug\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection\n*L\n59#1:92,11\n*E\n"})
public final class f {

    @NotNull
    private final BluetoothGatt bluetoothGatt;

    @NotNull
    private final d callback;

    @NotNull
    private final gn0.a lock;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lot/f$a;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends RuntimeException {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lot/f$b;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", StringUtils.EMPTY, Breadcrumb.MESSAGE_KEY, "<init>", "(Ljava/lang/String;)V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, Breadcrumb.MESSAGE_KEY);
        }
    }

    public f(@NotNull BluetoothGatt bluetoothGatt, @NotNull d dVar) {
        Intrinsics.checkNotNullParameter(bluetoothGatt, "bluetoothGatt");
        Intrinsics.checkNotNullParameter(dVar, "callback");
        this.bluetoothGatt = bluetoothGatt;
        this.callback = dVar;
        this.lock = gn0.g.b(false, 1, (Object) null);
    }

    public final void c() {
        try {
            this.bluetoothGatt.close();
        } catch (SecurityException unused) {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }
}
