package com.threatmetrix.TrustDefenderMobile;

import android.os.StatFs;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class StatWrapper extends WrapperHelper {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.StatWrapper";
    private final StatFs m_stat;
    private static final Method m_getBlockSize = WrapperHelper.getMethod(StatFs.class, "getBlockSize", new Class[0]);
    private static final Method m_getBlockSizeLong = WrapperHelper.getMethod(StatFs.class, "getBlockSizeLong", new Class[0]);
    private static final Method m_getAvailableBlocks = WrapperHelper.getMethod(StatFs.class, "getAvailableBlocks", new Class[0]);
    private static final Method m_getAvailableBlocksLong = WrapperHelper.getMethod(StatFs.class, "getAvailableBlocksLong", new Class[0]);
    private static final Method m_getBlockCount = WrapperHelper.getMethod(StatFs.class, "getBlockCount", new Class[0]);
    private static final Method m_getBlockCountLong = WrapperHelper.getMethod(StatFs.class, "getBlockCountLong", new Class[0]);

    public StatWrapper(String str) {
        this.m_stat = new StatFs(str);
    }

    public final long getAvailableBlocks() {
        Integer num;
        Long l;
        Method method = m_getAvailableBlocksLong;
        if (method != null && (l = (Long) WrapperHelper.invoke(this.m_stat, method, new Object[0])) != null) {
            return l.longValue();
        }
        Method method2 = m_getAvailableBlocks;
        if (method2 == null || (num = (Integer) WrapperHelper.invoke(this.m_stat, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }

    public final long getBlockCount() {
        Integer num;
        Long l;
        Method method = m_getBlockCountLong;
        if (method != null && (l = (Long) WrapperHelper.invoke(this.m_stat, method, new Object[0])) != null) {
            return l.longValue();
        }
        Method method2 = m_getBlockCount;
        if (method2 == null || (num = (Integer) WrapperHelper.invoke(this.m_stat, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }

    public final long getBlockSize() {
        Integer num;
        Long l;
        Method method = m_getBlockSizeLong;
        if (method != null && (l = (Long) WrapperHelper.invoke(this.m_stat, method, new Object[0])) != null) {
            return l.longValue();
        }
        Method method2 = m_getBlockSize;
        if (method2 == null || (num = (Integer) WrapperHelper.invoke(this.m_stat, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }
}
