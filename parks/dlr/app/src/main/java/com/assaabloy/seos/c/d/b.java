package com.assaabloy.seos.c.d;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface b {
    byte a();

    byte b();

    byte c();

    default b c(boolean z, boolean z2) {
        return new e(((Byte) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), new Object[]{Integer.valueOf(((Integer) com.assaabloy.seos.c.j.d.c(new Random().nextInt(1750155806), new Object[]{Integer.valueOf(((Integer) com.assaabloy.seos.c.j.d.c(new Random().nextInt(1750155806), new Object[]{Integer.valueOf(((Integer) com.assaabloy.seos.c.j.d.c(new Random().nextInt(1750155806), new Object[]{Integer.valueOf(d()), 2, Boolean.valueOf(z)}, Process.myUid(), Thread.currentThread().getPriority(), 1057416749, new Random().nextInt(641945309), -1057416744)).intValue()), 3, Boolean.valueOf(z)}, Process.myUid(), Thread.currentThread().getPriority(), 1057416749, new Random().nextInt(641945309), -1057416744)).intValue()), 4, Boolean.valueOf(z2)}, Process.myUid(), Thread.currentThread().getPriority(), 1057416749, new Random().nextInt(641945309), -1057416744)).intValue())}, new Random().nextInt(1637793920), Thread.currentThread().getPriority(), -927426413, Process.myUid(), 927426416)).byteValue(), c(), b(), a(), com.assaabloy.seos.c.j.f.c, z ? 0 : h(), j(), i());
    }

    byte d();

    default boolean d(boolean z) {
        return com.assaabloy.seos.c.j.i.e(d(), 0, z);
    }

    byte[] e();

    default byte f() {
        Object[] objArr = {Byte.valueOf(d())};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return ((Byte) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), objArr, new Random().nextInt(), (int) Runtime.getRuntime().totalMemory(), 1917914946, iElapsedRealtime, -1917914942)).byteValue();
    }

    default boolean g() {
        Object[] objArr = {Byte.valueOf(d()), 4};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return ((Boolean) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), objArr, Process.myUid(), Thread.currentThread().getPriority(), -582689382, iUptimeMillis, 582689382)).booleanValue();
    }

    int h();

    boolean i();

    byte[] j();

    default boolean k() {
        return com.assaabloy.seos.c.j.i.e(d(), -128, false);
    }

    default boolean l() {
        return k();
    }

    default boolean m() {
        if (!((Boolean) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), new Object[]{Byte.valueOf(d()), 2}, Process.myUid(), Thread.currentThread().getPriority(), -582689382, (int) SystemClock.uptimeMillis(), 582689382)).booleanValue()) {
            return false;
        }
        return ((Boolean) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), new Object[]{Byte.valueOf(d()), 3}, Process.myUid(), Thread.currentThread().getPriority(), -582689382, (int) SystemClock.uptimeMillis(), 582689382)).booleanValue();
    }

    default boolean n() {
        return com.assaabloy.seos.c.j.i.e(d(), 0, true);
    }

    default boolean o() {
        return d(false);
    }

    default byte[] p() {
        return Arrays.copyOfRange(j(), 0, 4);
    }

    default String t() {
        return HexUtils.toHex(j());
    }
}
