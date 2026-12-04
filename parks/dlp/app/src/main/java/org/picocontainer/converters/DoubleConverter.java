package org.picocontainer.converters;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
class DoubleConverter implements Converter {
    DoubleConverter() {
    }

    @Override // org.picocontainer.converters.Converter
    public Double convert(String str) {
        return Double.valueOf(str);
    }
}
