package org.jivesoftware.smackx.iot.control.element;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SetLongData extends SetData {
    private Long longCache;

    public SetLongData(String str, long j) {
        this(str, Long.toString(j));
        this.longCache = Long.valueOf(j);
    }

    protected SetLongData(String str, String str2) {
        super(str, SetData.Type.LONG, str2);
    }

    public Long getLongValue() {
        if (this.longCache != null) {
            this.longCache = Long.valueOf(getValue());
        }
        return this.longCache;
    }
}
