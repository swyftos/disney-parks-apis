package org.jivesoftware.smackx.iot.control.element;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SetDoubleData extends SetData {
    private Double doubleCache;

    public SetDoubleData(String str, double d) {
        this(str, Double.toString(d));
        this.doubleCache = Double.valueOf(d);
    }

    protected SetDoubleData(String str, String str2) {
        super(str, SetData.Type.DOUBLE, str2);
    }

    public Double getDoubleValue() {
        if (this.doubleCache != null) {
            this.doubleCache = Double.valueOf(getValue());
        }
        return this.doubleCache;
    }
}
