package com.baidu.mapapi.search.batch.common;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class BatchResult<T> extends BaseParams implements Serializable {

    @Properties(name = "status")
    private Integer a;

    @Properties(name = "status_sp")
    private Integer b;

    @Properties(name = "message")
    private String c;

    @Properties(name = "message_sp")
    private String d;

    public abstract List<T> getBatchResult();

    public String getMessage() {
        if (TextUtils.isEmpty(this.c)) {
            return !TextUtils.isEmpty(this.d) ? this.d : "";
        }
        return this.c;
    }

    public int getStatus() {
        Integer num = this.a;
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = this.b;
        if (num2 != null) {
            return num2.intValue();
        }
        return -1;
    }

    public void setMessage(String str) {
        this.c = str;
    }

    public void setStatus(int i) {
        this.a = Integer.valueOf(i);
    }
}
