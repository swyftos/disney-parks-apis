package com.baidu.platform.comapi.logstatistics;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class LogUsrActStatistics extends com.baidu.platform.comapi.logstatistics.a {

    private static class b {
        private static final LogUsrActStatistics a = new LogUsrActStatistics();
    }

    public static LogUsrActStatistics getInstance() {
        return b.a;
    }

    public void addLogWithLowLevel(String str, String str2, String str3, Map<String, Object> map) {
        LogStatistics.getInstance().addLogWithMap(1200, 1, appendLogTag(str, str2, str3), map);
    }

    private LogUsrActStatistics() {
    }
}
