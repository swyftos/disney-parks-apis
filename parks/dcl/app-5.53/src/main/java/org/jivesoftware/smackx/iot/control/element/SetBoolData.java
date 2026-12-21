package org.jivesoftware.smackx.iot.control.element;

import org.jivesoftware.smack.util.ParserUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SetBoolData extends SetData {
    private Boolean booleanCache;

    public SetBoolData(String str, boolean z) {
        this(str, Boolean.toString(z));
        this.booleanCache = Boolean.valueOf(z);
    }

    protected SetBoolData(String str, String str2) {
        super(str, SetData.Type.BOOL, str2);
    }

    public Boolean getBooleanValue() {
        if (this.booleanCache != null) {
            this.booleanCache = Boolean.valueOf(ParserUtils.parseXmlBoolean(getValue()));
        }
        return this.booleanCache;
    }
}
