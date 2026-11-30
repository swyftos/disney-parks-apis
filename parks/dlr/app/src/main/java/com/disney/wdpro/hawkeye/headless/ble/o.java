package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/o;", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", StringUtils.EMPTY, StringUtils.EMPTY, "permissions", StringUtils.EMPTY, "c", "(Ljava/util/List;)Z", "Lwt/a;", StringUtils.EMPTY, "b", "()Lwt/a;", "d", "e", "a", "Landroid/content/Context;", "requiredPermissionsForAndroidS", "Ljava/util/List;", "requiredPermissionsForBelowAndroidS", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeHeadlessPermissionsAndFeaturesChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeHeadlessPermissionsAndFeaturesChecker.kt\ncom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1740#2,3:94\n*S KotlinDebug\n*F\n+ 1 HawkeyeHeadlessPermissionsAndFeaturesChecker.kt\ncom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesCheckerImpl\n*L\n57#1:94,3\n*E\n"})
public final class o implements n {

    @NotNull
    private final Context applicationContext;

    @NotNull
    private final List<String> requiredPermissionsForAndroidS;

    @NotNull
    private final List<String> requiredPermissionsForBelowAndroidS;

    public o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
        this.requiredPermissionsForAndroidS = CollectionsKt.listOf(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"});
        this.requiredPermissionsForBelowAndroidS = CollectionsKt.listOf("android.permission.ACCESS_FINE_LOCATION");
    }

    private final wt.a<Unit> b() {
        wt.a<Unit> aVarD = d();
        wt.a<Unit> aVarE = e();
        if (aVarD instanceof wt.a.Failure) {
            return aVarD;
        }
        return aVarE instanceof wt.a.Failure ? aVarE : new wt.a.Success(Unit.INSTANCE);
    }

    private final boolean c(List<String> permissions) {
        List<String> list = permissions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (this.applicationContext.checkSelfPermission((String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    private final wt.a<Unit> d() {
        Object systemService = this.applicationContext.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        Intrinsics.checkNotNullExpressionValue(adapter, "getAdapter(...)");
        return adapter.isEnabled() ? new wt.a.Success(Unit.INSTANCE) : new wt.a.Failure(p.a.INSTANCE);
    }

    private final wt.a<Unit> e() {
        Object systemService = this.applicationContext.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isLocationEnabled() ? new wt.a.Success(Unit.INSTANCE) : new wt.a.Failure(p.b.INSTANCE);
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.n
    @NotNull
    public wt.a<Unit> a() {
        return !c(Build.VERSION.SDK_INT >= 31 ? this.requiredPermissionsForAndroidS : this.requiredPermissionsForBelowAndroidS) ? new wt.a.Failure(p.c.INSTANCE) : b();
    }
}
