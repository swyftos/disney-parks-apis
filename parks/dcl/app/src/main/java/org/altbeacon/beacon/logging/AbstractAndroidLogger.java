package org.altbeacon.beacon.logging;

/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractAndroidLogger implements Logger {
    AbstractAndroidLogger() {
    }

    protected String formatString(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }
}
