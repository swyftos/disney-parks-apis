package org.jivesoftware.smackx.iot.control.element;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SetIntData extends SetData {
    private Integer integerCache;

    public SetIntData(String str, int i) {
        this(str, Integer.toString(i));
        this.integerCache = Integer.valueOf(i);
    }

    protected SetIntData(String str, String str2) {
        super(str, SetData.Type.INT, str2);
    }

    public Integer getIntegerValue() {
        if (this.integerCache != null) {
            this.integerCache = Integer.valueOf(getValue());
        }
        return this.integerCache;
    }
}
