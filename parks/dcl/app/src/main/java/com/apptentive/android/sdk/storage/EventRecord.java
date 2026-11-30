package com.apptentive.android.sdk.storage;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class EventRecord implements Serializable {
    private static final long serialVersionUID = 1485363290506105166L;
    private double last = FolioConstants.AMOUNT_ZERO;
    private long total = 0;
    private Map<Integer, Long> versionCodes = new HashMap();
    private Map<String, Long> versionNames = new HashMap();

    public double getLast() {
        return this.last;
    }

    public long getTotal() {
        return this.total;
    }

    public Map<Integer, Long> getVersionCodes() {
        return this.versionCodes;
    }

    public Map<String, Long> getVersionNames() {
        return this.versionNames;
    }

    public void setLast(double d) {
        this.last = d;
    }

    public void setTotal(long j) {
        this.total = j;
    }

    public void setVersionCodes(Map<Integer, Long> map) {
        this.versionCodes = map;
    }

    public void setVersionNames(Map<String, Long> map) {
        this.versionNames = map;
    }

    public void update(double d, String str, Integer num) {
        Long l = 0L;
        this.last = d;
        this.total++;
        Long l2 = this.versionNames.get(str);
        if (l2 == null) {
            l2 = l;
        }
        Long l3 = this.versionCodes.get(num);
        l = l3 != null ? l3 : 0L;
        this.versionNames.put(str, Long.valueOf(l2.longValue() + 1));
        this.versionCodes.put(num, Long.valueOf(l.longValue() + 1));
    }

    public Long getCountForVersionName(String str) {
        Long l = this.versionNames.get(str);
        if (l != null) {
            return l;
        }
        return 0L;
    }

    public Long getCountForVersionCode(Integer num) {
        Long l = this.versionCodes.get(num);
        if (l != null) {
            return l;
        }
        return 0L;
    }

    public String toString() {
        return "EventRecord{last=" + this.last + ", total=" + this.total + ", versionNames=" + this.versionNames + ", versionCodes=" + this.versionCodes + AbstractJsonLexerKt.END_OBJ;
    }
}
