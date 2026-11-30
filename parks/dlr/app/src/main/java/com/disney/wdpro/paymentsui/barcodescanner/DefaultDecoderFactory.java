package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.k;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DefaultDecoderFactory implements DecoderFactory {
    private String characterSet;
    private Collection<com.google.zxing.a> decodeFormats;
    private Map<com.google.zxing.e, ?> hints;
    private int scanType;

    public DefaultDecoderFactory() {
    }

    @Override // com.disney.wdpro.paymentsui.barcodescanner.DecoderFactory
    public Decoder createDecoder(Map<com.google.zxing.e, ?> map) {
        EnumMap enumMap = new EnumMap(com.google.zxing.e.class);
        enumMap.putAll(map);
        Map<com.google.zxing.e, ?> map2 = this.hints;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<com.google.zxing.a> collection = this.decodeFormats;
        if (collection != null) {
            enumMap.put(com.google.zxing.e.POSSIBLE_FORMATS, collection);
        }
        String str = this.characterSet;
        if (str != null) {
            enumMap.put(com.google.zxing.e.CHARACTER_SET, str);
        }
        k kVar = new k();
        kVar.e(enumMap);
        int i = this.scanType;
        if (i == 0) {
            return new Decoder(kVar);
        }
        if (i != 1) {
            return i != 2 ? new Decoder(kVar) : new MixedDecoder(kVar);
        }
        return new InvertedDecoder(kVar);
    }

    public DefaultDecoderFactory(Collection<com.google.zxing.a> collection) {
        this.decodeFormats = collection;
    }

    public DefaultDecoderFactory(Collection<com.google.zxing.a> collection, Map<com.google.zxing.e, ?> map, String str, int i) {
        this.decodeFormats = collection;
        this.hints = map;
        this.characterSet = str;
        this.scanType = i;
    }
}
