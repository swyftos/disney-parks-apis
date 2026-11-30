package com.disney.wdpro.mstemplate.bean;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class NvsObject<T> implements Serializable {
    protected Map<String, Object> attachment = new HashMap();
    private String createTag;
    private String extraTag;
    private transient T mObject;

    NvsObject() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    NvsObject(Object obj) {
        this.mObject = obj;
        generateCreateTag();
    }

    protected void generateCreateTag() {
        this.createTag = System.nanoTime() + "";
    }

    public Object getAttachment(String str) {
        return this.attachment.get(str);
    }

    public String getCreateTag() {
        return this.createTag;
    }

    Object getObject() {
        return this.mObject;
    }

    public void setAttachment(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        Object object = getObject();
        if (object instanceof com.meicam.sdk.NvsObject) {
            ((com.meicam.sdk.NvsObject) object).setAttachment(str, obj);
        }
        this.attachment.put(str, obj);
    }

    protected void setCreateTag(String str) {
        this.createTag = str;
    }

    public void setExtraTag(String str) {
        this.extraTag = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void setObject(Object obj) {
        this.mObject = obj;
    }
}
