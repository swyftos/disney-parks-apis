package org.picocontainer.converters;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
class IntegerConverter implements Converter {
    IntegerConverter() {
    }

    @Override // org.picocontainer.converters.Converter
    public Integer convert(String str) {
        return Integer.valueOf(str);
    }
}
