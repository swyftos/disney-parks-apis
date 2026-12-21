package org.picocontainer.converters;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
class CharacterConverter implements Converter {
    CharacterConverter() {
    }

    @Override // org.picocontainer.converters.Converter
    public Character convert(String str) {
        return Character.valueOf(str.charAt(0));
    }
}
