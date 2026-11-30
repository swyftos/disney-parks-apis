package com.baidu.platform.a.b.a;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends BaseParams implements Serializable {

    @Properties(name = "token")
    private String a;

    @Properties(name = "sign")
    private String b;

    public void setSign(String str) {
        this.b = str;
    }

    public void setToken(String str) {
        this.a = str;
    }
}
